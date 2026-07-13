# L2B Android App — 25-Day Execution Plan

**Audience:** Android engineering  
**Horizon:** 25 working days (5 weeks)  
**Target:** UAT-ready V1 on staging APIs  
**Governance:** Product behavior → [`PRODUCT_SINGLE_SOURCE_OF_TRUTH.md`](PRODUCT_SINGLE_SOURCE_OF_TRUTH.md) · Architecture → [`ENGINEERING_EXECUTION_PLAN.md`](ENGINEERING_EXECUTION_PLAN.md) · Debt → [`TECH_DEBT.md`](TECH_DEBT.md)

---

## 1) Executive summary

The app has **~60 Compose screens** and **27 mock data sources** covering onboarding, rental, operator, materials, and help/legal flows. UI delivery is largely complete for designed screens, but production readiness requires more than API wiring:

| Gap | Current state |
| --- | --- |
| Network layer | Retrofit/OkHttp declared in `libs.versions.toml`, **not wired** in `app/build.gradle.kts` |
| Repository pattern | Only `OnboardingRepository` + `VendorSessionRepository`; most ViewModels call `*MockData` / sessions directly |
| Domain layer | Thin (~25 files); materials/rental/operator lack repository contracts |
| Tests | Zero unit/UI tests |
| Media | Profile photo + document picker still TODO in several onboarding VMs |
| Real-time | Quick booking, extension request, materials quick order — mock/session only |
| Product blockers | Section 13 open questions (Orders tab, CSV schema, GST format, decline dialogs, etc.) |

This plan sequences **foundation → onboarding → rental/operator → wallet/materials → hardening** so screens stay stable while the data layer is swapped.

---

## 2) Assumptions & dependencies

### Assumptions

- One senior Android developer (full-time); backend provides OpenAPI/contracts by **Day 1**.
- Staging environment available from **Day 3** onward.
- Payment gateway choice (e.g. Razorpay) confirmed by **Day 16**.
- Product resolves Section 13 blockers marked **🔴** in Week 1.

### Out of scope (V1.1 unless product insists)

- Deep TD-001 screen file splits (only touch files when wiring APIs).
- Full TD-002 operator package migration (staged in Week 5 if time permits).
- Paging, WorkManager, Crashlytics, Remote Config.
- Materials dispute resolution workflow beyond label display.

---

## 3) Definition of done (V1)

- [ ] All P0 SSOT FRs validated on **staging APIs** (not mocks).
- [ ] Auth → onboarding → persona home works for rental, operator, and materials paths.
- [ ] Rental: accept booking → operator task complete → wallet withdraw.
- [ ] Materials: catalog import → accept order → OTP complete → withdraw.
- [ ] ViewModels depend on **repository interfaces**; no direct `*MockData` imports in production code paths.
- [ ] `AppDevFlags` takeovers disabled in release build.
- [ ] Critical flows have unit tests; release APK builds clean.
- [ ] Section 13 🔴 items implemented or explicitly deferred with product sign-off.

---

## 4) Week-by-week overview

| Week | Theme | Exit criteria |
| --- | --- | --- |
| **1** | Foundation & contracts | Login on staging; repository scaffolding; network stack live |
| **2** | Onboarding + uploads | Full registration → KYC submit → verification polling |
| **3** | Rental + operator ops | Booking intake → lifecycle → task complete on staging |
| **4** | Wallet, team, materials | Payouts, team, materials order loop on staging |
| **5** | Help, hardening, UAT | Release build, tests, bug bash, QA sign-off |

---

## 5) Day-by-day plan

### Week 1 — Foundation & API contracts

#### Day 1 — Contract lock & FR mapping
**Goal:** Align frontend work with backend surface area.

| Task | Details |
| --- | --- |
| API inventory | Map OpenAPI endpoints → feature packages (`onboarding`, `rental`, `operator`, `materials`, `helplegal`) |
| FR traceability | Link endpoints to SSOT FR IDs (FR-VENDOR-*, FR-MAT-*, FR-DRV-*, FR-COMMON-*) |
| Product sync | Escalate 🔴 Section 13 blockers: Materials Orders tab, decline-reason copy, CSV schema, GST export format |
| Env config | Define `staging` / `production` base URLs; document header/auth requirements |

