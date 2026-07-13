# Technical Debt Backlog

Items documented here are **known issues** to address later. Product requirements remain in `[PRODUCT_SINGLE_SOURCE_OF_TRUTH.md](PRODUCT_SINGLE_SOURCE_OF_TRUTH.md)`. Implementation order remains in `[ENGINEERING_EXECUTION_PLAN.md](ENGINEERING_EXECUTION_PLAN.md)`.

---

## TD-001 — Oversized screen files (component extraction)

**Status:** Open  
**Logged:** 2026-06-04  
**Priority:** P2 (maintainability; not blocking mock/UI delivery)

### Problem

Several `*Screen.kt` files grew far beyond a thin orchestration layer (~150–200 lines). They mix **shell wiring** (drawer, bottom nav, tabs, callbacks), **Figma-specific layout math**, **local typography tokens**, and **many** `private` **sub-composables** in one file.

This makes reviews harder, blocks reuse across rental/materials/onboarding, duplicates design tokens, and bypasses existing design-system components.

### Affected files (line count as of 2026-06-04)


| File                                                                               | Lines  | Primary concern                                             |
| ---------------------------------------------------------------------------------- | ------ | ----------------------------------------------------------- |
| `feature/rental/presentation/screen/home/RentalVendorHomeScreen.kt`                | ~1,232 | App shell + 4 embedded tabs + dashboard KPI/booking UI      |
| `feature/rental/presentation/screen/earning/RentalVendorEarningIncentiveScreen.kt` | ~897   | Wallet/incentive UI + responsive scaling helpers            |
| `feature/materials/presentation/screen/earning/MaterialsVendorEarningScreen.kt`    | ~756   | Duplicate earning patterns vs rental                        |
| `feature/onboarding/presentation/screen/rental/RentalVendorBasicInfoScreen.kt`     | ~594   | Onboarding form + dropdowns + progress (repeated elsewhere) |
| `feature/rental/presentation/screen/schedule/RentalVendorScheduleScreen.kt`        | ~554   | Large schedule UI in single file                            |
| `feature/onboarding/presentation/screen/rental/RentalMachineListingScreen.kt`      | ~533   | Multi-machine form in one file                              |




### Root causes (why it was built this way)

1. **Figma-first delivery** — per-screen `*Layout` / `*Typography` objects (e.g. `HomeLayout`, `HomeTypography`) for pixel-accurate mocks instead of extending `L2BTheme.typography` / `L2BDimens`.
2. **Screen-as-container** — `RentalVendorHomeScreen` hosts Schedule, Home dashboard, Earning, and Fleet via `when (bottomNavIndex)` plus drawer/logout/status-bar logic in the same file.
3. **Bespoke UI vs design system** — e.g. custom `KpiCard` / `ActiveFleetKpiCard` with `Canvas` progress rings while `L2BKpiCard` exists but is too generic for the mock.
4. **Partial extraction only** — some pieces moved to `home/shared/` and `core/ui/`, but KPI header, period filter, fleet carousel, earning wallet sections stayed `private` in the screen file.
5. **Prototype velocity** — mock data, no UI tests; keeping sub-composables `private` in one file was faster than defining public component APIs and package structure.



### What is *not* the issue

The codebase **does** use `@Composable` sub-functions. The gap is **file boundaries and reuse layers**, not missing Compose components entirely.

Already extracted (keep / extend):

- `feature/rental/presentation/screen/home/shared/HomeBookingProductCards.kt`
- `feature/rental/presentation/screen/home/shared/HomeSharedComponents.kt`
- `core/ui/drawer/ProfileMenuDrawer.kt`
- `core/designsystem/components/*` (buttons, nav, cards where used)



### Target structure (when refactoring)

```
Screen.kt                    # Thin: hiltViewModel + collect state + pass callbacks (~80–150 lines)
feature/<name>/presentation/components/
  RentalHomeScaffold.kt      # Drawer + bottom nav + tab switch
  HomeKpiSection.kt
  HomeHeaderSection.kt
  EarningWalletSection.kt    # Shared rental + materials where possible
feature/onboarding/presentation/components/
  OnboardingProgressBar.kt
  OnboardingFormDropdown.kt
  ProfilePhotoSection.kt
```

**Google / Compose guideline:** Screen orchestrates; components render. Promote repeated tokens into `core/designsystem/theme/Type.kt` and `Dimens.kt` before splitting files.

### Suggested refactor order

1. Extract `RentalHomeScaffold` from `RentalVendorHomeScreen.kt` (drawer + bottom nav + tab `when`).
2. Extract `HomeKpiSection` + `HomeHeaderSection` (+ move `HomeLayout` metrics).
3. Create `OnboardingFormComponents.kt` for progress bar, photo section, dropdown (used on basic info, tell-us, operator flows).
4. Extract shared `EarningWalletSection` for rental + materials earning screens.
5. Merge local `*Typography` sizes into `L2BExtendedTypography` (add missing 20sp, 14sp, 11sp tokens).
6. Add `@Preview` per extracted component file.



### Acceptance criteria (done when)

- [ ] No `*Screen.kt` file over **~250 lines** except documented exceptions (with reason in this file).
- [ ] No duplicate `*Typography` objects for sizes already in `Type.kt`.
- [ ] Home shell separated from home dashboard composables.
- [ ] Onboarding dropdown/progress/photo live in one shared module under `feature/onboarding/presentation/components/`.
- [ ] Rental and materials earning share wallet/incentive building blocks where UX matches.



