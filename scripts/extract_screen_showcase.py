#!/usr/bin/env python3
"""Extract UI screens into buildable :screen-showcase module (UI-only, no ViewModels)."""

from __future__ import annotations

import re
import shutil
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
APP_JAVA = ROOT / "app" / "src" / "main" / "java" / "com" / "l2b" / "vendor"
APP_SRC = ROOT / "app" / "src" / "main"
SHOWCASE = ROOT / "screen-showcase" / "src" / "main"
SHOWCASE_JAVA = SHOWCASE / "java" / "com" / "l2b" / "showcase"

PACKAGE_MAP = [
    ("com.l2b.vendor.core.designsystem", "com.l2b.showcase.foundation"),
    ("com.l2b.vendor.core.ui", "com.l2b.showcase.ui"),
    ("com.l2b.vendor.core.domain", "com.l2b.showcase.common"),
    ("com.l2b.vendor.feature.", "com.l2b.showcase.screens."),
    ("com.l2b.vendor.app.R", "com.l2b.showcase.R"),
    ("com.l2b.vendor.app", "com.l2b.showcase"),
]

SKIP_DIRS = {"viewmodel", "repository", "local", "catalog"}
SKIP_FILE = re.compile(r"(ViewModel|Repository|RepositoryImpl|Preferences|Session)\.kt$")


def remap(content: str) -> str:
    for old, new in PACKAGE_MAP:
        content = content.replace(old, new)
    return re.sub(r"\b(\w+)UiState\b", r"\1Form", content)


def strip_infra(content: str) -> str:
    content = remap(content)
    patterns = [
        r"import androidx\.hilt\.[^\n]+\n",
        r"import dagger\.[^\n]+\n",
        r"import javax\.inject\.[^\n]+\n",
        r"import androidx\.lifecycle\.compose\.collectAsStateWithLifecycle\n",
        r"import com\.l2b\.showcase\.MainActivity\n",
        r"@HiltViewModel\n",
        r"@AndroidEntryPoint\n",
    ]
    for pat in patterns:
        content = re.sub(pat, "", content)
    content = re.sub(r"@Singleton\n", "", content)
    content = re.sub(r"@Inject\s*", "", content)
    content = re.sub(r"import javax\.inject\.Singleton\n", "", content)
    content = re.sub(r"\s*val activity = LocalContext\.current as\? MainActivity\n", "\n", content)
    content = re.sub(
        r"\s*LaunchedEffect\(activity\) \{\s*activity\?\.onComposeSplashReady\(\)\s*\}\n",
        "\n",
        content,
    )
    return content


def should_skip(rel: Path) -> bool:
    if "data/session" in str(rel).replace("\\", "/"):
        return False
    if any(p in SKIP_DIRS for p in rel.parts):
        return True
    return bool(SKIP_FILE.search(rel.name))


def map_path(rel: Path) -> Path:
    parts = list(rel.parts)
    if parts[0] == "core":
        sub = {"designsystem": "foundation", "ui": "ui", "domain": "common"}[parts[1]]
        return Path(sub) / Path(*parts[2:])
    if parts[0] == "feature":
        return Path("screens") / parts[1] / Path(*parts[2:])
    return rel


def write_kt(src: Path, rel: Path) -> None:
    if should_skip(rel):
        return
    target = SHOWCASE_JAVA / map_path(rel)
    target.parent.mkdir(parents=True, exist_ok=True)
    target.write_text(strip_infra(src.read_text(encoding="utf-8")), encoding="utf-8")


def copy_sources() -> None:
    for sub in ("designsystem", "ui", "domain"):
        for file in (APP_JAVA / "core" / sub).rglob("*.kt"):
            write_kt(file, file.relative_to(APP_JAVA))

    for file in (APP_JAVA / "feature").rglob("*.kt"):
        rel = file.relative_to(APP_JAVA)
        if should_skip(rel):
            continue
        s = str(rel).replace("\\", "/")
        ok = any(x in s for x in ("presentation/screen", "presentation/state", "domain/model", "data/mock", "data/session"))
        if "presentation" in rel.parts and rel.name.endswith(
            (
                "Components.kt",
                "Config.kt",
                "Samples.kt",
                "Models.kt",
                "Layout.kt",
                "CardParts.kt",
                "Cards.kt",
                "Scaffold.kt",
                "HeaderSection.kt",
                "SharedComponents.kt",
            )
        ):
            ok = True
        if ok:
            write_kt(file, rel)


