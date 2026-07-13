# L2B Vendor App - Engineering Execution Plan (Android Frontend)

## Source of Truth Governance

- Canonical product behavior and requirements: [`PRODUCT_SINGLE_SOURCE_OF_TRUTH.md`](PRODUCT_SINGLE_SOURCE_OF_TRUTH.md).
- On doubt, ambiguity, or mismatch, resolve from SSOT first.
- If this document conflicts with SSOT, **SSOT wins**.

---

## 1) Purpose

Android implementation guide: stack, **single-module** folder layout, mock-first delivery, and build order.  
**Do not duplicate** FRs, screen specs, business rules, journeys, or open questions — those live in SSOT (Sections 6–9, 7, 8.2, 13).

---

## 2) V1 Tech Stack (Locked)

| Area | Choice |
| --- | --- |
| Language / UI | Kotlin, Jetpack Compose |
| Navigation | Navigation Compose |
| Architecture | **Simple MVVM** (single Gradle module), per-feature `presentation` / `domain` / `data` packages, `StateFlow` UI state |
| Async | Coroutines + Flow |
| DI | Hilt |
| Network | Retrofit + OkHttp (**mock-first** until backend) |
| Serialization | Kotlinx Serialization |
| Local | Room + DataStore |
| Images | Coil |
| Tests | JUnit, MockK, Turbine, Compose UI Test |
| Lint | Android Lint + ktlint |

No Phase-2 tooling (Paging, WorkManager, Remote Config, Crashlytics, etc.) unless a blocker requires it.

---

## 3) Architecture

### 3.0) Locked decision — single module, simple MVVM

| Principle | Rule |
| --- | --- |
| **Gradle modules** | **One app module only** (`:app`). No `feature/*` or `core/*` Gradle library modules. |
| **Feature boundaries** | **Package folders** under `com.l2b.vendor.feature.<name>/` — not separate modules. |
| **Per feature layers** | Each feature has **`presentation` → `domain` → `data`** (one-way dependencies inside that feature). |
| **MVVM** | **Screen** (Compose) + **ViewModel** + **UiState** in `presentation`; **repository interfaces** in `domain`; **repository impls + fakes** in `data`. |
| **Roles** | Materials, Rental, Operator paths = different **feature packages** + navigation; not role-based Gradle modules. |
| **Shared code (lean)** | Only `core.designsystem`, `core.ui`, `core.navigation` — see Section 5.1. Network/storage/auth live in **feature `data/`** until Phase 6. |

> **Locked (2026-06-02):** Repository uses **single `:app` module** only. Package layout in Section 5 is canonical. Do **not** add `core/*` or `feature/*` Gradle library modules.

```mermaid
flowchart TB
  subgraph appModule [":app single module"]
    shell[com.l2b.vendor.app shell]
    corePkg[com.l2b.vendor.core]
    featOnb[feature.onboarding]
    featMat[feature.materials]
    featRent[feature.rental]
    featOp[feature.operator]
    featHelp[feature.helplegal]
  end
  featOnb --> pres[presentation]
  pres --> dom[domain]
  dom --> dataLayer[data]
  corePkg --> pres
```

**Dependency rules (enforce in code reviews)**

1. `feature.<X>.presentation` may depend on `feature.<X>.domain` and `core.*`.
2. `feature.<X>.domain` must **not** depend on `feature.<X>.data` or Android framework types.
3. `feature.<X>.data` may depend on `feature.<X>.domain` only (plus Android/framework libs). Shared Retrofit client (Phase 6) may live in a small `core.network` package if **2+ features** need it.
4. **No** `feature.<X>.presentation` → `feature.<Y>.data` (cross-feature via shared `core` or app shell navigation only).
5. ViewModels use **constructor-injected** repository/use-case interfaces (Hilt); no Retrofit in ViewModels.

**UI state (all operational screens):** Loading, Empty, Content, Error, ActionInProgress, Success — align validation with SSOT screen specs.

**Design system (`core.designsystem` package):** theme tokens + reusable Compose components only. No business logic, FR rules, or DTOs.

**Mock-first:** repository interfaces in `domain`; `data` provides fake sources + fixtures until APIs exist; swap implementations without changing presentation.

### 3.1) Mock-first data, DI, and real API migration

**Goal:** Build UI against fakes now; swap to a hosted API later without rewriting screens or ViewModels.

#### Where fake data lives (industry-aligned)