### Related audit items (separate work)

- Monolithic `AppNavHost.kt` — split per feature nav graphs (see architecture audit).
- Materials profile routes to `rental/kyc` — persona-specific routes needed.
- Zero unit/UI tests — add after component boundaries exist.
- Operator package migration — see **TD-002**.

---



## TD-002 — Operator code lives in `feature.rental` (package migration)

**Status:** Open  
**Logged:** 2026-06-04  
**Priority:** P2 (architecture alignment; not blocking mock/UI delivery)

### Problem

`feature.operator` is an empty placeholder (`.gitkeep` only). Post-login operator/driver flows (~50 Kotlin files) live under `feature.rental`; onboarding operator steps live under `feature.onboarding/presentation/screen/operator/`. Navigation routes already use `operator/*` (`AppRoutes`) but imports resolve to `feature.rental...operator.*`.

This blurs feature ownership, inflates `feature.rental`, and puts future operator APIs/repos in the wrong package (Phase 6).

### Current layout


| Area                     | Package                | Examples                                                                                                                               |
| ------------------------ | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| Onboarding (keep here)   | `feature.onboarding`   | `OperatorTellUsAboutYourselfScreen`, `OperatorSkillsListingScreen`; KYC reuses rental composables via `OnboardingNavGraph`             |
| Post-login (move target) | `feature.rental` today | `OperatorHomeScreen`, start/pause/resume task, `OperatorBookingLifecycleScreen`, skills, assigned machine, operator VMs/sessions/mocks |
| Reserved, unused         | `feature.operator`     | `data/`, `domain/`, `presentation/screen/` — empty                                                                                     |




### Decision (architecture)

- **Long-term:** move **post-login** operator slice into `feature.operator` (aligns with SSOT §9.6, FR-DRV, `ENGINEERING_EXECUTION_PLAN.md` Phase 4).
- **Do not move:** operator onboarding screens — they belong in `feature.onboarding` with other role forks.
- **Short-term:** acceptable debt during mock delivery; not the target end state.



### When to execute (timing)


| Do now | Defer until after                                                           |
| ------ | --------------------------------------------------------------------------- |
| —      | Pending **materials** vendor screens are complete (or that batch is stable) |
| —      | Avoid big-bang move while operator or materials UI is in active flux        |


**Trigger:** after materials screen batch ships → extract shared booking UI → migrate post-login operator → **before** Phase 6 real APIs.

### Root cause (why it was built this way)

1. Phase 3 (rental) delivered before Phase 4 (operator package) — operator UI folded into rental for velocity.
2. Operator shares booking lifecycle, earning shell, fleet assignment with rental vendor — co-location was faster than extraction.
3. Single `:app` module — package boundaries are organizational only; no compile-time pressure to split early.
4. Operator KYC/profile verification still reuses `rentalVendorKycContent` / `rentalVendorProfileVerificationContent` in onboarding.



### Proposed fix (staged)

1. Extract shared booking primitives (`bookinglifecycle/shared/*`, start-task OTP dialog) to `core/ui/booking` or equivalent shared location.
2. Move post-login operator vertical slice to `feature.operator` (`presentation`, `domain`, `data`).
3. Keep cross-persona screens parameterized (e.g. earning) — one composable with persona/audience param; do not duplicate for the move.
4. Introduce thin contracts at rental ↔ operator boundary (e.g. `OperatorSummary` for fleet/team assignment); rental may depend on operator models, not operator home VMs.
5. Add operator-specific KYC only when FR-DRV-004 fields diverge from rental KYC.



### Affected areas (indicative)

- `feature/rental/presentation/screen/home/operator/*`
- `feature/rental/presentation/screen/{starttask,pausetask,resumetask}/*`
- `feature/rental/presentation/screen/bookinglifecycle/operator/*`
- `feature/rental/presentation/viewmodel/Operator*.kt`
- `feature/rental/presentation/state/Operator*.kt`
- `feature/rental/data/session/Operator*.kt`, `data/mock/Operator*.kt`
- `feature/rental/domain/model/OperatorAssignedMachine.kt`
- `app/AppNavHost.kt` imports
- `feature/rental/presentation/screen/home/HomeShellConfig.kt` (persona config — split or shared)



### Acceptance criteria (done when)

- [ ] `feature.operator` contains post-login operator screens, VMs, state, domain models, and data layer stubs.
- [ ] `feature.onboarding` still owns operator tell-us, skills, and onboarding nav for operator.
- [ ] `AppNavHost` imports operator screens from `feature.operator`, not `feature.rental`.
- [ ] Shared booking UI lives outside both rental-only and operator-only trees.
- [ ] `feature.rental` has no operator-specific presentation package except vendor views of team/fleet that reference operator contracts.
- [ ] Document updated in `ENGINEERING_EXECUTION_PLAN.md` Phase 4 as complete.



### Related items

- **TD-001** — extract home/booking shell before or in parallel with step 1 above.
- Monolithic `AppNavHost.kt` — split operator nav subgraph when migrating.
- Phase 6 — operator repositories must not be added under `feature.rental.data`.

---



## Template for new items

```markdown
## TD-00N — Title
**Status:** Open | In progress | Done
**Logged:** YYYY-MM-DD
**Priority:** P0 | P1 | P2

### Problem
### Root cause
### Proposed fix
### Acceptance criteria
```