def find_app_composable(composable_name: str) -> Path | None:
    for hit in APP_JAVA.rglob("*.kt"):
        if re.search(rf"fun {re.escape(composable_name)}\s*\(", hit.read_text(encoding="utf-8")):
            return hit
    return None


def find_app_screen(name: str) -> Path | None:
    hits = list(APP_JAVA.rglob(f"{name}.kt"))
    if hits:
        return hits[0]
    return find_app_composable(name)


def extract_content_name(text: str) -> str | None:
    m = re.search(r"private fun (\w+Content)\(", text)
    if m:
        return m.group(1)
    m = re.search(r"fun (\w+Content)\(", text)
    return m.group(1) if m else None


def read_balanced(text: str, open_paren_index: int) -> str:
    depth = 0
    for i in range(open_paren_index, len(text)):
        if text[i] == "(":
            depth += 1
        elif text[i] == ")":
            depth -= 1
            if depth == 0:
                return text[open_paren_index : i + 1]
    return text[open_paren_index:]


def extract_preview_form(text: str, content_name: str) -> str | None:
    preview = re.search(r"@Preview[\s\S]*?private fun \w+Preview\(\)[\s\S]*?\{([\s\S]*?)\n\}", text)
    search_text = preview.group(1) if preview else text
    call = re.search(rf"{content_name}\(", search_text)
    if not call:
        return None
    args = search_text[call.end() :]
    state = re.search(r"(?:uiState|form)\s*=\s*", args)
    if not state:
        return None
    tail = args[state.end() :].lstrip()
    form_ctor = re.match(r"(\w+Form)\s*\(", tail)
    if form_ctor:
        open_idx = state.end() + (len(args[state.end() :]) - len(tail)) + form_ctor.end() - 1
        expr = tail[: form_ctor.end() - 1] + read_balanced(args, open_idx)
        return remap(expr.strip())
    simple = re.match(r"([^,\n]+)", tail)
    return remap(simple.group(1).strip()) if simple else None


def split_params(param_str: str) -> list[str]:
    parts: list[str] = []
    current: list[str] = []
    depth = 0
    for ch in param_str:
        if ch == "," and depth == 0:
            part = "".join(current).strip()
            if part:
                parts.append(part)
            current = []
            continue
        if ch in "(<":
            depth += 1
        elif ch in ")>":
            depth = max(0, depth - 1)
        current.append(ch)
    tail = "".join(current).strip()
    if tail:
        parts.append(tail)
    return parts


def parse_signature_names(signature: str) -> set[str]:
    names: set[str] = set()
    for chunk in split_params(signature):
        if not chunk:
            continue
        names.add(chunk.split(":")[0].strip().split("=")[0].strip())
    return names


def parse_content_params(text: str, content_name: str) -> list[tuple[str, str]]:
    sig = re.search(rf"fun {content_name}\(\s*(.*?)\)\s*\{{", text, re.DOTALL)
    if not sig:
        return []
    params = []
    for chunk in split_params(sig.group(1)):
        if not chunk or chunk.startswith("modifier"):
            continue
        name = chunk.split(":")[0].strip().split("=")[0].strip()
        typ = chunk.split(":", 1)[1].strip().split("=")[0].strip() if ":" in chunk else "Any"
        params.append((name, typ))
    return params


def default_arg(name: str, typ: str, form_expr: str | None) -> str:
    if name in {"uiState", "form"}:
        return form_expr or "Form()"
    if name == "snackbarHostState":
        return "remember { SnackbarHostState() }"
    if "->" in typ:
        lhs = typ.split("->")[0].strip()
        if lhs == "()":
            return "{}"
        arity = lhs.count(",") + 1
        params = ", ".join(["_"] * arity)
        return f"{{ {params} -> }}"
    if typ in {"Boolean"}:
        return "false"
    if "String" in typ:
        return '""'
    if "Modifier" in typ:
        return "modifier"
    return "{}"


