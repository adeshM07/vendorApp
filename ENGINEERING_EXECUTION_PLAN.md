# L2B Vendor App - Engineering Execution Plan (Android Frontend)

## Source of Truth Governance

- Canonical product behavior and requirements: [`PRODUCT_SINGLE_SOURCE_OF_TRUTH.md`](PRODUCT_SINGLE_SOURCE_OF_TRUTH.md).
- On doubt, ambiguity, or mismatch, resolve from SSOT first.
- If this document conflicts with SSOT, **SSOT wins**.

---

## 1) Purpose

Android implementation guide: stack, module layout, mock-first delivery, and build order.  
**Do not duplicate** FRs, screen specs, business rules, journeys, or open questions — those live in SSOT (Sections 6–9, 7, 8.2, 13).

---

## 2) V1 Tech Stack (Locked)

| Area | Choice |
| --- | --- |
| Language / UI | Kotlin, Jetpack Compose |
| Navigation | Navigation Compose |
| Architecture | Clean + MVVM, `StateFlow` UI state |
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

- **Modularization:** feature-based modules under `feature/`; not role-based app modules.
- **Per feature:** `presentation/` → `domain/` → `data/` (one-way dependencies).
- **Roles** (Materials, Rental Company/Individual, Op/Dr Under Vendor vs Independent): navigation forks + domain policy + UI variants — defined in SSOT, not re-documented here.
- **Core modules:** shared infra and UI primitives only (see Sections 4–5).

```mermaid
flowchart LR
  app[app] --> features[feature modules]
  features --> presentation[presentation]
  presentation --> domain[domain]
  domain --> data[data]
  core[core modules] --> features
  designsystem[core-designsystem] --> presentation
```

**UI state (all operational screens):** Loading, Empty, Content, Error, ActionInProgress, Success — align validation with SSOT screen specs.

**Design system (`core-designsystem`):** theme tokens + reusable Compose components only. No business logic, FR rules, or DTOs.

**Mock-first:** repository interfaces in `domain`; `data` provides fake remote sources + fixtures until APIs exist; swap implementations without changing presentation.

### 3.1) Mock-first data, DI, and real API migration

**Goal:** Build UI against fakes now; swap to a hosted API later without rewriting screens or ViewModels.

#### Where fake data lives (industry-aligned)

| Location | Use |
| --- | --- |
| `feature/<name>/data/fixtures/` | Static sample lists/objects (Kotlin or `assets/*.json`) |
| `feature/<name>/data/fake/` | Fake data sources + `Fake*Repository` implementing domain interfaces |
| `feature/<name>/data/repository/` | Repository impls (fake now; `Api*` later) |
| `core-testing` | Shared test fakes/fixtures/rules used by **2+ features** or JVM/UI tests |
| `core-auth` | Session/token fakes tied to login flow |

**Do not** put runtime business data in Composables, screens, or ViewModels. **`@Preview` only** may use small inline or fixture samples.

**Do not** use one app-wide `MockData.kt` for all features — keep mocks **per feature** unless truly cross-cutting (same rule as promoting UI to `core-ui`).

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
| `@HiltViewModel` | Feature `presentation/viewmodel/` |
| `@Module` + `@InstallIn` | Feature `data/di/` and `core-*` modules |
| `@Binds` | Domain interface → `Fake*Repository` (now) → `Api*Repository` (later) |

ViewModels depend on **repository/use-case interfaces**, never Retrofit APIs directly.

#### When a hosted API is available (Phase 6 — not a rewrite)

**Stays the same:** presentation, ViewModels (mostly), domain interfaces, navigation, SSOT rules.

**Changes per feature (data layer only):**

1. `core-network` — base URL (staging/prod), auth interceptor, HTTP error mapping.
2. `data/remote/*Api.kt` — Retrofit interfaces.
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

| Layer | Module | What goes here |
| --- | --- | --- |
| Visual primitives | `core-designsystem` | Theme, tokens, buttons, fields, cards, chips, tabs, bars |
| Screen patterns | `core-ui` | Loading/empty/error shells, dialogs, date-range sheet, scaffolds |
| Feature-only UI | `feature/<name>/presentation/components/` | Flow-specific UI not reused elsewhere yet |

**Rule:** move to core only when used (or clearly needed) in **2+ features**; never put business logic or FR rules in core UI modules.

### `core-designsystem` (build first in Phase 0)

- Theme: colors, typography, spacing, shapes, `AppTheme`
- Buttons: primary, secondary, text, Decline/Accept pair, icon buttons
- Inputs: text field, search field, OTP field, amount chips
- Navigation chrome: top bar (back + title + Help), bottom nav item, pill tabs
- Cards: KPI stat card, generic elevated list card, wallet gradient card
- Chips/badges: status, ID pill (Vendor Id / L2B Id), priority labels
- Media: avatar + camera overlay, thumbnail strip (+N overflow)
- Overlays: bottom sheet shell, confirmation dialog shell

### `core-ui` (compose design-system pieces)