**Deliverable:** Shared API contract sheet (endpoint → repository → screen).

---

#### Day 2 — Network stack
**Goal:** Shared HTTP client ready for all features.

| Task | Details |
| --- | --- |
| Gradle | Wire Retrofit, OkHttp, kotlinx-serialization, logging interceptor in `app/build.gradle.kts` |
| `core.network` | `ApiClient`, `AuthInterceptor`, timeouts, retry policy |
| Error model | `ApiError` / sealed `NetworkResult` → domain-friendly `Result` |
| DI | Hilt module for OkHttp + Retrofit singletons |

**Deliverable:** Health-check or auth ping call succeeds against staging.

---

#### Day 3 — Auth & session
**Goal:** Real login replaces dev OTP bypass.

| Task | Details |
| --- | --- |
| APIs | Sign-up, send OTP, verify OTP, logout |
| Storage | Token + refresh in DataStore via `VendorSessionRepository` |
| `OtpVerificationViewModel` | Remove “any OTP works” stub; wire resend + verify |
| `AppNavigationViewModel` | Route by real session + onboarding completion flags |
| UI states | Loading / Error / ActionInProgress on signup + OTP screens |

**Deliverable:** Cold start → signup → OTP → role selection on staging.

---

#### Day 4 — Repository scaffolding
**Goal:** Every feature has a domain contract before API impl.

| Task | Details |
| --- | --- |
| Interfaces | Create per-feature repositories, e.g.: |
| | `AuthRepository`, `OnboardingRepository` (extend), `RentalBookingRepository`, `FleetRepository`, `WalletRepository`, `TeamRepository`, `OperatorTaskRepository`, `MaterialsOrderRepository`, `MaterialsInventoryRepository`, `MaterialsWalletRepository`, `HelpLegalRepository` |
| Hilt | `@Binds` fake (debug) vs `Api*Repository` (staging/release) |
| Mappers | `data/dto/` + `data/mapper/` folder structure per feature |

**Deliverable:** All new interfaces compile; fakes return existing mock fixtures.

---

#### Day 5 — ViewModel refactor (batch 1)
**Goal:** Stop direct mock imports in onboarding + shell.

| Task | Details |
| --- | --- |
| Migrate | Onboarding VMs + `AppNavigationViewModel` + `AppShellViewModel` (partial) to repositories |
| Keep | `data/mock/` + `data/fixtures/` for unit tests and debug flavor |
| Screen states | Apply `ScreenStateView` pattern on auth + language + walkthrough where missing |

**Deliverable:** Onboarding path uses repositories end-to-end (fake or API).

**Week 1 checkpoint:** Staging login works; architecture ready for feature API swaps.

---

### Week 2 — Onboarding completion & media

#### Day 6 — Onboarding profile APIs
| Task | Details |
| --- | --- |
| APIs | Basic info, tell-us-about-yourself, company type, vendor category, role persistence |
| VMs | `RentalVendorBasicInfoViewModel`, `MaterialsVendorTellUsAboutYourselfViewModel`, `OperatorTellUsAboutYourselfViewModel` |
| Session | Persist submitted profile to backend; sync `MaterialsOnboardingSession` / rental equivalents |

**Deliverable:** Profile steps save to server; Continue gates on server validation.

---

#### Day 7 — File upload service
| Task | Details |
| --- | --- |
| `MediaUploadRepository` | Multipart upload for images/PDF; progress + retry |
| Use cases | KYC documents, machine registration docs, odometer photos |
| UI | Upload in-progress / failed states on `L2BDocumentUploadField` consumers |

**Deliverable:** Single upload pipeline used by KYC and task capture flows.

---