def find_function_body_start(text: str, open_paren_idx: int) -> int:
    close_paren = open_paren_idx + len(read_balanced(text, open_paren_idx)) - 1
    return text.find("{", close_paren)


def replace_composable_function(text: str, name: str, replacement: str) -> str:
    m = re.search(rf"@Composable\s+fun {re.escape(name)}\s*\(", text)
    if not m:
        return text
    start = m.start()
    body_start = find_function_body_start(text, m.end() - 1)
    if body_start < 0:
        return text
    depth = 0
    i = body_start
    while i < len(text):
        ch = text[i]
        if ch == "{":
            depth += 1
        elif ch == "}":
            depth -= 1
            if depth == 0:
                return text[:start] + replacement + text[i + 1 :]
        i += 1
    return text


def simplify_screen(showcase_path: Path) -> None:
    screen = showcase_path.stem
    app_path = find_app_screen(screen)
    if not app_path:
        return

    app_text = strip_infra(app_path.read_text(encoding="utf-8"))
    showcase_text = showcase_path.read_text(encoding="utf-8")
    content_name = extract_content_name(app_text)
    if not content_name:
        if "hiltViewModel" not in app_text and "ViewModel" not in app_text:
            return
        text = strip_infra(showcase_path.read_text(encoding="utf-8"))
        form_name = f"{screen.replace('Screen', '')}Form"
        vm = find_app_composable(screen.replace("Screen", "ViewModel")) or find_app_screen(screen)
        if vm:
            vm_file = APP_JAVA.rglob(f"*{screen.replace('Screen', '')}ViewModel.kt")
            for vf in vm_file:
                hit = re.search(r"(\w+UiState)", vf.read_text(encoding="utf-8"))
                if hit:
                    form_name = hit.group(1).replace("UiState", "Form")
                    break
        text = re.sub(
            r"val uiState by viewModel\.uiState\.collectAsStateWithLifecycle\(\)",
            f"var form by remember {{ mutableStateOf({form_name}()) }}",
            text,
        )
        text = re.sub(r"viewModel::(\w+)", r"{}", text)
        text = re.sub(r"viewModel\.(\w+)\(([^)]*)\)", r"/* noop */", text)
        text = re.sub(r"\buiState\b", "form", text)
        text = re.sub(r",?\s*\w+ViewModel\s*=\s*hiltViewModel\(\)", "", text)
        text = re.sub(r",?\s*viewModel:\s*\n\s*\)", ")", text)
        text = re.sub(r"import .*viewmodel.*\n", "", text, flags=re.I)
        text = re.sub(r"import .*hilt.*\n", "", text, flags=re.I)
        text = re.sub(r"import .*collectAsStateWithLifecycle.*\n", "", text)
        if "mutableStateOf" in text and "import androidx.compose.runtime.mutableStateOf" not in text:
            text = text.replace(
                "import androidx.compose.runtime.Composable",
                "import androidx.compose.runtime.Composable\nimport androidx.compose.runtime.getValue\nimport androidx.compose.runtime.mutableStateOf\nimport androidx.compose.runtime.remember\nimport androidx.compose.runtime.setValue",
            )
        showcase_path.write_text(text, encoding="utf-8")
        return

    sig = re.search(rf"@Composable\s+fun {screen}\(\s*(.*?)\)\s*\{{", app_text, re.DOTALL)
    if not sig:
        return
    signature = sig.group(1).strip()
    signature = re.sub(r",?\s*\w+ViewModel\s*=\s*hiltViewModel\(\)", "", signature)
    signature = re.sub(r",?\s*\w+ViewModel\s*:\s*\w+ViewModel\s*=\s*hiltViewModel\(\)", "", signature)
    signature = re.sub(r",?\s*viewModel:\s*\w+ViewModel\s*=\s*hiltViewModel\(\)", "", signature)
    signature = re.sub(r",?\s*viewModel:\s*$", "", signature, flags=re.MULTILINE)
    signature = re.sub(r",\s*,", ",", signature).strip().rstrip(",")

    form_expr = extract_preview_form(app_text, content_name)
    if not form_expr or form_expr.endswith("(,") or ",," in form_expr or "detail." in form_expr:
        for pname, ptype in parse_content_params(app_text, content_name):
            if pname in {"uiState", "form"}:
                form_expr = f"{ptype.strip()}()"
                break
        form_expr = form_expr or "Form()"

    screen_param_names = parse_signature_names(signature)
    entry_call = re.search(
        rf"{content_name}\(\s*(.*?)\s*,?\s*modifier\s*=\s*modifier",
        app_text,
        re.DOTALL,
    )
    if entry_call:
        raw_args = entry_call.group(1).strip()
        content_params = dict(parse_content_params(app_text, content_name))
        args = []
        for chunk in split_params(raw_args):
            if not chunk:
                continue
            name = chunk.split("=")[0].strip() if "=" in chunk else chunk.strip()
            if name in {"uiState", "form"}:
                args.append(f"uiState = {form_expr}")
            elif "viewModel::" in chunk or "viewModel." in chunk:
                typ = content_params.get(name, "() -> Unit")
                args.append(f"{name} = {default_arg(name, typ, form_expr)}")
            elif name == "snackbarHostState":
                args.append("snackbarHostState = remember { SnackbarHostState() }")
            elif "context" in chunk or "openSupport" in chunk:
                args.append(f"{name} = {{}}")
            else:
                if name in screen_param_names and "?" in content_params.get(name, ""):
                    args.append(f"{name} = {name} ?: {{}}")
                else:
                    args.append(chunk)
    else:
        params = parse_content_params(app_text, content_name)
        args = []
        for name, typ in params:
            typ = remap(typ)
            if name in {"uiState", "form"}:
                args.append(f"{name} = {form_expr}")
            elif name == "modifier":
                args.append("modifier = modifier")
            elif name in screen_param_names:
                if "?" in typ:
                    args.append(f"{name} = {name} ?: {{}}")
                else:
                    args.append(f"{name} = {name}")
            else:
                args.append(f"{name} = {default_arg(name, typ, form_expr)}")

    args_joined = ",\n        ".join(args)
    new_fn = (
        f"@Composable\n"
        f"fun {screen}(\n"
        f"    {signature}\n"
        f") {{\n"
        f"    {content_name}(\n"
        f"        {args_joined},\n"
        f"    )\n"
        f"}}\n"
    )

    updated = replace_composable_function(showcase_text, screen, new_fn)
    updated = re.sub(r"import .*viewmodel.*\n", "", updated, flags=re.I)
    updated = re.sub(r"import .*hilt.*\n", "", updated, flags=re.I)
    updated = re.sub(r"import .*collectAsStateWithLifecycle.*\n", "", updated)
    if "remember { SnackbarHostState() }" in updated and "SnackbarHostState" not in updated:
        updated = updated.replace(
            "import androidx.compose.runtime.Composable",
            "import androidx.compose.runtime.Composable\nimport androidx.compose.material3.SnackbarHostState\nimport androidx.compose.runtime.remember",
        )
    if "remember { SnackbarHostState() }" in updated and "import androidx.compose.runtime.remember" not in updated:
        updated = updated.replace(
            "import androidx.compose.runtime.Composable",
            "import androidx.compose.runtime.Composable\nimport androidx.compose.runtime.remember",
        )
    showcase_path.write_text(updated, encoding="utf-8")