| Location | Use |
| --- | --- |
| `.../feature/<name>/data/fixtures/` | Static sample lists/objects (Kotlin or `assets/*.json`) |
| `.../feature/<name>/data/fake/` | Fake data sources + `Fake*Repository` implementing domain interfaces |
| `.../feature/<name>/data/repository/` | Repository impls (fake now; `Api*` later) |
| `app/src/test/` | Unit tests; mirror feature packages (no separate `core.testing` package) |
| `.../feature/onboarding/data/local/` | Language preference, session tokens (DataStore) when needed |

**Do not** put runtime business data in Composables, screens, or ViewModels. **`@Preview` only** may use small inline or fixture samples.

**Do not** use one app-wide `MockData.kt` for all features — keep mocks **per feature** unless truly cross-cutting (same rule as promoting UI to `core.ui`).

#### Data flow (mock phase)

```mermaid
flowchart TB
  Screen[Compose screen] --> VM[ViewModel]
  VM --> UC[Use case optional]
  UC --> RepoI[Repository interface in domain]
  RepoI --> FakeRepo[FakeRepository in data]
  FakeRepo --> Fixtures[fixtures/ or fake datasource]
```

#### Dependency injection (Hilt)

| Piece | Where |
| --- | --- |
| `@HiltAndroidApp` | `app` — `L2BVendorApplication` |
| `@AndroidEntryPoint` | `MainActivity` |
| `@HiltViewModel` | `feature/<name>/presentation/viewmodel/` |
| `@Module` + `@InstallIn` | `feature/<name>/data/di/` and `app/di/` (app-wide Hilt only) |
| `@Binds` | Domain interface → `Fake*Repository` (now) → `Api*Repository` (later) |

ViewModels depend on **repository/use-case interfaces**, never Retrofit APIs directly.

#### When a hosted API is available (Phase 6 — not a rewrite)

**Stays the same:** presentation, ViewModels (mostly), domain interfaces, navigation, SSOT rules.

**Changes per feature (data layer only):**

1. Add slim `core.network` (optional) — shared Retrofit/OkHttp client if multiple features call APIs; otherwise keep network code in each feature’s `data/remote/`.
2. Per feature: `data/remote/*Api.kt` — Retrofit interfaces.
3. `data/dto/` + `data/mapper/` — API JSON → domain models.
4. `data/repository/*RepositoryImpl.kt` — real implementation.
5. Hilt — bind interface to real impl (or use debug/release flavor: fake vs prod).

**Keep** `data/fake/` and fixtures for unit tests and optional debug builds.

**Effort:** routine if boundaries were respected; painful only if UI/ViewModels were coupled to hardcoded lists or DTO field names.

#### Anti-patterns (avoid during mock phase)

- Hardcoded lists in screen/ViewModel files.
- Skipping `domain/repository` interfaces.
- UI models mirroring raw API JSON.
- Business rules living only inside fake repos (duplicate when API arrives).

---

## 4) Reusable Components

Build once, reuse across features. Screen behavior and copy still come from SSOT.

### Where to store

| Layer | Package (under `:app`) | What goes here |
| --- | --- | --- |
| Visual primitives | `core.designsystem` | Theme, tokens, buttons, fields, cards, chips, tabs, bars |
| Screen patterns | `core.ui` | Loading/empty/error shells, dialogs, date-range sheet, scaffolds |
| Feature-only UI | `feature.<name>.presentation.components` | Flow-specific UI not reused elsewhere yet |

**Rule:** move to `core` only when used (or clearly needed) in **2+ features**; never put business logic or FR rules in `core` UI packages.

### `core.designsystem` (build first in Phase 0)

- Theme: colors, typography, spacing, shapes, `AppTheme`
- Buttons: primary, secondary, text, Decline/Accept pair, icon buttons
- Inputs: text field, search field, OTP field, amount chips
- Navigation chrome: top bar (back + title + Help), bottom nav item, pill tabs
- Cards: KPI stat card, generic elevated list card, wallet gradient card
- Chips/badges: status, ID pill (Vendor Id / L2B Id), priority labels
- Media: avatar + camera overlay, thumbnail strip (+N overflow)
- Overlays: bottom sheet shell, confirmation dialog shell

### `core.ui` (compose design-system pieces)