#### Day 8 — Profile photo & document picker
| Task | Details |
| --- | --- |
| Profile photo | Front-camera capture overlay (materials + operator tell-us; rental basic info if applicable) |
| Document picker | `ActivityResultContracts` for PDF/JPEG on KYC screens |
| VMs | Clear TODOs in `MaterialsVendorKycViewModel`, `OperatorTellUsAboutYourselfViewModel` |

**Deliverable:** Camera icon and document rows produce real files → upload service.

---

#### Day 9 — Rental & operator onboarding APIs
| Task | Details |
| --- | --- |
| APIs | Skills listing, machine listing, company/individual KYC submit, bank/UPI |
| VMs | `RentalMachineListingViewModel`, skills VMs, KYC VMs |
| Validation | Server-driven UPI/bank validation messages on fields |

**Deliverable:** Rental + operator onboarding submits to staging; fleet path `fromOnboarding` unchanged.

---

#### Day 10 — Profile verification polling
| Task | Details |
| --- | --- |
| APIs | Verification status for profile, skills, KYC, machines |
| VMs | `RentalVendorProfileVerificationViewModel`, `MaterialsVendorProfileVerificationViewModel`, operator equivalent |
| UX | Rejected sections + recovery CTA per SSOT (FR-DRV-005 / FR-MAT-005) |

**Deliverable:** Post-onboarding verification screen reflects live backend status.

**Week 2 checkpoint:** Full onboarding → verification on staging with uploads.

---

### Week 3 — Rental & operator operations

#### Day 11 — Home dashboard & booking intake
| Task | Details |
| --- | --- |
| APIs | Dashboard KPIs, active/upcoming queue, accept/decline booking |
| `AppShellViewModel` | Wire accept/decline; remove mock-only persistence TODOs |
| UI | Decline reason dialog (FR-VENDOR-026); materials decline parallel (FR-MAT-010) if product confirms copy |

**Deliverable:** Home queue reflects server; accept/decline mutates backend state.

---

#### Day 12 — Real-time booking events
| Task | Details |
| --- | --- |
| Mechanism | FCM and/or WebSocket/polling for quick booking + extension request |
| Wire | `QuickBookingSession`, `ExtensionRequestSession` to push events |
| Release | Disable `QUICK_BOOKING_TAKEOVER_ENABLED`, `EXTENSION_REQUEST_DIALOG_DEV_TEST_ENABLED` for prod |

**Deliverable:** Incoming quick booking / extension dialog driven by server events.

---

#### Day 13 — Fleet & schedule
| Task | Details |
| --- | --- |
| APIs | Fleet list, add/edit machine, assign operator, schedule calendar |
| VMs | `RentalVendorFleetViewModel`, `RentalVendorScheduleViewModel`, `RentalVendorUpcomingBookingListViewModel` |
| UI | Change operator sheet persists via API |

**Deliverable:** Fleet add-machine (non-onboarding) syncs with backend.

---

#### Day 14 — Booking lifecycle (rental)
| Task | Details |
| --- | --- |
| APIs | Upcoming / active / completed tabs; booking detail; odometer logs metadata |
| UI | `Get Direction` → Maps intent; download logs when API returns URL |
| Screen | `RentalVendorCompletedBookingDetailScreen` wire download |

**Deliverable:** See-all lifecycle tabs load from API; completed detail functional.

---

#### Day 15 — Operator task flow
| Task | Details |
| --- | --- |
| APIs | Start / pause / resume / end task; customer OTP verify; odometer log upload |
| VMs | `OperatorStartTaskViewModel`, `OperatorPauseTaskViewModel`, resume VM |
| Persona | `OperatorHomeScreen` + booking lifecycle operator variant |

**Deliverable:** Operator completes one booking on staging end-to-end.

**Week 3 checkpoint:** Rental company vendor + operator booking loop live.

---

### Week 4 — Wallet, team & materials

#### Day 16 — Wallet & earnings APIs
| Task | Details |
| --- | --- |
| APIs | Balance, incentives, recent withdrawals, earning KPIs |
| VMs | `RentalVendorEarningIncentiveViewModel`, `MaterialsVendorEarningViewModel`, operator earning |
| UI | Period filters fetch server aggregates |