def add_defaults_to_screen_signatures() -> None:
    for path in SHOWCASE_JAVA.rglob("*Screen.kt"):
        if "catalog" in path.parts:
            continue
        text = path.read_text(encoding="utf-8")
        m = re.search(r"@Composable\s+fun\s+(\w+Screen)\s*\(", text)
        if not m:
            continue
        open_paren = m.end() - 1
        close_paren = open_paren + len(read_balanced(text, open_paren)) - 1
        sig = text[open_paren + 1 : close_paren]
        parts = []
        changed = False
        for chunk in sig.split(","):
            raw = chunk.strip()
            if not raw:
                continue
            if "=" in raw or raw.startswith("modifier"):
                parts.append(raw)
                continue
            if ":" not in raw:
                parts.append(raw)
                continue
            name, typ = raw.split(":", 1)
            name = name.strip()
            typ = typ.strip()
            if "->" in typ and "ViewModel" not in typ:
                lhs = typ.split("->")[0].strip()
                default = "{}" if lhs == "()" else "{ _ -> }"
                parts.append(f"{name}: {typ} = {default}")
                changed = True
            elif typ in {"String", "Boolean", "Int"} or typ.startswith("List<"):
                if typ == "String":
                    parts.append(f'{name}: {typ} = ""')
                elif typ == "Boolean":
                    parts.append(f"{name}: {typ} = false")
                elif typ == "Int":
                    parts.append(f"{name}: {typ} = 0")
                elif typ.startswith("List<"):
                    parts.append(f"{name}: {typ} = emptyList()")
                else:
                    parts.append(raw)
                changed = True
            else:
                parts.append(raw)
        if not changed:
            continue
        new_sig = ",\n    ".join(parts)
        text = text[: open_paren + 1] + "\n    " + new_sig + "\n" + text[close_paren:]
        path.write_text(text, encoding="utf-8")