- `ScreenStateView` — Loading / Empty / Error(retry) / Content
- `ActionInProgressOverlay` — submit, accept, withdraw, OTP verify
- `ConfirmationDialog` — Cancel + destructive/primary action
- `DateRangeBottomSheet` — Earning report, Taxation (SSOT date modal)
- `ProfileMenuDrawer` — header + menu rows + Log Out footer
- `ExpandableDetailsSection` — View More / View Less pattern
- `BillSummaryBlock` — line items + total row
- `SectionHeader` — title + optional green link (See all, Download)

### Cross-feature reuse (from SSOT)

| Component / pattern | Materials | Rental | Operator | Package |
| --- | --- | --- | --- | --- |
| Profile menu drawer | Yes | Yes | Yes | `core.ui` |
| OTP modal | Yes | — | Yes | `core.ui` |
| Earning + Withdraw shell | Yes | Yes | Yes | `core.ui` + feature wallet screens |
| Help / FAQ / Policies / Terms | Yes | Yes | Yes | `feature.helplegal` |
| KPI grid + period filter | Yes | Yes | Yes | `core.designsystem` + feature home |
| Lifecycle pill tabs | Yes | Yes | Yes | `core.designsystem` |

### Keep feature-local (do not promote to core early)

- Materials CSV import block, swipe-delete inventory row
- Rental Booking Orders queue + assign-machine bottom sheet
- Operator odometer capture + pause reason flow
- Rental Manage Team priority machine table
- Taxation GST report cards (promote later if another feature reuses same layout)

---

## 5) Project Layout — Single Module MVVM

### Gradle (target)

| Item | Rule |
| --- | --- |
| `settings.gradle.kts` | `include(":app")` only (no `feature:*` or `core:*` library modules). |
| Dependencies | All libraries (Compose, Hilt, Retrofit, etc.) declared in `app/build.gradle.kts`. |

### Shared packages (`com.l2b.vendor.core`) — lean set for small–medium app

| Package | Keep in v1? | Responsibility |
| --- | --- | --- |
| `core.designsystem` | **Yes** | Theme, tokens, shared Compose components, dev catalogs |
| `core.ui` | **Yes** | Loading/empty/error shells, dialogs, drawer, shared screen patterns |
| `core.navigation` | **Yes** | All route constants + NavGraph builders (onboarding, app root, later materials/rental/operator) — **not** under `feature.*` |
| `core.common` | **No** | Defer — use Kotlin stdlib / small helpers inside a feature until duplicated 2+ times |
| `core.network` | **No (Phase 6)** | Add only when real APIs ship; start with `feature.<X>.data.remote/` |
| `core.storage` | **No** | Use `feature.<X>.data.local/` (DataStore/Room) per feature; promote only if duplicated |
| `core.auth` | **No** | Session guard lives in `feature.onboarding.data` + `app` shell router |
| `core.testing` | **No** | Tests under `app/src/test/`; no extra package |

See **§5.1** for rationale and deferred layout.

### Feature packages (`com.l2b.vendor.feature.<name>`)

| Package | SSOT reference (screens / FRs) |
| --- | --- |
| `feature.onboarding` | Splash, common entry, role/category — §9.4, FR-COMMON |
| `feature.materials` | Materials vendor — Materials path, FR-MAT |
| `feature.rental` | Rental vendor — §9.5, FR-VENDOR |
| `feature.operator` | Driver/Operator — §9.6, FR-DRV |
| `feature.helplegal` | Help, FAQ, policies, terms, refer |

**Every feature uses the same three layers (MVVM + clean boundaries):**

```text
feature/<name>/
├─ presentation/          # View layer (Compose)
│  ├─ screen/             # One folder per screen or flow group (SSOT §9)
│  ├─ viewmodel/          # ViewModels + UiState / events
│  ├─ state/              # Shared UI state types for the feature (optional)
│  └─ components/         # Feature-only composables
├─ domain/                # Business contracts (Android-free)
│  ├─ model/
│  ├─ usecase/            # Optional; thin orchestration
│  ├─ rule/               # Feature policy helpers (optional)
│  └─ repository/         # Repository interfaces
└─ data/                  # Data implementations
   ├─ fake/
   ├─ fixtures/
   ├─ di/                  # Hilt module for this feature
   ├─ remote/
   ├─ local/
   ├─ mapper/
   ├─ dto/
   └─ repository/         # Fake* / Api* repository impls
```

**MVVM mapping (per screen)**