**Deliverable:** Earning screens show live wallet data.

---

#### Day 17 — Payments (Add Money)
| Task | Details |
| --- | --- |
| SDK | Integrate payment gateway per backend (e.g. Razorpay checkout) |
| Flow | `RentalVendorAddMoneyViewModel` → payment → confirm → refresh balance |
| Error | Failed payment does not update balance (SSOT rule) |

**Deliverable:** Add Money succeeds on staging test credentials.

---

#### Day 18 — Account, profile & team
| Task | Details |
| --- | --- |
| APIs | Account read/update, KYC view (read-only), manage team, invite, member detail |
| VMs | `RentalVendorAccountViewModel`, `ManageTeamViewModel`, `TeamMemberDetailViewModel` |
| Rules | Individual team cap (3), machine assignment caps (FR-VENDOR-025) enforced server-side |

**Deliverable:** Profile menu destinations load and save via API.

---

#### Day 19 — Materials orders
| Task | Details |
| --- | --- |
| APIs | Order queue, accept/decline, lifecycle tabs, start/end OTP verify |
| UI | Start OTP modal (FR-MAT-013); end OTP already designed |
| VMs | `MaterialsVendorHomeViewModel`, `MaterialsOrderLifecycleViewModel` |
| 🔴 | Orders bottom-nav tab: implement per product decision (mirror lifecycle or placeholder) |

**Deliverable:** Materials accept → active → completed on staging.

---

#### Day 20 — Materials catalog, earning & taxation
| Task | Details |
| --- | --- |
| APIs | Inventory CSV upload, quantity save, delete item/catalog |
| APIs | Withdraw, taxation download/request reports |
| VMs | `MaterialsVendorInventoryViewModel`, `MaterialsVendorTaxationViewModel` |
| UI | Sample CSV download; filter behavior per product decision |

**Deliverable:** Catalog import + taxation report request work on staging.

**Week 4 checkpoint:** Materials commerce loop + rental wallet live.

---

### Week 5 — Help, hardening & UAT

#### Day 21 — Help & legal
| Task | Details |
| --- | --- |
| APIs | Raise ticket, ticket history, FAQ/policies/terms (CMS or API) |
| Optional | Refer & earn, live chat handoff URL |
| VMs | Help/legal ViewModels off mocks |

**Deliverable:** Support ticket submit + history on staging.

---

#### Day 22 — Navigation & architecture cleanup
| Task | Details |
| --- | --- |
| Nav | Split `AppNavHost.kt` into feature graphs (`RentalNavGraph`, `MaterialsNavGraph`, `OperatorNavGraph`, `HelpLegalNavGraph`) |
| TD-002 | Move post-login operator screens from `feature.rental` → `feature.operator` (imports + package only if timeboxed) |
| Release | Gate all `AppDevFlags` behind `BuildConfig.DEBUG` |

**Deliverable:** Cleaner nav structure; release build has no dev takeovers.

---

#### Day 23 — Remaining UI & product gaps
| Task | Details |
| --- | --- |
| Wire | Withdrawal “See all”, notifications feed, completed order invoice download |
| Polish | Empty/error states on screens still showing mock-only content |
| 🔴 | Close or stub Section 13 items with product sign-off |

**Deliverable:** No empty `onClick = {}` on P0 user actions.

---

#### Day 24 — Testing
| Task | Details |
| --- | --- |
| Unit | Auth OTP, booking accept/decline, wallet withdraw, materials OTP verify (MockK + Turbine) |
| UI | 3–5 Compose tests: signup flow, accept booking, materials order accept |
| CI | Add `./gradlew test` + `compileReleaseKotlin` to pipeline |

**Deliverable:** Test suite runs green; critical paths covered.

---

#### Day 25 — Stabilization & UAT handoff
| Task | Details |
| --- | --- |
| QA | Full regression against SSOT FR checklist |
| Release | ProGuard rules, signing config review, staging → UAT build |
| Docs | Update `ENGINEERING_EXECUTION_PLAN.md` Phase 6 status; close resolved TECH_DEBT items |