def callback_default(typ: str) -> str:
    if "->" not in typ:
        return "{}"
    lhs = typ.split("->")[0].strip()
    if lhs == "()":
        return "{}"
    inner = lhs[1:-1].strip() if lhs.startswith("(") and lhs.endswith(")") else lhs
    arity = len(split_params(inner)) if inner else 1
    return "{ " + ", ".join(["_"] * arity) + " -> }"


def apply_signature_defaults(text: str) -> str:
    m = re.search(r"@Composable\s+fun\s+(\w+Screen)\s*\(", text)
    if not m:
        return text
    open_paren = m.end() - 1
    close_paren = open_paren + len(read_balanced(text, open_paren)) - 1
    sig = text[open_paren + 1 : close_paren]
    parts = []
    for chunk in split_params(sig):
        if not chunk or "=" in chunk or chunk.startswith("modifier"):
            parts.append(chunk)
            continue
        if ":" not in chunk:
            parts.append(chunk)
            continue
        name, typ = chunk.split(":", 1)
        name, typ = name.strip(), typ.strip()
        if name.startswith("on") and "->" in typ:
            parts.append(f"{name}: {typ} = {callback_default(typ)}")
        elif typ.startswith("List<"):
            parts.append(f"{name}: {typ} = emptyList()")
        else:
            parts.append(chunk)
    new_sig = ",\n    ".join(parts)
    return text[: open_paren + 1] + "\n    " + new_sig + "\n" + text[close_paren:]


def post_process_showcase() -> None:
    for path in SHOWCASE_JAVA.rglob("*.kt"):
        text = path.read_text(encoding="utf-8")
        text = re.sub(r",?\s*viewModel:\s*,", "", text)
        text = re.sub(r",?\s*viewModel:\s*\)", ")", text)
        text = re.sub(r",?\s*viewModel:\s*\n\s*\)", "\n)", text)
        text = re.sub(r"(\w+ViewModel)\s*=\s*hiltViewModel\(\)", "", text)
        text = re.sub(r"val uiState by viewModel\.[^\n]+\n", "", text)
        text = re.sub(r"val form by viewModel\.[^\n]+\n", "", text)
        text = re.sub(
            r"\bshellConfig = shellConfig\b",
            "shellConfig = HomeShellConfig.OperatorUnderVendor",
            text,
        )
        if path.name.endswith("Screen.kt"):
            text = apply_signature_defaults(text)
        path.write_text(text, encoding="utf-8")