- `ScreenStateView` — Loading / Empty / Error(retry) / Content
- `ActionInProgressOverlay` — submit, accept, withdraw, OTP verify
- `ConfirmationDialog` — Cancel + destructive/primary action
- `DateRangeBottomSheet` — Earning report, Taxation (SSOT date modal)
- `ProfileMenuDrawer` — header + menu rows + Log Out footer
- `ExpandableDetailsSection` — View More / View Less pattern
- `BillSummaryBlock` — line items + total row
- `SectionHeader` — title + optional green link (See all, Download)

### Cross-feature reuse (from SSOT)

| Component / pattern | Materials | Rental | Operator | Module |
| --- | --- | --- | --- | --- |
| Profile menu drawer | Yes | Yes | Yes | `core-ui` |
| OTP modal | Yes | — | Yes | `core-ui` |
| Earning + Withdraw shell | Yes | Yes | Yes | `core-ui` + feature wallet screens |
| Help / FAQ / Policies / Terms | Yes | Yes | Yes | `help-legal` |
| KPI grid + period filter | Yes | Yes | Yes | `core-designsystem` + feature home |
| Lifecycle pill tabs | Yes | Yes | Yes | `core-designsystem` |

### Keep feature-local (do not promote to core early)

- Materials CSV import block, swipe-delete inventory row
- Rental Booking Orders queue + assign-machine bottom sheet
- Operator odometer capture + pause reason flow
- Rental Manage Team priority machine table
- Taxation GST report cards (promote later if another feature reuses same layout)

---

## 5) Modules and Folder Structure

### Core (`core/`)

| Module | Responsibility |
| --- | --- |
| `core-common` | Result types, dispatchers, small utils |
| `core-designsystem` | Theme, tokens, shared components |
| `core-ui` | Loaders, empty/error shells, dialog wrappers |
| `core-navigation` | Routes, nav graph helpers |
| `core-network` | Retrofit client, interceptors, API errors |
| `core-storage` | Room, DataStore, session helpers |
| `core-auth` | Session / token guard |
| `core-testing` | Fakes, fixtures, test rules |

### Features (`feature/`)

| Module | SSOT reference (screens / FRs) |
| --- | --- |
| `onboarding` | Common entry, role/category selection — SSOT §9.4, FR-COMMON |
| `materials` | Materials vendor — SSOT Materials path, FR-MAT |
| `rental` | Rental vendor — SSOT §9.5, FR-VENDOR |
| `operator` | Driver/Operator — SSOT §9.6, FR-DRV |
| `help-legal` | Help, FAQ, policies, terms, refer — shared screens in SSOT |

Each feature module uses the same internal layout:

```text
feature/<name>/src/main/java/.../
├─ presentation/   # screens, ViewModels, UI state
├─ domain/         # use cases, models, repository interfaces
└─ data/           # fake/, fixtures/, di/, repository, remote, local, dto, mappers
```

### App shell (`app/`)

- `Application`, `MainActivity`, root `NavHost`, session/role router into feature graphs.

### Full project folder structure