**Deliverable:** UAT build handed to QA with known-issues list.

**Week 5 checkpoint:** UAT-ready V1.

---

## 6) Section 13 — resolve in Week 1

These block API/UI implementation if left open:

| # | Topic | Blocks |
| --- | --- | --- |
| 🔴 | Materials **Orders** bottom-nav tab content | Day 19 |
| 🔴 | Materials **decline order** dialog (reason list) | Day 11 |
| 🔴 | Inventory **CSV schema** + validation errors | Day 20 |
| 🔴 | Inventory **re-import** overwrite vs merge | Day 20 |
| 🔴 | GST report **file format** + monthly auto reports | Day 20 |
| 🟡 | Materials **start OTP** modal layout | Day 19 |
| 🟡 | Withdrawal history **See all** screen | Day 23 |
| 🟡 | Earning **Download Report** schema (PDF/CSV) | Day 16 |
| 🟡 | Account inline edit vs sub-screens (materials) | Day 18 |

---

## 7) Repository interface checklist

Create and bind before wiring each feature’s APIs:

```
feature/onboarding/domain/repository/
  AuthRepository.kt          (extend)
  OnboardingRepository.kt    (extend)

feature/rental/domain/repository/
  RentalBookingRepository.kt
  FleetRepository.kt
  WalletRepository.kt
  TeamRepository.kt
  RentalProfileRepository.kt
  NotificationRepository.kt

feature/operator/domain/repository/   (or rental until TD-002)
  OperatorTaskRepository.kt
  OperatorBookingRepository.kt

feature/materials/domain/repository/
  MaterialsOrderRepository.kt
  MaterialsInventoryRepository.kt
  MaterialsWalletRepository.kt
  MaterialsTaxationRepository.kt

feature/helplegal/domain/repository/
  HelpLegalRepository.kt

core/ (shared)
  MediaUploadRepository.kt
```

---

## 8) Risk register

| Risk | Impact | Mitigation |
| --- | --- | --- |
| Backend contracts delayed | +5–8 days | Week 1–2 frontend prep; keep fake repos |
| Payment SDK approval slow | Add Money slips to V1.1 | Ship withdraw first; stub Add Money in release |
| Real-time not specced | Quick booking manual refresh | Polling fallback; FCM in parallel |
| Section 13 unresolved | Wrong API shape | Product sign-off doc by Day 1 |
| VMs tightly coupled to mocks | Painful migration | Day 4–5 refactor before feature APIs |

---

## 9) Scope cut order (if behind schedule)

If days slip, cut from the **bottom** of this list first:

1. Refer & earn API (keep static content)
2. Live chat (keep submit form + mailto/deeplink)
3. Add Money payment SDK (V1.1)
4. TD-002 operator package move (keep in `feature.rental`)
5. Deep TD-001 screen splits
6. Taxation on-demand reports (keep monthly download only)

**Never cut:** Auth, onboarding KYC upload, booking accept/decline, operator task OTP, wallet withdraw, materials order OTP.

---

## 10) Daily standup template

```text
Day N/25 — [Theme]
Yesterday: [shipped]
Today: [tasks from plan]
Blockers: [API / product / QA]
FR IDs touched: [e.g. FR-VENDOR-012, FR-MAT-013]
```

---

## 11) Related documents

| Document | Purpose |
| --- | --- |
| [`PRODUCT_SINGLE_SOURCE_OF_TRUTH.md`](PRODUCT_SINGLE_SOURCE_OF_TRUTH.md) | FRs, screen specs, business rules |
| [`ENGINEERING_EXECUTION_PLAN.md`](ENGINEERING_EXECUTION_PLAN.md) | Stack, phases, mock-first architecture |
| [`TECH_DEBT.md`](TECH_DEBT.md) | TD-001 oversized screens, TD-002 operator migration |

---

*Last updated: 2026-07-06*