def simplify_all_screens() -> None:
    for path in SHOWCASE_JAVA.rglob("*ScreenState.kt"):
        path.unlink()
    for path in SHOWCASE_JAVA.rglob("*Screen.kt"):
        if "catalog" in path.parts:
            continue
        simplify_screen(path)
    post_process_showcase()


def copy_resources() -> None:
    dst = SHOWCASE / "res"
    if dst.exists():
        shutil.rmtree(dst)
    shutil.copytree(APP_SRC / "res", dst)
    (dst / "values" / "strings.xml").write_text(
        '<?xml version="1.0" encoding="utf-8"?>\n<resources>\n'
        '    <string name="app_name">L2B Screen Showcase</string>\n</resources>\n',
        encoding="utf-8",
    )
    (dst / "values" / "themes.xml").write_text(
        """<?xml version="1.0" encoding="utf-8"?>
<resources>
    <style name="Theme.L2BVendor" parent="android:Theme.Material.Light.NoActionBar">
        <item name="android:statusBarColor">@color/l2b_primary</item>
        <item name="android:navigationBarColor">@color/l2b_primary</item>
        <item name="android:windowLightStatusBar">true</item>
    </style>
</resources>
""",
        encoding="utf-8",
    )
    v31 = dst / "values-v31" / "themes.xml"
    if v31.exists():
        v31.unlink()


def stub_complex_screens() -> None:
    stubs = {
        "OperatorBookingLifecycleScreen",
        "OperatorPauseTaskScreen",
        "OperatorResumeTaskScreen",
        "OperatorStartTaskScreen",
        "RentalVendorScheduleScreen",
    }
    for name in stubs:
        for path in SHOWCASE_JAVA.rglob(f"{name}.kt"):
            rel = path.relative_to(SHOWCASE_JAVA)
            pkg = "com.l2b.showcase." + ".".join(rel.parent.parts)
            path.write_text(
                f"""package {pkg}

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun {name}(
    onBackClick: () -> Unit = {{}},
    onCloseClick: () -> Unit = {{}},
    modifier: Modifier = Modifier,
) {{
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {{
        Text("{name} preview stub")
    }}
}}
""",
                encoding="utf-8",
            )


def discover_screens() -> list[tuple[str, str]]:
    skip = {
        "OdometerTaskCaptureScreen",
        "OperatorBookingLifecycleScreen",
        "OperatorPauseTaskScreen",
        "OperatorResumeTaskScreen",
        "OperatorStartTaskScreen",
        "RentalVendorScheduleScreen",
    }
    out: list[tuple[str, str]] = []
    for f in sorted((SHOWCASE_JAVA / "screens").rglob("*Screen.kt")):
        route = "/".join(f.relative_to(SHOWCASE_JAVA / "screens").with_suffix("").parts)
        text = f.read_text(encoding="utf-8")
        m = re.search(r"@Composable\s+fun\s+(\w+)\s*\(", text)
        composable = m.group(1) if m else f.stem
        if composable in skip:
            continue
        out.append((route, composable))
    return out


def parse_fun_params(sig_inner: str) -> list[tuple[str, str, bool]]:
    params: list[tuple[str, str, bool]] = []
    for chunk in sig_inner.split(","):
        chunk = chunk.strip()
        if not chunk:
            continue
        has_default = "=" in chunk
        name = chunk.split(":")[0].strip()
        typ = chunk.split(":", 1)[1].split("=")[0].strip() if ":" in chunk else ""
        if "ViewModel" in chunk:
            continue
        if name == "modifier":
            continue
        params.append((name, typ, has_default))
    return params


def default_nav_arg(name: str, typ: str) -> str | None:
    if "->" in typ:
        lhs = typ.split("->")[0].strip()
        if "Unit" in typ.split("->", 1)[1]:
            if lhs == "()":
                return f"{name} = {{}}"
            return f"{name} = {{ _ -> }}"
    if typ.startswith("List<") or typ.endswith("]"):
        return f"{name} = emptyList()"
    if typ == "String" or typ.endswith(".String"):
        return f'{name} = ""'
    if typ == "Boolean":
        return f"{name} = false"
    if typ == "Int":
        return f"{name} = 0"
    return None