```text
Android/
├─ app/
│  ├─ build.gradle.kts
│  └─ src/
│     ├─ main/
│     │  ├─ AndroidManifest.xml
│     │  ├─ java/com/l2b/vendor/app/
│     │  │  ├─ L2BVendorApplication.kt
│     │  │  ├─ MainActivity.kt
│     │  │  ├─ AppNavHost.kt
│     │  │  └─ RootSessionRouter.kt
│     │  └─ res/
│     ├─ debug/
│     └─ androidTest/
│
├─ core/
│  ├─ core-common/
│  │  └─ src/main/java/com/l2b/vendor/core/common/
│  │     ├─ result/
│  │     ├─ dispatcher/
│  │     └─ util/
│  ├─ core-designsystem/
│  │  └─ src/main/java/com/l2b/vendor/core/designsystem/
│  │     ├─ theme/
│  │     ├─ tokens/
│  │     ├─ components/
│  │     ├─ icons/
│  │     └─ previews/
│  ├─ core-ui/
│  │  └─ src/main/java/com/l2b/vendor/core/ui/
│  │     ├─ state/
│  │     ├─ scaffold/
│  │     ├─ dialogs/
│  │     └─ feedback/
│  ├─ core-navigation/
│  │  └─ src/main/java/com/l2b/vendor/core/navigation/
│  │     ├─ routes/
│  │     ├─ graph/
│  │     └─ extensions/
│  ├─ core-network/
│  │  └─ src/main/java/com/l2b/vendor/core/network/
│  │     ├─ client/
│  │     ├─ interceptors/
│  │     ├─ serializer/
│  │     └─ error/
│  ├─ core-storage/
│  │  └─ src/main/java/com/l2b/vendor/core/storage/
│  │     ├─ room/
│  │     ├─ datastore/
│  │     └─ session/
│  ├─ core-auth/
│  │  └─ src/main/java/com/l2b/vendor/core/auth/
│  │     ├─ session/
│  │     ├─ token/
│  │     └─ guard/
│  └─ core-testing/
│     └─ src/main/java/com/l2b/vendor/core/testing/
│        ├─ fake/
│        ├─ fixtures/
│        └─ rules/
│
├─ feature/
│  ├─ onboarding/
│  │  └─ src/main/java/com/l2b/vendor/feature/onboarding/
│  │     ├─ presentation/
│  │     │  ├─ screen/
│  │     │  ├─ components/
│  │     │  ├─ state/
│  │     │  └─ viewmodel/
│  │     ├─ domain/
│  │     │  ├─ model/
│  │     │  ├─ usecase/
│  │     │  └─ repository/
│  │     └─ data/
│  │        ├─ fake/
│  │        ├─ fixtures/
│  │        ├─ di/
│  │        ├─ remote/
│  │        ├─ local/
│  │        ├─ mapper/
│  │        ├─ dto/
│  │        └─ repository/
│  │
│  ├─ materials/
│  │  └─ src/main/java/com/l2b/vendor/feature/materials/
│  │     ├─ presentation/
│  │     │  ├─ onboarding/
│  │     │  ├─ home/
│  │     │  ├─ inventory/
│  │     │  ├─ orders/
│  │     │  ├─ wallet/
│  │     │  ├─ taxation/
│  │     │  └─ profile/
│  │     ├─ domain/
│  │     │  ├─ model/
│  │     │  ├─ usecase/
│  │     │  ├─ rule/
│  │     │  └─ repository/
│  │     └─ data/
│  │        ├─ fake/
│  │        ├─ fixtures/
│  │        ├─ di/
│  │        ├─ remote/
│  │        ├─ local/
│  │        ├─ mapper/
│  │        ├─ dto/
│  │        └─ repository/
│  │
│  ├─ rental/
│  │  └─ src/main/java/com/l2b/vendor/feature/rental/
│  │     ├─ presentation/
│  │     │  ├─ onboarding/
│  │     │  ├─ home/
│  │     │  ├─ bookings/
│  │     │  ├─ fleet/
│  │     │  ├─ wallet/
│  │     │  ├─ manageteam/
│  │     │  └─ profile/
│  │     ├─ domain/
│  │     │  ├─ model/
│  │     │  ├─ usecase/
│  │     │  ├─ rule/
│  │     │  └─ repository/
│  │     └─ data/
│  │        ├─ fake/
│  │        ├─ fixtures/
│  │        ├─ di/
│  │        ├─ remote/
│  │        ├─ local/
│  │        ├─ mapper/
│  │        ├─ dto/
│  │        └─ repository/
│  │
│  ├─ operator/
│  │  └─ src/main/java/com/l2b/vendor/feature/operator/
│  │     ├─ presentation/
│  │     │  ├─ onboarding/
│  │     │  ├─ home/
│  │     │  ├─ schedule/
│  │     │  ├─ lifecycle/
│  │     │  ├─ taskflow/
│  │     │  ├─ wallet/
│  │     │  └─ profile/
│  │     ├─ domain/
│  │     │  ├─ model/
│  │     │  ├─ usecase/
│  │     │  ├─ rule/
│  │     │  └─ repository/
│  │     └─ data/
│  │        ├─ fake/
│  │        ├─ fixtures/
│  │        ├─ di/
│  │        ├─ remote/
│  │        ├─ local/
│  │        ├─ mapper/
│  │        ├─ dto/
│  │        └─ repository/
│  │
│  └─ help-legal/
│     └─ src/main/java/com/l2b/vendor/feature/helplegal/
│        ├─ presentation/
│        ├─ domain/
│        └─ data/
│
├─ build-logic/
│  ├─ convention/
│  └─ plugins/
│
├─ gradle/
│  └─ libs.versions.toml
├─ settings.gradle.kts
├─ build.gradle.kts
├─ PRODUCT_SINGLE_SOURCE_OF_TRUTH.md
└─ ENGINEERING_EXECUTION_PLAN.md
```

**Conventions**

- Every feature module keeps `presentation`, `domain`, and `data`.
- `presentation/` subfolders map to SSOT screen groups; add or rename folders when SSOT Section 9 changes.
- Role behavior lives in navigation + domain rules, not separate top-level modules per role.

---

## 6) Execution Phases

| Phase | Focus |
| --- | --- |
| 0 | Scaffold modules, DI, design system shell, nav router, fake data plumbing |
| 1 | `onboarding` — common entry through role/category fork |
| 2 | `materials` vertical slice |
| 3 | `rental` vertical slice |
| 4 | `operator` vertical slice |
| 5 | `help-legal` + cross-feature profile/wallet hooks |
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

1. Scaffold `app`, `core/*`, and empty `feature/*` modules with layer packages.
2. Implement `core-designsystem` + `core-ui` (Section 4) + `core-navigation` + session router.
3. Start Phase 1 `onboarding` with fake repositories.
4. Track progress by FR ID in SSOT (Section 7 index), not a duplicate matrix in this file.