| MVVM | Location | Example |
| --- | --- | --- |
| **View** | `presentation/screen/<screen>/` | `SplashScreen.kt`, `LanguageSelectionScreen.kt` |
| **ViewModel** | `presentation/viewmodel/` | `SplashViewModel.kt` (if stateful; splash may stay stateless) |
| **Model** | `domain/model/` + `domain/repository/` | `Language`, `OnboardingRepository` |
| **Data** | `data/` | `FakeOnboardingRepository`, fixtures |

### App shell (`com.l2b.vendor.app`)

- `L2BVendorApplication`, `MainActivity`, root `AppNavHost`, session/role router.
- `AppNavHost` composes **NavGraphs from `core.navigation.graph`** (e.g. `OnboardingNavGraph`); screens stay in `feature.*.presentation.screen`.

### Full repository tree (target)

```text
Android/
├─ app/
│  ├─ build.gradle.kts
│  └─ src/
│     ├─ main/
│     │  ├─ AndroidManifest.xml
│     │  ├─ java/com/l2b/vendor/
│     │  │  ├─ app/                          # Application shell
│     │  │  │  ├─ L2BVendorApplication.kt
│     │  │  │  ├─ MainActivity.kt
│     │  │  │  ├─ AppNavHost.kt
│     │  │  │  ├─ RootSessionRouter.kt
│     │  │  │  └─ di/                        # App-wide Hilt modules (optional)
│     │  │  ├─ core/                         # Only 3 packages — see §5.1
│     │  │  │  ├─ designsystem/
│     │  │  │  │  ├─ theme/
│     │  │  │  │  ├─ components/
│     │  │  │  │  └─ previews/
│     │  │  │  ├─ ui/
│     │  │  │  │  ├─ state/
│     │  │  │  │  ├─ dialog/
│     │  │  │  │  ├─ drawer/
│     │  │  │  │  └─ catalog/
│     │  │  │  └─ navigation/                # All app navigation — not in features
│     │  │  │     ├─ routes/
│     │  │  │     │  ├─ AppRoutes.kt
│     │  │  │     │  └─ OnboardingRoutes.kt
│     │  │  │     └─ graph/
│     │  │  │        ├─ OnboardingNavGraph.kt
│     │  │  │        └─ ...                   # MaterialsNavGraph, etc. when added
│     │  │  └─ feature/
│     │  │     ├─ onboarding/
│     │  │     │  ├─ presentation/
│     │  │     │  │  ├─ screen/
│     │  │     │  │  │  ├─ splash/
│     │  │     │  │  │  ├─ language/
│     │  │     │  │  │  ├─ walkthrough/
│     │  │     │  │  │  ├─ signup/
│     │  │     │  │  │  └─ roleselection/
│     │  │     │  │  ├─ viewmodel/
│     │  │     │  │  ├─ state/
│     │  │     │  │  └─ components/
│     │  │     │  ├─ domain/
│     │  │     │  │  ├─ model/
│     │  │     │  │  ├─ usecase/
│     │  │     │  │  └─ repository/
│     │  │     │  ├─ data/
│     │  │     │  │  ├─ fake/
│     │  │     │  │  ├─ fixtures/
│     │  │     │  │  ├─ di/
│     │  │     │  │  ├─ remote/
│     │  │     │  │  ├─ local/
│     │  │     │  │  ├─ mapper/
│     │  │     │  │  ├─ dto/
│     │  │     │  │  └─ repository/
│     │  │     ├─ materials/
│     │  │     │  ├─ presentation/
│     │  │     │  │  ├─ screen/
│     │  │     │  │  │  ├─ home/
│     │  │     │  │  │  ├─ inventory/
│     │  │     │  │  │  ├─ orders/
│     │  │     │  │  │  ├─ wallet/
│     │  │     │  │  │  ├─ taxation/
│     │  │     │  │  │  └─ profile/
│     │  │     │  │  ├─ viewmodel/
│     │  │     │  │  └─ components/
│     │  │     │  ├─ domain/
│     │  │     │  └─ data/
│     │  │     ├─ rental/
│     │  │     │  ├─ presentation/screen/ ...
│     │  │     │  ├─ domain/
│     │  │     │  └─ data/
│     │  │     ├─ operator/
│     │  │     │  ├─ presentation/screen/ ...
│     │  │     │  ├─ domain/
│     │  │     │  └─ data/
│     │  │     └─ helplegal/
│     │  │        ├─ presentation/
│     │  │        ├─ domain/
│     │  │        └─ data/
│     │  └─ res/                             # drawables, fonts, themes
│     ├─ test/                               # JVM unit tests (mirror packages)
│     └─ androidTest/
│
├─ gradle/
│  └─ libs.versions.toml
├─ settings.gradle.kts                       # include(":app") only
├─ build.gradle.kts
├─ gradle.properties
├─ PRODUCT_SINGLE_SOURCE_OF_TRUTH.md
└─ ENGINEERING_EXECUTION_PLAN.md
```