def nav_call_for_screen(screen_name: str) -> str:
    return f"{screen_name}()"


def write_shell(screens: list[tuple[str, str]]) -> None:
    catalog = SHOWCASE_JAVA / "catalog"
    catalog.mkdir(parents=True, exist_ok=True)
    entries = "\n".join(f'        ScreenEntry("{r}", "{t}"),' for r, t in screens)
    (catalog / "ScreenRegistry.kt").write_text(
        f"package com.l2b.showcase.catalog\n\n"
        f"data class ScreenEntry(val route: String, val title: String)\n\n"
        f"object ScreenRegistry {{\n    val all = listOf(\n{entries}\n    )\n"
        f"    val grouped = all.groupBy {{ it.route.substringBefore(\"/\") }}\n}}\n",
        encoding="utf-8",
    )

    imports = sorted(
        {
            f"import com.l2b.showcase.screens.{route.rsplit('/', 1)[0].replace('/', '.')}.{composable}"
            for route, composable in screens
        }
    )
    routes = "\n".join(
        f"""        composable("{r}") {{
            {nav_call_for_screen(composable)}
        }}"""
        for r, composable in screens
    )

    nav = SHOWCASE_JAVA / "navigation"
    nav.mkdir(parents=True, exist_ok=True)
    (nav / "ShowcaseNavHost.kt").write_text(
        "package com.l2b.showcase.navigation\n\n"
        "import androidx.compose.runtime.Composable\n"
        "import androidx.navigation.compose.NavHost\n"
        "import androidx.navigation.compose.composable\n"
        "import androidx.navigation.compose.rememberNavController\n"
        "import com.l2b.showcase.catalog.ScreenCatalog\n"
        + "\n".join(imports)
        + "\n\n@Composable\nfun ShowcaseNavHost() {\n"
        "    val navController = rememberNavController()\n"
        '    NavHost(navController, startDestination = "catalog") {\n'
        '        composable("catalog") { ScreenCatalog(navController::navigate) }\n'
        + routes
        + "\n    }\n}\n",
        encoding="utf-8",
    )

    (catalog / "ScreenCatalog.kt").write_text(
        """package com.l2b.showcase.catalog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.l2b.showcase.foundation.components.navigation.L2BTopBar
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.foundation.theme.L2BTheme

@Composable
fun ScreenCatalog(onOpenScreen: (String) -> Unit, modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBar(title = "Screen Showcase", onBackClick = null, containerColor = L2BColors.White)
        },
    ) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            ScreenRegistry.grouped.forEach { (group, entries) ->
                item {
                    Text(
                        group.replaceFirstChar { it.uppercase() },
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    )
                }
                items(entries) { entry ->
                    Column(
                        Modifier.fillMaxWidth().clickable { onOpenScreen(entry.route) }
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                    ) { Text(entry.title, style = L2BTheme.typography.subTitle) }
                    HorizontalDivider()
                }
            }
        }
    }
}
""",
        encoding="utf-8",
    )

    (SHOWCASE_JAVA / "ShowcaseApplication.kt").write_text(
        "package com.l2b.showcase\n\nimport android.app.Application\n\nclass ShowcaseApplication : Application()\n",
        encoding="utf-8",
    )
    (SHOWCASE_JAVA / "MainActivity.kt").write_text(
        """package com.l2b.showcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.navigation.ShowcaseNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { AppTheme { ShowcaseNavHost() } }
    }
}
""",
        encoding="utf-8",
    )


def main() -> None:
    if SHOWCASE_JAVA.exists():
        shutil.rmtree(SHOWCASE_JAVA)
    SHOWCASE_JAVA.mkdir(parents=True)
    copy_resources()
    copy_sources()
    simplify_all_screens()
    stub_complex_screens()
    screens = discover_screens()
    write_shell(screens)
    print(f"Extracted {len(screens)} screens into screen-showcase/")


if __name__ == "__main__":
    main()