**Conventions**

- Every **feature package** keeps `presentation`, `domain`, and `data` — not optional.
- `presentation/screen/` subfolders map to SSOT screen groups (§9.4–9.6); rename when SSOT changes.
- **ViewModels** live in `presentation/viewmodel/`, not inside `screen/` (one place for Hilt + tests).
- Role behavior lives in **navigation + domain rules**, not separate Gradle modules per role.
- **No new Gradle modules** without explicit product/engineering approval.
- **No new `core.*` packages** unless the same concern is used in **2+ features** (then promote from feature `data/`).

### 5.1) Why only three `core` packages (small–medium scope)

| Removed from v1 tree | Where it goes instead |
| --- | --- |
| `core.common` | Inline small utils in the feature that needs them; extract to `core.util` only if duplicated |
| `core.network` | **Phase 6:** `feature.<name>.data.remote/` + optional tiny `core.network` for shared OkHttp/Retrofit |
| `core.storage` | `feature.onboarding.data.local/` (language, session); other features add `data/local/` as needed |
| `core.auth` | `feature.onboarding` session + `app.RootSessionRouter` — no separate auth package |
| `core.testing` | `app/src/test/java/...` mirroring production packages |

**Still matches SSOT:** mock-first repos in each feature’s `domain` + `data`; Hilt in `app/di` + `feature.<name>.data.di`.

**Navigation rule:** Features do **not** have a `navigation/` folder. Routes and `NavGraph` live in `core.navigation` (`routes/`, `graph/`). Feature packages only supply **screen** composables that graphs reference.

### 5.2) Folder structure lock (enforced)

| Rule | Detail |
| --- | --- |
| Gradle | `settings.gradle.kts` → `include(":app")` only |
| Source root | `app/src/main/java/com/l2b/vendor/` |
| Core packages | `core/designsystem`, `core/ui`, `core/navigation` only (no `core.common` in v1) |
| Feature packages | `feature/onboarding`, `materials`, `rental`, `operator`, `helplegal` — each may grow `presentation` / `domain` / `data` as needed |
| Onboarding splash | `feature/onboarding/presentation/screen/splash/` only — no ViewModel/domain/data until Language Selection |
| Empty layers | Do **not** commit empty `domain/` or `data/` trees; add files when implementing the screen |

---

## 6) Execution Phases

| Phase | Focus |
| --- | --- |
| 0 | ~~Collapse to single `:app` module~~ **Done** — lean `core.*` + `feature.*` packages under `app/src/main/java/`; DI; fake plumbing |
| 1 | `feature.onboarding` — Splash through role/category fork (§9.4, FR-COMMON) |
| 2 | `feature.materials` vertical slice |
| 3 | `feature.rental` vertical slice |
| 4 | `feature.operator` vertical slice |
| 5 | `feature.helplegal` + cross-feature profile/wallet hooks |
| 6 | Replace fakes with real APIs; contract/regression tests |
| 7 | Stabilization / UAT |

Policy details (caps, OTP, wallet actions, team limits, etc.) — implement from SSOT FR validation and Section 8.2 rules only.

---

## 7) Definition of Done (per feature)

- Matches SSOT FR + screen spec + business rules for that scope.
- Required UI states implemented.
- ViewModel/use-case unit tests for core transitions.
- Critical journey covered by UI or integration test where applicable.
- No SSOT blocker unresolved for that scope (check Section 13).

---

## 8) Next Actions

1. ~~Migration to single `:app` module~~ **Done** (2026-06-02).
2. Phase 1 `feature.onboarding` — Language Selection onward; add `domain` / `data` only when a screen needs persistence (splash stays presentation-only).
3. Scaffold other `feature.*` packages as screens ship; do not add `core.network` / `core.storage` / `core.common` until Phase 6 or 2+ feature duplication.
4. Track progress by FR ID in SSOT (Section 7 index), not a duplicate matrix in this file.
5. Known engineering debt (refactors deferred): [`TECH_DEBT.md`](TECH_DEBT.md).
