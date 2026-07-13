# L2B Vendor App - Product Source of Truth

## 1) Document Control

- **Document owner**: Product + Engineering (to be named)
- **Contributors**: PM, Android team, Backend team, Design, QA
- **Version**: v0.2
- **Last updated**: 2026-06-02
- **Status**: Draft — formatting and feature-flow diagrams pass
- **Decision log**:
  - Date: 2026-05-28
  - Decision: Materials Vendor Completed tab and Completed Order Detail documented (FR-MAT-014); full order lifecycle specified
  - Reason: Improve readability for PM, Design, Engineering, and QA
  - Date: 2026-05-28
  - Decision: Materials Vendor **Earning** tab and **Withdraw Money** documented (FR-MAT-015, FR-MAT-016); withdraw-only wallet (no Add Money / Transfer)
  - Reason: Design provided for bottom-nav Earning hub and payout flow
  - Date: 2026-05-28
  - Decision: Materials Vendor **Profile Menu** and **Account** documented (FR-MAT-017, FR-MAT-018)
  - Reason: Design provided for sidebar navigation and account management
  - Date: 2026-05-28
  - Decision: Materials Vendor operational **KYC (View)** documented (FR-MAT-019)
  - Reason: Read-only KYC and bank details screen from Profile Menu
  - Date: 2026-05-28
  - Decision: Materials Vendor **Inventory** empty and loaded catalog states documented (FR-MAT-008) — CSV import, item list, quantity edit, swipe delete
  - Reason: Design provided for pre/post-import Inventory on same screen
  - Date: 2026-05-28
  - Decision: Materials Vendor **Taxation** hub and GST report date-range flow documented (FR-MAT-020)
  - Reason: Profile Menu Taxation screen with Download/Request Report and Select Date & time modal
  - Date: 2026-06-02
  - Decision: Materials Vendor role constrained to **Company-only**; no Individual materials vendor fork in onboarding or operations
  - Reason: Product clarification confirms materials side supports only company vendor model
  - Date: 2026-06-02
  - Decision: Materials Vendor has **no affiliated Driver/Operator management**; material fulfillment/delivery is via third-party logistics partner (for example Shadowfax)
  - Reason: Product clarification confirms materials flow does not include vendor-managed operator roster
  - Date: 2026-06-02
  - Decision: **Splash Screen** is the first screen on every app cold start, shown before Language Selection; branding only (no user input)
  - Reason: Design handoff and Android implementation; clarifies entry order for PM, Design, Engineering, and QA
  - Approved by: Pending

---

## Table of Contents



1. [Document Control](#1-document-control)
2. [Product Vision and Strategy](#2-product-vision-and-strategy)
3. [Target Users and Personas](#3-target-users-and-personas)
4. [Roles and Permission Model](#4-roles-and-permission-model)
5. [Feature Inventory and Capability Map](#5-feature-inventory-and-capability-map)
6. [User Journeys and User Stories](#6-user-journeys-and-user-stories)
7. [Functional Requirements](#7-functional-requirements) — [FR Index](#fr-requirement-index)
8. [Data and Domain Model](#8-data-and-domain-model) — Business Rules
9. [App Experience and UX](#9-app-experience-and-ux)
  - [9.4 Common Screens](#94-common-screens-all-roles)
  - [9.5 Vendor Screens (Rental)](#95-vendor-screens-role-specific)
  - [9.6 Driver/Operator Screens](#96-driveroperator-screens-role-specific)
10. [Metrics and Product Insights](#10-metrics-and-product-insights)
11. [Risk Register](#11-risk-register)
12. [Governance and Change Management](#12-governance-and-change-management)
13. [Open Questions and Pending Decisions](#13-open-questions-and-pending-decisions)
14. [Appendices](#14-appendices) — [Glossary](#141-glossary)

---

## Documentation Status


| Area                                     | Status                                                                                               | Section                                         |
| ---------------------------------------- | ---------------------------------------------------------------------------------------------------- | ----------------------------------------------- |
| Common entry (Splash → Language → Role Selection) | Specified                                                                                            | [9.4](#94-common-screens-all-roles)             |
| Rental Vendor onboarding + operations    | Specified                                                                                            | [9.5](#95-vendor-screens-role-specific)         |
| Driver/Operator onboarding + operations  | Specified (known UI gaps flagged)                                                                    | [9.6](#96-driveroperator-screens-role-specific) |
| Materials Vendor                         | **Onboarding + operations + Profile + Inventory + Taxation**; **Orders tab TBD** | [9.5](#materials-vendor-entry-path)             |
| Functional requirements (90 FRs)         | Specified                                                                                            | [7](#7-functional-requirements)                 |
| Open questions / design gaps             | Tracked                                                                                              | [13](#13-open-questions-and-pending-decisions)  |


---

## How to Read This Document

- **Product / PM:** Start with [Section 6](#6-user-journeys-and-user-stories) journeys and mermaid flow diagrams in [Section 9](#9-app-experience-and-ux); use [Section 8.2](#82-business-rules) for policy decisions.
- **Design:** Screen specs live in [Section 9.4–9.6](#9-app-experience-and-ux); each feature group includes a flow diagram before screen details.
- **Engineering:** Implement against [Section 7](#7-functional-requirements) FR IDs and [Section 8.2](#82-business-rules) business rules; cross-reference screen specs for UX detail.
- **QA:** Validate using each FR **Validation method** field; acceptance paths are diagrammed per feature in Section 9.

---

## 2) Product Vision and Strategy

### 2.1 Problem Statement

- Vendors need a dedicated mobile workflow to onboard and operate their business from anywhere.
- Without this app, vendor onboarding and day-to-day operations are slower, inconsistent, and difficult to scale across many sellers.

### 2.2 Product Vision

- Build the most reliable vendor-first Android workspace for multi-vendor commerce operations.
- Product mission: Enable both company vendors and individual sellers to register and operate through the L2B Vendor App.

### 2.3 Success Criteria (Business + Product)

- North-star metric:
- Primary business KPIs:
- Product KPIs:
- Guardrail metrics (churn, crash rate, support tickets, etc.):

### 2.4 Scope Boundaries

- In scope for this document:
  - Product purpose and problem statement
  - User types, roles, and powers
  - Features and user capabilities
  - User journeys and user stories
  - Business rules and decision log
- Out of scope for this document:
  - Technical architecture and implementation details
  - Release, QA, CI/CD, or code-level standards
  - Platform engineering and API contract details

## 3) Target Users and Personas

```mermaid
flowchart TD
  vendorApp["L2B Vendor App"] --> vendorOwner["Vendor/Owner user"]
  vendorApp --> driverOperator["Driver/Operator user"]
  vendorOwner --> materialsVendor["Materials Vendor (Company-only)"]
  vendorOwner --> rentalVendor["Rental Vendor"]
  rentalVendor --> rentalCompany["Rental Company Vendor"]
  rentalVendor --> rentalIndividual["Rental Individual Vendor/Seller"]
  driverOperator --> underVendor["Driver/Operator Under Vendor"]
  driverOperator --> independentOperator["Independent L2B Driver/Operator"]
```

### 3.1 User Segments

- Segment name: Company vendor
- Core needs: List construction materials and/or earth-moving construction equipment, manage availability, and respond to booking demand
- Pain points: Low lead visibility, manual coordination, inconsistent booking flow, delayed business activation
- Segment name: Individual vendor/seller
- Core needs: Fast self-serve onboarding, simple listing workflow, quick booking management from mobile
- Pain points: Complex onboarding, limited visibility to demand, fragmented communication with customers
- Segment name: Driver/Operator
- Core needs: Join under an existing vendor or register independently as an L2B Driver/Operator; **Under Vendor:** receive vendor-assigned jobs; **Independent:** receive L2B booking requests and Accept/Decline on Home (FR-DRV-022) and Quick Booking (FR-DRV-023); manage committed jobs on lifecycle
- Pain points: Unstructured job discovery, inconsistent demand visibility, unclear booking confirmations, unclear affiliation model

### 3.2 Persona Cards

For each persona:

- Name:
- Role:
- Goals:
- Frustrations:
- Digital maturity:
- Device/network context:

## 4) Roles and Permission Model

> This section defines all roles, powers, and restrictions. Keep this precise.

### 4.1 Role Definitions

For each role:

- Role name: Company vendor
- Purpose: Operate as a registered company under exactly one vendor category: Materials Vendor or Rental Vendor
- Who gets this role: Businesses onboarding with valid legal company documents and serviceable offerings
- Role name: Individual vendor/seller
- Purpose: Operate as a single owner under exactly one vendor category: Materials Vendor or Rental Vendor
- Who gets this role: Individual sellers onboarding with valid legal identity/business documents
- Role name: Driver/Operator
- Purpose: Offer equipment operation/driving skills and accept booking opportunities
- Who gets this role: Skilled drivers/operators who either (a) join under a registered vendor or (b) register independently as L2B Driver/Operator

### 4.2 Permission Matrix

- Resource: Account registration
- Action: Create vendor account
- Allowed roles: Company vendor, Individual vendor/seller, Driver/Operator
- Restrictions/conditions: Legal document verification is mandatory for vendor onboarding
- Resource: Equipment listing
- Action: Create equipment listings
- Allowed roles: Company vendor, Individual vendor/seller
- Restrictions/conditions: Company vendor can list unlimited equipment; individual vendor/seller has a maximum limit of 5 equipment listings
- Resource: Business profile
- Action: Create/update business details
- Allowed roles: Company vendor, Individual vendor/seller
- Restrictions/conditions: Vendor category is mandatory and exclusive (Materials Vendor xor Rental Vendor)
- Resource: Skill profile
- Action: Create/update skills and work preferences
- Allowed roles: Driver/Operator
- Restrictions/conditions: Machinery skills listed during onboarding on List all your skills (FR-DRV-003); at least one skill block with DL upload per block; skills surfaced to vendor on Team Member Detail when Under Vendor; KYC (FR-DRV-004) required before order eligibility
- Resource: KYC and payouts
- Action: Complete KYC for order eligibility
- Allowed roles: Driver/Operator
- Restrictions/conditions: Driver/Operator KYC (FR-DRV-004) required to receive bookings from vendor or L2B; Skip on success dialog defers capture but orders blocked until KYC complete and verified
- Resource: Affiliation model
- Action: Choose onboarding mode
- Allowed roles: Driver/Operator
- Restrictions/conditions: Driver/Operator must choose one mode at onboarding: Under Vendor or Independent L2B Driver/Operator
- Resource: Booking opportunities
- Action: Discover/view available bookings
- Allowed roles: Driver/Operator
- Restrictions/conditions: Booking demand originates from customer app; work source depends on operator mode (**Under Vendor** -> jobs **assigned by vendor**, no Accept/Decline intake; **Independent L2B Driver/Operator** -> L2B sends booking **requests** operator may **Accept or Decline** via Home **Booking Orders** (FR-DRV-022) and **Quick Booking** takeover (FR-DRV-023)); FR-DRV-004 KYC and FR-DRV-005 verification required before eligible; accepted/upcoming work visible on Driver/Operator Home Dashboard Upcoming Order list (FR-DRV-006), date-based Schedule calendar (FR-DRV-008), and Booking Lifecycle See All hub (FR-DRV-009)

### 4.3 Escalation and Delegation Rules

- Role inheritance rules:
- Temporary access rules:
- Approval workflow:

## 5) Feature Inventory and Capability Map

### 5.1 Feature List (High Level)

For each feature:

- Feature name:
- User value:
- Business value:
- Priority: Critical / High / Medium / Low
- Status: Proposed / Confirmed / On hold

### 5.2 Detailed Capability Breakdown

For each feature:

- Entry points (navigation/deep link):
- Preconditions:
- Main flow:
- Alternate flows:
- Error states:
- Empty/loading states:
- Exit states:

### 5.3 Feature Dependencies

- Business dependencies:
- Process dependencies:
- Policy/compliance dependencies:

## 6) User Journeys and User Stories

```mermaid
flowchart LR
  customerApp[CustomerApp] -->|booking demand| l2bPlatform[L2BPlatform]
  l2bPlatform --> vendorApp[VendorApp]
  vendorApp --> rentalVendor[RentalVendor]
  vendorApp --> operator[DriverOperator]
  rentalVendor -->|assigns committed jobs| operatorUnderVendor[Operator Under Vendor]
  l2bPlatform -->|booking requests Accept Decline| operatorIndependent[Operator Independent]
  vendorApp --> materialsVendor[MaterialsVendor]
```



### 6.1 End-to-End User Journeys

#### Journey: App entry and role fork (all users)

- Start trigger: First launch of L2B Vendor App (onboarding); **every app cold start** shows Splash first
- Steps:
  1. **Splash Screen** (launch branding; auto-continues; precedes FR-COMMON-001)
  2. Language Selection (FR-COMMON-001)
  3. Common Onboarding Walkthrough — optional Skip (FR-COMMON-002, FR-COMMON-003)
  4. Sign Up (Mobile Number) with terms consent (FR-COMMON-004)
  5. Verify OTP (FR-COMMON-005)
  6. Post-OTP Registration Choice — Register Yourself or Contact us to Register (FR-COMMON-006, FR-COMMON-007)
  7. Role Selection — Vendor/Owner **or** Operator/Driver (FR-COMMON-008)
  8a. **Vendor/Owner** -> Vendor Category Selection -> Materials or Rental vendor onboarding (documented under Section 9.5)
  8b. **Operator/Driver** -> Driver/Operator Tell us about yourself and subsequent onboarding (FR-DRV-001, FR-DRV-002; Section 9.6)
- Success condition: User completes role-appropriate onboarding and reaches operational home for that role
- Failure condition: User abandons before OTP, declines role selection, or fails verification
- **Flow diagram:** [Common entry fork](#94-common-screens-all-roles) · [Rental onboarding](#95-vendor-screens-role-specific) · [Materials entry path](#materials-vendor-entry-path) (Section 9.5)

#### Journey: Materials Vendor self-registration (Vendor/Owner → Materials)

- Start trigger: User selects Vendor/Owner on Role Selection, then Materials Vendor on Vendor Category Selection
- Steps:
  1. Common entry path steps 2–6 (Language Selection through Verify OTP), after Splash
  2. Post-OTP Registration Choice → **Register Yourself** (FR-COMMON-006)
  3. Role Selection → **Vendor/Owner** (FR-COMMON-008)
  4. Vendor Category Selection → **Materials Vendor** (FR-VENDOR-001)
  5. **Materials Vendor Tell Us About Yourself** (FR-MAT-001) → **Complete KYC / Skip** prompt dialog
  6. **Materials Vendor KYC** (FR-MAT-003, FR-MAT-004) — or **Skip** → Profile Verification with KYC deferred
  7. **Materials Vendor Profile Verification Status** (FR-MAT-005)
  8. **Get started instantly!** dialog (FR-MAT-006) → **Explore App** → **Materials Vendor Home Dashboard** (FR-MAT-007, FR-MAT-009–011) **or** **Import CSV** → **Materials Vendor Inventory** (FR-MAT-008) → Home after Save changes
- Success condition (partial): User completes onboarding and reaches operational Home with four-tab shell; may accept/decline **Order Placed** requests and review Upcoming Orders when catalog and policy allow; material orders blocked until valid catalog CSV saved per FR-MAT-006 / FR-MAT-008
- Failure condition: User abandons before category selection or selects Rental Vendor instead
- **Flow diagram:** [Common entry fork](#94-common-screens-all-roles) · [Materials Vendor entry path](#materials-vendor-entry-path) · [Materials onboarding](#feature-materials-vendor-onboarding) · [Materials inventory](#feature-materials-vendor-inventory) · [Materials operations](#feature-materials-vendor-operations) · [Materials wallet](#feature-materials-vendor-wallet) · [Materials profile](#feature-materials-vendor-profile) (Section 9.5)
- **Distinction:** Materials Vendor does **not** use Rental Machine Listing, fleet, Manage Team, or operator assignment flows — diverges from Rental Vendor after category selection

#### Journey: Driver/Operator self-registration (Operator/Driver role)

- Start trigger: User selects Operator/Driver on Role Selection and taps Continue
- Steps:
  1. Common entry path steps 2–7 above (through Role Selection), after Splash
  2. **Tell us about yourself?** — profile photo, name, email, TPI certificate; optional **Are you associated with a company?** with Company Id (FR-DRV-002, FR-DRV-001)
    - Checkbox **unchecked** -> **Independent L2B Driver/Operator** — L2B platform operator; receives booking **requests** from L2B (not through a vendor); operator **Accepts or Declines** each opportunity (Home **Booking Orders**, FR-DRV-022; **Quick Booking** takeover, FR-DRV-023) — no vendor or third party pre-assigns jobs
    - Checkbox **checked** + valid **Company Id** -> **Under Vendor** — associated under that vendor; receives jobs **assigned by the vendor** only; **no** Accept/Decline intake on Home
  3. **List all your skills** — one or more Skill details blocks: Select Skills, Capacity, Experience, DL upload per block; Add Skills / Remove (FR-DRV-003); same UI for Under Vendor and Independent
  4. **Skills Successfully Added** dialog -> **Driver/Operator KYC** (FR-DRV-004); Skip defers KYC with orders blocked until complete
  5. **Driver/Operator Profile Verification** — track Profile Details, Your Skills, KYC & Payment Details status (FR-DRV-005)
  6. **Driver/Operator Home Dashboard** — operational landing; Upcoming Order list (FR-DRV-006, FR-DRV-007); **Independent only:** Booking Orders Accept/Decline queue (FR-DRV-022) and Quick Booking takeover (FR-DRV-023)
- Success condition: All required verification sections **Approved** on Profile Verification (FR-DRV-005); operator reaches operational **Home** (FR-DRV-006); eligible for work per affiliation mode (FR-DRV-001, FR-BOOK-001) — Under Vendor receives vendor assignments; Independent may Accept/Decline L2B booking requests
- Failure condition: Invalid Company Id when associated, incomplete profile or skill fields, missing DL per block, incomplete KYC when required, or verification incomplete; user cannot receive bookings
- **Flow diagrams:** [Operator onboarding](#feature-operator-onboarding) · [Affiliation fork](#feature-operator-affiliation-fork) (Section 9.6)

### 6.2 User Stories

Use format:
`As a <role>, I want <goal>, so that <benefit>.`

For each story add:

- Acceptance criteria (Given/When/Then):
- Priority:
- Dependencies:
- Analytics events required:

## 7) Functional Requirements

### FR Requirement Index


| Prefix    | Count  | ID range            | Domain                                                                          |
| --------- | ------ | ------------------- | ------------------------------------------------------------------------------- |
| FR-COMMON | 8      | FR-COMMON-001 – 008 | App entry, language, OTP, role selection                                        |
| FR-REG    | 1      | FR-REG-001          | Vendor registration types                                                       |
| FR-LIST   | 2      | FR-LIST-001 – 002   | Equipment listing limits                                                        |
| FR-DRV    | 23     | FR-DRV-001 – 023    | Driver/Operator onboarding, lifecycle, booking intake, wallet, profile        |
| FR-BOOK   | 1      | FR-BOOK-001         | Booking assignment authority                                                    |
| FR-VENDOR | 36     | FR-VENDOR-001 – 036 | Rental vendor onboarding, bookings, fleet, wallet, team, help                   |
| FR-MAT    | 20     | FR-MAT-001 – 020    | Materials vendor onboarding, home, inventory, orders, wallet, profile, taxation |
| **Total** | **92** |                     |                                                                                 |


For each requirement:

- Requirement ID:
- Description:
- Source (persona/feature/story):
- Priority:
- Validation method:
- Requirement ID: FR-REG-001
- Description: Vendor registration must support two account types (Company vendor, Individual vendor/seller) and require legal document submission/verification.
- Source (persona/feature/story): Vendor onboarding
- Priority: Critical
- Validation method: Registration cannot complete unless required legal documents are submitted and verified.
- Requirement ID: FR-LIST-001
- Description: Company vendor account can create and manage unlimited equipment listings.
- Source (persona/feature/story): Rental vendor listing management
- Priority: High
- Validation method: No system cap applied to equipment listing count for company vendor.
- Requirement ID: FR-LIST-002
- Description: Individual vendor/seller account can create and manage up to 5 equipment listings.
- Source (persona/feature/story): Rental vendor listing management
- Priority: Critical
- Validation method: 6th equipment listing attempt is blocked with a clear limit-reached message.
- Requirement ID: FR-DRV-001
- Description: Driver/Operator affiliation mode is determined on Tell us about yourself (FR-DRV-002): (a) **Under Vendor** — user checks "Are you associated with a company?" and enters a valid Company Id; operator is associated under that registered vendor and receives job assignments **from the vendor** (vendor assigns operator to bookings); operator **cannot** Accept/Decline customer booking requests on Home — (b) **Independent L2B Driver/Operator** — checkbox unchecked; operator is an L2B platform driver/operator who receives booking **opportunities** from L2B through the app (FR-BOOK-001); **no vendor or third party assigns jobs directly** — operator has full authority to **Accept** or **Decline** each request via Home **Booking Orders** (FR-DRV-022) and **Quick Booking** takeover (FR-DRV-023).
- Source (persona/feature/story): Driver/operator onboarding affiliation
- Priority: Critical
- Validation method: Valid Company Id with checkbox checked links operator to matching vendor account; checkbox unchecked creates Independent profile with L2B-direct booking-intake path (Accept/Decline on Home and Quick Booking); invalid Company Id when checked blocks Continue.
- Requirement ID: FR-DRV-002
- Description: First Driver/Operator onboarding screen (Tell us about yourself) must capture profile photo, name, email, and TPI certificate upload; optional vendor association via checkbox with conditional Company Id; Continue blocked until all required fields are valid.
- Source (persona/feature/story): Driver/operator profile and compliance capture
- Priority: Critical
- Validation method: Continue disabled until name, email, profile photo, and TPI document uploaded; when association checkbox checked, Company Id required and validated against vendor platform Company Id; successful Continue records affiliation per FR-DRV-001 and routes to List all your skills (FR-DRV-003).
- Requirement ID: FR-DRV-003
- Description: After Tell us about yourself, Driver/Operator must list one or more machinery skills on List all your skills: per Skill details block — Select Skills, Capacity of machinery, Experience, and DL document upload; Add Skills for additional blocks; Remove for extra blocks when more than one; Continue blocked until every block is valid. Same screen for Under Vendor and Independent L2B Driver/Operator (affiliation already set on FR-DRV-002).
- Source (persona/feature/story): Driver/operator machinery skills and DL capture during onboarding
- Priority: Critical
- Validation method: At least one skill block required; each block must have all dropdowns selected and DL uploaded; Add Skills appends block; Remove deletes block when count > 1; Continue routes to Skills Successfully Added dialog (FR-DRV-004); skills visible to vendor on Team Member Detail after affiliation.
- Requirement ID: FR-DRV-004
- Description: After List all your skills, Driver/Operator must complete KYC to receive booking work (Under Vendor assignments from vendor or Independent assignments from L2B per FR-BOOK-001). Flow: Skills Successfully Added dialog (Congrats; Skip or Complete KYC) then Driver/Operator KYC capture (Aadhar, PAN, bank/payout fields and uploads). Skip defers KYC screen but order reception blocked until KYC completed and verified (same policy pattern as Vendor KYC Skip). Same KYC UI for Under Vendor and Independent.
- Source (persona/feature/story): Driver/operator KYC and order eligibility
- Priority: Critical
- Validation method: Continue on List all your skills opens success dialog; Complete KYC opens KYC form; all mandatory identity and bank fields/uploads required before KYC Continue; Skip allows deferral with orders blocked; submitted KYC routes to Driver/Operator Profile Verification Status (FR-DRV-005); operator not eligible for assignments until all required sections approved per verification policy.
- Requirement ID: FR-DRV-005
- Description: Driver/Operator must have a Profile Verification status screen to track section-wise approval of submitted onboarding data: Profile Details (FR-DRV-002), Your Skills (FR-DRV-003), and KYC & Payment Details (FR-DRV-004). Operator can check whether verification is complete before receiving orders from vendor or L2B.
- Source (persona/feature/story): Driver/operator verification tracking
- Priority: High
- Validation method: After KYC submit (or Skip path when operator later completes KYC), status screen shows each section with Approved, Pending, or Rejected; rejection shows backend reason subtext where applicable; when any required section is Rejected, operator may tap **Contact us to Register** (L2B customer care, FR-COMMON-007) or **Edit** to update rejected onboarding data and resubmit; fully approved required sections unlock order eligibility per FR-BOOK-001; same screen for Under Vendor and Independent.
- Requirement ID: FR-DRV-006
- Description: Driver/Operator Home Dashboard behavior forks by operator affiliation mode. **Under Vendor home:** header with profile photo, greeting, period filter; KPI cards **Total Completed Task** and **Upcoming Booking**; **Upcoming Order** list (vendor-assigned work only); **no** Booking Orders Accept/Decline queue; no **Current Earning** hero. **Independent L2B Driver/Operator home:** includes **Current Earning** hero, KPI cards (**Total Completed Task**, **Incentive**, **Upcoming Booking**, **Earning Projected**), **Upcoming Booking** list with **See all** (accepted/confirmed work), and **Booking Orders** queue with **Accept** / **Decline** per card for incoming L2B **Schedule Booking** requests (FR-DRV-022). In both modes, profile photo opens Profile Menu (FR-DRV-019), and **See all** opens Booking Lifecycle hub (FR-DRV-009).
- Source (persona/feature/story): Driver/operator daily operations dashboard
- Priority: High
- Validation method: Dashboard loads after FR-DRV-005 required sections Approved; time filter scopes KPI trends; work data follows FR-DRV-001 (Under Vendor: vendor-assigned upcoming only; Independent: L2B booking requests on Booking Orders + accepted work on Upcoming Booking). **Under Vendor** home shows two KPI cards + Upcoming Order list and excludes Current Earning/Booking Orders; **Independent** home shows Current Earning hero + four KPI cards + Upcoming Booking + Booking Orders queue with working Accept/Decline (FR-DRV-022). In both, **See all** opens Driver/Operator Booking Lifecycle (FR-DRV-009), **View More Details** opens Upcoming tab expanded context, empty state appears when no assignments, and profile photo opens Driver/Operator Profile Menu (FR-DRV-019).
- Requirement ID: FR-DRV-007
- Description: Driver/Operator app shell uses role-mode bottom-nav variants. **Under Vendor:** **Calendar**, **Home**, **Assigned**, **Notification** (Assigned -> FR-DRV-016). **Independent L2B Driver/Operator:** **Calendar**, **Home**, **Earning**, **Notification** (Earning -> FR-DRV-017/018). Home is default active tab after verification; Notification shows unread badge. Booking Lifecycle (FR-DRV-009) entry remains from Home **See all** (not Assigned/Earning tab).
- Source (persona/feature/story): Driver/operator primary navigation model
- Priority: High
- Validation method: Mode-appropriate four tabs visible and selectable; post-verification login lands on Home tab (FR-DRV-006); Calendar routes to Driver/Operator Schedule (FR-DRV-008); **Under Vendor:** Assigned routes to Driver/Operator Assigned Machine (FR-DRV-016); **Independent:** Earning routes to Earning & Incentive (FR-DRV-017) and Withdraw flow (FR-DRV-018); Booking Lifecycle entry remains Home **See all**; Notification screen spec TBD until design provided.
- Requirement ID: FR-DRV-008
- Description: Driver/Operator Calendar tab must open a **Schedule** screen where operator can view jobs assigned to them by date: month calendar with per-date job **count/status bars** and tap a date to see that day's jobs in a vertical timeline list below. Same UI for Under Vendor and Independent; job data source per FR-DRV-001.
- Source (persona/feature/story): Driver/operator schedule and daily job visibility
- Priority: High
- Validation method: Bottom navigation Calendar -> Schedule screen; month/year navigation works; dates with assignments show colored bar markers reflecting job count (green/orange in current design); tapping a date selects it and loads daily job list; each job card shows equipment, booking period, location, and **status label** (for example Start Task, Active — display only, not tappable); timeline rail and nodes render on the left for the selected day; empty state when no jobs on selected date.
- Requirement ID: FR-DRV-009
- Description: Home > **Upcoming Order** > **See all** must open a Driver/Operator Booking Lifecycle screen with three tabs — **Active**, **Upcoming**, **Completed** — listing bookings **committed to this operator** (Under Vendor: vendor-assigned; Independent: accepted from L2B intake per FR-DRV-022/023). Operator views completed history, starts upcoming tasks, and manages active in-progress jobs. **No Accept/Decline on lifecycle hub** (unlike rental vendor FR-VENDOR-016) — Independent intake is on Home **Booking Orders** (FR-DRV-022) and **Quick Booking** (FR-DRV-023) only. Same lifecycle UI for Under Vendor and Independent.
- Source (persona/feature/story): Driver/operator booking lifecycle tracking
- Priority: High
- Validation method: See all on Home Upcoming Order opens lifecycle hub; tab switch filters bookings correctly; Completed tab shows compact history cards; Upcoming tab supports expandable cards with map, Get Direction, pickup/delivery, **Start Task** (opens FR-DRV-010 + FR-DRV-011 start flow before activation), purpose/soil/site photos; Active tab supports in-progress operations (**Pause** opens FR-DRV-014, **Resume** opens FR-DRV-015, **End Task** opens FR-DRV-012 + FR-DRV-013 end flow before completion, odometer logs) per operator Active Booking spec; Help on Upcoming/Active routes to shared Help and Support (FR-VENDOR-027, FR-DRV-021); entry is **not** via Assigned bottom nav.
- Requirement ID: FR-DRV-010
- Description: When operator taps **Start Task** on an Upcoming assigned booking (FR-DRV-009), app must require odometer **photo capture** and **manual odometer reading** as prerequisites before customer start OTP verification (FR-DRV-011) and task activation. Same for Under Vendor and Independent. Booking does not activate until the full start flow completes successfully.
- Source (persona/feature/story): Driver/operator task start and odometer evidence at job start
- Priority: Critical
- Validation method: Start Task opens **Start the Task** odometer capture flow (not immediate activation); camera shows instruction *Take a photo of the odometer reading before starting.* with dashed-circle viewfinder, shutter, and close (X); post-capture retake (X) or confirm (checkmark); after confirm, bottom sheet *Please provide manual reading.* with **Give Reading** field and **Continue** (disabled until valid reading); **Continue** proceeds to customer start OTP step (FR-DRV-011) — does not activate booking; cancel/close at any step exits without starting task.
- Requirement ID: FR-DRV-011
- Description: After odometer photo and manual reading (FR-DRV-010), Driver/Operator must verify **customer start OTP** before task becomes active. Operator enters OTP received from **customer** (client who booked equipment via customer app). OTP is issued to customer for this booking on customer app; operator collects on-site and verifies in vendor app. Same for Under Vendor and Independent.
- Source (persona/feature/story): Driver/operator customer OTP verification at task start
- Priority: Critical
- Validation method: After manual reading **Continue**, **Enter start OTP** modal appears; copy *Enter the OTP you received from your Client.*; 4 single-digit OTP fields; **Start Task** (primary yellow) enabled when all digits entered; backend validates OTP against booking/customer; invalid/expired OTP blocks activation with feedback; on success, **Start Task Success** dialog shown; **Ok** dismisses to Active Booking (Active tab); **Start Reading** odometer log entry created on OTP verify success with photo + manual value from FR-DRV-010; booking stays Upcoming until OTP verified.
- Requirement ID: FR-DRV-012
- Description: When operator taps **End Task** on an Active assigned booking (FR-DRV-009), app must require odometer **photo capture** and **manual odometer reading** as prerequisites before customer end OTP verification (FR-DRV-013) and task completion. Same for Under Vendor and Independent. Booking does not move to Completed until the full end flow completes successfully.
- Source (persona/feature/story): Driver/operator task end and odometer evidence at job completion
- Priority: Critical
- Validation method: End Task opens **End the Task** odometer capture flow (not immediate completion); camera shows instruction *Take a photo of the odometer reading before ending.* with dashed-circle viewfinder, shutter, and close (X); after capture, viewfinder overlay changes to **solid blue circle** on confirmed frame; post-capture retake (X) or confirm (checkmark); after confirm, bottom sheet *Please provide manual reading.* with **Give Reading** field and **Continue** (primary orange, disabled until valid reading); **Continue** proceeds to customer end OTP step (FR-DRV-013) — does not complete booking; cancel/close at any step exits without completing task; booking stays Active.
- Requirement ID: FR-DRV-013
- Description: After end odometer photo and manual reading (FR-DRV-012), Driver/Operator must verify **customer end OTP** before task completes and booking moves to Completed. Operator enters OTP received from **customer** (client who booked equipment via customer app). End OTP is issued to customer for this booking on customer app; operator collects on-site and verifies in vendor app. Same for Under Vendor and Independent.
- Source (persona/feature/story): Driver/operator customer OTP verification at task completion
- Priority: Critical
- Validation method: After manual reading **Continue**, **Enter end OTP** modal appears; copy *Enter the OTP you received from your Client.*; 4 single-digit OTP fields; **End Task** (primary orange) enabled when all digits entered; backend validates end OTP against booking/customer; invalid/expired OTP blocks completion with feedback; on success, **End Task Success** dialog shown; **Ok** dismisses to **Completed Booking** (Completed tab); **End Reading** odometer log entry created on OTP verify success with photo + manual value from FR-DRV-012; booking stays Active until end OTP verified.
- Requirement ID: FR-DRV-014
- Description: When operator taps **Pause** on an Active in-progress assigned booking (FR-DRV-009), app must require odometer **photo capture**, **manual odometer reading**, and **pause reason** before task enters paused sub-state. Booking remains on Active tab; card shows **Resume** instead of **Pause** only after full pause flow completes. Same for Under Vendor and Independent. No customer OTP on pause.
- Source (persona/feature/story): Driver/operator task pause and odometer evidence during breaks
- Priority: Critical
- Validation method: Pause opens **Pause the Task** odometer capture flow (not immediate pause); camera shows instruction *Take a photo of the odometer reading before pause.* with dashed-circle viewfinder, shutter, and close (X); post-capture retake (X) or confirm (checkmark); after confirm, bottom sheet *Please provide manual reading.* with **Give Reading** field and **Continue** (primary orange, disabled until valid reading); **Continue** proceeds to **Reason why pause** modal — dropdown options **Lunch Break (default)**, **Break Down**, **Shift Ended**, **Other**; when **Break Down** or **Other** selected, required **Please Specify** text field shown; **Pause now** (primary yellow) enabled when reason valid; on success **Pause** odometer log entry created (photo + manual reading + timestamp + reason); cancel/close at any step keeps task in-progress (not paused).
- Requirement ID: FR-DRV-015
- Description: When operator taps **Resume** on a paused Active assigned booking (FR-DRV-009), app must require odometer **photo capture** and **manual odometer reading** before task returns to in-progress sub-state. Card shows **Pause** again after successful resume. Same for Under Vendor and Independent. No reason selection or customer OTP on resume.
- Source (persona/feature/story): Driver/operator task resume and odometer evidence when returning to work
- Priority: Critical
- Validation method: Resume opens **Resume the Task** odometer capture flow (not immediate resume); camera shows instruction *Take a photo of the odometer reading before resuming.* with dashed-circle viewfinder, shutter, and close (X); post-capture retake (X) or confirm (checkmark); after confirm, bottom sheet *Please provide manual reading.* with **Give Reading** field and **Continue** (primary orange, disabled until valid reading); **Continue** completes resume (no reason or OTP step); on success **Resume** odometer log entry created (photo + manual reading + timestamp); cancel/close at any step keeps task paused.
- Requirement ID: FR-DRV-016
- Description: **Assigned** bottom navigation tab (**Under Vendor mode**) must open a read-only **Assigned Machine** screen listing fleet machines currently assigned to this operator. Each card shows machine identity, assignment priority slot (where applicable), machine type, capacity, and operator DL number for that assignment. **Not** the Booking Lifecycle hub (FR-DRV-009).
- Source (persona/feature/story): Driver/operator fleet assignment visibility
- Priority: High
- Validation method: Under Vendor bottom navigation **Assigned** -> **Assigned Machine** screen; header title **Assigned Machine**; scrollable list of white rounded machine cards; per card shows contact/ID line (for example 9898998900), green priority label when slot applies — **(Primary)**, **(Secondary)**, or **(Tertiary)** — plus machine type (for example Excavator), **Capacity** row (for example 10 Tones, 20 Tones, 40 Tones), **DL No** row (for example 0420110145678); list reflects current fleet operator assignments from linked vendor Manage Team / Fleet (FR-VENDOR-021, FR-VENDOR-034); empty state when no machines assigned; read-only (no edit on this screen); back returns to prior tab context.
- Requirement ID: FR-DRV-017
- Description: Driver/Operator must have an **Earning & Incentive** wallet hub to view wallet balance, incentive amount and progress, performance stats (Order, Sale), incentive guidance, and recent withdrawal history. Wallet actions are **Withdraw only** — operator must **not** have **Add Money** or **Transfer Money** (unlike rental vendor FR-VENDOR-020). **Independent L2B Driver/Operator** enters this module from bottom-nav **Earning** tab (FR-DRV-007). **Under Vendor** entry path remains a UI gap (Profile Menu currently omits wallet row); see open item in Section 13.
- Source (persona/feature/story): Driver/operator earnings and wallet visibility
- Priority: High
- Validation method: Operator opens **Earning & Incentive** screen; header **Earning & Incentive** with Help; orange gradient **Wallet Balance** card (for example ₹ 6,00,000) and **Incentive** card (for example ₹ 1,000); incentive progress campaign (for example Grab ₹100 extra! Just finish 10 orders) with progress bar (for example 9/10); **single wallet action — Withdraw only** (no Add Money, no Transfer); Order stat (for example 1223 (1090 hrs) with period trend) and Sale stat (for example ₹ 1,00,000 with trend); **How to Earn Incentive?** guidance section; **Recent Withdrawals** list with **See all**; Withdraw action opens Driver/Operator Withdraw Money (FR-DRV-018); Independent entry via bottom-nav Earning, Under Vendor entry remains TBD pending UI.
- Requirement ID: FR-DRV-018
- Description: Driver/Operator **Withdraw Money** flow must let operator withdraw funds from L2B wallet to payout destination (bank from FR-DRV-004 KYC) via amount entry and confirmation. No Add Money or Transfer on operator role. Same for Under Vendor and Independent.
- Source (persona/feature/story): Driver/operator wallet payout
- Priority: High
- Validation method: Withdraw on Earning & Incentive opens **Withdraw Money** screen; context note (for example L2B wallet can be used for all your orders and operators salaries); **Enter Amount (in ₹)** field; quick amount chips (for example ₹500, ₹1000, ₹2000, ₹5000); Note/information section; primary **Withdraw Money** CTA; Help action; valid positive amount required; amount must not exceed available wallet balance; successful withdrawal decreases balance and appears in Recent Withdrawals; failed withdrawal keeps balance unchanged.
- Requirement ID: FR-DRV-019
- Description: Driver/Operator Home profile photo tap must open a left **Profile Menu** navigation drawer with operator identity header, account and settings menu rows, and Log Out footer with confirmation — parallel to rental vendor FR-VENDOR-028. Operator menu per design: Account, KYC, Your Skills, Help, Language, Refer & Earn, FAQ, Terms & Services, Policies, Settings — **no** Your machines, **no** Manage team. Same drawer shell for Under Vendor and Independent. Help, FAQ, Policies, Terms & Services, and Refer & Earn use **shared rental vendor screens** (FR-DRV-021).
- Source (persona/feature/story): Driver/operator profile and account navigation hub
- Priority: High
- Validation method: Tapping profile photo on Home opens drawer with identity header (photo, display name, **L2B Id** badge for example 10298 L2B Id); menu rows show icon, label, and right chevron; rows navigate to documented destinations; **Help** opens shared Help and Support hub (FR-VENDOR-027) with Raise Ticket, Call Support, Live Chat, and Ticket History sub-channels; **FAQ**, **Policies**, **Terms & Services**, and **Refer & Earn** open shared rental vendor screens (FR-VENDOR-031, FR-VENDOR-032, FR-VENDOR-033); Log Out opens confirmation dialog; confirmed logout clears session and returns to pre-login flow; drawer dismisses via back or outside tap; **Earning & Incentive** (FR-DRV-017) **not** in current Profile Menu design — entry path incomplete per UI design gap.
- Requirement ID: FR-DRV-020
- Description: Driver/Operator **Account** screen must display and allow updates to profile info (name, phone, profile photo) and **Company info** section (company name, email) accessible from Profile Menu -> Account — layout per design. Same screen shell for Under Vendor and Independent; Company info field rules per affiliation fork TBD (Section 13).
- Source (persona/feature/story): Driver/operator account and profile management
- Priority: High
- Validation method: Profile Menu -> Account opens screen with centered profile photo and camera overlay; **Profile Info** section with Name and Phone and green **Edit**; **Company info** section with company name and email and green **Update**; Edit/Update enable respective field changes; back returns to prior context.
- Requirement ID: FR-DRV-021
- Description: Driver/Operator (Under Vendor and Independent) must use **rental vendor shared screens** for FAQ, Policies, Terms & Services, Refer & Earn, and Help and Support (including Raise Support Ticket, Ticket History, Live Chat, and Call Support) accessible from Profile Menu (FR-DRV-019) and Help actions on operational screens. Same UI and flow as rental vendor — no operator-specific layouts. Tickets, referral codes, and support context are scoped to the **authenticated operator account** (parallel to vendor-scoped tickets in FR-VENDOR-027).
- Source (persona/feature/story): Driver/operator shared help, legal, and growth modules with rental vendor
- Priority: High
- Validation method: Profile Menu rows and Help hub routes match vendor screen names and flows (FR-VENDOR-027, FR-VENDOR-031, FR-VENDOR-032, FR-VENDOR-033); Raise Ticket requires concern + order ID + description; Ticket History shows operator-scoped tickets; Refer & Earn shows copy + Refer now; FAQ/Policies/Terms are read-only; operational screen Help actions open same FR-VENDOR-027 hub.
- Requirement ID: FR-DRV-022
- Description: **Independent L2B Driver/Operator only** (not Under Vendor): **Schedule Booking** opportunities from L2B must appear on Home Dashboard under **Booking Orders**. Operator is **not assigned by anyone** — they have sole authority to **Accept** or **Decline** each request. Accept confirms operator for the job and moves booking to **Upcoming Booking** / lifecycle (FR-DRV-009); Decline must open mandatory decline-reason capture (same pattern as FR-VENDOR-026). Under Vendor operators **must not** see Home Booking Orders intake.
- Source (persona/feature/story): Independent operator scheduled booking intake
- Priority: Critical
- Validation method: Non-quick L2B booking requests list under Independent Home > Booking Orders with request details and Accept/Decline controls; Accept removes card from queue and surfaces booking on Upcoming Booking; Decline cannot complete without valid decline reason; Under Vendor Home has no Booking Orders section.
- Requirement ID: FR-DRV-023
- Description: **Independent L2B Driver/Operator only** (not Under Vendor): **Quick Booking** requests from L2B must **interrupt current app context** and take over the screen from any active module (parallel to FR-VENDOR-012). Screen shows booking request details with **Accept** and **Decline** only — **no** Assign Machine bottom sheet (operator accepts job for self; unlike rental vendor FR-VENDOR-013/014). Decline uses mandatory reason capture (FR-VENDOR-026). Accept confirms operator and routes accepted work to Upcoming/lifecycle per policy. Under Vendor operators **must not** receive operator Quick Booking takeover.
- Source (persona/feature/story): Independent operator urgent booking intake
- Priority: Critical
- Validation method: On Independent operator Quick Booking arrival, full-screen Quick Booking appears as foreground takeover from any in-app screen; Accept does **not** open Assign Machine sheet; Decline opens reason dialog; successful Accept adds booking to operator upcoming work; Under Vendor never receives this takeover flow.
- Requirement ID: FR-BOOK-001
- Description: Booking demand is generated from customer app requests; how work reaches the operator depends on Driver/Operator affiliation mode. Operator must complete Driver/Operator KYC (FR-DRV-004) before eligible regardless of mode. **Under Vendor:** vendor assigns committed jobs to operator — no operator Accept/Decline intake. **Independent L2B Driver/Operator:** L2B routes booking **requests** to eligible operators; operator **Accepts or Declines** via Home Booking Orders (FR-DRV-022) and Quick Booking takeover (FR-DRV-023) — job is not pre-assigned until operator Accepts.
- Source (persona/feature/story): Driver/operator booking lifecycle
- Priority: Critical
- Validation method: Every operator booking has a traceable customer-origin request and valid commitment path (Under Vendor -> vendor assigns to operator; Independent -> operator Accepts L2B request via FR-DRV-022 or FR-DRV-023); intake blocked until FR-DRV-004 KYC submitted and FR-DRV-005 required sections Approved; committed upcoming work surfaces on Driver/Operator Home **Upcoming Order** / **Upcoming Booking** (FR-DRV-006) and full lifecycle via Home **See all** (FR-DRV-009); at task start operator verifies **customer start OTP** (FR-DRV-011) and at task end **customer end OTP** (FR-DRV-013), both issued via customer app for that booking.
- Requirement ID: FR-COMMON-001
- Description: On first app launch, user must select one language before entering role-specific onboarding/flows.
- Source (persona/feature/story): Common entry experience for all users
- Priority: Critical
- Validation method: User cannot continue until one language is selected; selection is saved and applied across app UI.
- Requirement ID: FR-COMMON-002
- Description: After language selection, user is shown informational onboarding pages common to all roles with Next/Get Started progression and optional skip.
- Source (persona/feature/story): Common onboarding walkthrough for all users
- Priority: High
- Validation method: User can move through onboarding pages using Next and complete using Get Started, or skip using Skip action.
- Requirement ID: FR-COMMON-003
- Description: Common onboarding includes a customer redirect CTA ("Are you Customer?"). Tapping it redirects user to Play Store customer app listing.
- Source (persona/feature/story): Cross-app customer routing
- Priority: High
- Validation method: CTA opens customer app Play Store destination; vendor app onboarding state remains intact if user returns.
- Requirement ID: FR-COMMON-004
- Description: All users must sign up using mobile number with mandatory terms/privacy consent before OTP request.
- Source (persona/feature/story): Common authentication entry for all users
- Priority: Critical
- Validation method: Get OTP is enabled only when a valid mobile number is entered and terms/privacy consent is accepted.
- Requirement ID: FR-COMMON-005
- Description: OTP verification is mandatory for all users before entering role-specific onboarding.
- Source (persona/feature/story): Common authentication verification for all users
- Priority: Critical
- Validation method: Continue action is enabled only after valid OTP entry; edit number and resend OTP flows are available.
- Requirement ID: FR-COMMON-006
- Description: After successful OTP verification, app must show a post-auth choice dialog with two paths: "Register Yourself" and "Contact us to Register".
- Source (persona/feature/story): Common post-auth onboarding decision
- Priority: High
- Validation method: Both actions are visible and selectable; each action routes to the correct next flow.
- Requirement ID: FR-COMMON-007
- Description: "Contact us to Register" must connect user to L2B customer care for assisted registration.
- Source (persona/feature/story): Assisted onboarding support flow
- Priority: High
- Validation method: Contact flow opens successfully and is traceable as support-assisted registration request.
- Requirement ID: FR-COMMON-008
- Description: After choosing self-registration ("Register Yourself"), all users must select one primary role on Role Selection: Vendor/Owner or Operator/Driver.
- Source (persona/feature/story): Common role selection gateway — fork before role-specific onboarding
- Priority: Critical
- Validation method: Continue action is enabled only after one role card is selected; Vendor/Owner routes to vendor onboarding; Operator/Driver routes to Driver/Operator Tell us about yourself (FR-DRV-002).
- Requirement ID: FR-VENDOR-001
- Description: After selecting Vendor/Owner role, vendor must choose exactly one business category: Materials Vendor or Rental Vendor.
- Source (persona/feature/story): Vendor onboarding category selection
- Priority: Critical
- Validation method: Continue action is enabled only after selecting one category; category-specific description panel updates for selected option (Materials or Rental); selection routes user to category-specific vendor onboarding flow — Materials Vendor to **Materials Vendor Tell Us About Yourself** (FR-MAT-001); Rental Vendor to Rental Vendor Shared Onboarding Path (Vendor Basic Information).
- Requirement ID: FR-MAT-001
- Description: After selecting **Materials Vendor** on Vendor Category Selection, vendor must complete **Materials Vendor Tell Us About Yourself** with profile photo, name, email, and **Type of company** (Sole Proprietorship, LLP, Pvt. Ltd, Others). Continue blocked until all required fields are valid. Does **not** use Rental Vendor Basic Information or machine listing flows.
- Source (persona/feature/story): Materials vendor onboarding profile capture
- Priority: Critical
- Validation method: Continue disabled until profile photo, name, email, and type of company are provided; successful Continue routes to Materials Vendor KYC (FR-MAT-003).
- Requirement ID: FR-MAT-002
- Description: Materials vendor profile photo capture sub-screen must open from Materials Tell Us About Yourself profile photo tap with circular face guide, shutter, cancel, and confirm; confirmed photo populates form.
- Source (persona/feature/story): Materials vendor profile photo capture
- Priority: High
- Validation method: Capture flow matches design; confirm attaches photo to Materials Tell Us About Yourself; cancel dismisses without saving.
- Requirement ID: FR-MAT-003
- Description: Materials Vendor must complete **Materials Vendor KYC** after Tell Us About Yourself with Aadhar number and card upload, PAN number and card upload, Company GST number, and **Bank Account Details** (bank name, branch, IFSC, mobile linked to bank, cancelled cheque upload, UPI field). Uploads JPG/PDF upto 6mb. After Tell Us About Yourself **Continue**, a **Complete KYC / Skip** prompt dialog is shown (parallel to Rental Vendor and Driver/Operator KYC Skip policy). **Skip** defers KYC capture and routes to Profile Verification with KYC & Payment Details **Pending** and instructional note; **Complete KYC** opens the KYC form. **Skip** is also available on the KYC screen top bar. Order reception remains blocked until KYC is completed and verified **and** catalog CSV is imported (FR-MAT-006). Successful KYC **Continue** routes to **Materials Vendor Profile Verification Status** (FR-MAT-005).
- Source (persona/feature/story): Materials vendor KYC and payout setup
- Priority: Critical
- Validation method: Tell Us Continue opens Skip/Complete KYC dialog; Skip routes to Profile Verification with pending KYC note; Complete KYC opens form; KYC Skip on form routes to Profile Verification with skipped state; Continue disabled until all mandatory fields and uploads complete when user completes KYC; successful submit stores KYC and routes to Materials Profile Verification; material orders blocked until CSV catalog imported per FR-MAT-006 (Explore App allowed without orders); order intake blocked until KYC complete per policy.
- Requirement ID: FR-MAT-004
- Description: Materials Vendor KYC UPI / linked-payment field must show inline validation feedback (green checkmark when valid, red warning when invalid) and block Continue until UPI validation passes.
- Source (persona/feature/story): Materials vendor UPI validation on KYC
- Priority: High
- Validation method: Invalid UPI shows error icon and keeps Continue disabled; valid UPI (for example Samadhan@okicici) shows success icon and allows Continue when all other mandatory fields complete.
- Requirement ID: FR-MAT-005
- Description: Materials Vendor must have **Profile Verification Status** screen after KYC submit showing section-wise approval for **Profile Details** (from FR-MAT-001) and **KYC & Payment Details** (from FR-MAT-003). Status labels: Approved, Pending, Rejected. Instructional copy on verification timeline. **No Your Machine section** (unlike rental). **Continue** opens Get started instantly dialog (FR-MAT-006). Design allows Continue while sections may still be Pending — vendor may proceed to explore app per dialog policy.
- Source (persona/feature/story): Materials vendor verification tracking
- Priority: Critical
- Validation method: Screen shows both sections with correct status colors; Continue opens Get started instantly dialog; does not show Your Machine row.
- Requirement ID: FR-MAT-006
- Description: **Get started instantly!** modal after Profile Verification Continue must offer **Explore App** (routes to Materials Vendor Home per FR-MAT-007) and **Import CSV** (routes to **Materials Vendor Inventory** per FR-MAT-008). Copy: vendor may explore app first but **will not receive material orders** until CSV file is added; may upload later in Profile.
- Source (persona/feature/story): Materials vendor post-verification catalog and app entry
- Priority: Critical
- Validation method: Dialog displays title, body copy, Explore App and Import CSV actions; Explore App navigates to Materials Vendor Home Dashboard; Import CSV navigates to Materials Vendor Inventory screen.
- Requirement ID: FR-MAT-007
- Description: **Materials Vendor Home Dashboard** is the operational landing screen after Explore App (and default **Home** bottom-nav tab per FR-MAT-009). Must show: header with profile photo, time-based greeting (for example Good Morning!), **Monthly** period filter dropdown, notification bell with badge; **Current Earning** orange gradient hero with amount, mini trend graph, SLA metric, and period change; 2×2 KPI grid (**Upcoming Orders**, **Earning Orders**, **Completed Orders**, **Disputes Orders**) each with info icon and month-over-month trend; **Upcoming Orders** horizontal section with Confirmed cards (FR-MAT-011); main **Order Placed** queue with Accept/Decline and expandable details (FR-MAT-010). Profile photo tap opens **Materials Vendor Profile Menu** (FR-MAT-017). Materials flow has **no vendor-managed Driver/Operator roster**; pickup/delivery execution is handled by integrated third-party logistics partner.
- Source (persona/feature/story): Materials vendor daily operations dashboard
- Priority: High
- Validation method: Home loads all widgets with live or placeholder data; Monthly filter scopes metrics; profile photo opens Materials Vendor Profile Menu (FR-MAT-017); notification bell, KPI cards, Upcoming Orders carousel, and Order Placed list match design; **See all** on Upcoming Orders opens Materials Vendor Order Lifecycle (FR-MAT-012); bottom navigation visible with Home active (FR-MAT-009).
- Requirement ID: FR-MAT-008
- Description: **Materials Vendor Inventory** (FR-MAT-006 dialog **Import CSV**, **Profile Menu → Your Inventory** FR-MAT-017, or bottom-nav **Inventory** FR-MAT-009) is a **single screen** with two states. **Pre-import (empty catalog):** header **Inventory** + back; **Import CSV** card (light gray, collapsible chevron) with instructional copy; when expanded — **Import CSV** button, accepts **.csv**, **.txt**, **.xls**, **Download a sample CSV**; **Save changes** footer (enabled only when valid file loaded); no material list. **Post-import (catalog loaded):** same **Import CSV** section (expand/collapse); **Search Item..** with magnifying glass; **filter** icon (**behavior TBD**); scrollable **inventory item cards** — thumbnail, product name, spec line, **quantity** control (orange `-` / count / `+`); **swipe left** reveals red **Delete** (trash + label); footer **Save changes** or **Delete Inventory** when delete interaction active. Delete supports two scopes: **single item** (swipe-left card Delete) and **all inventory** (bottom **Delete Inventory**), and both open a confirmation dialog: *Are you sure you want to delete the inventory permanently?* with **Cancel** and **Delete**. **Save changes** persists catalog (import + quantity edits); **first successful save** after onboarding import routes to **Home** (FR-MAT-007); return-visit save navigation **TBD**. Invalid CSV blocks save with feedback. Orders blocked until catalog saved (FR-MAT-006). No per-item detail page; no manual add-item outside CSV (**out of scope**).
- Source (persona/feature/story): Materials vendor product catalog import and catalog management
- Priority: Critical
- Validation method: All entry paths open Inventory; empty state shows import card only; valid import renders item list; Search filters list per policy; +/- updates staged quantity; swipe reveals Delete; both swipe-delete (single item) and **Delete Inventory** (all items) open confirmation dialog with **Cancel** and **Delete**; cancel preserves current list; confirm deletes target scope; Save blocked until valid file on first import; extensions .csv/.txt/.xls; sample CSV downloads; first save stores catalog and navigates Home; re-import and return-visit Save behavior per Section 13 where TBD.
- Requirement ID: FR-MAT-009
- Description: Materials Vendor operational app shell must provide exactly four bottom navigation tabs: **Orders**, **Home**, **Earning**, and **Inventory**. Post–Explore App and post–catalog Save changes land on **Home** tab active. **Inventory** tab routes to **Materials Vendor Inventory** (FR-MAT-008). **Earning** tab routes to **Materials Vendor Earning** (FR-MAT-015). **Orders** tab screen **TBD**.
- Source (persona/feature/story): Materials vendor primary navigation model
- Priority: High
- Validation method: Bottom navigation visible on Materials operational screens with exactly four tabs; Home default after Explore App; Inventory tab opens Inventory screen; Earning tab opens Earning screen (FR-MAT-015); Orders tab TBD until designed.
- Requirement ID: FR-MAT-015
- Description: **Materials Vendor Earning** screen (bottom-nav **Earning** tab) must show header **Earning** with back, **Download Report** (green, download icon), and yellow-to-white gradient summary: **Wallet Balance** (for example ₹ 6,000) and highlighted **Net Revenue** (for example ₹ 1,00,000). **2×2 financial metrics:** **Gross Revenue**, **Deduction**, **Taxation**, **Penalties** each with amount and period trend (for example +14% / -12% Last Months). **Unlock Health Vendor Status** card with progress message (for example Complete 3 more orders…), segmented progress bar with fraction (for example 9/10) and percentage (for example 48%). **Withdraw-only** wallet action — single **Withdraw** square button (no **Add Money**, no **Transfer Money**, unlike rental FR-VENDOR-020). **Recent Withdrawals** list with **See all**; each row shows payout destination label (for example HDFC Bank), date/time, amount, and credit/debit status icon. **Withdraw** opens **Materials Vendor Withdraw Money** (FR-MAT-016). **Download Report** opens **Select Date & time** bottom sheet: **Start date** and **End date** fields, month/year calendar picker (day selection with orange highlight), calendar **Cancel** / **OK**, and footer **Cancel** + **Download**; generated report includes earnings/financial data **within the selected date range** (inclusive per policy).
- Source (persona/feature/story): Materials vendor wallet and earnings visibility
- Priority: High
- Validation method: Earning tab shows all summary widgets and metrics from design; Download Report opens date-range modal; valid Start/End dates required; **Download** exports report scoped to selected range; modal Cancel dismisses without export; Withdraw is sole fund action; Withdraw opens FR-MAT-016; Recent Withdrawals preview renders; See all opens full history per policy (**TBD**); no Add/Transfer actions exposed.
- Requirement ID: FR-MAT-016
- Description: **Materials Vendor Withdraw Money** flow (from Earning **Withdraw**) must let vendor withdraw funds from L2B wallet to payout destination (KYC bank from FR-MAT-004) via amount entry and confirmation. Header **Withdraw Money** with back and **Help**; context note (for example *L2B wallet can be used for your material orders and business payouts.*); **Enter Amount (in ₹)** field; quick amount chips (for example ₹500, ₹1000, ₹2000, ₹5000); **Note** information section; primary **Withdraw Money** CTA (orange). Valid positive amount required; amount must not exceed available wallet balance. Successful withdrawal decreases balance and appears in **Recent Withdrawals** on Earning (FR-MAT-015). No Add Money or Transfer on materials vendor role.
- Source (persona/feature/story): Materials vendor wallet payout
- Priority: High
- Validation method: Withdraw on Earning opens Withdraw Money screen; Help routes to Help and Support (**TBD**); chips populate amount; CTA validates balance; success updates wallet and withdrawal list; failure keeps balance unchanged.
- Requirement ID: FR-MAT-017
- Description: **Materials Vendor Profile Menu** is a left navigation drawer opened from Home (and other operational screens with profile photo) header profile photo tap. Identity header: circular photo, display name, **Vendor Id** badge pill (for example 10298 Vendor Id). Menu rows (icon, label, chevron): **Account** → FR-MAT-018; **KYC** → **Materials Vendor KYC (View)** (FR-MAT-019); **Your Inventory** → **Materials Vendor Inventory** (FR-MAT-008); **Taxation** → **Materials Vendor Taxation** (FR-MAT-020); **Help** → shared Help and Support (FR-VENDOR-027); **Language**; **Refer & Earn** (FR-VENDOR-033); **FAQ**, **Terms & Services**, **Policies**, **Settings** (shared rental screens FR-VENDOR-031/032, scoped to authenticated materials vendor). Footer **Log Out** with confirmation. **No** Your machines, Manage team, or Your Skills rows (rental-only). Log out clears session to pre-login flow.
- Source (persona/feature/story): Materials vendor account hub and navigation
- Priority: High
- Validation method: Profile photo opens drawer with Vendor Id badge and all menu rows; Account opens FR-MAT-018; KYC opens FR-MAT-019; Your Inventory opens FR-MAT-008; Taxation opens FR-MAT-020; shared rows open same flows as rental vendor with materials account scope; Log Out confirmation works; drawer dismisses on back/outside tap.

- Requirement ID: FR-MAT-020
- Description: **Materials Vendor Taxation** screen (Profile Menu → **Taxation**) must show header **Taxation** with back; informational cards for **GST Monthly Reports** (auto MTR/STR on 5th of month — **Download Report**), **GST On Demand Report** (request any duration within last **45 days** — **Request Report**), and **GST On Demand Report (Ready-to-File)** (auto monthly/quarterly — **Download Report**); **Document Name** | **Reports** history table with document title, date range (for example 1/02/26 - 18/02/26), and row action **Download Report** (green) or status **Request Pending** (orange). **Download Report** and **Request Report** open **Select Date & time** bottom sheet: **Start date**, **End date**, month/year calendar, calendar **Cancel**/**OK**, footer **Cancel** + primary CTA (**Request Report** or **Download Report** per initiating action); exported GST report contains data **within selected date range** (inclusive). Earning KPI **Taxation** metric (FR-MAT-015) is display-only on Earning screen unless product links deep-link **TBD**.
- Source (persona/feature/story): Materials vendor GST/tax reporting from Profile Menu
- Priority: High
- Validation method: Profile Menu → Taxation shows all cards and history table; Download/Request Report opens date-range modal; valid Start/End required; primary CTA exports or requests report for range; Request Pending rows cannot download until ready; 45-day on-demand policy enforced per backend.
- Requirement ID: FR-MAT-019
- Description: **Materials Vendor KYC (View)** is a read-only operational screen opened from Profile Menu → **KYC**. Header **KYC** with back. **Kyc details** card: label-value rows — **Document type** (for example Company PAN card), **Document number** (for example KPA57GP38), **GST number** (for example #PMNMPB121212). **Bank details** card: **Bank Name**, **Account no.** (masked, for example ********9294), **IFSC Code**, **Branch Address**, **Mobile Linked to Bank** (masked, for example *******09), **UPI Id** (for example Samadhan@okicici). All fields read-only; no Edit/Update/Save. Values reflect vendor's **Materials Vendor KYC** onboarding submission (FR-MAT-003/004). Distinct from onboarding capture screen and Profile Verification status screen (FR-MAT-005). Parallel rental FR-VENDOR-030.
- Source (persona/feature/story): Materials vendor compliance and payout review
- Priority: High
- Validation method: Profile Menu → KYC opens view with both cards populated from submitted KYC; sensitive bank fields masked; back returns to prior context; fields not editable.
- Requirement ID: FR-MAT-018
- Description: **Materials Vendor Account** screen (Profile Menu → **Account**) must show header **Account** with back; centered profile photo with camera overlay; **Profile Info** section with green **Edit** — Name, Phone (for example Adesh malegaon, +91 9292929292); **Company info** section with green **Update** — company name, email (for example Vedapixel Tech Solutions Pvt Ltd., [Shruti@vedapixel.com](mailto:Shruti@vedapixel.com)). Fields in rounded bordered inputs; Edit/Update enable changes per policy. Aligns with materials Tell Us About Yourself / company fields (FR-MAT-001).
- Source (persona/feature/story): Materials vendor profile and business contact management
- Priority: High
- Validation method: Account screen matches design; Edit updates profile fields; Update updates company fields; photo change via camera overlay; back returns to prior context.

- Requirement ID: FR-MAT-010
- Description: Materials Vendor Home must show **Order Placed** request cards in the main orders queue. Each card displays order status and item count (for example Order Placed · 10 items), **Amount**, **Picked up scheduled** date, material icon strip, pickup/delivery location, **Decline** and **Accept** actions, and **View More Details** toggle. Expanded state lists line items (product name, units/quantity) and **Bill Summary** (Materials Base Total, Platform Fee, Adjusted GST, Total Bill). Decline must use mandatory reason capture (**TBD**, parallel FR-VENDOR-026). Delivery is fulfilled by third-party logistics partner flow (for example Shadowfax), not a vendor-managed Driver/Operator.
- Source (persona/feature/story): Materials vendor order intake on Home
- Priority: Critical
- Validation method: Order Placed cards render required fields; Decline and Accept available on pending cards; View More Details expands/collapses line items and bill summary; Accept records acceptance per policy; Decline opens reason dialog when specified.
- Requirement ID: FR-MAT-011
- Description: Materials Vendor Home **Upcoming Orders** section must show horizontal scroll of **Confirmed** order cards with item count, **Picked up scheduled** date, and material icon strip; section header includes green **See all** link opening **Materials Vendor Order Lifecycle** screen (FR-MAT-012). Carousel is preview only; full list on See all.
- Source (persona/feature/story): Materials vendor confirmed-order preview on Home
- Priority: High
- Validation method: Upcoming Orders section visible with at least one Confirmed card when data exists; See all present; horizontal scroll works; See all opens Materials Vendor Order Lifecycle screen (FR-MAT-012).
- Requirement ID: FR-MAT-012
- Description: **Materials Vendor Order Lifecycle** screen (from Home > Upcoming Orders > **See all**) must show header with back, **tab-dependent title** (**Upcoming Order** | **Active Order** | **Completed Order**), and **Help**; pill tabs **Upcoming**, **Active**, **Completed** filtering order list. **Upcoming** tab: **Confirmed · N items**, **Enter OTP** for **customer-issued start OTP** (FR-MAT-013), **Picked up scheduled**, material thumbnails, **Booking for**, **Get Direction**, E-way bill footnote, **View More Details** / **View Less Details**. **Active** tab: **Picked Up · N items** or **Arrived at location · N items**, **Enter OTP** for **customer-issued end OTP**, EST arrival or Amount/payment line, same location/expand patterns. **Completed** tab: **Completed · N items**, **Amount · Online Mode** ₹, material thumbnails with overflow; optional **Disputed : Open**; **tap card** opens **Materials Vendor Completed Order Detail** (FR-MAT-014). No Accept/Decline (FR-MAT-010 on Home only). No materials-side Driver/Operator execution flow; fulfillment status reflects third-party delivery partner progression.
- Source (persona/feature/story): Materials vendor order lifecycle list
- Priority: High
- Validation method: See all opens screen; tab switch filters orders and updates header title; Upcoming, Active, and Completed tab cards match design; Completed card tap opens detail (FR-MAT-014); Enter OTP routes to start vs end OTP per tab (FR-MAT-013).
- Requirement ID: FR-MAT-013
- Description: Materials vendor order **start OTP** and **end OTP** are both **issued to the customer** via the **customer app** for the booking; vendor collects OTP from customer and verifies in vendor app — vendor never generates OTP locally. **Start OTP:** Upcoming tab **Enter OTP** verifies customer start OTP before order moves to Active (start OTP modal UI **TBD**). **End OTP:** Active tab **Enter OTP** opens modal **Enter order completion OTP** with single **Enter OTP** field and **Continue** (orange); verifies customer end OTP; on success order appears on **Completed** tab (FR-MAT-012) where vendor may open **Completed Order Detail** (FR-MAT-014). Delivery execution is by integrated third-party partner (for example Shadowfax), not a vendor-affiliated Driver/Operator. Invalid or expired OTP blocks progression with corrective feedback.
- Source (persona/feature/story): Materials vendor customer OTP verification at pickup and completion
- Priority: Critical
- Validation method: Upcoming Enter OTP validates customer start OTP against booking; success moves order to Active; Active Enter OTP opens completion modal; Continue validates customer end OTP; success adds order to Completed list; invalid OTP blocked; vendor app does not issue OTPs.
- Requirement ID: FR-MAT-014
- Description: **Materials Vendor Completed Order Detail** is a dedicated read-only page opened by tapping a card on the **Completed** tab of Order Lifecycle. Must show header **Order #** {id} (for example Order #PMNMPB121212), Help; **Order details** section with all material line items (product name, units/qty); **Booking for** address with **Get Direction**; **Bill Summary** with **Download Invoice**, Total bill, Booking paid amount, Extend time amount, CGST Tax, SGST Tax, **Total amount**; **How was your experience?** with star rating and customer review text. No OTP, Accept/Decline, or odometer sections (unlike rental FR-VENDOR-018).
- Source (persona/feature/story): Materials vendor completed order audit and payment review
- Priority: High
- Validation method: Tap Completed tab card opens detail with all sections from design; Download Invoice and Get Direction work; dispute label visible on list card when applicable; back returns to Completed list; experience section read-only.
- Requirement ID: FR-VENDOR-002
- Description: Vendor must provide basic profile information, declare whether they register as a company via "Is this a company?" dropdown (Yes = company, No = individual), provide machine count, and select company type when company path is chosen.
- Source (persona/feature/story): Vendor onboarding identity declaration
- Priority: Critical
- Validation method: Continue action is enabled only after required profile details are entered, company dropdown selection is made, machine count follows type policy (Company: no cap, Individual: max 5), and company type is selected when "Yes, it's a company" is chosen.
- Requirement ID: FR-VENDOR-003
- Description: For Rental Vendor flow, vendor must list each machine intended for rent and provide required per-machine details and compliance documents.
- Source (persona/feature/story): Rental vendor machine listing onboarding
- Priority: Critical
- Validation method: Continue action is enabled only when each required machine entry includes mandatory details and required documents.
- Requirement ID: FR-VENDOR-004
- Description: After rental machine listing, vendor must declare whether they can personally operate/drive equipment by choosing either "Yes, I have the skill" or "No, I don't have the skill".
- Source (persona/feature/story): Rental vendor self-operator eligibility declaration
- Priority: High
- Validation method: One option must be selected before proceeding; selected path controls operator-assignment workflow for vendor-owned machines.
- Requirement ID: FR-VENDOR-005
- Description: Rental vendor (Company or Individual) must complete KYC to become order-eligible; skip is allowed but order reception remains blocked until KYC completion.
- Source (persona/feature/story): Rental vendor KYC compliance gating (common for Company and Individual)
- Priority: Critical
- Validation method: Vendor can proceed without KYC, but system blocks incoming order assignment/receipt until KYC status is completed and verified.
- Requirement ID: FR-VENDOR-006
- Description: If rental vendor chooses "Complete KYC now", vendor must submit required identity, tax, and bank-settlement details with mandatory document uploads (field set depends on Company vs Individual registration type).
- Source (persona/feature/story): Rental vendor KYC form completion (common flow; type-specific fields)
- Priority: Critical
- Validation method: Continue action is enabled only when all mandatory KYC and bank fields for the vendor's registration type are completed and required documents are uploaded in accepted format/size.
- Requirement ID: FR-VENDOR-007
- Description: Rental vendor (Company or Individual) must have a verification status view to track approval state of submitted sections (Profile Details, Machines, KYC & Payment Details).
- Source (persona/feature/story): Rental vendor verification tracking (common for Company and Individual)
- Priority: High
- Validation method: Status view shows section-wise state (Approved/Pending/Rejected if applicable) and updates as verification progresses.
- Requirement ID: FR-VENDOR-008
- Description: Rental vendor (Company or Individual) must have a home dashboard showing operational and performance widgets including current earnings, fleet utilization, task completion, upcoming bookings, projected earnings, and notification count; supports Upcoming Booking list and Booking Orders with Accept/Decline actions.
- Source (persona/feature/story): Rental vendor daily operations dashboard
- Priority: High
- Validation method: Dashboard loads with current values for each widget for both registration types; profile photo opens Rental Vendor Profile Menu; Active Fleet reflects vendor fleet state (Individual subject to 5-machine cap); Booking Orders Accept/Decline routes per booking policies; bottom navigation visible with Home tab active.
- Requirement ID: FR-VENDOR-009
- Description: Rental vendor (Company or Individual) app shell must provide exactly four bottom navigation tabs: Calendar, Home, Earning, and Fleet.
- Source (persona/feature/story): Rental vendor primary navigation model
- Priority: High
- Validation method: Bottom navigation is visible on rental vendor operational screens with exactly these four tabs and correct routing behavior for Company and Individual.
- Requirement ID: FR-VENDOR-010
- Description: Company Vendor Calendar module must show accepted bookings in a date-based schedule view with color-coded work status for quick operational tracking.
- Source (persona/feature/story): Company vendor booking schedule tracking
- Priority: High
- Validation method: Accepted bookings appear on calendar and schedule list with correct status color mapping (Green=Started, Yellow=Upcoming, Red=Completed).
- Requirement ID: FR-VENDOR-011
- Description: Calendar date markers must represent booking volume using bar indicators; when bookings exceed 3 on a date, overflow must be shown using a 3-dot indicator.
- Source (persona/feature/story): Company vendor calendar booking-density visualization
- Priority: Medium
- Validation method: Per date, bar count reflects booking count up to 3; if booking count > 3, the date shows 3 bars/dots overflow indicator denoting additional bookings.
- Requirement ID: FR-VENDOR-012
- Description: Rental vendor (Company or Individual) booking intake must support two booking types: Quick Booking and Schedule Booking.
- Source (persona/feature/story): Rental vendor order intake model
- Priority: Critical
- Validation method: Incoming bookings are tagged by type and routed to the correct interaction flow for both registration types (Quick Booking -> takeover flow, Schedule Booking -> Home > Booking Orders list).
- Requirement ID: FR-VENDOR-013
- Description: Quick Booking must interrupt current app context and take over the screen regardless of which screen rental vendor (Company or Individual) is currently using.
- Source (persona/feature/story): Rental vendor urgent booking response
- Priority: Critical
- Validation method: On quick booking arrival, Quick Booking screen appears as foreground takeover from any in-app module for Company and Individual rental vendors.
- Requirement ID: FR-VENDOR-014
- Description: Quick Booking screen must show booking request details and decision actions (Accept/Decline), and after Accept must show machine-operator assignment bottom sheet before confirmation; Decline must open mandatory reason capture before final rejection. Individual vendor operator dropdown includes self as (Me) when self-operator eligible; machine list respects Individual 5-machine fleet cap.
- Source (persona/feature/story): Rental vendor quick booking accept/reject workflow
- Priority: Critical
- Validation method: Accept opens assignment sheet with machine and operator selection for both registration types; Company operators show affiliated team labels (for example Primary); Individual adds (Me) when eligible; Individual assign list limited to fleet cap; Confirm finalizes acceptance; Decline opens reason dialog with valid reason required (and explanation when Other).
- Requirement ID: FR-VENDOR-015
- Description: Schedule Booking requests must appear on Rental Vendor Home Dashboard under Booking Orders for review and action for rental vendor (Company or Individual); Decline must use the same mandatory reason capture as Quick Booking (FR-VENDOR-026).
- Source (persona/feature/story): Rental vendor scheduled booking handling
- Priority: High
- Validation method: Non-quick booking requests are listed under Home > Booking Orders with request details and action controls for both registration types; Decline cannot complete without valid decline reason.
- Requirement ID: FR-VENDOR-016
- Description: Home > Upcoming Booking "See all" action must open a dedicated booking list page with three tabs (Upcoming, Active, Completed) for rental vendor (Company or Individual). Active tab booking entry must open an operational Active Booking detail view with live task controls (Resume, End Task), location context, and Odometer Logs (start/pause/resume readings with reasons, Download Logs).
- Source (persona/feature/story): Rental vendor booking lifecycle tracking page
- Priority: High
- Validation method: Tapping See all opens full list page and correctly filters bookings by selected tab state for Company and Individual rental vendors; selecting an Active-tab booking opens Active Booking detail with machine/period/registration, map and addresses, End Task and Resume actions, and date-grouped odometer log entries (Start Reading, Pause with time/reason/thumbnail, Resume with time/thumbnail, End Reading — captured by operator via FR-DRV-010/014/015/012) with Download Logs.
- Requirement ID: FR-VENDOR-017
- Description: Completed tab on Rental Vendor Upcoming Booking See All must show finished booking history as a compact list view (machine thumbnail, spec line, date/time range, amount and payment mode), including dispute-marked entries, for rental vendor (Company or Individual).
- Source (persona/feature/story): Rental vendor completed job history tracking
- Priority: High
- Validation method: Selecting Completed tab shows only completed bookings for both registration types; each card shows machine image, category/spec summary, booking period (multi-day or same-day hours), Amount · payment mode and amount; dispute-tagged records are visibly marked; tap opens Completed Booking Detail (FR-VENDOR-018).
- Requirement ID: FR-VENDOR-018
- Description: Tapping a completed booking entry must open a dedicated order detail page showing order ID, machine/job title, assigned registration and operator (Individual may show Name (Me) when self-operated), started/ended timestamps, purpose and soil type, site photos, booking location, machine odometer images with View Logs, bill summary with Download Invoice, and customer experience rating/review for rental vendor (Company or Individual).
- Source (persona/feature/story): Rental vendor completed order deep-dive
- Priority: High
- Validation method: Selecting any completed booking opens detail with sections from design (Booking details, Booking for location, Machine odometer, Bill summary, How was your experience); Download Invoice and View Logs actions available; operator line shows (Me) for Individual self-operator when applicable.
- Requirement ID: FR-VENDOR-019
- Description: When a customer requests to extend an active rental period, rental vendor (Company or Individual) must receive an extension request dialog with full context and Accept/Decline actions.
- Source (persona/feature/story): Rental vendor rental extension approval flow
- Priority: Critical
- Validation method: Extension request from customer app surfaces vendor dialog for both registration types; vendor decision updates booking end date and extension billing per policy.
- Requirement ID: FR-VENDOR-020
- Description: Rental vendor (Company or Individual) Earning tab must provide wallet balance, incentive visibility, wallet actions (Withdraw, Transfer, Add Money), performance stats, incentive guidance, and recent transactions with full transaction history access.
- Source (persona/feature/story): Rental vendor earnings and wallet management
- Priority: High
- Validation method: Earning tab shows all required widgets/actions for both registration types; transfer action is restricted to eligible driver/operator recipients only.
- Requirement ID: FR-VENDOR-021
- Description: Rental vendor (Company or Individual) wallet transfer must be allowed only to Driver/Operator accounts registered under the same vendor in the app.
- Source (persona/feature/story): Vendor-to-operator payout transfer policy
- Priority: Critical
- Validation method: Transfer Money screen recipient picker excludes non-affiliated users for Company and Individual; transfer to unlinked operator is blocked.
- Requirement ID: FR-VENDOR-022
- Description: Add Money flow must let rental vendor (Company or Individual) top up L2B wallet via amount entry (manual or quick-select chips) and confirm action.
- Source (persona/feature/story): Rental vendor wallet top-up
- Priority: High
- Validation method: Add Money action from Earning tab opens dedicated screen for both registration types; valid amount submission updates wallet balance after successful payment processing.
- Requirement ID: FR-VENDOR-023
- Description: Withdraw Money flow must let rental vendor (Company or Individual) withdraw funds from L2B wallet to their payout destination via amount entry (manual or quick-select chips) and confirm action.
- Source (persona/feature/story): Rental vendor wallet withdrawal
- Priority: High
- Validation method: Withdraw action from Earning tab opens dedicated screen for both registration types; valid amount within wallet balance debits wallet after successful payout processing.
- Requirement ID: FR-VENDOR-024
- Description: Transfer Money flow must require rental vendor (Company or Individual) to select an affiliated team member (Driver/Operator registered under vendor) and transfer a valid amount from wallet to that recipient.
- Source (persona/feature/story): Rental vendor wallet transfer to operator
- Priority: Critical
- Validation method: Transfer screen enforces team-member selection from affiliated list only for both registration types; successful transfer debits vendor wallet and credits recipient per policy.
- Requirement ID: FR-VENDOR-025
- Description: Rental vendor (Company or Individual) Fleet module must list all registered machines, show machine-specific metadata and operator assignments, allow Select/Change on operator assignments from affiliated Driver/Operator only, expose Add Machine (subject to registration-type listing policy), and support per-machine delete/disable/resume and bulk delete only from Your Fleet via swipe-left or hard-press reveal actions with mandatory confirmation dialogs. Company excavators support Primary/Secondary/Tertiary operator slots; Individual excavators use a single Operator slot.
- Source (persona/feature/story): Rental vendor fleet management
- Priority: High
- Validation method: Fleet tab or Profile Menu -> Your machines loads all vendor machines; Add Machine navigates to listing flow and increments fleet on success when under cap; Company Add Machine uncapped; Individual Add Machine blocked at 5 machines; operator Select/Change updates assignment from affiliated operators only; Company excavator cards show Primary/Secondary/Tertiary with Change; Individual excavator cards show single Operator with Select/Change; swipe left or hard press reveals Delete/Disable (active) or Delete/Resume (disabled) with confirmation; Delete Machines footer triggers bulk delete-all with confirmation.
- Requirement ID: FR-VENDOR-026
- Description: When rental vendor (Company or Individual) declines a booking request (Quick Booking or Schedule Booking), the app must require a decline reason from a predefined list; selecting Other must require a free-text explanation before Confirm Decline is allowed.
- Source (persona/feature/story): Rental vendor booking rejection with reason capture
- Priority: Critical
- Validation method: Decline action opens Decline Booking dialog for both registration types; Confirm Decline blocked until reason selected; if reason is Other, explanation text is required; successful decline records reason and rejects booking per policy.
- Requirement ID: FR-VENDOR-027
- Description: Rental vendor (Company or Individual) Help and Support must let vendor raise a support ticket (concern category, order ID, issue description), call support, start live chat (pre-chat form then active chat with order context), and view ticket history (empty state, recent/past sections, status badges) for tickets raised by that vendor account. **Also applies to:** Driver/Operator (Under Vendor and Independent); tickets scoped to operator account (FR-DRV-021).
- Source (persona/feature/story): Rental vendor help and support access
- Priority: High
- Validation method: Help hub opens each channel for Company and Individual rental vendors and for Driver/Operator; Raise Ticket Submit disabled until required fields complete; submitted tickets appear in Ticket History with status scoped to authenticated account; Live Chat requires concern and order ID before Chat now; active chat shows order card and End Chat; ticket concern taxonomy shared across Raise Ticket and Live Chat.
- Requirement ID: FR-VENDOR-028
- Description: Rental vendor (Company or Individual) Home must expose a profile menu navigation drawer from profile photo tap, showing vendor identity header, account and settings menu items, and Log Out with confirmation dialog before session ends; each menu item routes to its target module within the authenticated session. Individual rental vendors additionally see Your Skills in the menu (FR-VENDOR-036); Company rental vendors do not.
- Source (persona/feature/story): Rental vendor profile and account navigation hub
- Priority: High
- Validation method: Tapping profile photo on Home opens drawer with identity header and full menu list for vendor registration type; menu rows navigate to documented destinations; Individual menu includes Your Skills row; Company menu omits Your Skills; Log Out opens confirmation dialog; confirmed Log out clears session and returns to pre-login flow; drawer dismisses via back or outside tap per standard drawer behavior.
- Requirement ID: FR-VENDOR-029
- Description: Rental vendor (Company or Individual) Account screen must display and allow updates to profile info (name, phone, profile photo; Individual also includes email in Profile Info) and company info section (company name, email) accessible from Profile Menu -> Account.
- Source (persona/feature/story): Rental vendor account and profile management
- Priority: High
- Validation method: Account row opens Account screen with profile and company sections; Edit/Update actions enable respective field changes; Individual Profile Info displays name, phone, and email; Company Profile Info displays name and phone; profile photo change via camera overlay control; back returns to prior screen.
- Requirement ID: FR-VENDOR-030
- Description: Rental vendor (Company or Individual) must access a read-only operational KYC screen from Profile Menu showing submitted Kyc details and Bank details, with sensitive fields (account number, mobile linked to bank) displayed in masked form. Kyc details rows follow registration type: Company shows Company PAN and GST; Individual shows Aadhar Card and PAN card document rows.
- Source (persona/feature/story): Rental vendor KYC review from profile menu
- Priority: High
- Validation method: Profile Menu -> KYC opens read-only screen with Kyc details and Bank details sections populated from vendor's submitted Vendor KYC; Company Kyc details shows Company PAN + GST; Individual Kyc details shows Aadhar + PAN; bank fields masked; fields not editable; back returns to prior context.
- Requirement ID: FR-VENDOR-031
- Description: Rental vendor (Company or Individual) must access Settings (app permissions toggles), FAQs (accordion Q&A), and Policies (legal/privacy content) from Profile Menu as read-only or toggle-based screens distinct from Help and Support ticket/chat flows. **Also applies to:** Driver/Operator (Under Vendor and Independent) for FAQ and Policies from Profile Menu (FR-DRV-021); Settings shared from operator Profile Menu per current design.
- Source (persona/feature/story): Rental vendor profile menu legal and app configuration
- Priority: Medium
- Validation method: Profile Menu rows open respective screens with back navigation for both registration types and for Driver/Operator; Settings toggles reflect permission state; FAQ items expand/collapse; Policies displays structured legal sections.
- Requirement ID: FR-VENDOR-032
- Description: Rental vendor (Company or Individual) must access read-only Terms & Services content from Profile Menu as scrollable legal section cards distinct from Policies privacy content. **Also applies to:** Driver/Operator (Under Vendor and Independent) from Profile Menu (FR-DRV-021).
- Source (persona/feature/story): Rental vendor terms of use review
- Priority: Medium
- Validation method: Profile Menu -> Terms & Services opens screen with documented sections for both registration types and for Driver/Operator; content is read-only; back returns to prior context.
- Requirement ID: FR-VENDOR-033
- Description: Rental vendor (Company or Individual) Refer & Earn must display referral code with copy, three-step how-to, reward messaging, and Refer now action from Profile Menu. **Also applies to:** Driver/Operator (Under Vendor and Independent); referral code scoped to operator account (FR-DRV-021).
- Source (persona/feature/story): Rental vendor referral growth
- Priority: Medium
- Validation method: Refer & Earn row opens screen with code copy and steps for Company and Individual and for Driver/Operator; Refer now initiates share flow per policy; operator referral code distinct from vendor code.
- Requirement ID: FR-VENDOR-034
- Description: Rental vendor (Company or Individual) Manage Team must open from Profile Menu -> Manage team (not Invite Team Member) as a team roster hub listing affiliated Driver/Operator members, with tap on team member card opening read-only Team Member Detail (operator KYC, bank, skills/assigned machines), Assign machine or Change actions opening selection modal for primary/secondary/tertiary assignment; Add Member header action documented separately (TBD). Individual vendor team size is capped at **3 affiliated Driver/Operator members**; Company vendor has no team-size cap. Individual vendor Select Machine modal reflects fleet inventory subject to 5-machine cap (FR-VENDOR-025).
- Source (persona/feature/story): Rental vendor team roster and machine assignment
- Priority: High
- Validation method: Manage team row opens Manage Team list for both registration types; tap team member card opens Team Member Detail with masked KYC/bank and assignment skill cards; Assign machine or Change opens Select Machine modal; selection order 1/2/3 maps to primary/secondary/tertiary; Select saves assignments; team list shows machine table with priority labels; does not open Invite Team Member as landing screen; Individual vendor cannot exceed **3** affiliated Driver/Operator members (4th add/join attempt blocked with limit feedback).
- Requirement ID: FR-VENDOR-035
- Description: Rental vendor (Company or Individual) Invite Team Member must provide team invite code, copy, onboarding steps, and Send the code action to pair new Driver/Operator under vendor; this is a separate flow from Manage Team landing (invite onboarding, not team list/assignment). Individual vendor invite/join is capped at **3** affiliated Driver/Operator members.
- Source (persona/feature/story): Rental vendor team affiliation onboarding
- Priority: High
- Validation method: Invite screen reachable per defined entry (TBD until Add Member design) for Company and Individual; invite code copyable; Send the code triggers share; affiliated operators align with assign/transfer policies (FR-VENDOR-021); Individual vendor blocked from adding beyond **3** affiliated Driver/Operator members.
- Requirement ID: FR-VENDOR-036
- Description: Individual rental vendor must access Your Skills from Profile Menu as an Individual-only menu row to view and manage listed machine-driving/operating skills (required when vendor drives own fleet vehicles). Screen lists skill cards by machine type with experience and DL number; supports Add Skills and per-skill delete via swipe-left reveal. Company rental vendor profile menu must not show this row.
- Source (persona/feature/story): Individual vendor self-operator skills listing and management
- Priority: High
- Validation method: Your Skills row visible only for Individual rental vendor on Profile Menu; row absent for Company rental vendor; tap opens Individual Vendor Your Skills with skill cards (Machine, Experience, DL No, type-specific fields); Add Skills header action available; swipe left on card reveals Delete; delete removes skill entry; back returns to prior context; skills align with vendor self-operator eligibility from onboarding (FR-VENDOR-004) when vendor drives own vehicles.

## 8) Data and Domain Model

### 8.1 Core Entities

For each entity:

- Name:
- Attributes:
- Relationships:
- Owner role:

### 8.2 Business Rules

- Rule: A vendor account must select exactly one vendor category.
- Trigger: During vendor onboarding and business profile setup.
- Expected outcome: Vendor is classified as either Materials Vendor or Rental Vendor.
- Exception handling: If no category or both categories are selected, onboarding/profile submission is rejected with corrective guidance.
- Rule: A vendor cannot sell materials and rent equipment from the same account.
- Trigger: When vendor attempts to enable offerings outside selected category.
- Expected outcome: System blocks conflicting offerings and keeps account behavior aligned with selected category.
- Exception handling: Category change flow can be defined later as a controlled account conversion process.
- Rule: Materials Vendor category routes to Materials Tell Us About Yourself.
- Trigger: User selects Materials Vendor on Vendor Category Selection and taps Continue (FR-VENDOR-001).
- Expected outcome: User lands on **Materials Vendor Tell Us About Yourself** (FR-MAT-001), **not** Rental Vendor Basic Information or Rental Machine Listing.
- Exception handling: Rental category selection must not show Materials-only fields on this path.
- Rule: Materials Tell Us About Yourself requires profile and company type.
- Trigger: User on Materials Vendor Tell Us About Yourself (FR-MAT-001).
- Expected outcome: Profile photo, name, email, and type of company (Sole Proprietorship, LLP, Pvt. Ltd, Others) are mandatory; Continue enabled only when complete.
- Exception handling: Continue remains disabled until all mandatory fields satisfy validation.
- Rule: Materials Vendor KYC requires complete identity, tax, and bank fields.
- Trigger: User on Materials Vendor KYC (FR-MAT-003).
- Expected outcome: Aadhar, PAN, Company GST, bank details, cancelled cheque upload, and valid UPI field per FR-MAT-004; uploads meet JPG/PDF upto 6mb policy; Continue enabled only when complete.
- Exception handling: Incomplete KYC keeps Continue disabled; invalid UPI shows red warning and blocks Continue.
- Rule: Materials KYC Continue routes to Materials Profile Verification.
- Trigger: User taps Continue on Materials Vendor KYC (FR-MAT-003) with valid form.
- Expected outcome: User lands on **Materials Vendor Profile Verification Status** (FR-MAT-005), not Rental Vendor Profile Verification.
- Exception handling: Incomplete KYC keeps user on KYC screen.
- Rule: Materials Profile Verification tracks Profile Details and KYC sections only.
- Trigger: User opens Materials Vendor Profile Verification Status after KYC submit.
- Expected outcome: Two sections shown: **Profile Details** (from Tell us about yourself) and **KYC & Payment Details** (from KYC); each with Approved (green), Pending (yellow/orange), or Rejected (red); **no Your Machine section**.
- Exception handling: Rejected-state Edit / Contact us recovery pattern TBD (parallel FR-DRV-005).
- Rule: Materials Profile Verification Continue opens Get started instantly dialog.
- Trigger: User taps **Continue** on Materials Profile Verification Status.
- Expected outcome: **Get started instantly!** modal appears (FR-MAT-006); background verification screen dimmed.
- Exception handling: Dialog is mandatory gateway before Home or Import CSV per current design.
- Rule: Import CSV opens Materials Vendor Inventory.
- Trigger: User taps **Import CSV** on Get started instantly dialog (FR-MAT-006).
- Expected outcome: User navigates to **Materials Vendor Inventory** screen (FR-MAT-008) to upload catalog file.
- Exception handling: Back returns to prior context; Profile and bottom-nav also open Inventory (FR-MAT-017, FR-MAT-009).
- Rule: Materials inventory CSV must match platform template format.
- Trigger: User selects file via Import CSV on Inventory screen or taps Save changes.
- Expected outcome: System validates file against required column/schema format (sample CSV defines expected structure); invalid files rejected with error feedback; valid file may be saved.
- Exception handling: Exact column schema and validation messages TBD in engineering spec; sample CSV is source of truth for vendor-facing format.
- Rule: Materials inventory upload accepts csv, txt, and xls.
- Trigger: User taps Import CSV on Inventory screen file picker.
- Expected outcome: File picker and upload accept **.csv**, **.txt**, and **.xls** extensions per design.
- Exception handling: Unsupported types rejected with corrective message.
- Rule: Sample CSV template available on Inventory screen.
- Trigger: User taps **Download a sample CSV** on Materials Vendor Inventory.
- Expected outcome: Vendor receives downloadable sample file showing required data format for materials catalog import.
- Exception handling: Download failure shows retry or error guidance.
- Rule: Materials Inventory shows empty or loaded state.
- Trigger: User opens **Materials Vendor Inventory** (FR-MAT-008) with no saved catalog vs existing catalog.
- Expected outcome: **Empty:** Import CSV card + **Save changes** only (no item list). **Loaded:** Import section + search/filter + material cards + footer CTA per design.
- Exception handling: Empty list area below import when no catalog.

- Rule: Save changes commits inventory catalog.
- Trigger: User taps **Save changes** on Inventory with valid staged catalog (new import and/or quantity edits).
- Expected outcome: Catalog persisted; vendor eligible for material orders when combined with FR-MAT-006 policy.
- Exception handling: Save disabled until valid import on first use; **first onboarding save** navigates to **Materials Vendor Home** (FR-MAT-007); **Save on return visit** stay vs Home **TBD**.

- Rule: Materials inventory swipe left reveals Delete.
- Trigger: Vendor swipes left on inventory item card (parallel rental fleet FR-VENDOR-025).
- Expected outcome: Red **Delete** action strip exposed on card; footer primary may show **Delete Inventory** while delete mode active.
- Exception handling: Swipe back or tap away dismisses reveal without delete (**TBD**).

- Rule: Materials inventory delete confirmation modal.
- Trigger: User taps swipe-revealed **Delete** on a card or taps footer **Delete Inventory**.
- Expected outcome: Confirmation dialog opens with message *Are you sure you want to delete the inventory permanently?* and actions **Cancel** and **Delete**.
- Exception handling: Cancel dismisses dialog with no data change.

- Rule: Materials inventory Delete removes item.
- Trigger: User confirms **Delete** after invoking swipe-revealed card delete.
- Expected outcome: Only that selected material line item is removed from staged catalog list; persistence on next **Save changes**.
- Exception handling: None.

- Rule: Materials inventory Delete Inventory clears all items.
- Trigger: User confirms **Delete** after invoking footer **Delete Inventory**.
- Expected outcome: Entire staged inventory list is removed.
- Exception handling: None.

- Rule: Materials inventory quantity adjust.
- Trigger: User taps `-` or `+` on item card quantity control.
- Expected outcome: Displayed quantity updates in staged catalog until **Save changes** commits.
- Exception handling: Minimum quantity floor **TBD** (for example cannot go below 1).

- Rule: Materials inventory Search Item filters list.
- Trigger: User types in **Search Item..** field on loaded Inventory.
- Expected outcome: Visible cards filter by product name/spec per match policy (**TBD**).
- Exception handling: Empty search results state **TBD**.

- Rule: Materials inventory re-import when catalog exists.
- Trigger: User taps **Import CSV** with existing saved catalog.
- Expected outcome: New file parsed into staged list per **overwrite/merge policy TBD** (Section 13).
- Exception handling: Invalid file rejected with feedback.

- Rule: Materials vendor lands on Home tab after operational entry.
- Trigger: User taps Explore App on Get started instantly dialog, completes Inventory Save changes, or returns to app post-onboarding.
- Expected outcome: **Materials Vendor Home Dashboard** opens with **Home** bottom-nav tab active (FR-MAT-007, FR-MAT-009).
- Exception handling: Deep links to other tabs TBD.
- Rule: Materials bottom navigation has four fixed tabs.
- Trigger: Materials vendor enters operational app shell.
- Expected outcome: Tabs shown are **Orders**, **Home**, **Earning**, and **Inventory**; Inventory opens Materials Vendor Inventory (FR-MAT-008); Earning opens Materials Vendor Earning (FR-MAT-015); Orders screen TBD until designed.
- Exception handling: If module data fails to load, tab remains accessible with non-blocking empty/error state.
- Rule: Materials Earning tab is wallet and revenue hub.
- Trigger: Materials vendor selects **Earning** from bottom navigation.
- Expected outcome: **Materials Vendor Earning** screen opens (FR-MAT-015) with wallet balance, net revenue, financial metrics, Health Vendor progress, withdrawal history preview, and **Withdraw** action.
- Exception handling: Empty withdrawal history shows empty state per policy.
- Rule: Materials vendor wallet is withdraw-only.
- Trigger: Materials vendor on Earning screen (FR-MAT-015).
- Expected outcome: **Withdraw** is the only wallet fund action; **Add Money** and **Transfer Money** are **not** available (unlike rental FR-VENDOR-020–024; aligned with operator withdraw-only policy FR-DRV-017).
- Exception handling: None.
- Rule: Materials Withdraw requires sufficient balance.
- Trigger: Materials vendor submits withdrawal on **Withdraw Money** (FR-MAT-016).
- Expected outcome: Amount ≤ wallet balance; valid positive amount processes payout to KYC bank; wallet balance decreases; entry appears in **Recent Withdrawals**.
- Exception handling: Amount exceeding balance or invalid input blocked with feedback.
- Rule: Materials Download Report opens date range picker.
- Trigger: User taps **Download Report** on Materials Vendor Earning (FR-MAT-015).
- Expected outcome: **Select Date & time** bottom sheet opens over dimmed Earning screen; vendor selects **Start date** and **End date** via dropdown fields and/or inline calendar (month/year navigation, single-day selection).
- Exception handling: Dismissing modal via **Cancel** (footer or calendar) returns to Earning without export.
- Rule: Materials earnings report is scoped to selected date range.
- Trigger: User taps **Download** on Select Date & time modal with valid **Start date** and **End date**.
- Expected outcome: System generates and delivers earnings report containing data for the **inclusive date range** between Start and End (wallet activity, revenue metrics, and related line items per report schema **TBD**).
- Exception handling: **Download** disabled until both dates set and Start ≤ End; export failure shows retry or error guidance; invalid range shows validation feedback.
- Rule: Calendar OK applies selected day to active date field.
- Trigger: User selects a day on inline calendar and taps calendar **OK**.
- Expected outcome: Selected date populates the active **Start date** or **End date** field per focus/flow; calendar **Cancel** abandons day selection without changing committed field values.
- Exception handling: None.
- Rule: Materials Home profile photo opens Profile Menu.
- Trigger: Materials vendor taps profile photo on Home header (FR-MAT-007) or other screen exposing profile photo per design.
- Expected outcome: **Materials Vendor Profile Menu** drawer opens (FR-MAT-017) with Vendor Id badge and menu rows.
- Exception handling: Drawer dismisses via back or outside tap without navigation.
- Rule: Materials Profile Menu Log Out ends session.
- Trigger: User taps **Log Out** on Materials Profile Menu and confirms.
- Expected outcome: Session cleared; user returned to pre-login flow (parallel rental FR-VENDOR-028).
- Exception handling: Cancel on confirmation dialog dismisses without logout.
- Rule: Materials Your Inventory from Profile Menu.
- Trigger: User selects **Your Inventory** on Materials Profile Menu.
- Expected outcome: **Materials Vendor Inventory** opens (FR-MAT-008) for catalog view/import/re-upload.
- Exception handling: Save changes policy unchanged from onboarding.
- Rule: Materials Account Edit and Company Update.
- Trigger: User taps **Edit** on Profile Info or **Update** on Company info on Materials Account (FR-MAT-018).
- Expected outcome: Respective fields become editable per edit flow (**sub-screen TBD**); valid save persists profile/company data.
- Exception handling: Invalid phone/email blocked with validation feedback.
- Rule: Materials operational KYC view is read-only.
- Trigger: Materials vendor opens **KYC** from Profile Menu (FR-MAT-017).
- Expected outcome: **Materials Vendor KYC (View)** opens (FR-MAT-019) with **Kyc details** and **Bank details** cards; values match FR-MAT-003/004 submission; no edit actions.
- Exception handling: If KYC incomplete, show empty/error state per policy.
- Rule: Sensitive bank fields masked on Materials KYC view.
- Trigger: Materials Vendor KYC (View) renders account number and mobile linked to bank.
- Expected outcome: Masked display (for example ********9294, *******09); UPI and IFSC shown unmasked per design.
- Exception handling: Unavailable values hidden or shown as unavailable per policy.
- Rule: Viewing Materials operational KYC does not change eligibility.
- Trigger: Vendor views KYC (View) from Profile Menu.
- Expected outcome: Verification and catalog/order eligibility unchanged; view is informational only.
- Exception handling: None.

- Rule: Materials Profile Menu Taxation opens taxation hub.
- Trigger: User selects **Taxation** on Materials Vendor Profile Menu (FR-MAT-017).
- Expected outcome: **Materials Vendor Taxation** screen opens (FR-MAT-020).
- Exception handling: None.

- Rule: Materials GST report actions open date range picker.
- Trigger: User taps **Download Report** or **Request Report** on Taxation screen (card, table row, or history action).
- Expected outcome: **Select Date & time** bottom sheet opens over dimmed Taxation screen; vendor selects **Start date** and **End date** via fields and/or calendar.
- Exception handling: Cancel dismisses modal without export/request.

- Rule: Materials GST report is scoped to selected date range.
- Trigger: User confirms primary CTA on Taxation date modal with valid **Start date** and **End date** (**Request Report** or **Download Report** label per initiating action).
- Expected outcome: System generates or requests GST report containing tax data **within the inclusive date range** between Start and End.
- Exception handling: **Download**/**Request** disabled until both dates set and Start ≤ End; on-demand range must fall within last **45 days** per GST On Demand card policy.

- Rule: Materials GST On Demand pending reports are not downloadable.
- Trigger: History row shows **Request Pending** status.
- Expected outcome: Vendor cannot download until report generation completes; row may later show **Download Report** when ready.
- Exception handling: None.

- Rule: Home Monthly filter scopes dashboard metrics.
- Trigger: User changes **Monthly** (or equivalent) period selector on Materials Home header.
- Expected outcome: Current Earning hero, KPI cards, and trend comparisons refresh for selected period.
- Exception handling: If data unavailable, show last-known values or empty state per policy.
- Rule: Materials Order Placed cards require Accept or Decline.
- Trigger: New **Order Placed** request appears on Materials Home orders queue.
- Expected outcome: Card shows Decline and Accept; Accept records acceptance; Decline opens decline-reason dialog (**TBD**, parallel FR-VENDOR-026) before rejection.
- Exception handling: Actions disabled when catalog/verification policy blocks order intake (FR-MAT-006).
- Rule: View More Details expands order line items and bill summary.
- Trigger: User taps **View More Details** on Order Placed card.
- Expected outcome: Card expands to show product line items (name, units/qty) and Bill Summary (Materials Base Total, Platform Fee, Adjusted GST, Total Bill).
- Exception handling: Collapse returns to compact card view.
- Rule: Materials fulfillment partner model (no vendor-managed operators).
- Trigger: Materials order is accepted and progresses through Upcoming/Active/Completed lifecycle.
- Expected outcome: Delivery/pickup execution is mapped to integrated third-party logistics partner workflow (for example Shadowfax); Materials Vendor app does not expose Driver/Operator roster, assignment, or Manage Team flows for materials role.
- Exception handling: Partner assignment visibility fields on materials cards are TBD until design exposes them.
- Rule: Materials vendor order OTP policy (start and end).
- Trigger: Materials vendor verifies OTP on order lifecycle screen (FR-MAT-012).
- Expected outcome: **Start OTP** and **end OTP** are issued to the **customer** via the **customer app** for the booking. Vendor obtains each OTP from the customer at the appropriate stage and enters it in the L2B Vendor app for verification. Vendor app does not create OTPs. Aligned with customer-origin demand (FR-BOOK-001) and operator customer OTP policy (FR-DRV-011, FR-DRV-013).
- Exception handling: Invalid or expired OTP shows corrective feedback; progression blocked until valid OTP entered.
- Rule: Materials Home Upcoming Orders See all opens order lifecycle screen.
- Trigger: User taps **See all** on Materials Vendor Home Upcoming Orders section (FR-MAT-011).
- Expected outcome: **Materials Vendor Order Lifecycle** screen opens (FR-MAT-012) with lifecycle tabs; back returns to Home.
- Exception handling: Empty list per tab shows empty state when no orders in that stage.
- Rule: Materials order lifecycle tabs filter by stage and update header title.
- Trigger: User selects **Upcoming**, **Active**, or **Completed** on Materials Vendor Order Lifecycle screen.
- Expected outcome: Scrollable list shows only orders in matching lifecycle state; selected tab highlighted (light orange); header title shows **Upcoming Order**, **Active Order**, or **Completed Order** per tab.
- Exception handling: Empty state when no orders in selected stage.
- Rule: Materials Completed tab shows completed order history cards.
- Trigger: User selects **Completed** tab on Materials Vendor Order Lifecycle screen.
- Expected outcome: Scrollable list of **Completed · N items** cards with **Amount · Online Mode** ₹, material icon strip (+N overflow); optional **Disputed : Open** label when dispute is open; no **Enter OTP** on Completed cards.
- Exception handling: Read-only list; no inline expand (detail is separate page).
- Rule: Materials Completed tab card tap opens order detail.
- Trigger: User taps a completed order card on **Completed** tab.
- Expected outcome: **Materials Vendor Completed Order Detail** opens (FR-MAT-014); back returns to Completed list on lifecycle screen.
- Exception handling: None.
- Rule: Materials Completed Order Detail is read-only.
- Trigger: User on Materials Vendor Completed Order Detail (FR-MAT-014).
- Expected outcome: Vendor may view line items, location, bill summary, Download Invoice, and customer experience; no Accept/Decline or OTP actions.
- Exception handling: None.
- Rule: Materials Completed Order Detail Download Invoice.
- Trigger: User taps **Download Invoice** on Completed Order Detail bill summary.
- Expected outcome: Invoice file downloads or opens per platform policy (**format TBD**).
- Exception handling: Download failure shows retry or error guidance.
- Rule: Materials Completed Order Detail Get Direction.
- Trigger: User taps **Get Direction** on Completed Order Detail.
- Expected outcome: Maps/navigation opens for **Booking for** address.
- Exception handling: If location unavailable, show error guidance.
- Rule: Materials Upcoming tab Enter OTP verifies customer start OTP.
- Trigger: User taps **Enter OTP** on **Upcoming** tab order card.
- Expected outcome: **Start OTP** flow opens (FR-MAT-013); vendor enters OTP received from **customer** (issued on customer app); successful verification moves order to **Active** tab list.
- Exception handling: Start OTP modal UI TBD; invalid/expired customer OTP blocks activation.
- Rule: Materials Active tab Enter OTP verifies customer end OTP.
- Trigger: User taps **Enter OTP** on **Active** tab order card.
- Expected outcome: **Enter order completion OTP** modal opens (FR-MAT-013); vendor enters **customer-issued end OTP**; **Continue** validates; success adds order to **Completed** tab list (FR-MAT-012); vendor may tap card for **Completed Order Detail** (FR-MAT-014).
- Exception handling: Continue disabled until OTP entered; invalid/expired customer OTP shows feedback.
- Rule: Materials order lifecycle Get Direction uses Booking for address.
- Trigger: User taps **Get Direction** on order card (Upcoming or Active where shown).
- Expected outcome: Maps/navigation opens for **Booking for** address on card.
- Exception handling: If location unavailable, show error guidance.
- Rule: Materials order lifecycle card expand shows line items.
- Trigger: User taps **View More Details** on lifecycle order card.
- Expected outcome: Card expands inline with product line items and quantities; **View Less Details** collapses.
- Exception handling: Bill summary remains on Home Order Placed queue unless design adds to lifecycle cards.
- Rule: Materials order lifecycle E-way bill compliance note.
- Trigger: User views Upcoming or Active tab order card with footnote.
- Expected outcome: Card displays *Note - You must keep the E-way bill accessible at all times.*
- Exception handling: None.
- Rule: Materials order lifecycle has no Accept or Decline.
- Trigger: User on Materials Vendor Order Lifecycle screen (FR-MAT-012).
- Expected outcome: Accept/Decline not shown; new order intake remains on Home **Order Placed** queue (FR-MAT-010).
- Exception handling: None.
- Rule: Explore App enters Materials Home without CSV.
- Trigger: User taps **Explore App** on Get started instantly dialog.
- Expected outcome: Vendor navigates to **Materials Vendor Home Dashboard** (FR-MAT-007); may use app without product catalog CSV uploaded; incoming **Order Placed** queue may be empty until catalog saved.
- Exception handling: Empty-state copy for orders without catalog TBD.
- Rule: Material orders blocked until CSV catalog added.
- Trigger: Materials vendor has not imported product catalog CSV.
- Expected outcome: Vendor does **not** receive material orders until CSV file added via **Import CSV** on Inventory (FR-MAT-008) or later upload in Profile (per dialog copy); exploring app is allowed.
- Exception handling: Profile-based re-upload path TBD; Home shows order queue when catalog and policy satisfied.
- Rule: Materials vendor order reception blocked until KYC verified.
- Trigger: Materials vendor attempts to receive material orders before catalog and verification policy satisfied.
- Expected outcome: Orders blocked until CSV catalog imported (FR-MAT-006, FR-MAT-008) and verification/policy requirements met; Explore App does not imply order eligibility; Home may show empty order queue until catalog exists.
- Exception handling: Align backend order-assignment rules with product policy.
- Rule: Vendor registration requires legal document verification.
- Trigger: During account type selection and onboarding submission.
- Expected outcome: Only verified vendors can complete registration and proceed to listings/operations.
- Exception handling: If verification fails or documents are missing, onboarding remains incomplete and user receives corrective guidance.
- Rule: Equipment listing limits differ by account type.
- Trigger: When a vendor creates equipment listings.
- Expected outcome: Company vendor has no listing cap; individual vendor/seller is limited to a maximum of 5 equipment listings.
- Exception handling: If individual vendor/seller reaches limit, further listing creation is blocked until one listing is removed or account type policy changes.
- Rule: Driver/Operator affiliation is determined on Tell us about yourself.
- Trigger: User completes Driver/Operator Tell us about yourself and taps Continue.
- Expected outcome: **With Company Id (checkbox checked):** operator is associated under the vendor whose platform Company Id matches (vendor Profile Menu badge); vendor assigns committed bookings to that operator — **no** Home Accept/Decline intake. **Without checkbox:** operator registers as Independent L2B Driver/Operator; L2B sends booking **requests** operator may **Accept or Decline** (FR-DRV-022, FR-DRV-023) — not pre-assigned by vendor or L2B until Accept.
- Exception handling: Invalid or missing Company Id when checkbox checked blocks Continue; incomplete name, email, photo, or TPI upload blocks Continue.
- Rule: Driver/Operator profile fields are mandatory before later onboarding.
- Trigger: User on Tell us about yourself after Role Selection -> Operator/Driver.
- Expected outcome: User provides profile photo, name, email, and TPI certificate upload before Continue enables.
- Exception handling: Continue remains disabled until all mandatory fields satisfy validation.
- Rule: Driver/Operator must list at least one machinery skill before leaving List all your skills.
- Trigger: User on List all your skills after Tell us about yourself (FR-DRV-003).
- Expected outcome: Each Skill details block has Select Skills, Capacity of machinery, Experience, and DL document uploaded; Continue enabled only when all blocks valid; affiliation (FR-DRV-001) unchanged from prior screen.
- Exception handling: Incomplete block or missing DL keeps Continue disabled; invalid file type/size shows corrective feedback per policy.
- Rule: Add Skills adds another Skill details block.
- Trigger: User taps Add Skills on List all your skills.
- Expected outcome: New empty Skill details block appended; user completes fields and DL for each block before Continue.
- Exception handling: None.
- Rule: Remove deletes a skill block when multiple blocks exist.
- Trigger: User taps Remove on a Skill details block when more than one block is shown.
- Expected outcome: Selected block removed; at least one block must remain.
- Exception handling: Remove hidden or disabled when only one block remains.
- Rule: DL upload per skill uses document capture or file picker.
- Trigger: User taps Upload DL document on a skill block.
- Expected outcome: User uploads jpeg/pdf within size limit (design: upto 6mb per skill block on multi-block screen); optional Document Photo capture sub-screen for camera capture.
- Exception handling: Unsupported format or oversize file blocks upload for that block. Alternate UI with separate front/back DL uploads (upto 5mb each) pending design alignment (Section 13).
- Rule: Driver/Operator KYC is required for order eligibility.
- Trigger: Operator attempts to receive booking work (vendor-assigned or L2B booking requests per FR-DRV-001).
- Expected outcome: Under Vendor operators receive vendor assignments only after Driver/Operator KYC (FR-DRV-004) completed and verified; Independent operators receive L2B booking requests (FR-DRV-022, FR-DRV-023) only after same KYC eligibility.
- Exception handling: KYC incomplete or pending verification blocks order reception; payments/withdrawals messaging per product policy.
- Rule: Skills success dialog offers Skip or Complete KYC.
- Trigger: User taps Continue on List all your skills with valid blocks (FR-DRV-003).
- Expected outcome: Modal shows Congrats! Skills successfully added with Skip and Complete KYC actions.
- Exception handling: None.
- Rule: Skip on skills success dialog defers KYC but blocks orders.
- Trigger: User taps Skip on Skills Successfully Added dialog.
- Expected outcome: Dialog dismisses; operator may use app per policy but cannot receive bookings until KYC completed and verified (aligned with Vendor KYC Skip for now pattern).
- Exception handling: None.
- Rule: Driver/Operator KYC capture requires complete identity and bank details.
- Trigger: User on Driver/Operator KYC after Complete KYC on success dialog.
- Expected outcome: All mandatory fields and document uploads completed; Continue enabled when valid; KYC data available on Rental Vendor Team Member Detail for affiliated operators.
- Exception handling: Incomplete fields keep Continue disabled; invalid UPI or uploads show corrective feedback; uploads jpeg/pdf upto 6mb per field.
- Rule: Driver/Operator Profile Verification tracks onboarding section approval.
- Trigger: Operator submits Driver/Operator KYC or returns after deferred KYC; operator opens Profile Verification screen.
- Expected outcome: Screen shows Profile Details, Your Skills, and KYC & Payment Details each with status Approved (green), Pending (yellow), or Rejected (red); rejected sections show reason subtext from verification (for example Your DL not approved; profile photo/name mismatch with DL/PAN; KYC or bank detail error); operator can check verification progress; fully approved required sections unlock order eligibility.
- Exception handling: Any Pending or Rejected required section keeps order reception blocked until resolved and re-verified.
- Rule: Driver/Operator Profile Verification rejection recovery — contact support or edit and resubmit.
- Trigger: One or more required verification sections show **Rejected** on Driver/Operator Profile Verification Status.
- Expected outcome: Header shows **Contact us to Register** action connecting operator to L2B customer care (same assisted-support channel as FR-COMMON-007); primary **Edit** action at bottom of screen lets operator return to onboarding capture for rejected section(s), update data, and resubmit; after resubmit affected sections return to **Pending** until re-verified.
- Exception handling: If customer-care connection unavailable, show fallback/retry guidance; Edit routes only to sections with Rejected status (Profile Details -> Tell us about yourself FR-DRV-002; Your Skills -> List all your skills FR-DRV-003; KYC & Payment Details -> Driver/Operator KYC FR-DRV-004); when multiple sections rejected, Edit opens correction flow for all rejected sections before return to verification screen.
- Rule: Driver/Operator post-verification landing on Home.
- Trigger: All required Profile Verification sections show **Approved** (FR-DRV-005); operator opens app after verification or completes verification flow.
- Expected outcome: Operator lands on **Home** tab of Driver/Operator Home Dashboard (FR-DRV-006) with bottom navigation visible (FR-DRV-007); returning verified operators default to Home tab.
- Exception handling: If verification incomplete, operator remains on Profile Verification or blocked from operational Home per policy.
- Rule: Driver/Operator Home time filter scopes KPI metrics.
- Trigger: Operator changes period filter on Home (for example Monthly).
- Expected outcome: **Total Completed Task** and **Upcoming Booking** KPI values and period trend labels (for example +14% Last Months) update to match selected period.
- Exception handling: If filter data unavailable, show loading or last-known values per policy.
- Rule: Driver/Operator Home Upcoming Order shows committed upcoming work only.
- Trigger: Operator views Home Dashboard Upcoming Order / Upcoming Booking section.
- Expected outcome: List shows bookings **already committed to this operator** (Under Vendor: vendor-assigned per FR-DRV-001; Independent: accepted from L2B intake per FR-BOOK-001, FR-DRV-022, FR-DRV-023); **no Accept/Decline** on this section — **See all** opens Booking Lifecycle hub (FR-DRV-009); **View More Details** opens Upcoming tab expanded booking context in lifecycle hub.
- Exception handling: Empty list when no upcoming committed work; ineligible operator (verification incomplete) does not receive new booking requests or assignments.
- Rule: Independent operator Home Booking Orders is the scheduled intake queue.
- Trigger: Independent L2B Driver/Operator views Home Dashboard **Booking Orders** section (FR-DRV-022).
- Expected outcome: Section lists incoming **Schedule Booking** requests from L2B with **Accept** and **Decline** per card; operator is not pre-assigned — Accept confirms operator for job and moves booking to Upcoming Booking; Decline opens mandatory decline-reason dialog (FR-VENDOR-026 pattern) before rejection finalizes.
- Exception handling: Decline without valid reason cannot complete; Accept blocked if operator ineligible (KYC/verification incomplete).
- Rule: Independent operator Quick Booking is foreground-priority intake.
- Trigger: Quick Booking request arrives while **Independent L2B Driver/Operator** is active in app (FR-DRV-023).
- Expected outcome: **Independent Operator Quick Booking** screen takes over current screen immediately; operator may Accept (no Assign Machine sheet) or Decline with mandatory reason; successful Accept adds booking to operator upcoming work.
- Exception handling: Under Vendor operators **never** receive this takeover flow; close (X) behavior per product policy (defer vs dismiss).
- Rule: Driver/Operator profile photo on Home opens profile menu drawer.
- Trigger: Operator taps profile photo on Driver/Operator Home Dashboard header (FR-DRV-006).
- Expected outcome: Left navigation drawer overlay opens with operator identity header and account menu items (FR-DRV-019); parallel to rental vendor FR-VENDOR-028.
- Exception handling: Drawer closes on back/outside tap without changing underlying Home state.
- Rule: Driver/Operator profile menu header shows operator identity and L2B identifier.
- Trigger: Profile menu drawer is opened for Driver/Operator (Under Vendor or Independent).
- Expected outcome: Drawer displays operator display name, profile photo, and **L2B Id** badge/pill (for example 10298 L2B Id) as platform operator account identifier.
- Exception handling: If identity fields are loading, show safe loading/placeholder state until data is available.
- Rule: Driver/Operator profile menu navigation stays within authenticated session.
- Trigger: Operator selects any menu row in profile drawer (FR-DRV-019).
- Expected outcome: Operator is routed to the selected module while session remains active.
- Exception handling: Unauthorized or unavailable module shows corrective message and keeps operator in authenticated app context.
- Rule: Driver/Operator Log Out requires confirmation before session ends.
- Trigger: Operator taps Log Out in profile menu drawer footer.
- Expected outcome: Log Out confirmation dialog opens; Cancel dismisses without logout; Log out clears session and returns to pre-login flow — same pattern as rental vendor FR-VENDOR-028.
- Exception handling: If logout fails due to connectivity after confirmation, show retry guidance and keep session policy-safe state.
- Rule: Driver/Operator drawer Help and screen Help use the same shared support hub.
- Trigger: Operator selects Help from profile menu drawer or taps Help on an operational screen (for example Booking Lifecycle, Earning & Incentive, Withdraw Money).
- Expected outcome: Both entry points open shared Help and Support (FR-VENDOR-027, FR-DRV-021) — identical UI to rental vendor.
- Exception handling: If support hub is unavailable, show channel-specific fallback messaging.
- Rule: Driver/Operator Raise Ticket and Live Chat use shared ticket concern taxonomy.
- Trigger: Operator opens Raise Ticket or Live Chat pre-chat form from Help and Support hub.
- Expected outcome: Same concern category list as vendor (Payment & Billing, Delivery Partner, Rental Machine, Material Order, Account & Profile, Operator, Vendor Support, Document & Invoice, Offers/Cashback, Security & Safety, Location/Address, Other); submitted tickets are **operator-scoped** and visible in operator Ticket History.
- Exception handling: Missing category selection blocks submit/chat start.
- Rule: Driver/Operator Raise Ticket submit requires complete mandatory fields.
- Trigger: Operator completes Raise Ticket form.
- Expected outcome: Submit enabled only when ticket concern, order ID, and issue description are provided; successful submit creates operator-scoped ticket visible in Ticket History — same validation as vendor FR-VENDOR-027.
- Exception handling: Incomplete form keeps Submit disabled.
- Rule: Driver/Operator Ticket History groups tickets by recency and shows status badges.
- Trigger: Operator opens Ticket History from Help and Support hub.
- Expected outcome: Empty state when no tickets; otherwise Recent tickets and Past tickets sections with per-ticket ID, status (Pending, On Hold, Resolved), date, order ID, and topic — scoped to authenticated operator account.
- Exception handling: Load failure shows retry-safe state.
- Rule: Driver/Operator Live Chat requires pre-chat context before session starts.
- Trigger: Operator taps Chat now on Live Chat submit screen.
- Expected outcome: Active chat opens with selected concern, order ID, pinned order context card, and messaging; End Chat terminates session — same flow as vendor FR-VENDOR-027.
- Exception handling: Missing required pre-chat fields keep Chat now disabled.
- Rule: Driver/Operator FAQ, Policies, and Terms are read-only shared legal content.
- Trigger: Operator selects FAQ, Policies, or Terms & Services from Profile Menu.
- Expected outcome: Opens shared rental vendor screens (FR-VENDOR-031, FR-VENDOR-032) with read-only content; no operator-specific layouts (FR-DRV-021).
- Exception handling: Content load failure shows retry-safe state.
- Rule: Driver/Operator Refer & Earn uses shared share/copy flow.
- Trigger: Operator uses Refer & Earn copy or Refer now from Profile Menu.
- Expected outcome: Operator referral code can be copied and shared; reward applies per verified referral policy — same UI as vendor FR-VENDOR-033; code scoped to operator account.
- Exception handling: Copy/share failure shows corrective feedback.
- Rule: Driver/Operator Under Vendor Assigned tab shows fleet machines assigned to operator.
- Trigger: **Under Vendor** operator selects **Assigned** from bottom navigation (FR-DRV-007).
- Expected outcome: Opens **Driver/Operator Assigned Machine** (FR-DRV-016) with read-only list of machines currently assigned to this operator; cards show ID/contact line, priority slot label when applicable (Primary/Secondary/Tertiary on Company excavator assignments per FR-VENDOR-021), machine type, Capacity, and DL No; data scoped to operator's linked vendor fleet assignments; **not** booking lifecycle list.
- Exception handling: No assigned machines shows empty state; assignment changes on vendor Fleet/Manage Team reflect on next load or refresh per policy.

- Rule: Driver/Operator Independent bottom-nav Earning entry.
- Trigger: **Independent L2B Driver/Operator** selects **Earning** from bottom navigation (FR-DRV-007).
- Expected outcome: Opens **Earning & Incentive** wallet hub (FR-DRV-017) with Withdraw-only actions and route to **Withdraw Money** (FR-DRV-018).
- Exception handling: No Assigned tab in Independent navigation.
- Rule: Driver/Operator wallet is withdraw-only.
- Trigger: Operator opens **Earning & Incentive** (FR-DRV-017) or **Withdraw Money** (FR-DRV-018).
- Expected outcome: Operator can view wallet balance, incentive, stats, and withdrawal history; **Withdraw** is the only wallet fund action exposed; **Add Money** and **Transfer Money** are **not** available on operator app (vendor-only per FR-VENDOR-020–024); operator may receive inbound transfers from rental vendor **Transfer Money** (FR-VENDOR-024) but cannot initiate transfer to others from operator wallet UI.
- Exception handling: Withdraw amount exceeding balance blocked; invalid amount shows validation feedback.
- Rule: Driver/Operator withdrawal updates wallet and history.
- Trigger: Operator submits valid withdrawal amount on **Withdraw Money** (FR-DRV-018).
- Expected outcome: Withdrawal processes to operator payout destination (KYC bank from FR-DRV-004); wallet balance decreases; entry appears in **Recent Withdrawals** on Earning & Incentive; full history via **See all** per policy.
- Exception handling: Failed payout keeps prior balance; operator receives corrective feedback.
- Rule: Driver/Operator booking lifecycle See all entry.
- Trigger: Operator taps **See all** on Home Dashboard Upcoming Order section (FR-DRV-006).
- Expected outcome: Opens **Driver/Operator Booking Lifecycle** hub (FR-DRV-009) with Active, Upcoming, and Completed tabs; parallel entry pattern to rental vendor Home > Upcoming Booking > See all (FR-VENDOR-016); **not** opened via Assigned bottom nav tab.
- Exception handling: If no assignments exist, tabs show appropriate empty states.
- Rule: Driver/Operator booking lifecycle tab filtering.
- Trigger: Operator selects Active, Upcoming, or Completed tab on Booking Lifecycle hub (FR-DRV-009).
- Expected outcome: List shows only this operator's bookings in matching lifecycle state; header title updates to **Completed Booking**, **Active Booking**, or **Upcoming Booking** per selected tab; data scoped per FR-DRV-001 assignment source.
- Exception handling: Tab with no bookings shows empty state.
- Rule: Driver/Operator upcoming task start.
- Trigger: Operator taps **Start Task** on expanded Upcoming booking card (FR-DRV-009 Upcoming tab).
- Expected outcome: Opens **Start the Task** flow (FR-DRV-010 then FR-DRV-011): odometer photo capture, manual reading, **customer start OTP** verification, **Start Task Success** dialog **Ok**; only then booking transitions to active/in-progress, appears under Active tab, and records **Start Reading** in Odometer Logs; no vendor Accept/Decline on this flow.
- Exception handling: Start Task blocked if operator ineligible or booking state invalid; cancel/close during FR-DRV-010 or FR-DRV-011 keeps booking on Upcoming; incomplete flow does not activate task.
- Rule: Driver/Operator Start Task odometer evidence mandatory.
- Trigger: Operator in **Start the Task** flow (FR-DRV-010) after tapping Start Task on Upcoming booking.
- Expected outcome: Both odometer photo (confirmed after capture) and manual **Give Reading** value required before **Continue** enables; **Continue** proceeds to customer start OTP (FR-DRV-011), not Active; odometer evidence paired with Start Reading log on OTP verify success; rental vendor views logs on Active Booking per FR-VENDOR-016 (operator captures, vendor views).
- Exception handling: Retake allowed on photo step; empty or invalid manual reading keeps Continue disabled; exiting flow abandons start without state change.
- Rule: Driver/Operator customer start OTP verification at task start.
- Trigger: Operator completes manual reading **Continue** on Start Task flow (FR-DRV-010); **Enter start OTP** modal shown (FR-DRV-011).
- Expected outcome: Operator enters 4-digit OTP received from customer (client who booked via customer app); **Start Task** submits for backend verification; valid OTP shows **Start Task Success** dialog; invalid/expired OTP blocks activation with corrective feedback; booking remains Upcoming until OTP verified.
- Exception handling: Wrong OTP does not create Start Reading log or Active state; operator may retry entry per policy; OTP expiry/regenerate rules TBD (Section 13).
- Rule: Driver/Operator active task end.
- Trigger: Operator taps **End Task** on expanded Active booking card (FR-DRV-009 Active tab).
- Expected outcome: Opens **End the Task** flow (FR-DRV-012 then FR-DRV-013): end odometer photo capture, manual reading, **customer end OTP** verification, **End Task Success** dialog **Ok**; only then booking transitions to completed, appears under Completed tab, and records **End Reading** in Odometer Logs; rental vendor may view same log evidence on Active/Completed views per FR-VENDOR-016/018.
- Exception handling: End Task blocked if booking not in valid active state; cancel/close during FR-DRV-012 or FR-DRV-013 keeps booking on Active; incomplete flow does not complete task.
- Rule: Driver/Operator End Task odometer evidence mandatory.
- Trigger: Operator in **End the Task** flow (FR-DRV-012) after tapping End Task on Active booking.
- Expected outcome: Both end odometer photo (confirmed after capture) and manual **Give Reading** value required before **Continue** enables; **Continue** proceeds to customer end OTP (FR-DRV-013), not Completed; odometer evidence paired with End Reading log on end OTP verify success; rental vendor views logs on Active Booking per FR-VENDOR-016 (operator captures, vendor views).
- Exception handling: Retake allowed on photo step; empty or invalid manual reading keeps Continue disabled; exiting flow abandons end without state change.
- Rule: Driver/Operator customer end OTP verification at task completion.
- Trigger: Operator completes manual reading **Continue** on End Task flow (FR-DRV-012); **Enter end OTP** modal shown (FR-DRV-013).
- Expected outcome: Operator enters 4-digit end OTP received from customer (client who booked via customer app); **End Task** submits for backend verification; valid OTP shows **End Task Success** dialog; invalid/expired OTP blocks completion with corrective feedback; booking remains Active until end OTP verified.
- Exception handling: Wrong OTP does not create End Reading log or Completed state; operator may retry entry per policy; end OTP expiry/regenerate rules TBD (Section 13).
- Rule: Driver/Operator active task pause.
- Trigger: Operator taps **Pause** on expanded Active in-progress booking card (FR-DRV-009 Active tab).
- Expected outcome: Opens **Pause the Task** flow (FR-DRV-014): odometer photo capture, manual reading, pause reason selection, **Pause now**; only then booking enters paused sub-state on Active tab, card shows **Resume** instead of **Pause**, and **Pause** odometer log entry recorded (photo + manual reading + timestamp + reason); rental vendor may view same log on Active Booking per FR-VENDOR-016.
- Exception handling: Pause blocked if booking not in valid in-progress active state; cancel/close during FR-DRV-014 keeps task in-progress (not paused); incomplete flow does not create Pause log.
- Rule: Driver/Operator Pause Task odometer evidence and reason mandatory.
- Trigger: Operator in **Pause the Task** flow (FR-DRV-014) after tapping Pause on Active booking.
- Expected outcome: Both pause odometer photo (confirmed after capture) and manual **Give Reading** required before **Continue** enables; **Continue** proceeds to **Reason why pause** modal, not paused state; **Pause now** requires valid reason — default **Lunch Break (default)**; **Break Down** or **Other** require non-empty **Please Specify** text; odometer evidence paired with Pause log on **Pause now** success.
- Exception handling: Retake allowed on photo step; empty or invalid manual reading keeps Continue disabled; invalid or incomplete reason keeps Pause now disabled; exiting flow abandons pause without state change.
- Rule: Driver/Operator active task resume.
- Trigger: Operator taps **Resume** on expanded paused Active booking card (FR-DRV-009 Active tab).
- Expected outcome: Opens **Resume the Task** flow (FR-DRV-015): odometer photo capture, manual reading, **Continue**; only then booking returns to in-progress sub-state, card shows **Pause** again, and **Resume** odometer log entry recorded (photo + manual reading + timestamp); rental vendor may view same log on Active Booking per FR-VENDOR-016.
- Exception handling: Resume blocked if booking not in valid paused state; cancel/close during FR-DRV-015 keeps task paused; incomplete flow does not create Resume log.
- Rule: Driver/Operator Resume Task odometer evidence mandatory.
- Trigger: Operator in **Resume the Task** flow (FR-DRV-015) after tapping Resume on paused Active booking.
- Expected outcome: Both resume odometer photo (confirmed after capture) and manual **Give Reading** required before **Continue** enables; **Continue** completes resume (no reason or OTP step); odometer evidence paired with Resume log on Continue success.
- Exception handling: Retake allowed on photo step; empty or invalid manual reading keeps Continue disabled; exiting flow abandons resume without state change.
- Rule: Driver/Operator Schedule calendar date selection shows daily jobs.
- Trigger: Operator taps a date on Driver/Operator Schedule calendar (FR-DRV-008).
- Expected outcome: Selected date is highlighted; daily section header updates (for example 1 January, Monday); timeline list below shows all jobs assigned to operator for that date with equipment, duration, location, and status.
- Exception handling: Dates with no jobs show empty daily list; dates without assignment data show neutral calendar cell (no density bars).
- Rule: Driver/Operator Schedule calendar density markers communicate job count per day.
- Trigger: Rendering calendar month on Driver/Operator Schedule (FR-DRV-008).
- Expected outcome: Dates with scheduled/assigned jobs show colored horizontal bars under the date number; number of bars reflects job count up to maximum visible markers per policy (parallel to rental vendor FR-VENDOR-011); bar color indicates job status (green = started/in-progress; orange = upcoming/scheduled; red = completed or policy-defined state); operator can see at a glance which days have work and how many jobs.
- Exception handling: If job count exceeds visible bar limit, overflow indicator per policy (for example 3-dot overflow); if data unavailable, date shows no markers.
- Rule: Operator booking flow is customer-demand-driven.
- Trigger: When booking opportunities are generated and distributed.
- Expected outcome: Booking demand originates only from customer app booking requests; routing follows affiliation mode — Under Vendor: vendor assigns committed work; Independent: L2B sends requests for operator Accept/Decline (FR-DRV-022, FR-DRV-023).
- Exception handling: Route violations blocked (vendor-linked operators cannot receive L2B direct intake; Independent operators cannot receive vendor-assigned intake on Home).
- Rule: Operator work commitment authority is mode-locked.
- Trigger: When a booking is offered or committed to a Driver/Operator.
- Expected outcome: Under Vendor operators receive **committed assignments** from linked vendor only; Independent L2B Driver/Operator receive **booking requests** from L2B and must **Accept** (Home Booking Orders or Quick Booking) before job is committed — no third-party pre-assignment.
- Exception handling: Cross-mode assignment or intake attempts rejected per policy.
- Rule: Language selection is mandatory for all users at app entry.
- Trigger: First app launch before role selection or registration starts.
- Expected outcome: User selects one language from supported options (English, Hindi, Kannada, Telugu) and app content follows selected language.
- Exception handling: If user does not select a language, app blocks continuation and prompts language selection.
- Rule: Informational onboarding walkthrough is common for all user roles.
- Trigger: After mandatory language selection.
- Expected outcome: User sees onboarding pages with app value messaging and can proceed via Next/Get Started or Skip.
- Exception handling: If user exits mid-walkthrough, app resumes from the saved onboarding state on next launch until completed/skipped.
- Rule: Customer redirect is optional and non-blocking for vendor-side onboarding.
- Trigger: User taps "Are you Customer?" during common onboarding.
- Expected outcome: User is redirected to customer app Play Store listing.
- Exception handling: If redirect target cannot open, user remains in current onboarding screen and receives retry guidance.
- Rule: Mobile signup and OTP verification are common and mandatory for all roles.
- Trigger: After common onboarding walkthrough completion/skip.
- Expected outcome: User enters mobile number, accepts terms/privacy, requests OTP, and verifies OTP before continuing.
- Exception handling: Invalid number, unchecked consent, wrong OTP, or expired OTP blocks progression and shows corrective feedback.
- Rule: Post-OTP onboarding choice is common and mandatory before role-specific data capture starts.
- Trigger: Immediately after successful OTP verification.
- Expected outcome: User selects either self-registration ("Register Yourself") or assisted-registration ("Contact us to Register").
- Exception handling: If dialog action fails, user remains on same decision step with retry option.
- Rule: Assisted registration path connects user to L2B support team.
- Trigger: User chooses "Contact us to Register".
- Expected outcome: User is connected to L2B customer care channel for guided registration.
- Exception handling: If support connection is unavailable, user sees fallback options and can proceed with "Register Yourself".
- Rule: Role selection is mandatory and single-select before role-specific onboarding starts.
- Trigger: User proceeds via "Register Yourself" path to Role Selection screen.
- Expected outcome: User selects exactly one role (Vendor/Owner or Operator/Driver) and continues to corresponding flow; common entry path (language through OTP and registration choice) is identical for all users up to this screen.
- Exception handling: If no role is selected, Continue remains disabled and user is prompted to choose a role.
- Rule: Vendor category selection is mandatory and single-select after Vendor/Owner role choice.
- Trigger: User enters vendor onboarding after selecting Vendor/Owner role.
- Expected outcome: Vendor selects exactly one category (Materials Vendor or Rental Vendor), and onboarding is routed accordingly.
- Exception handling: If no category is selected, Continue remains disabled and user is prompted to select a category.
- Rule: Vendor registration type declaration is mandatory via company dropdown.
- Trigger: During vendor basic profile onboarding on Vendor Basic Information screen.
- Expected outcome: Vendor selects exactly one option on "Is this a company?" — "Yes, it's a company" registers as Company vendor; "No, it is not a company" registers as Individual vendor/seller; subsequent verification/limits follow selected path.
- Exception handling: If dropdown selection is missing, progression is blocked until an option is chosen.
- Rule: Company type selection is mandatory for Company registration.
- Trigger: Vendor selects "Yes, it's a company" on Is this a company? dropdown.
- Expected outcome: Vendor selects one company type before continuing (example options: Sole Proprietorship, LLP, Pvt. Ltd, Others).
- Exception handling: If company type is not selected, progression is blocked and user is prompted to choose company type.
- Rule: Machine count declaration follows registration-type limits at onboarding.
- Trigger: Vendor enters number of machines in vendor basic profile step.
- Expected outcome: Company vendors can declare any machine count; individual vendors can declare up to 5 machines.
- Exception handling: If individual vendor enters count greater than 5, progression is blocked and user is prompted to reduce machine count to 5 or less.
- Rule: Rental vendor must complete machine-level details for declared machine count.
- Trigger: Vendor enters "List all your machineries" screen in rental onboarding.
- Expected outcome: Vendor provides mandatory fields for each machine (machine name/type, capacity, registration/serial number) and uploads required documents.
- Exception handling: Incomplete machine entries or missing mandatory documents block progression and show corrective prompts.
- Rule: Per-machine compliance documents are mandatory in rental onboarding.
- Trigger: Vendor submits machine listing entry.
- Expected outcome: Required documents are attached for each listed machine (RC, insurance, and applicable certificate documents as configured by policy).
- Exception handling: Unsupported file type/size or missing document blocks submission of that machine entry.
- Rule: Vendor self-operator eligibility declaration is mandatory in rental flow.
- Trigger: Immediately after completing rental machine listing.
- Expected outcome: Vendor selects exactly one option: has skill/legal eligibility to operate, or does not have skill/legal eligibility.
- Exception handling: If no option is selected, progression is blocked until one option is chosen.
- Rule: Self-operator choice controls downstream assignment logic for vendor-listed machines.
- Trigger: When defining operation/driver assignment policy for listed machines.
- Expected outcome:
  - If vendor selects "Yes, I have the skill", vendor can be considered as assignable operator subject to legal-document verification policy.
  - If vendor selects "No, I don't have the skill", machine operations must rely on driver/operator assignment model.
- Exception handling: If legal eligibility documents for self-operation are missing/invalid, self-operation path is blocked until compliance is completed.
- Rule: Individual vendor lists driving/operating skills on Your Skills to self-operate own fleet vehicles.
- Trigger: Individual rental vendor declared self-operator eligibility (FR-VENDOR-004 Yes path) and needs to drive/operate listed machines on own fleet.
- Expected outcome: Vendor adds and maintains skill entries on Individual Vendor Your Skills (machine type, experience, DL number, type-specific attributes); listed skills support assigning self as Operator/Driver on Rental Vendor Fleet cards where policy allows.
- Exception handling: Missing or invalid skill/DL data blocks self-assignment on fleet until skill is added or corrected.
- Rule: Your Skills is Individual rental vendor only.
- Trigger: Company or Individual vendor accesses profile menu or skills module.
- Expected outcome: Your Skills menu row and screen available only for Individual rental vendor; Company vendor manages operator skills via Manage Team / Team Member Detail, not Your Skills.
- Exception handling: Company vendor must not see Your Skills row.
- Rule: Individual skill entries are deletable from Your Skills list.
- Trigger: Individual vendor swipes left on a skill card and taps Delete.
- Expected outcome: Skill entry is removed from vendor's skills list; self-assignment eligibility for that machine type may be affected per policy.
- Exception handling: Delete confirmation dialog policy TBD if product requires confirmation before removal.
- Rule: Rental vendor KYC is required for order eligibility (common for Company and Individual).
- Trigger: After onboarding progression and before order assignment/receipt lifecycle.
- Expected outcome: Vendor with completed and verified KYC can receive orders.
- Exception handling: If KYC is skipped or incomplete, vendor can access app but cannot receive orders until KYC is completed.
- Rule: KYC form has mandatory identity, tax, and bank fields based on registration type.
- Trigger: Vendor selects "Complete KYC now".
- Expected outcome: Vendor provides required IDs and uploads supporting documents for their type (Company or Individual), then submits bank payout details for verification.
- Exception handling: Missing required values, invalid formats, or missing/invalid document uploads block submission until corrected.
- Rule: Verification progress visibility must be available to rental vendor (Company and Individual).
- Trigger: After submission of profile, machine, and KYC/payment details.
- Expected outcome: Vendor can view section-wise approval statuses (for example Approved/Pending) and understand current onboarding verification stage.
- Exception handling: If any section is not approved, related status remains non-approved and order eligibility follows gating rules.
- Rule: Rental vendor onboarding UI path is shared for Company and Individual until verification is complete.
- Trigger: User completes Vendor/Owner -> Rental Vendor onboarding as Company or Individual registration type.
- Expected outcome: Same screen sequence from Language Selection through Vendor Profile Verification Status; only registration-type rules (machine count cap, company type, KYC field subset) differ—not separate duplicate onboarding UIs per type.
- Exception handling: Materials vendor branch and Driver/Operator journeys use different paths after role or category selection.
- Rule: Company vendor home dashboard must reflect current operational snapshot.
- Trigger: Company vendor opens app home after onboarding/authentication.
- Expected outcome: Home shows current earning, active fleet count, total completed tasks, upcoming bookings, projected earnings, and notification count.
- Exception handling: If any metric source is unavailable, dashboard displays fallback/last-known values with non-blocking status messaging.
- Rule: Company vendor bottom navigation has four fixed tabs.
- Trigger: Company vendor enters operational app shell.
- Expected outcome: Tabs shown are Calendar, Home, Earning, and Fleet; each tab routes to its corresponding module.
- Exception handling: If module data fails to load, tab remains accessible and shows non-blocking error/empty state within that module.
- Rule: Calendar status colors must map consistently to booking lifecycle states.
- Trigger: Company vendor views accepted bookings in Calendar module.
- Expected outcome:
  - Green indicates started/in-progress work
  - Yellow indicates upcoming scheduled booking
  - Red indicates completed work
- Exception handling: If booking status cannot be resolved, item is shown with neutral fallback state and excluded from color-based summaries until corrected.
- Rule: Calendar date marker density must communicate booking count with overflow handling.
- Trigger: Rendering date cells in company vendor calendar.
- Expected outcome:
  - Number of bars on a date equals number of bookings up to a maximum visual count of 3
  - If a date has more than 3 bookings, calendar shows a 3-dot overflow indicator to represent additional bookings
- Exception handling: If booking count data is unavailable for a date, no density marker is shown and date defaults to neutral display.
- Rule: Rental vendor receives two booking categories.
- Trigger: Booking generated from customer demand flow.
- Expected outcome: Booking is classified as Quick Booking or Schedule Booking and processed with respective interaction logic for Company or Individual rental vendor.
- Exception handling: Unclassified booking is held from vendor action queue until type is resolved.
- Rule: Quick Booking is a foreground-priority interaction.
- Trigger: Quick Booking arrives while rental vendor (Company or Individual) is active in app.
- Expected outcome: Rental Vendor Quick Booking screen takes over current screen immediately for vendor action.
- Exception handling: If takeover fails, vendor receives high-priority fallback alert and can open pending quick booking from notification queue.
- Rule: Schedule Booking is handled through Home booking queue.
- Trigger: Booking is classified as Schedule Booking.
- Expected outcome: Request is shown under Home > Booking Orders instead of takeover flow, where rental vendor (Company or Individual) can review and accept/decline.
- Exception handling: If home queue is unavailable, scheduled booking is retained in pending state and surfaced via retry/notification fallback.
- Rule: Upcoming Booking See-all page provides lifecycle segmented tracking.
- Trigger: Rental vendor taps See all in Home > Upcoming Booking.
- Expected outcome: Vendor can switch between Upcoming, Active, and Completed tabs and view corresponding booking cards (same UI for Company and Individual).
- Exception handling: If a segment has no data, the tab remains accessible and shows an empty-state message.
- Rule: Active Booking detail supports live task operations and odometer evidence.
- Trigger: Rental vendor selects a booking from Active tab on Rental Vendor Upcoming Booking See All.
- Expected outcome: Active Booking detail opens with booking card (machine, date range, extended-time note if applicable, registration, payment mode), map with Get Direction, pickup/delivery addresses, Resume when task is paused (operator completes FR-DRV-015 resume flow), End Task to close job, and Odometer Logs section with date-grouped entries (Start Reading, Pause with time/reason/thumbnail from operator FR-DRV-014, Resume with time/thumbnail from operator FR-DRV-015, End Reading) plus Download Logs.
- Exception handling: If odometer log media is unavailable for an entry, entry remains listed with available metadata; Download Logs handles empty or partial log sets per policy.
- Rule: Completed tab provides historical, non-operational booking records.
- Trigger: Vendor selects Completed tab in booking lifecycle page.
- Expected outcome: Completed list shows past bookings with machine details, date/time range, amount/payment mode, and any dispute marker where applicable.
- Exception handling: If no completed records exist, Completed tab shows an empty history state.
- Rule: Completed booking detail page must provide auditable order closure data.
- Trigger: Vendor taps a booking in Completed tab.
- Expected outcome: Detail page surfaces booking lifecycle timestamps, assigned machine/operator summary, location context, billing breakdown, and post-job evidence/review information.
- Exception handling: If specific evidence data (for example odometer images/logs) is unavailable, section remains visible with a no-data state while core order and bill details remain accessible.
- Rule: Customer-initiated rental extension requires vendor approval.
- Trigger: Active rental is nearing end and customer submits extension request from customer app.
- Expected outcome: Rental vendor (Company or Individual) receives extension request with proposed new end date/time and extension amount; vendor can Accept or Decline.
- Exception handling: If vendor does not respond within policy window, extension request expires or follows configured auto-handling rule.
- Rule: Accepted extension updates booking and billing state.
- Trigger: Vendor taps Accept on extension request.
- Expected outcome: Booking end date/time is extended to requested window and extension amount is reflected in order billing (including completed order bill summary where applicable).
- Exception handling: If payment or assignment validation fails on accept, extension is not applied and vendor receives corrective feedback.
- Rule: Earning tab is the rental vendor wallet and incentive management hub.
- Trigger: Rental vendor (Company or Individual) selects Earning from bottom navigation.
- Expected outcome: Vendor can view wallet balance, incentive amount/progress, monthly order/sale stats, incentive guidance, and recent transactions (same UI for both registration types).
- Exception handling: If wallet/transaction services are unavailable, page shows retry-safe fallback while preserving last-known values where possible.
- Rule: Rental vendor transfer destination is restricted to affiliated operators only.
- Trigger: Rental vendor initiates Transfer from wallet actions.
- Expected outcome: Transfer can be sent only to Driver/Operator profiles registered under the same vendor account in the app.
- Exception handling: Attempts to transfer to non-affiliated recipients are blocked with policy guidance.
- Rule: Add Money increases rental vendor wallet balance through validated top-up.
- Trigger: Rental vendor selects Add Money from Earning tab and submits a valid amount.
- Expected outcome: Wallet balance increases after successful top-up transaction; funds can be used for orders and operator salary payouts per wallet policy.
- Exception handling: Invalid/zero amount or failed payment blocks top-up and shows corrective feedback without balance change.
- Rule: Withdraw and Transfer require sufficient wallet balance.
- Trigger: Rental vendor initiates Withdraw or Transfer from Earning tab.
- Expected outcome: Vendor may use Add Money first to fund wallet; withdrawal/transfer amount cannot exceed available wallet balance.
- Exception handling: Insufficient balance blocks submission with corrective feedback.
- Rule: Withdraw debits rental vendor wallet on successful payout.
- Trigger: Rental vendor submits valid withdrawal amount on Withdraw Money screen.
- Expected outcome: Wallet balance decreases after successful withdrawal processing; transaction appears in recent transactions.
- Exception handling: Invalid/zero amount, insufficient balance, or failed payout keeps balance unchanged and shows corrective feedback.
- Rule: Transfer requires mandatory affiliated team-member selection.
- Trigger: Rental vendor submits Transfer Money with amount and recipient.
- Expected outcome: Funds move from vendor wallet to selected Driver/Operator registered under the same vendor; both sides reflect transaction in history.
- Exception handling: Missing recipient, non-affiliated recipient, invalid amount, insufficient balance, or failed transfer blocks completion.
- Rule: Fleet tab is the operational source of truth for listed machines post-onboarding.
- Trigger: Rental vendor opens Fleet from bottom navigation after onboarding.
- Expected outcome: Vendor can view and manage all machines already listed; fleet reflects current machine and operator assignment state.
- Exception handling: If fleet data is unavailable, screen shows retry-safe fallback or empty fleet state.
- Rule: Company vendor may add machines from Fleet without individual listing cap.
- Trigger: Company vendor taps Add Machine on Your Fleet.
- Expected outcome: New machine can be added per company unlimited listing policy (FR-LIST-001).
- Exception handling: Individual vendor cap rules do not apply to company vendor accounts.
- Rule: Individual vendor fleet listing capped at five machines.
- Trigger: Individual vendor taps Add Machine on Your Fleet when fleet already has five machines.
- Expected outcome: Add Machine is blocked; vendor cannot exceed max 5 machine listings per Individual registration policy.
- Exception handling: Vendor may delete a machine to add a different one within cap.
- Rule: Individual excavator fleet cards use single operator slot.
- Trigger: Individual vendor views excavator-type fleet card on Your Fleet.
- Expected outcome: Card shows one Operator row with Select (unassigned) or Change (assigned); no Primary/Secondary/Tertiary slots.
- Exception handling: Company multi-slot excavator assignment rules do not apply to Individual vendor fleet cards.
- Rule: Fleet operator assignment must use affiliated Driver/Operator only.
- Trigger: Rental vendor uses Select or Change on any operator/driver slot for a fleet machine.
- Expected outcome: Assignment is limited to operators registered under the same vendor account.
- Exception handling: Non-affiliated operator selection is blocked.
- Rule: Fleet cards display insurance status where applicable.
- Trigger: Fleet machine record includes insurance metadata.
- Expected outcome: Card shows insurance state (for example Active till [date]) for supported machine types.
- Exception handling: If insurance metadata is missing, insurance row is hidden or shown as unavailable per policy.
- Rule: Machine delete, disable, and resume are managed only from Your Fleet.
- Trigger: Rental vendor attempts to remove, pause, or re-enable a fleet machine.
- Expected outcome: Vendor must navigate to Rental Vendor Fleet (Your Fleet); actions are not available from Home widgets alone.
- Exception handling: If vendor is not on Fleet screen, direct to Fleet for machine lifecycle actions.
- Rule: Disabled fleet cards hide operator assignment actions.
- Trigger: Fleet machine is in disabled state.
- Expected outcome: Card text is greyed; machine type shows (Disabled) suffix; Select/Change links are not shown; assigned operator/driver names remain visible in grey; swipe reveals Delete and Resume only (not Disable).
- Exception handling: Resume returns card to active state with Select/Change restored per assignment state.
- Rule: Fleet card actions are revealed by swipe left or hard press.
- Trigger: Vendor swipes left or hard presses a fleet machine card on Your Fleet.
- Expected outcome: Behind-card action strip appears with Delete plus Disable (active card) or Delete plus Resume (disabled card).
- Exception handling: Dismissing reveal (swipe back or tap away) hides actions without changing machine state.
- Rule: Delete permanently removes machine from fleet and bookings.
- Trigger: Vendor confirms Delete in fleet machine confirmation dialog.
- Expected outcome: Machine is removed from vendor fleet and excluded from future bookings permanently.
- Exception handling: Failed delete keeps prior fleet state and shows corrective feedback.
- Rule: Disable temporarily pauses machine for bookings (maintenance).
- Trigger: Vendor confirms Disable in fleet machine confirmation dialog.
- Expected outcome: Machine is marked disabled (greyed card label, for example Excavators (Disabled)) and excluded from new bookings until resumed.
- Exception handling: Vendor should use Disable instead of Delete when pausing for maintenance.
- Rule: Resume re-enables a disabled fleet machine.
- Trigger: Vendor confirms Resume on a disabled machine after reveal.
- Expected outcome: Machine returns to active state and is eligible for bookings per policy.
- Exception handling: Failed resume keeps disabled state.
- Rule: Fleet machine lifecycle actions require confirmation dialog.
- Trigger: Vendor taps Delete, Disable, or Resume after card reveal, or initiates bulk delete.
- Expected outcome: Confirmation dialog must be acknowledged before state change; cancel dismisses without change.
- Exception handling: No silent delete/disable/resume/bulk delete.
- Rule: Bulk delete removes all fleet machines at once.
- Trigger: Vendor taps Delete Machines footer on Your Fleet and confirms bulk dialog.
- Expected outcome: All listed fleet machines are deleted per confirmation policy.
- Exception handling: Cancel or failed bulk operation keeps prior fleet unchanged.
- Rule: Declining a booking requires a mandatory reason.
- Trigger: Vendor taps Decline on Rental Vendor Quick Booking or Schedule Booking request.
- Expected outcome: Decline Booking dialog opens; vendor must select one predefined reason before Confirm Decline; booking is rejected only after valid confirmation.
- Exception handling: Cancel dismisses dialog without declining; incomplete reason (or missing Other explanation) blocks Confirm Decline.
- Rule: Other decline reason requires free-text explanation.
- Trigger: Vendor selects Other in decline reason dropdown.
- Expected outcome: Multi-line explanation field is shown and required; Confirm Decline stays disabled until non-empty explanation is entered.
- Exception handling: Switching from Other to a predefined reason hides explanation requirement for that submission.
- Rule: Help action routes vendor to Help and Support hub.
- Trigger: Vendor taps Help on any screen that exposes Help action.
- Expected outcome: Vendor lands on Help and Support with access to raise ticket, call support, live chat, and ticket history.
- Exception handling: If support services are temporarily unavailable, user sees retry-safe or fallback messaging per channel.
- Rule: Support tickets are scoped to the authenticated vendor account.
- Trigger: Vendor raises a ticket or opens ticket history.
- Expected outcome: New tickets are created under vendor identity; ticket history lists only that vendor's tickets with status context.
- Exception handling: Failed ticket submission keeps draft or shows error without creating duplicate orphan records per policy.
- Rule: Call support uses configured L2B support contact.
- Trigger: Vendor selects Call Support from Help and Support.
- Expected outcome: Device initiates call to official support number (or shows contact if calling is unavailable on device).
- Exception handling: If dialer/call permission is denied, show alternate contact guidance.
- Rule: Live chat connects vendor to L2B support in real time when available.
- Trigger: Vendor selects Live Chat from Help and Support.
- Expected outcome: Chat session opens for vendor-to-support conversation tied to vendor account context.
- Exception handling: If chat is offline/unavailable, show unavailable state and direct vendor to ticket or call options.
- Rule: Profile photo on Home opens profile menu drawer.
- Trigger: Vendor taps profile photo on rental vendor Home Dashboard header (Company or Individual).
- Expected outcome: Left navigation drawer overlay opens with vendor identity header and account menu items (FR-VENDOR-028).
- Exception handling: Drawer closes on back/outside tap without changing underlying Home state.
- Rule: Profile menu header shows vendor identity and company identifier.
- Trigger: Profile menu drawer is opened for Company or Individual rental vendor.
- Expected outcome: Drawer displays vendor display name, profile photo, and Company ID badge (for example 10298 Company Id) as platform vendor account identifier for all rental vendors.
- Exception handling: If identity fields are loading, show safe loading/placeholder state until data is available.
- Rule: Individual profile menu includes Your Skills row.
- Trigger: Individual rental vendor opens Profile Menu drawer.
- Expected outcome: Menu includes Your Skills row after Your machines and before Manage team; tap opens Individual Vendor Your Skills (FR-VENDOR-036).
- Exception handling: Company rental vendor drawer must not show Your Skills row.
- Rule: Profile menu navigation stays within authenticated vendor session.
- Trigger: Vendor selects any menu row in profile drawer.
- Expected outcome: Vendor is routed to the selected module while session remains active.
- Exception handling: Unauthorized or unavailable module shows corrective message and keeps vendor in authenticated app context.
- Rule: Drawer Help and screen Help use the same support hub.
- Trigger: Vendor selects Help from profile menu drawer or taps Help on an operational screen.
- Expected outcome: Both entry points open Help and Support (FR-VENDOR-027).
- Exception handling: If support hub is unavailable, show channel-specific fallback messaging.
- Rule: Log Out requires confirmation before session ends.
- Trigger: Vendor taps Log Out in profile menu drawer footer.
- Expected outcome: Log Out confirmation dialog opens; Cancel dismisses without logout; Log out clears session and returns to pre-login flow.
- Exception handling: If logout fails due to connectivity after confirmation, show retry guidance and keep session policy-safe state.
- Rule: Support ticket and live chat use shared ticket concern taxonomy.
- Trigger: Vendor opens Raise Ticket or Live Chat pre-chat form.
- Expected outcome: Same concern category list is available (Payment & Billing, Delivery Partner, Rental Machine, Material Order, Account & Profile, Operator, Vendor Support, Document & Invoice, Offers/Cashback, Security & Safety, Location/Address, Other).
- Exception handling: Missing category selection blocks submit/chat start.
- Rule: Raise Ticket submit requires complete mandatory fields.
- Trigger: Vendor completes Raise Ticket form.
- Expected outcome: Submit enabled only when ticket concern, order ID, and issue description are provided; successful submit creates vendor-scoped ticket visible in Ticket History.
- Exception handling: Incomplete form keeps Submit disabled.
- Rule: Ticket History groups tickets by recency and shows status badges.
- Trigger: Vendor opens Ticket History.
- Expected outcome: Empty state when no tickets; otherwise Recent tickets and Past tickets sections with per-ticket ID, status (Pending, On Hold, Resolved), date, order ID, and topic.
- Exception handling: Load failure shows retry-safe state.
- Rule: Live Chat requires pre-chat context before session starts.
- Trigger: Vendor taps Chat now on Live Chat submit screen.
- Expected outcome: Active chat opens with selected concern, order ID, pinned order context card, and messaging; End Chat terminates session.
- Exception handling: Missing required pre-chat fields keep Chat now disabled.
- Rule: Referral code is copyable and tied to vendor rewards policy.
- Trigger: Vendor uses Refer & Earn copy or Refer now.
- Expected outcome: Referral code can be shared; reward (for example ₹200 cashback) applies per verified referral policy.
- Exception handling: Copy/share failure shows corrective feedback.
- Rule: Vendor association pairs operator via Company Id on registration.
- Trigger: Driver/Operator checks "Are you associated with a company?" and submits valid Company Id on Tell us about yourself (FR-DRV-002).
- Expected outcome: Operator account links to rental vendor whose platform Company Id matches; operator eligible for vendor assignment and appears on Rental Vendor Manage Team when approved (FR-VENDOR-034, FR-VENDOR-021).
- Exception handling: Unknown Company Id shows error guidance; operator remains unaffiliated until valid Id entered or checkbox unchecked for Independent path.
- Rule: Team invite code is a separate vendor pairing channel (optional).
- Trigger: Driver/Operator uses invite code from Invite Team Member screen (FR-VENDOR-035) where product supports that path.
- Expected outcome: Team member links to vendor for assignment and wallet transfer eligibility per affiliated-operator rules when invite-code pairing is used.
- Exception handling: Invalid or expired code shows error guidance. Primary Under Vendor path on self-registration is Company Id entry on Tell us about yourself (not the L2B-74829-style invite code field).
- Rule: Profile Menu Manage team opens Manage Team hub, not Invite Team Member.
- Trigger: Vendor selects Manage team from profile menu drawer.
- Expected outcome: Rental Vendor Manage Team (FR-VENDOR-034) opens directly for roster and machine assignment; Invite Team Member is a separate screen (FR-VENDOR-035), not the parent or landing screen for Manage team.
- Exception handling: None; incorrect routing is a product defect.
- Rule: Manage team lists vendor-affiliated operators only.
- Trigger: Vendor views Manage Team screen.
- Expected outcome: Only Driver/Operator accounts registered under the vendor appear; same affiliation model as wallet transfer (FR-VENDOR-021) and booking assignment.
- Exception handling: Empty team state when no members joined yet.
- Rule: Individual rental vendor team size cap.
- Trigger: Individual rental vendor adds or receives a new Driver/Operator affiliation (Manage Team/Add Member/invite or Company Id pairing).
- Expected outcome: Individual rental vendor can have a maximum of **3** affiliated Driver/Operator members; Company vendor remains uncapped.
- Exception handling: 4th affiliation attempt is blocked with limit-reached guidance.
- Rule: Assign machine vs Change reflects assignment state.
- Trigger: Vendor views a team member card on Manage Team.
- Expected outcome: No machines assigned shows Assign machine link; existing assignments show Change link.
- Exception handling: None.
- Rule: Team member machine priority uses ordered selection slots.
- Trigger: Vendor confirms Select on Select Machine for Operator/Driver modal.
- Expected outcome: Selection order 1 = primary, 2 = secondary, 3 = tertiary (up to three machines per team member per design); team card shows labels such as (Primary Machine), (Secondary Machine), (Tertiary Machine).
- Exception handling: Invalid or incomplete selection blocks Select per policy.
- Rule: Selectable machines for team assignment come from vendor fleet.
- Trigger: Vendor opens Select Machine modal from Manage Team.
- Expected outcome: Machine options reflect vendor fleet inventory (FR-VENDOR-025); Individual vendor sees up to 5 machines per fleet cap.
- Exception handling: No fleet machines available shows empty guidance.
- Rule: Tapping team member card opens operator detail.
- Trigger: Vendor taps team member card on Manage Team (card body, distinct from Assign machine or Change links).
- Expected outcome: Rental Vendor Team Member Detail opens for that affiliated operator with read-only profile sections.
- Exception handling: If operator data fails to load, show retry-safe error state.
- Rule: Team member detail is read-only for vendor.
- Trigger: Rental vendor views Rental Vendor Team Member Detail.
- Expected outcome: Vendor can review operator KYC, bank, and assigned machine skills; no edit actions on this screen unless product adds later.
- Exception handling: Missing sections hidden or shown as unavailable per policy.
- Rule: Operator detail sensitive fields are masked.
- Trigger: Team Member Detail renders operator KYC and bank sections.
- Expected outcome: Aadhaar, PAN, account number, and mobile linked to bank display masked (aligned with operational KYC view masking policy).
- Exception handling: Unavailable fields omitted or marked unavailable.
- Rule: Assigned machines on detail reflect Manage Team priorities.
- Trigger: Team Member Detail shows Skills & Assigned Machines.
- Expected outcome: Sub-cards labeled (Primary), (Secondary), (Tertiary) with machine type, capacity, experience, and DL number per assignment from Manage Team.
- Exception handling: No assignments shows empty or guidance to Assign machine on Manage Team.
- Rule: FAQ is self-serve help content, not a support ticket channel.
- Trigger: Vendor opens FAQ from Profile Menu.
- Expected outcome: Vendor reads expandable Q&A without creating a support ticket; escalated issues still use Help and Support (FR-VENDOR-027).
- Exception handling: If FAQ content fails to load, show retry-safe empty/error state.
- Rule: Policies and Terms are read-only legal content.
- Trigger: Vendor opens Policies (or Terms & Services when documented) from Profile Menu.
- Expected outcome: Vendor can review legal text in-app; no edit actions on policy content.
- Exception handling: If policy content unavailable, show fallback message and retry option.
- Rule: Settings permissions toggles map to device/app permission controls.
- Trigger: Rental vendor changes a permission toggle on Settings screen (Company or Individual).
- Expected outcome: Corresponding system permission is requested or updated per OS policy; toggle state reflects granted/denied status.
- Exception handling: If OS denies permission, toggle reverts or shows guidance to enable in device settings.
- Rule: Account screen shows vendor profile and company details for rental vendor.
- Trigger: Vendor selects Account from profile menu drawer.
- Expected outcome: Account screen displays current profile photo, Profile Info, and Company info section for the authenticated rental vendor; Company vendor Profile Info shows name and phone; Individual vendor Profile Info shows name, phone, and email.
- Exception handling: If account data fails to load, show retry-safe error state without exposing another vendor's data.
- Rule: Individual Account Company info section shown per current design.
- Trigger: Individual rental vendor opens Account screen.
- Expected outcome: Company info section displays company name and email as in current design; field purpose and edit rules for non-company registrations pending product decision (Section 13 open question).
- Exception handling: If section data unavailable, show retry-safe state.
- Rule: Profile Info and Company info use separate edit entry points.
- Trigger: Vendor taps Edit on Profile Info or Update on Company info.
- Expected outcome: Vendor can modify fields in the respective section per validation policy (edit flow details TBD if separate screens).
- Exception handling: Invalid phone/email or failed save shows corrective feedback and preserves prior values.
- Rule: Operational KYC screen is read-only.
- Trigger: Vendor opens KYC from Profile Menu after onboarding.
- Expected outcome: Vendor can view submitted KYC and bank details only; no inline edit on this screen.
- Exception handling: KYC changes, if ever allowed, follow separate onboarding or re-verification policy (not this view).
- Rule: Operational KYC Kyc details rows follow registration type.
- Trigger: Rental vendor opens operational KYC (View) from Profile Menu.
- Expected outcome: Company vendor sees Company PAN card + number and GST number; Individual vendor sees Aadhar Card + number and PAN card + number; Bank details card is the same structure for both.
- Exception handling: Missing document rows hidden or shown as unavailable per policy.
- Rule: Operational KYC data reflects onboarding submission.
- Trigger: Rental vendor opens Rental Vendor KYC (View).
- Expected outcome: Displayed values match vendor's submitted Vendor KYC / verification-approved records for their registration type (Company PAN/GST vs Individual Aadhar/PAN).
- Exception handling: If KYC was skipped or incomplete, show empty/error/redirect state per policy (TBD).
- Rule: Sensitive bank fields must be masked in operational KYC view.
- Trigger: Operational KYC screen renders account number and mobile linked to bank.
- Expected outcome: Values show masked prefixes with only trailing digits visible (for example ********9294, *******09).
- Exception handling: If value unavailable, field is hidden or shown as unavailable per policy.
- Rule: Viewing operational KYC does not change order eligibility.
- Trigger: Vendor views KYC screen from Profile Menu.
- Expected outcome: KYC completion and verification status unchanged; order eligibility still governed by existing KYC rules.
- Exception handling: None beyond standard session handling.
- Rule: Accepting Quick Booking requires assignment confirmation.
- Trigger: Rental vendor taps Accept on Quick Booking.
- Expected outcome: Rental Vendor Assign Machine bottom sheet opens; vendor selects one machine and one operator/driver before Confirm; Company uses affiliated operators with fleet assignment labels (for example Primary); Individual may additionally select self as (Me) when self-operator eligible (FR-VENDOR-004, FR-VENDOR-036).
- Exception handling: If machine/operator selection is incomplete, Confirm remains blocked until required assignment is completed.
- Rule: Individual Quick Booking operator dropdown includes self (Me) when eligible.
- Trigger: Individual rental vendor opens Assign Machine bottom sheet during Quick Booking Accept and declared self-operator eligibility (FR-VENDOR-004 Yes path) with matching Your Skills policy.
- Expected outcome: Operator dropdown lists vendor self as Name (Me) in addition to affiliated Driver/Operator options (for example Name (Primary)).
- Exception handling: If vendor not self-operator eligible, (Me) option is not shown; team operators only.
- Rule: Quick Booking assign machine list follows fleet cap.
- Trigger: Rental vendor opens Assign Machine bottom sheet during Quick Booking Accept.
- Expected outcome: Machine options reflect Rental Vendor Fleet inventory; Individual vendor sees at most 5 machines per fleet listing policy.
- Exception handling: No fleet machines available shows empty guidance; Confirm blocked until valid machine selected.

### 8.3 Data Lifecycle

- Create/Read/Update/Delete behavior:
- Archival/deletion policy:
- Data retention policy:

## 9) App Experience and UX

### Flow Diagram Index


| #     | Diagram                                                                     | Section                                                                                                                                                                                                             |
| ----- | --------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 1     | Product ecosystem                                                           | [6](#6-user-journeys-and-user-stories)                                                                                                                                                                              |
| 2–4   | Common entry · Materials entry/onboarding · Materials operations Home + nav | [9.4](#94-common-screens-all-roles) · [Materials entry](#materials-vendor-entry-path) · [Materials onboarding](#feature-materials-vendor-onboarding) · [Materials operations](#feature-materials-vendor-operations) |
| 5     | Rental onboarding pipeline                                                  | [9.5](#95-vendor-screens-role-specific)                                                                                                                                                                             |
| 6–7   | Rental bottom nav · Home dashboard                                          | [9.5](#feature-home-dashboard-and-bottom-navigation)                                                                                                                                                                |
| 8–11  | Quick Booking · Scheduled queue · Lifecycle · Extension                     | [9.5](#feature-quick-booking)                                                                                                                                                                                       |
| 12    | Vendor wallet                                                               | [9.5](#feature-vendor-wallet)                                                                                                                                                                                       |
| 13–15 | Manage Team · Profile Menu · Help and Support                               | [9.5](#feature-manage-team)                                                                                                                                                                                         |
| 16–17 | Operator onboarding · Affiliation fork                                      | [9.6](#feature-operator-onboarding)                                                                                                                                                                                 |
| 18–25 | Operator nav · Lifecycle · Start/End/Pause · Independent intake · Wallet · Profile | [9.6](#96-driveroperator-screens-role-specific) · [Independent intake](#feature-independent-operator-booking-intake)                                                                                              |


> **Documenting screens (Company vs Individual rental):**
>
> - **Onboarding** (Language Selection through Profile Verification Status): one **shared spec**; add **Individual deltas** only when UI or behavior differs.
> - **Post-verification operations:** if UI/behavior **matches** Company vendor, document **once** under **Rental Vendor Shared Operational Screens (Company + Individual)** and apply to both roles. Do **not** duplicate full specs in Company and Individual sections.
> - **Individual-only** or **Company-only** screens get a full spec in the relevant role section (or a delta block pointing to shared spec + fork table).
> - When comparing a new Individual design to Company: identical → extend shared spec with "Applies to Individual"; same shell with differences → fork table on shared spec; wholly different → new Individual-only spec.

**Post-verification fork:** After Vendor Profile Verification Status, rental vendors enter **operational** app experience. Many operational screens are shared between Company and Individual; role-specific rules (for example 5-machine cap) are captured in fork tables on shared specs or in role sections.

#### Rental Vendor Shared Operational Screens (Company + Individual)

- Scope: Post-verification screens **identical or near-identical** for Company and Individual rental vendors—document once here
- Pattern: Individual Vendor Operational Screens **reference** shared specs; add full duplicate specs only when UI/behavior materially diverges

#### Feature: Profile Menu and Account

```mermaid
flowchart TD
  profileMenu[RentalVendor_ProfileMenu] --> account[Account]
  profileMenu --> kycView[KYC View]
  profileMenu --> fleet[Your Fleet]
  profileMenu --> skills[Your Skills Individual only]
  profileMenu --> team[Manage Team]
  profileMenu --> help[Help and Support]
  profileMenu --> language[Language]
  profileMenu --> refer[Refer and Earn]
  profileMenu --> faq[FAQs]
  profileMenu --> terms[Terms and Services]
  profileMenu --> policies[Policies]
  profileMenu --> settings[Settings]
  profileMenu --> logout[Log Out]
```



---

### Screen name: Rental Vendor Profile Menu (Navigation Drawer)

- Stage: Opened from Home dashboard profile photo tap
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Central account and settings hub for rental vendor navigation, support, compliance, and session control
- Entry:
  - Company Vendor Home Dashboard -> tap profile photo in header
  - Individual Vendor Home Dashboard -> tap profile photo in header
- Presentation:
  - Left overlay navigation drawer; portion of Home remains visible on the right
  - Each menu row shows icon, label, and right chevron indicating navigation to child screen/module
- Identity header:
  - Circular profile photo
  - Vendor display name (for example Ramesh Reddy)
  - Company ID badge/pill (for example 10298 Company Id) — platform vendor account ID for all rental vendors
- Menu items (in order):
  - Account -> Rental Vendor Account (FR-VENDOR-029)
  - KYC -> Rental Vendor KYC (View); FR-VENDOR-030
  - Your machines -> Rental Vendor Fleet (Your Fleet); FR-VENDOR-025 (same screen as bottom nav Fleet tab)
  - Your Skills -> Individual Vendor Your Skills (FR-VENDOR-036); **Individual rental vendor only — row absent for Company**
  - Manage team -> Rental Vendor Manage Team (FR-VENDOR-034); does not open Invite Team Member as landing screen
  - Help -> Help and Support; FR-VENDOR-027
  - Language -> Language change (link Language Selection pattern; in-app vs first-launch behavior TBD)
  - Refer & Earn -> Rental Vendor Refer & Earn (FR-VENDOR-033)
  - FAQ -> Rental Vendor FAQs (FR-VENDOR-031)
  - Terms & Services -> Rental Vendor Terms & Services (FR-VENDOR-032)
  - Policies -> Rental Vendor Policies (FR-VENDOR-031)
  - Settings -> Rental Vendor Settings (FR-VENDOR-031)
- Footer action:
  - Log Out (bordered button with logout icon) — opens Log Out confirmation dialog; confirmed logout ends session (FR-VENDOR-028)
- User outcomes:
  - Access account, compliance, fleet, team, support, language, growth, legal, and settings from one hub (Individual also accesses skills)
  - Sign out securely from the app
- Company vs Individual fork:

  | Aspect                      | Company        | Individual                                    |
  | --------------------------- | -------------- | --------------------------------------------- |
  | Your Skills menu row        | Not shown      | Shown after Your machines, before Manage team |
  | Fleet cap via Your machines | No listing cap | Max 5 machines                                |

- Open items (TBD):
  - In-app Language change behavior vs first-launch Language Selection

### Screen name: Rental Vendor Account

- Stage: Opened from Profile Menu (Navigation Drawer) -> Account
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let rental vendor view and update personal profile details and registered company/business information
- Entry:
  - Rental Vendor Profile Menu -> Account
- Header:
  - Back action (returns to previous screen, typically closes Account and returns to drawer context or Home)
  - Title: Account
- Profile photo:
  - Circular profile image (centered at top of content card)
  - Camera/edit icon overlay on bottom-right of photo — change profile picture
- Profile Info section:
  - Section title: Profile Info
  - Section action: Edit (green link, top-right of section)
  - Fields displayed:
    - Name (for example Adesh malegaon)
    - Phone number with country code (for example +91 9292929292)
    - Email (for example [shruti@vedapixel.com](mailto:shruti@vedapixel.com)) — **Individual rental vendor only; Company Profile Info shows Name and Phone only**
- Company info section:
  - Section title: Company info
  - Section action: Update (green link, top-right of section)
  - Fields displayed:
    - Company name (for example Vedapixel Tech Solutions Pvt Ltd.)
    - Email (for example [shruti@vedapixel.com](mailto:shruti@vedapixel.com))
- Layout/presentation:
  - Single-column card layout on light background
  - Read-only field presentation in rounded bordered inputs unless Edit/Update mode is active
- User outcomes:
  - Review current profile and company/business contact details
  - Update profile photo, name, and phone via Profile Info Edit (Individual also updates email)
  - Update company name or email via Company info Update
- Company vs Individual fork:

  | Aspect               | Company                               | Individual                                         |
  | -------------------- | ------------------------------------- | -------------------------------------------------- |
  | Profile Info fields  | Name, Phone                           | Name, Phone, Email                                 |
  | Company info section | Required company registration context | Shown per current design; purpose TBD (Section 13) |

- Open items (TBD):
  - Individual Account Company info section purpose — pending product decision (Section 13)
  - Edit/Update sub-flow screens (inline edit vs dedicated form) pending design confirmation
  - Profile photo upload constraints (format, size) pending policy alignment with onboarding uploads

### Screen name: Rental Vendor KYC (View)

- Stage: Opened from Profile Menu (Navigation Drawer) -> KYC
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let rental vendor review submitted KYC and bank/payout details in read-only form (distinct from onboarding Vendor KYC capture screen)
- Entry:
  - Rental Vendor Profile Menu -> KYC
- Header:
  - Back action
  - Title: KYC
- Section 1 — Kyc details (card):
  - Presentation: label-value rows (label left, value right)
  - Rows shown (registration-type dependent — see fork table):
    - Company: Document type (for example Company PAN card), Document number (for example KPA57GP38), GST number (for example #PMNMPB121212)
    - Individual: Document type Aadhar Card, Document number (for example KPA57GP38), Document type PAN card, Document number (for example KPA57GP38)
- Section 2 — Bank details (card):
  - Presentation: label-value rows (label left, value right)
  - Rows shown (both registration types):
    - Bank Name (for example ICICI)
    - Account no. (masked, for example ********9294)
    - IFSC Code (for example BKID0000618)
    - Branch Address (for example Bel road, Sanjay Nagar)
    - Mobile Linked to Bank (masked, for example *******09)
    - UPI Id (for example Samadhan@okicici)
- Data alignment:
  - Values correspond to vendor's onboarding Vendor KYC submission for their registration type; operational UI uses Document type/number display labels per design
- Presentation:
  - Two rounded white cards on light background
  - All fields read-only (no Edit, Update, or Save on this screen)
- Related screens:
  - Onboarding capture: Vendor KYC
  - Approval tracking: Vendor Profile Verification Status (separate; not merged into this view)
- User outcomes:
  - Review compliance and payout details without editing
- Company vs Individual fork:

  | Aspect                      | Company                               | Individual                              |
  | --------------------------- | ------------------------------------- | --------------------------------------- |
  | Kyc details identity rows   | Company PAN card + number; GST number | Aadhar Card + number; PAN card + number |
  | Bank details                | Same structure                        | Same structure                          |
  | Aadhaar on operational view | Not shown                             | Shown                                   |

- Open items (TBD):
  - Behavior when KYC skipped/incomplete (empty state vs redirect to onboarding KYC)

### Screen name: Rental Vendor Fleet (Your Fleet)

- Stage: Operational module via bottom navigation -> Fleet or Profile Menu -> Your machines
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: View and manage all listed machines in vendor fleet; add machines; manage operator/driver assignments; delete, disable, resume, or bulk-delete machines for booking readiness
- Entry:
  - Bottom navigation -> Fleet
  - Profile Menu -> Your machines (same Your Fleet screen)
- Header/actions:
  - Back action
  - Screen title: Your Fleet (bottom navigation entry); same screen may show as **Your Machines** when opened from Profile Menu -> Your machines
  - Add Machine CTA — outlined button, top-right (add more fleet entries, subject to listing cap)
- Fleet list:
  - Scrollable list of fleet cards (one card per machine)
  - Card layout: white rounded card with shadow; machine type bold left, registration/ID bold right on header row
  - Card layout varies by machine type (dynamic detail rows below header)
  - Active cards: full-color text; label-value rows (for example Capacity, Operator, Insurance)
  - Disabled cards: all card text greyed; machine type label includes **(Disabled)** suffix (for example Excavators (Disabled)); **Select/Change links hidden** — assigned operator/driver names remain visible in grey only
- Per-card common fields:
  - Machine category/type (for example Excavators, Truck, Tipper)
  - Registration/ID (for example KA03AP4555, KA03KN7547, KA03CB9090)
- Excavator-type card fields (example):
  - Capacity (for example 10 Tones)
  - Operator assignment (Select when unassigned — green link; Change when assigned) — see fork table for slot count
  - Attachments (for example Bucket / Breaker)
  - Compliance reference field — see fork table for label (License number vs Invoice number)
- Truck-type card fields (example):
  - Body length (for example 6 ft)
  - Driver (Select when unassigned — green link; Change when assigned)
  - Insurance status (for example Active till 12 Dec 2025)
- Tipper-type card fields (example):
  - Wheel type (for example 6 Wheel)
  - Driver (Select when unassigned — green link; Change when assigned)
  - Insurance status (for example Active till 12 Dec 2025)
- Per-card lifecycle actions (single machine):
  - Reveal gesture: swipe left or hard press on card
  - Behind-card action strip (light-orange / orange-tinted background):
    - Active card: **Delete** (red trash icon + label), **Disable** (red pause icon + label)
    - Disabled card: **Delete** (red trash icon + label), **Resume** (green circle with white play icon + label)
  - Tapping Delete or Disable on an **active** card opens **Rental Vendor Fleet Machine Action Confirmation (Active Machine)** before applying
  - Tapping Delete or Resume on a **disabled** card opens **Rental Vendor Fleet Machine Action Confirmation (Disabled Machine)** before applying
  - Dismiss swipe reveal (swipe back or tap away) hides action strip without state change
- Footer action (bulk):
  - **Delete Machines** — full-width solid orange button at bottom of list; deletes all fleet machines at once after bulk confirmation dialog
- Operator assignment policy:
  - Select/Change actions assign operators or drivers from affiliated Driver/Operator registered under vendor only
- Add Machine behavior:
  - Navigates to machine listing flow aligned with Rental Machine Listing (FR-VENDOR-003) field and document requirements unless a lighter post-onboarding variant is defined
  - Subject to registration-type listing policy (Company unlimited; Individual max 5)
- User outcomes:
  - View complete machine fleet in one place
  - Add new machines to fleet when under listing cap
  - Assign or reassign operators/drivers per machine
  - Disable machine temporarily for maintenance or resume disabled machine
  - Delete one machine or all machines with confirmation
- Company vs Individual fork:

  | Aspect                           | Company                                           | Individual                               |
  | -------------------------------- | ------------------------------------------------- | ---------------------------------------- |
  | Listing cap (Add Machine)        | Unlimited (FR-LIST-001)                           | Max 5 machines                           |
  | Excavator operator slots         | Primary, Secondary, Tertiary (each Select/Change) | Single Operator (Select/Change)          |
  | Truck/Tipper driver              | Single Driver (Select/Change)                     | Single Driver (Select/Change)            |
  | Excavator compliance field label | License number (for example 54626325235)          | Invoice number (for example 54626325235) |

- Card interaction note:
  - Primary card interaction for remove/pause is swipe left or hard press (not navigation to a separate detail screen unless added later)
- Open items (TBD):
  - Canonical label for excavator compliance field (License number vs Invoice number) across registration types

### Screen name: Rental Vendor Fleet Machine Action Confirmation (Active Machine — Delete / Disable)

- Stage: Modal after vendor taps Delete or Disable on revealed active fleet card
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Confirm permanent delete vs temporary disable before applying action
- Presentation: Modal overlay centered on Your Fleet / Your Machines (fleet list dimmed/blurred behind dialog)
- Content:
  - Icon: green circle with white checkmark
  - Heading: Are you sure you want to delete/pause registered machines?
  - Body: Deleting removes this machine from bookings permanently. For maintenance, use Disable instead.
- Actions:
  - Disable (outlined — white background, orange border and text) — confirms disable/pause for selected machine
  - Delete (solid primary orange — white text) — confirms permanent delete for selected machine
- Outcomes:
  - Disable -> machine marked disabled; excluded from new bookings
  - Delete -> machine removed from fleet and bookings permanently
  - Dismiss/cancel -> no change

### Screen name: Rental Vendor Fleet Machine Action Confirmation (Disabled Machine — Delete / Resume)

- Stage: Modal after vendor taps Delete or Resume on revealed disabled fleet card
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Confirm delete vs re-enable before applying action
- Presentation: Modal overlay centered on Your Fleet / Your Machines (fleet list dimmed/blurred behind dialog)
- Content:
  - Icon: green circle with white checkmark
  - Heading: Are you sure you want to delete/ resume registered machines?
  - Body: Deleting removes this machine from bookings permanently. Enable this machine to resume bookings.
- Actions:
  - Resume (outlined) — confirms re-enable for selected machine
  - Delete (solid primary) — confirms permanent delete for selected machine
- Outcomes:
  - Resume -> machine returns to active state
  - Delete -> machine removed permanently
  - Dismiss/cancel -> no change

### Screen name: Rental Vendor Fleet Bulk Delete Confirmation

- Stage: Modal after vendor taps Delete Machines footer on Your Fleet
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Confirm deletion of all fleet machines at once
- Trigger: Delete Machines footer button
- Content:
  - Confirmation copy for bulk removal of all registered fleet machines (exact dialog copy TBD if design differs)
- Actions:
  - Cancel — dismiss without deleting
  - Confirm delete all — removes all fleet machines per policy (exact button label TBD)
- Outcomes:
  - Confirm -> all machines removed from fleet and bookings
  - Cancel -> fleet unchanged
- Open items (TBD):
  - Exact bulk-delete dialog heading/body copy from final design

### Screen name: Rental Vendor Settings

- Stage: Opened from Profile Menu (Navigation Drawer) -> Settings
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let rental vendor manage app-related permission preferences via toggle controls
- Entry:
  - Rental Vendor Profile Menu -> Settings
- Header:
  - Back action (chevron, top-left)
  - Title: Settings
- Presentation:
  - Light background; single white rounded **Permissions** card
  - Each permission row: icon (left), label (center), toggle switch (right); thin divider between rows
  - Toggle ON: green; toggle OFF: dark/inactive per OS style
- Permissions section (card):
  - Section title: Permissions
  - Toggle list (icon, label, on/off per row):
    - Notification
    - GPS Location
    - Camera Access
    - Contacts Access
    - Gallery / Media
    - Calendar
    - Background data usage
    - Microphone
- Interaction:
  - Each row has a toggle switch (on = granted/enabled state, off = denied/disabled state per OS policy)
  - Changing toggle requests or updates corresponding device/app permission
- User outcomes:
  - Control which permissions the L2B Vendor app may use
- Company vs Individual fork:

  | Aspect                          | Company | Individual |
  | ------------------------------- | ------- | ---------- |
  | Settings UI and permission list | Same    | Same       |

- Open items (TBD):
  - Default toggle states on first install
  - Behavior when user denies permission at OS level after enabling toggle

**Fully shared screens (Company + Individual — identical UI):** Canonical specs in **Rental Vendor Operational Screens** below. No Company vs Individual fork table unless noted.

- Rental Vendor Home Dashboard (FR-VENDOR-008, FR-VENDOR-009)
- Rental Vendor Quick Booking, Decline Booking Dialog, Rental Vendor Assign Machine Bottom Sheet (Quick Booking Accept) (FR-VENDOR-012–014, FR-VENDOR-026)
- Rental Vendor Scheduled Booking Queue (Home > Booking Orders) (FR-VENDOR-015)
- Rental Vendor Upcoming Booking See All, Active Booking detail, Completed tab list, Completed Booking Detail (FR-VENDOR-016–018)
- Rental Vendor Request to Extend Time (Extension Request Dialog) (FR-VENDOR-019)
- Rental Vendor Earning & Incentive, Add Money (Wallet Top-up), Withdraw Money (Wallet Payout), Transfer Money (Operator Payout) (FR-VENDOR-020–024)
- Rental Vendor FAQs (FR-VENDOR-031)
- Rental Vendor Policies (FR-VENDOR-031)
- Rental Vendor Terms & Services (FR-VENDOR-032)
- Rental Vendor Refer & Earn (FR-VENDOR-033)
- Help and Support, Raise Support Ticket, Ticket History, Live Chat — Submit Query, Live Chat Bot (Active Session) (FR-VENDOR-027)
- Rental Vendor Manage Team, Rental Vendor Team Member Detail, Select Machine for Operator/Driver modal (FR-VENDOR-034)
- Rental Vendor Invite Team Member (FR-VENDOR-035)

### Screen name: Log Out Confirmation Dialog

- Stage: Modal when vendor taps Log Out in Profile Menu footer
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Confirm vendor intent before ending authenticated session
- Trigger: Rental Vendor Profile Menu -> Log Out
- Content:
  - Title: Log Out?
  - Message: Are you sure you want to log out of your account? You'll need to sign in again to continue.
- Actions:
  - Cancel (outlined) — dismiss dialog; session remains active
  - Log out (primary) — clear session and return to pre-login authentication flow
- Outcomes:
  - Log out -> vendor signed out
  - Cancel -> remain logged in

### 9.1 Navigation and Information Architecture

- App sections:
- Navigation pattern:
- Deep linkable user entry points:

### 9.2 Design and UI Rules

- Design language:
- Components list:
- Theming:
- Empty/loading/error UX:

### 9.3 User Environment Assumptions

- Common device profiles:
- Connectivity assumptions:
- Localization strategy:

### 9.4 Common Screens (All Roles)

**Common entry path (identical for every user until Role Selection):**

1. **Splash Screen** (every app cold start)
2. Language Selection
3. Common Onboarding Walkthrough
4. Sign Up (Mobile Number)
5. Verify OTP
6. Post-OTP Registration Choice Dialog
7. **Role Selection** — mandatory fork: **Vendor/Owner** or **Operator/Driver**

After step 7, journeys diverge. Vendor/Owner continues in Section 9.5 (and Rental/Materials branches). Operator/Driver continues in Section 9.6. Assisted registration ("Contact us to Register") uses the same common path through OTP; role-specific capture may be completed with L2B support (policy TBD).

```mermaid
flowchart TD
  Splash[Splash Screen] --> Lang[Language Selection]
  Lang --> Walk[Common Onboarding Walkthrough]
  Walk --> SignUp[Sign Up Mobile Number]
  SignUp --> OTP[Verify OTP]
  OTP --> Choice[Post-OTP Registration Choice]
  Choice -->|Register Yourself| Role[Role Selection]
  Choice -->|Contact us| Support[Assisted registration]
  Role -->|Vendor/Owner| CatSelect[Vendor Category Selection]
  CatSelect -->|Rental Vendor| RentalOnboard[Rental onboarding 9.5]
  CatSelect -->|Materials Vendor| MatTellUs[Materials Tell us about yourself]
  Role -->|Operator/Driver| OpPath[Driver/Operator onboarding 9.6]
```



```mermaid
flowchart TD
  Choice[Post-OTP Registration Choice] -->|Contact us to Register| Care[L2B customer care FR-COMMON-007]
  Care --> AssistedOnboard[Assisted onboarding policy TBD]
  AssistedOnboard --> RoleOrComplete[Role-specific capture with support]
```



#### Feature: Common Entry Screens

---

### Screen name: Splash Screen

- Stage: App launch (every cold start); pre-onboarding, pre-role, pre-authentication
- Applies to roles: All (Company vendor, Individual vendor/seller, Driver/Operator Under Vendor, Independent L2B Driver/Operator)
- Purpose: Branding and brief launch transition into the common entry flow
- UI: Full-screen brand background (L2B primary orange per design system); centered **L2B Partner App** logo asset
- User interaction: None (no taps required)
- Primary behavior: Auto-advance to **Language Selection** after a short display duration (target ~2 seconds; engineering may tune)
- Validation / FR: None — not tied to FR-COMMON-001–008; precedes FR-COMMON-001
- Output/state change: None persisted; does not skip or replace Language Selection

---

### Screen name: Language Selection

- Stage: First interactive onboarding screen (pre-onboarding, pre-role flow); shown immediately after Splash on cold start (and per in-app language-change rules where applicable)
- Applies to roles: Company vendor, Individual vendor/seller, Driver/Operator (Under Vendor), Independent L2B Driver/Operator
- Purpose: Capture preferred app language before any account journey starts
- User options: English, Hindi, Kannada, Telugu
- Primary action: Continue/Get Started
- Validation: Exactly one language must be selected to proceed
- Output/state change: Selected language is set as active app language and reused in subsequent flows

---

### Screen name: Common Onboarding Walkthrough

- Stage: Post-language selection, pre-role onboarding
- Applies to roles: Company vendor, Individual vendor/seller, Driver/Operator (Under Vendor), Independent L2B Driver/Operator
- Purpose: Introduce app value proposition before registration/role-specific journey
- Screen behavior:
  - Multiple informational pages shown in sequence
  - Primary progression actions: Next, then Get Started on final page
  - Optional top action: Skip
  - Secondary CTA card: "Are you Customer?"
- Navigation outcomes:
  - Next/Get Started: Continue to Sign Up (Mobile Number)
  - Skip: Bypass remaining walkthrough and continue to Sign Up (Mobile Number)
  - Are you Customer?: Redirect to customer app Play Store listing

### Screen name: Sign Up (Mobile Number)

- Stage: Post-common onboarding, pre-role onboarding
- Applies to roles: Company vendor, Individual vendor/seller, Driver/Operator (Under Vendor), Independent L2B Driver/Operator
- Purpose: Start account authentication using mobile number
- Inputs/actions:
  - Mobile number input
  - Consent checkbox for terms of service and privacy policy
  - Primary CTA: Get OTP
- Validation:
  - Valid mobile number format required
  - Consent checkbox is mandatory
- Output/state change: OTP request is initiated and user moves to OTP verification screen

### Screen name: Verify OTP

- Stage: Post-signup, pre-role onboarding
- Applies to roles: Company vendor, Individual vendor/seller, Driver/Operator (Under Vendor), Independent L2B Driver/Operator
- Purpose: Verify mobile ownership and complete authentication gate
- Inputs/actions:
  - OTP entry fields
  - Edit number action
  - Resend OTP action (with timer/cooldown behavior)
  - Primary CTA: Continue
- Validation:
  - Continue enabled only when OTP entry is complete and valid
  - Incorrect/expired OTP blocks progression
- Output/state change: On successful verification, user proceeds to Post-OTP Registration Choice Dialog (then Role Selection on self-registration path)

### Screen name: Post-OTP Registration Choice Dialog

- Stage: Immediately after OTP verification, pre-role-specific registration details
- Applies to roles: Company vendor, Individual vendor/seller, Driver/Operator (Under Vendor), Independent L2B Driver/Operator
- Purpose: Let user choose self-serve or assisted registration journey
- Presentation:
  - Modal overlay on blurred post-auth background
  - Title: **Sign Up Completed**
  - Message: Register easily yourself, or contact us for assistance.
- Actions:
  - **Register Yourself** (primary solid orange button): User continues with self-registration flow inside app → **Role Selection**
  - **Contact us to Register** (secondary outlined button): User is connected to L2B customer care for assisted registration (FR-COMMON-007)
- Related FR: FR-COMMON-006, FR-COMMON-007
- Validation: User must choose one path to proceed
- Output/state change:
  - Register Yourself -> **Role Selection** (FR-COMMON-008)
  - Contact us to Register -> Move to support-assisted onboarding channel while preserving authenticated session

### Screen name: Role Selection

- Stage: Post-self-registration selection (**Register Yourself** on Post-OTP Registration Choice Dialog), pre-role-specific onboarding — **last common screen for all roles**
- Applies to roles: All users at registration; outcome routes to Company vendor, Individual vendor/seller, Driver/Operator (Under Vendor), or Independent L2B Driver/Operator
- Purpose: Let authenticated user declare whether they onboard as a business owner (Vendor/Owner) or as a service provider (Operator/Driver)
- Entry path: Post-OTP Registration Choice -> **Register Yourself** only (not shown after Contact us to Register assisted path unless product routes there post-support)
- Presentation:
  - Top hero image (construction/quarry scene) with headline overlay (for example "Start earning easily with our hassle-free setup.")
  - Prompt: **Select your role ?**
  - Two large selectable cards (radio, single-select):
    - **Vendor / Owner** — illustration (equipment/materials); description: "Manages a business, sells materials, or owns equipment."
    - **Operator / Driver** — illustration (operator in hard hat); description: "Provides service by operating machinery or driving."
  - Primary action: **Continue** (full-width yellow/orange button)
- Options:
  - Vendor/Owner
  - Operator/Driver
- Validation: Exactly one role card must be selected before Continue is enabled
- Output/state change:
  - Vendor/Owner selected -> Vendor Category Selection (Section 9.5)
  - Operator/Driver selected -> Driver/Operator Tell us about yourself (Section 9.6; FR-DRV-002, affiliation per FR-DRV-001)

---

### 9.5 Vendor Screens (Role-Specific)

```mermaid
flowchart TD
  CatSelect[Vendor Category Selection] -->|Rental Vendor| BasicInfo[Vendor Basic Information]
  BasicInfo --> MachineList[Rental Machine Listing]
  MachineList --> SelfOp[Self-Operator Skill Declaration]
  SelfOp --> VendorKyc[Vendor KYC]
  VendorKyc --> Verification[Profile Verification Status]
  Verification -->|Approved| Home[Rental Vendor Home Dashboard]
  CatSelect -->|Materials Vendor| MatTellUs[Materials Tell us about yourself]
  MatTellUs --> MatKyc[Materials Vendor KYC]
  MatKyc --> MatVerify[Materials Profile Verification]
  MatVerify --> GetStarted[Get started instantly dialog]
  GetStarted --> MatHome[Materials Vendor Home Dashboard]
  GetStarted -->|Import CSV| MatInventory[Materials Vendor Inventory]
  MatInventory -->|Save changes| MatHome
```



#### Materials Vendor entry path {#materials-vendor-entry-path}

**Path (through Materials Vendor Home; Orders tab TBD):**

1. Splash Screen (Section 9.4 — all roles)
2. Language Selection (Section 9.4 — all roles)
3. Common Onboarding Walkthrough
4. Sign Up (Mobile Number)
5. Verify OTP
6. Post-OTP Registration Choice Dialog → **Register Yourself**
7. Role Selection → **Vendor/Owner**
8. Vendor Category Selection → **Materials Vendor**
9. **Materials Vendor Tell Us About Yourself** (FR-MAT-001)
10. **Materials Vendor KYC** (FR-MAT-003, FR-MAT-004)
11. **Materials Vendor Profile Verification Status** (FR-MAT-005)
12. **Get started instantly!** dialog (FR-MAT-006)
13. **Materials Vendor Home Dashboard** via Explore App (FR-MAT-007, FR-MAT-009–011) — or **Import CSV** → **Materials Vendor Inventory** (FR-MAT-008) → Home after Save changes

```mermaid
flowchart TD
  verifyOtp[Verify OTP] --> signUpComplete[Sign Up Completed dialog]
  signUpComplete -->|Register Yourself| roleSelect[Role Selection]
  signUpComplete -->|Contact us to Register| assisted[Assisted registration FR-COMMON-007]
  roleSelect -->|Vendor Owner| catSelect[Vendor Category Selection]
  catSelect -->|Materials Vendor| tellUs[Materials Tell us about yourself]
  tellUs -->|profile photo tap| photoCapture[Materials Profile Photo Capture]
  photoCapture --> tellUs
  tellUs -->|Continue| matKyc[Materials Vendor KYC]
  matKyc -->|Continue| matVerify[Materials Profile Verification]
  matVerify -->|Continue| getStarted[Get started instantly dialog]
  getStarted -->|Explore App| matHome[Materials Vendor Home Dashboard]
  getStarted -->|Import CSV| inventory[Materials Vendor Inventory]
  inventory -->|Save changes| matHome
  catSelect -->|Rental Vendor| rentalOnboard[Rental Vendor Shared Onboarding Path]
```



- **Distinction — Materials vs Rental after category selection:** Materials Vendor does **not** use Rental Vendor Basic Information, Rental Machine Listing, Vendor Self-Operator Skill Declaration, fleet, Manage Team, Quick Booking, or operator assignment flows. Materials uses **Tell us about yourself** with **Type of company** then **Materials Vendor KYC** (Aadhar, PAN, Company GST, bank, UPI).

#### Feature: Materials Vendor Onboarding {#feature-materials-vendor-onboarding}

```mermaid
flowchart TD
  catSelect[Vendor Category Materials] --> tellUs[Materials Tell us about yourself]
  tellUs -->|profile photo tap| photoCapture[Materials Profile Photo Capture]
  photoCapture --> tellUs
  tellUs -->|Continue| kyc[Materials Vendor KYC]
  kyc -->|Continue| verify[Materials Profile Verification]
  verify -->|Continue| dialog[Get started instantly dialog]
  dialog -->|Explore App| home[Materials Vendor Home Dashboard]
  dialog -->|Import CSV| inventory[Materials Vendor Inventory]
  inventory -->|Save changes| home
```



**Distinction — not Rental Vendor Basic Information:** Rental path uses Is this a company?, machine count, then machine listing. Materials path uses single Tell us about yourself with Type of company (Sole Proprietorship, LLP, Pvt. Ltd, Others).

**Distinction — not Driver/Operator Tell us about yourself (FR-DRV-002):** Operator form includes TPI certificate and optional Company Id affiliation; Materials vendor form includes Type of company and no operator affiliation checkbox.

---

### Screen name: Materials Vendor Tell Us About Yourself

- Stage: First screen after Vendor Category Selection → **Materials Vendor**
- Applies to roles: Materials Vendor (Company-only model)
- Purpose: Capture materials vendor identity, contact, and company type before KYC
- Related FR: FR-MAT-001
- Entry path: Vendor Category Selection → Materials Vendor → Continue
- Header:
  - Back action
  - Title: **Tell us about yourself ?**
  - Green progress bar (approximately one-third complete)
- Profile photo:
  - Circular profile image at top center with camera icon overlay — tap opens **Materials Vendor Profile Photo Capture** (FR-MAT-002)
- Inputs/actions:
  - **Your name** / **Name** — text (required); example: VedaPixel
  - **Your email id** / **Email** — text (required); example: [vedapixel@gmail.com](mailto:vedapixel@gmail.com)
  - **Type of company** — dropdown (required); options: Sole Proprietorship, LLP, Pvt. Ltd, Others
- Primary action:
  - **Continue** — full-width orange when valid; disabled (grey) until all required fields complete
- Validation:
  - Profile photo, name, email, and type of company are mandatory
- Output/state change:
  - Continue -> **Materials Vendor KYC** (FR-MAT-003)

---

### Screen name: Materials Vendor Profile Photo Capture

- Stage: Sub-screen from Materials Vendor Tell Us About Yourself profile photo tap
- Applies to roles: Materials Vendor (during onboarding)
- Purpose: Capture clear face photo for materials vendor profile
- Related FR: FR-MAT-002
- Presentation:
  - Title: **Profile Photo**
  - Close (X) action — top right; dismiss without saving or return to form
  - Instruction: Please take a clear profile photo facing the camera.
  - Circular dashed guide for face alignment
  - Live camera preview within guide
  - Shutter control (camera capture button)
  - After capture: cancel (X) and confirm (checkmark) controls
- Output/state change:
  - Confirmed photo populates profile photo on Materials Vendor Tell Us About Yourself

---

### Screen name: Materials Vendor KYC

- Stage: After Materials Vendor Tell Us About Yourself → Continue
- Applies to roles: Materials Vendor
- Purpose: Capture identity, tax, and bank/payout details required for materials order eligibility and settlements
- Related FR: FR-MAT-003, FR-MAT-004
- Entry path: Materials Vendor Tell Us About Yourself → Continue
- Header:
  - Back action
  - Title: **Kyc**
  - Green progress bar (approximately two-thirds complete)
- **Kyc details** section:
  - **Aadhar number** * — text (required)
  - **Upload Aadhar Card** * — file upload (required); hint: (upto 6mb jpeg, pdf)
  - **PAN number** * — text (required)
  - **Upload PAN Card** * — file upload (required); hint: (upto 6mb jpeg, pdf)
  - **Company GST number** * — text (required)
- **Bank Account Details** section:
  - **Bank name** — dropdown (required); example: ICICI Bank, IDBI Bank
  - **Bank branch name** — dropdown (required); example: Sanjay Nagar, Bengaluru
  - **IFSC code** — text (required)
  - **Mobile no. (Linked to bank)** — text (required)
  - **Upload Cancelled Cheque** * — file upload (required); shows filename when uploaded (for example File name .pdf)
  - **Mobile no. for UPI** / **UPI ID** — text (required); inline validation per FR-MAT-004:
    - Valid: green circular checkmark (for example Samadhan@okicici)
    - Invalid: red warning icon (for example incorrect numeric format)
- Upload constraints:
  - Accepted document types: JPG, PDF
  - Maximum file size per upload: 6 MB
- Primary action:
  - **Continue** — full-width orange when all mandatory fields valid including UPI validation; disabled (grey) until complete
- Validation/policy:
  - **Skip KYC** supported after Tell Us About Yourself (dialog) and on KYC screen (top bar Skip), parallel to Rental Vendor KYC Skip
  - Skip defers capture; Profile Verification shows KYC & Payment Details **Pending** with note to complete from profile
  - All mandatory fields and uploads required before Continue enables when user chooses Complete KYC
  - Order eligibility remains locked until KYC is completed and verified **and** catalog CSV imported (FR-MAT-006)
- Output/state change:
  - Continue -> **Materials Vendor Profile Verification Status** (FR-MAT-005)
- Open items (TBD):
  - Confirm final label for UPI field (Mobile no. for UPI vs UPI ID) if design standardizes
  - Rejected-state recovery on Profile Verification (Edit / Contact us) — parallel rental/operator pattern

---

### Screen name: Materials Vendor Profile Verification Status

- Stage: After Materials Vendor KYC → Continue
- Applies to roles: Materials Vendor
- Purpose: Show section-wise verification status for profile and KYC while backend review completes
- Related FR: FR-MAT-005
- Entry path: Materials Vendor KYC → Continue **or** Tell Us About Yourself → Skip KYC dialog → Profile Verification (skipped path)
- Presentation:
  - Title: **Profile Verification**
  - Instruction: We are currently verifying your profile and documents. This process usually takes 24 hours (or per policy).
  - Sections (card list):
    - **Profile Details** — person icon; status **Approved** / **Pending** / **Rejected** (green / yellow-orange / red)
    - **KYC & Payment Details** — ID/document icon; status **Approved** / **Pending** / **Rejected**
  - **No Your Machine section** (unlike Rental Vendor Profile Verification FR-VENDOR-007)
- Primary action:
  - **Continue** — full-width orange/yellow when shown; opens Get started instantly dialog per design (may proceed while KYC still Pending)
- Output/state change:
  - Continue -> **Materials Vendor Get Started Instantly (Dialog)** (FR-MAT-006)
- Open items (TBD):
  - Rejected-state **Edit** / **Contact us** recovery (parallel FR-DRV-005) if materials uses same pattern

---

### Screen name: Materials Vendor Get Started Instantly (Dialog)

- Stage: Modal on Materials Vendor Profile Verification → Continue
- Applies to roles: Materials Vendor
- Purpose: Let vendor explore app or start CSV catalog upload; set expectation that orders require catalog file
- Related FR: FR-MAT-006, FR-MAT-007
- Entry path: Materials Vendor Profile Verification Status → Continue
- Presentation:
  - Modal overlay on verification screen
  - Title: **Get started instantly!**
  - Body: Upload your CSV now to start receiving bookings, or explore the app first. Just a heads-up: you won't receive orders until the file is added. You can always upload it later in your Profile.
- Actions:
  - **Explore App** — outlined secondary (white background, orange border, orange text) → **Materials Vendor Home Dashboard** (FR-MAT-007, FR-MAT-009)
  - **Import CSV** — primary orange (solid background) → **Materials Vendor Inventory** (FR-MAT-008)
- Policy:
  - Vendor may enter app via Explore App before CSV upload
  - Material **orders blocked** until product catalog CSV imported and saved (Import CSV → Inventory, or later via Profile)

---

#### Feature: Materials Vendor Inventory {#feature-materials-vendor-inventory}

```mermaid
flowchart TD
  entry[Entry paths] --> inventory[Materials Vendor Inventory FR-MAT-008]
  entry --> dialogImport[Get started Import CSV FR-MAT-006]
  entry --> profileInv[Profile Menu Your Inventory FR-MAT-017]
  entry --> bottomNavInv[Bottom nav Inventory FR-MAT-009]
  inventory --> emptyState[State pre-import empty catalog]
  inventory --> loadedState[State post-import catalog loaded]
  emptyState --> importCard[Import CSV card]
  importCard --> filePick[File picker csv txt xls]
  filePick --> loadedState
  loadedState --> searchFilter[Search Item and filter TBD]
  loadedState --> itemList[Material item cards]
  itemList --> qtyEdit[Quantity minus plus]
  itemList --> swipeDelete[Swipe left reveal Delete]
  swipeDelete --> deleteCTA[Footer Delete Inventory]
  loadedState --> saveChanges[Footer Save changes]
  saveChanges -->|first import| home[Materials Vendor Home FR-MAT-007]
  saveChanges -->|return visit TBD| stayOrHome[Stay or Home Section 13]
```

**Parallel:** Rental **Your Fleet** swipe-left delete reveal (FR-VENDOR-025).

---

### Screen name: Materials Vendor Inventory

- Stage: Catalog import and ongoing inventory management on one screen
- Applies to roles: Materials Vendor
- Purpose: Import materials catalog from CSV; view, search, adjust quantity, and delete line items on the same page
- Related FR: FR-MAT-008, FR-MAT-006, FR-MAT-009, FR-MAT-017
- Entry path:
  - **Get started instantly!** dialog → **Import CSV** (FR-MAT-006)
  - **Materials Vendor Profile Menu** → **Your Inventory** (FR-MAT-017)
  - Bottom navigation → **Inventory** tab (FR-MAT-009)
- Header:
  - Back action
  - Title: **Inventory**
- Shared: **Import CSV** section (light gray card, rounded corners)
  - Section header: **Import CSV** with chevron — toggles expand/collapse (down = collapsed, up = expanded per design state)
  - Instruction: *Please import your inventory CSV. You can download a sample template below to ensure your data is formatted correctly.*
  - When expanded (required for file pick in populated flow; minimal empty mock may show copy only until expanded):
    - **Import CSV** button — outlined (white background, orange border, orange text); opens file picker
    - Format hint: Accepts **.csv**, **.txt**, and **.xls**
    - **Download a sample CSV** — teal/green underlined link
- Footer primary (full-width orange, fixed bottom):
  - **Save changes** — default label; commits catalog
  - **Delete Inventory** — shown in delete mode; deletes **all** inventory entries after confirmation

#### State A: Pre-import (empty catalog)

- No material list below import section (white empty area)
- **Import CSV** card visible; chevron may indicate collapsed section in first-visit mock
- **Save changes** visible; **disabled** until valid file selected and passes format validation
- User outcomes:
  - Upload first catalog via CSV template

#### State B: Post-import (catalog loaded)

- **Import CSV** section remains at top (re-import / replace catalog — overwrite policy **TBD**)
- **Search and filter:**
  - **Search Item..** — white rounded field, magnifying glass icon right
  - **Filter** — square button with filter icon (**sheet/modal TBD**)
- **Inventory item list** (scrollable white cards):
  - **Thumbnail** — product image left
  - **Product name** — bold (for example Red Clay Brick)
  - **Spec line** — gray secondary text (for example 9"x4"x3" (230x100x75mm) - Standard)
  - **Quantity control** — right side; light orange background; orange `-` button, bold count (for example 2000), orange `+` button
- **Swipe left** on card:
  - Card slides left; red/pink **Delete** strip with trash icon and **Delete** label
  - Card **Delete** targets only that line item and opens confirmation modal
  - Footer may switch to **Delete Inventory** while delete mode active
- Delete scope:
  - **Swipe card Delete** → single-item delete
  - **Footer Delete Inventory** → bulk delete all items
- Confirmation modal (for both delete paths):
  - Message: *Are you sure you want to delete the inventory permanently?*
  - Buttons: **Cancel** and **Delete**
  - **Cancel** keeps data unchanged; **Delete** executes selected scope
- **No** separate product detail screen — all line items on this Inventory page
- User outcomes:
  - Review imported materials; adjust quantities; remove unwanted SKUs; save catalog changes

- Validation/policy:
  - CSV must conform to **sample CSV template** (column schema — engineering **TBD**)
  - Material **orders blocked** until catalog saved (FR-MAT-006)
- Output/state change:
  - **First successful Save changes** (onboarding path) → catalog stored → **Materials Vendor Home Dashboard** (FR-MAT-007)
  - **Return visit Save changes** → persist edits; navigation stay vs Home **TBD**
- Open items (TBD):
  - Exact CSV column schema and row-level validation error UX
  - Filter dimensions and UI
  - Minimum quantity on `-`
  - Re-import overwrite vs merge
  - Save changes navigation on return visit via bottom nav / Profile

---

#### Feature: Materials Vendor Operations {#feature-materials-vendor-operations}

```mermaid
flowchart TD
  matHome[Materials Vendor Home] --> profileMenu[Profile Menu FR-MAT-017]
  profileMenu --> account[Account FR-MAT-018]
  profileMenu --> inventoryNav[Your Inventory FR-MAT-008]
  matHome --> bottomNav[Bottom nav FR-MAT-009]
  bottomNav --> ordersTab[Orders tab TBD]
  bottomNav --> homeTab[Home active]
  bottomNav --> earningTab[Materials Vendor Earning FR-MAT-015]
  earningTab --> withdrawFlow[Withdraw Money FR-MAT-016]
  bottomNav --> inventoryTab[Materials Vendor Inventory FR-MAT-008]
  inventoryTab --> invEmpty[Pre-import empty]
  inventoryTab --> invLoaded[Post-import list swipe delete]
  homeTab --> upcoming[Upcoming Orders FR-MAT-011]
  homeTab --> orderQueue[Order Placed queue FR-MAT-010]
  orderQueue -->|Decline| declineDialog[Decline dialog TBD]
  orderQueue -->|Accept| acceptFlow[Accept order policy]
  orderQueue -->|View More Details| expandBill[Line items and Bill Summary]
  upcoming -->|See all| lifecyclePage[Materials Vendor Order Lifecycle FR-MAT-012]
  lifecyclePage --> tabUpcoming[Upcoming tab]
  lifecyclePage --> tabActive[Active tab]
  lifecyclePage --> tabCompleted[Completed tab]
  tabCompleted --> completedCards[Completed order cards]
  completedCards -->|tap card| orderDetail[Completed Order Detail FR-MAT-014]
  tabUpcoming --> startOtp[Customer start OTP FR-MAT-013]
  tabActive --> endOtpModal[Enter order completion OTP modal]
  tabUpcoming --> getDirection[Get Direction]
  tabUpcoming --> expandDetails[View More or Less Details]
  tabActive --> getDirection
  tabActive --> expandDetails
  tabUpcoming --> partnerPickup[Third-party partner pickup]
  tabActive --> partnerTransit[Third-party partner in-transit]
  partnerTransit --> partnerDelivered[Third-party partner delivered]
  startOtp -->|verified| tabActive
  endOtpModal -->|Continue verified| tabCompleted
  partnerDelivered --> tabCompleted
```



**Distinction — not Rental Vendor Home Dashboard (FR-VENDOR-008):**


| Aspect            | Materials Vendor Home (FR-MAT-007)                                            | Rental Vendor Home (FR-VENDOR-008)                                           |
| ----------------- | ----------------------------------------------------------------------------- | ---------------------------------------------------------------------------- |
| Bottom nav        | Orders, Home, Earning, Inventory                                              | Calendar, Home, Earning, Fleet                                               |
| KPI cards         | Upcoming Orders, Earning Orders, Completed Orders, Disputes Orders            | Active Fleet, Total Completed Task, Upcoming Booking, Earning Projected      |
| Work lists        | Upcoming Orders (Confirmed) + **Order Placed** queue                          | Upcoming Booking + Booking Orders (machines)                                 |
| Lifecycle See all | Home Upcoming Orders → Order Lifecycle (FR-MAT-012)                           | Home Upcoming Booking → See All (FR-VENDOR-016)                              |
| Customer OTP      | Start OTP (Upcoming), End OTP (Active); both customer-app–issued (FR-MAT-013) | Operator customer start/end OTP (FR-DRV-011/013); rental views odometer logs |
| Completed history | Completed tab cards → **Completed Order Detail** (FR-MAT-014)                 | Completed tab → Completed Booking Detail (FR-VENDOR-018)                     |
| Wallet            | Earning tab → **Withdraw only** (FR-MAT-015/016)                              | Earning tab → Withdraw, Transfer, Add Money (FR-VENDOR-020–024)              |
| Card content      | Material icons, picked up scheduled, bill summary                             | Machine image, pickup/drop addresses                                         |
| Quick Booking     | No — single Home order queue                                                  | Quick Booking takeover + Schedule queue                                      |


---

### Screen name: Materials Vendor Home Dashboard

- Stage: Post-onboarding operational landing; default **Home** bottom-nav tab (FR-MAT-009)
- Applies to roles: Materials Vendor
- Purpose: Business snapshot, confirmed upcoming orders preview, and **Order Placed** accept/decline queue for materials sales
- Related FR: FR-MAT-007, FR-MAT-009, FR-MAT-010, FR-MAT-011, FR-MAT-017
- Entry path:
  - Get started instantly dialog → **Explore App** (FR-MAT-007)
  - Materials Vendor Inventory → successful **Save changes** (FR-MAT-008)
  - Bottom navigation → **Home**
- Header and controls:
  - Profile photo (top-left; tap opens **Materials Vendor Profile Menu**, FR-MAT-017)
  - Greeting (for example **Good Morning!**; time-based)
  - **Monthly** period filter dropdown
  - Notification bell with unread count badge (for example 6); notification screen **TBD**
- Earnings hero (orange gradient strip below header):
  - **Current Earning** label with amount (for example ₹ 6,00,000)
  - Mini trend line graph
  - **SLA : 95% on time** (or per policy)
  - Period change indicator (for example -20.83% from 20 Feb)
- Key metrics grid (2×2 white cards; each with info **(i)** icon):
  - **Upcoming Orders** — count (for example 10) with trend vs last month (for example -8% Last Month)
  - **Earning Orders** — amount (for example ₹ 1,00,000) with trend (for example -4% Last Month)
  - **Completed Orders** — count (for example 12) with trend (for example +14% Last Month)
  - **Disputes Orders** — count (for example 123) with trend (for example +12% Last Month)
- Section: **Upcoming Orders** (FR-MAT-011)
  - Section header with green **See all** link → **Materials Vendor Order Lifecycle** (FR-MAT-012)
  - Horizontal scroll of **Confirmed** order cards
  - Per card: item count (for example 10 items), **Picked up scheduled :** date (for example 10 Jan 2026), material icon strip (product thumbnails)
- Section: Orders list — **Order Placed** queue (FR-MAT-010)
  - Pending material order request cards
  - Per card (collapsed):
    - Status and count (for example **Order Placed · 10 items**)
    - **Amount :** ₹ value (for example ₹ 7,200)
    - **Picked up scheduled :** date
    - Material icon strip
    - Location pin with multi-line pickup/delivery address
    - **Decline** — light/red styling
    - **Accept** — green primary styling
    - **View More Details** — expand/collapse link
  - Per card (expanded via View More Details):
    - Line items — product name and quantity (for example GVD PVC & FR insulated 3 Core Flexible Copper Wires…; Ambuja Cement · Units - 100 bags)
    - **Bill Summary:**
      - Materials Base Total
      - Platform Fee
      - Adjusted GST
      - **Total Bill** (for example ₹ 7,200)
  - Decline → Decline reason dialog (**TBD**, parallel FR-VENDOR-026)
  - Accept → order acceptance per policy
- Navigation context (FR-MAT-009):
  - Bottom navigation tabs: **Orders** (TBD screen), **Home** (active), **Earning** → **Materials Vendor Earning** (FR-MAT-015), **Inventory**
  - Inventory tab → **Materials Vendor Inventory** (FR-MAT-008)
- Policy:
  - Material **orders blocked** until catalog CSV saved (FR-MAT-006); Home may show empty **Order Placed** queue until catalog exists — empty-state copy **TBD**
  - No Quick Booking takeover; materials intake via Home queue only
  - Materials role has no affiliated Driver/Operator or Manage Team module; pickup/delivery fulfillment is via third-party partner integration (for example Shadowfax)
- User outcomes:
  - Monitor earnings, SLA, and operational KPIs
  - Preview confirmed upcoming pickups; open full list via **See all**
  - Accept or decline new material orders from Home
  - Navigate to Inventory, Orders, or Earning tabs
- Open items (TBD):
  - Orders tab full screen, Decline dialog spec, notification center, empty states without CSV
  - Earning report **file format** and column schema; **Health Vendor** category rules; full withdrawal history (**See all**); Withdraw **Note** section final copy

---

### Screen name: Materials Vendor Order Lifecycle (Upcoming Order)

> **Alias / anchor:** Documented as **Materials Vendor Upcoming Order** in journeys; single screen with tab-dependent header title.

```mermaid
flowchart TD
  homeUpcoming[Home Upcoming Orders] --> seeAll[See all]
  seeAll --> upcomingTab[Upcoming tab]
  upcomingTab --> startOtp[Customer start OTP]
  startOtp -->|"OTP verified"| activeTab[Active tab]
  activeTab --> endOtp[Customer end OTP]
  endOtp -->|"OTP verified"| completedTab[Completed tab]
  upcomingTab --> partnerPickup[Partner pickup task]
  activeTab --> partnerTransit[Partner transit task]
  partnerTransit --> partnerDelivered[Partner delivered]
  partnerDelivered --> completedTab
  completedTab --> detail[Completed Order Detail]
  noOpDr[No materials DriverOperator roster] --> partnerPickup
```

- Stage: Operational order lifecycle list launched from Home > Upcoming Orders > **See all**
- Applies to roles: Materials Vendor
- Purpose: View and manage materials orders by lifecycle stage — upcoming confirmed pickups, active in-progress orders, completed history
- Related FR: FR-MAT-011, FR-MAT-012, FR-MAT-013, FR-MAT-014
- **Customer OTP policy:** **Start OTP** and **end OTP** are both issued to the **customer** via the **customer app** for the booking. Vendor collects each OTP from the customer on-site and enters it in the vendor app. Vendor app does not generate OTPs.
- Entry path:
  - **Primary:** Materials Vendor Home Dashboard → Upcoming Orders section → **See all**
  - **Secondary:** Tap on Home carousel card → same screen with matching order context (**TBD**)
- Header:
  - Back action → Materials Vendor Home Dashboard
  - Title by selected tab: **Upcoming Order** | **Active Order** | **Completed Order**
  - **Help** — rounded button, top-right → Help and Support (**TBD**, parallel FR-VENDOR-027)
- Lifecycle tabs (pill buttons below header; selected tab = light orange background):
  - **Upcoming** | **Active** | **Completed**
- Tab: **Upcoming**
  - Scrollable order cards (white, rounded, elevated)
  - Per card (collapsed):
    - Header: **Confirmed · N items** (bold); **Enter OTP** — green text/link, top-right → **customer start OTP** (FR-MAT-013)
    - **Picked up scheduled :** date (grey text)
    - Material thumbnail strip + overflow label (for example **+7 items**)
    - Location: grey pin icon; **Booking for** label; full address
    - **Get Direction** — green link, aligned right of address block
    - Footnote (small grey): *Note - You must keep the E-way bill accessible at all times.*
    - **View More Details** — centered link at card footer
  - Per card (expanded):
    - **View Less Details** — with upward chevron
    - Line items: product name (may truncate) + quantity (for example Ambuja Cement · Units - 100 bags)
  - **Enter OTP** → **Materials Vendor Enter Start OTP** (modal UI **TBD**; policy: customer-issued start OTP, parallel FR-DRV-011)
- Tab: **Active** (documented from design)
  - Scrollable order cards; statuses include:
    - **Picked Up · N items** — **Enter OTP** (green, top-right) → **customer end OTP** modal; **EST time of arrival :** date; material thumbnails + overflow; **Booking for** + address; E-way bill footnote; **View More Details**
    - **Arrived at location · N items** — **Enter OTP**; **Amount · Online Mode** ₹ (for example ₹2,00,000); thumbnails; **Booking for** + **Get Direction**; E-way bill footnote; **View More Details** / **View Less Details** + line items
  - **Enter OTP** on Active → **Materials Vendor Enter Order Completion OTP** modal (below)
- Tab: **Completed** (documented from design)
  - Scrollable compact cards (white, rounded, elevated); **tap entire card** opens detail — no inline expand on list
  - Per card:
    - **Completed · N items** (bold)
    - **Amount · Online Mode** ₹ (for example ₹2,00,000)
    - Material thumbnail strip + overflow label (for example **+7 items**)
    - Optional: **Disputed : Open** (green, top-right) when dispute is open
  - **Tap card** → **Materials Vendor Completed Order Detail** (FR-MAT-014)
  - No **Enter OTP** on Completed tab (read-only history)
- Navigation context:
  - Bottom navigation remains visible (Orders, Home, Earning, Inventory per FR-MAT-009)
- User outcomes:
  - Review upcoming, active, and completed material orders in one hub
  - Verify **customer start OTP** before pickup activates order on Active tab
  - Verify **customer end OTP** to complete order and move it to Completed
  - Navigate via Get Direction; inspect line-item detail on Upcoming/Active cards
  - Review completed order history; open full order detail per card (FR-MAT-014)
  - Audit payment, invoice, and customer feedback on completed jobs
- Open items (TBD):
  - Start OTP modal UI (field layout, success dialog)
  - Help and Support routing for Materials vendor
  - Whether **Orders** bottom nav opens this screen or a separate list
  - Dispute resolution workflow beyond **Disputed : Open** label

---

### Screen name: Materials Vendor Completed Order Detail

- Stage: Dedicated detail page for a single completed materials order
- Applies to roles: Materials Vendor
- Purpose: Read-only audit of completed order — all products, delivery location, bill breakdown, invoice download, and customer experience feedback
- Related FR: FR-MAT-014
- Entry path:
  - **Primary:** Materials Vendor Order Lifecycle → **Completed** tab → tap order card
- Header:
  - Back action → Completed tab list on Order Lifecycle screen
  - Title: **Order #{id}** (for example Order #PMNMPB121212)
  - **Help** — top-right → Help and Support (**TBD**, parallel FR-VENDOR-027)
- Section: **Order details**
  - Scrollable list of all materials in the order
  - Per line: product name (may truncate, for example GVD PVC & FR Insulated 3 Core Flexible Copper Wires &…)
  - Quantity (for example Ambuja Cement · Units - 100 bags; Birla Cement · Units - 100 bags)
- Section: **Booking for**
  - Location pin icon + full address (for example 4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND)
  - **Get Direction** — green link, right-aligned
- Section: **Bill Summary**
  - Document/bill icon + section title **Bill Summary**
  - **Download Invoice** — green link (top-right of section)
  - Line items:
    - Total bill (for example ₹9,200)
    - Booking paid amount (for example ₹7,200)
    - Extend time amount (for example ₹2,000)
    - CGST Tax (for example ₹0)
    - SGST Tax (for example ₹0)
  - **Total amount** — prominent final total (for example **₹20,000**, bold)
- Section: **How was your experience?**
  - Star rating display (for example 3.5 out of 5 stars)
  - Customer review / feedback text block (read-only)
- Behavior:
  - **Read-only** — no Accept/Decline, no OTP, no odometer section (distinction from rental FR-VENDOR-018)
- User outcomes:
  - Verify completed order line items and amounts
  - Download invoice for records
  - Navigate to delivery location if needed
  - Review customer satisfaction rating and feedback
- Open items (TBD):
  - Download Invoice file format and failure handling
  - Dispute detail when list card shows **Disputed : Open**

**Distinction — not Rental Vendor Completed Booking Detail (FR-VENDOR-018):**


| Aspect          | Materials Completed Order Detail (FR-MAT-014)                                     | Rental Completed Booking Detail (FR-VENDOR-018) |
| --------------- | --------------------------------------------------------------------------------- | ----------------------------------------------- |
| List card       | Material thumbnails, **Completed · N items**                                      | Machine thumbnail, spec line, date range        |
| Detail header   | **Order #** ID (for example #PMNMPB121212)                                        | Order ID + machine title                        |
| Product list    | **Order details** — material line items + units                                   | Purpose, soil, site photos, odometer            |
| Location        | **Booking for** + Get Direction                                                   | Booking for (map context on rental)             |
| Bill            | Total bill, Booking paid, Extend time, CGST/SGST, Total amount + Download Invoice | Same pattern + Download Invoice                 |
| Feedback        | **How was your experience?** stars + review                                       | Same                                            |
| Dispute on list | **Disputed : Open** label on card                                                 | Dispute marker on rental cards                  |
| Odometer        | **No** machine odometer section                                                   | Machine odometer + View Logs                    |


---

- Stage: Modal on **Active** tab → **Enter OTP** (FR-MAT-013)
- Applies to roles: Materials Vendor
- Purpose: Verify **customer-issued end OTP** before marking materials order complete
- Related FR: FR-MAT-013
- Entry path: Materials Vendor Order Lifecycle → **Active** tab → order card → **Enter OTP**
- Presentation:
  - Modal overlay on dimmed **Active Order** screen
  - Title: **Enter order completion OTP**
  - Policy: OTP is **provided by the customer** (issued on customer app for this booking); vendor collects from customer and enters here (parallel to operator **customer end OTP**, FR-DRV-013)
  - **Enter OTP** — single text field (placeholder: Enter OTP)
  - **Continue** — full-width orange primary; enabled when OTP entered
- Validation:
  - Backend validates against **customer-issued end OTP** for this order
  - Invalid or expired OTP blocks completion with corrective feedback
- Output/state change:
  - Successful verification → order appears on **Completed** tab (FR-MAT-012); vendor may tap card for **Materials Vendor Completed Order Detail** (FR-MAT-014)

---

### Screen name: Materials Vendor Enter Start OTP (Modal)

- Stage: Modal on **Upcoming** tab → **Enter OTP** (FR-MAT-013)
- Applies to roles: Materials Vendor
- Purpose: Verify **customer-issued start OTP** before order moves to Active
- Related FR: FR-MAT-013
- Entry path: Materials Vendor Order Lifecycle → **Upcoming** tab → order card → **Enter OTP**
- Policy:
  - OTP is **provided by the customer** (issued on customer app for this booking); vendor collects from customer on-site (parallel to operator **customer start OTP**, FR-DRV-011)
- Presentation:
  - Modal UI **TBD** — product may mirror end OTP modal (single **Enter OTP** field + **Continue**) unless design specifies otherwise
- Validation:
  - Backend validates against **customer-issued start OTP** for this order
  - Invalid or expired OTP blocks progression
- Output/state change:
  - Successful verification → order appears on **Active** tab

---

#### Feature: Materials Vendor Wallet {#feature-materials-vendor-wallet}

```mermaid
flowchart TD
  earningTab[Earning bottom nav FR-MAT-009] --> earningHub[Materials Vendor Earning FR-MAT-015]
  earningHub --> downloadReport[Download Report]
  downloadReport --> dateRangeModal[Select Date and time modal]
  dateRangeModal -->|Download valid range| reportExport[Earnings report for date range]
  earningHub --> withdraw[Withdraw Money FR-MAT-016]
  earningHub --> seeAllWithdrawals[Recent Withdrawals See all TBD]
```



**Distinction — not Rental Vendor Earning (FR-VENDOR-020):**


| Aspect          | Materials Vendor Earning (FR-MAT-015)         | Rental Vendor Earning (FR-VENDOR-020) |
| --------------- | --------------------------------------------- | ------------------------------------- |
| Summary cards   | Wallet Balance + **Net Revenue**              | Wallet Balance + **Incentive**        |
| Metrics grid    | Gross Revenue, Deduction, Taxation, Penalties | Order count, Sale amount              |
| Vendor tier     | **Unlock Health Vendor Status** progress      | Incentive campaign progress           |
| Wallet actions  | **Withdraw only**                             | Withdraw, Transfer, Add Money         |
| Header action   | **Download Report**                           | Help (on rental hub)                  |
| Withdraw screen | FR-MAT-016 (materials)                        | FR-VENDOR-022                         |


---

### Screen name: Materials Vendor Earning

- Stage: Operational module via bottom navigation → **Earning**
- Applies to roles: Materials Vendor
- Purpose: Monitor wallet balance, net revenue, financial breakdown, vendor-tier progress, and withdrawal history; initiate payout via **Withdraw only**
- Related FR: FR-MAT-015, FR-MAT-009
- Entry path:
  - **Primary:** Bottom navigation → **Earning** tab (any operational screen with nav visible)
- Header:
  - Back action (returns per navigation stack policy)
  - Title: **Earning** (centered)
  - **Download Report** — green text with download icon, top-right → **Materials Vendor Earning Download Report** modal (below)
- Summary section (yellow-to-white gradient background):
  - **Wallet Balance** — wallet icon, label, amount (for example **₹ 6,000**)
  - **Net Revenue** — highlighted card on right (for example **₹ 1,00,000**)
- Financial metrics (2×2 white cards):
  - **Gross Revenue** — amount (for example ₹ 2,00,000); trend subtext (for example **+14% Last Months**, green)
  - **Deduction** — amount (for example ₹ 1,00,000); trend (for example **-12% Last Months**, red)
  - **Taxation** — amount (for example ₹ 2,00,000); trend (for example **+14% Last Months**, green)
  - **Penalties** — amount (for example ₹ 1,00,000); trend (for example **-12% Last Months**, red)
- **Unlock Health Vendor Status** card:
  - Title: **Unlock Health Vendor Status**
  - Description: progress message (for example *Complete 3 more orders to reach the Health Vendor category.*)
  - Segmented horizontal progress bar with fraction label (for example **9/10**) and percentage (for example **48%**); partial fill in orange
- Wallet action:
  - **Withdraw** — square light-yellow button with mobile/withdraw icon and label; sole fund action → **Materials Vendor Withdraw Money** (FR-MAT-016)
  - **No** Add Money or Transfer Money controls
- **Recent Withdrawals** section:
  - Section header with green **See all** link (full history screen **TBD**)
  - List rows: destination label (for example **HDFC Bank**), date/time (for example 10 nov 25, 12.30 PM), amount (for example ₹1,200)
  - Status icon: green circle with **+** (credit/success) or orange circle with **-** (debit/pending or alternate state per policy **TBD**)
- Navigation context:
  - Bottom navigation visible; **Earning** tab active
- User outcomes:
  - Review wallet balance and revenue breakdown
  - Track progress toward **Health Vendor** vendor category
  - Export earnings report for a chosen date range via Download Report
  - Withdraw funds to bank; review recent payout history
- Open items (TBD):
  - **Health Vendor** tier definition, order-count rules, and unlocked benefits
  - **See all** full withdrawal transaction history screen
  - Period scope for metric trends (linked to Home Monthly filter or independent **TBD**)

---

### Screen name: Materials Vendor Earning Download Report (Modal)

- Stage: Bottom sheet modal on **Materials Vendor Earning** → **Download Report** (FR-MAT-015)
- Applies to roles: Materials Vendor
- Purpose: Let vendor choose **Start date** and **End date** so the exported earnings report includes only data within that range
- Related FR: FR-MAT-015
- Entry path:
  - **Primary:** Materials Vendor Earning → header **Download Report**
- Presentation:
  - White bottom sheet over dimmed Earning screen
  - Title: **Select Date & time** (top-left of sheet)
  - **Start date** — dropdown field with caret (placeholder/label **Start date**)
  - **End date** — dropdown field with caret (placeholder/label **End date**); side-by-side with Start date
  - **Calendar** (inline below date fields):
    - Month and year selectors with left/right arrows (for example **Aug** **2025**)
    - Day-of-week header row (S, M, T, W, T, F, S)
    - Date grid; selected day shown with **solid orange circle** (for example 17)
    - Calendar actions (right-aligned, orange text): **Cancel**, **OK** — OK commits selected day to the active date field; Cancel discards calendar selection
  - Footer actions (bottom of sheet):
    - **Cancel** — outlined button, orange text (left); dismisses modal without download
    - **Download** — solid orange primary button, white text (right); generates report for selected range
- Behavior:
  - Vendor may set range via date fields and/or calendar day pick
  - **Download** initiates report export containing earnings/financial records **within Start date through End date** (inclusive per backend policy)
  - Earning screen summary metrics on the background page are **not** replaced by modal selection until report is generated; on-screen KPIs may use a separate default period (for example current month) unless product links them **TBD**
- Validation:
  - Both **Start date** and **End date** required before **Download** enabled
  - **Start date** must be on or before **End date**
- Output/state change:
  - Successful **Download** delivers report file or share sheet per platform (**file format TBD** — PDF/CSV)
  - **Cancel** (footer or calendar) closes modal; no file generated
- User outcomes:
  - Export historical earnings data for accounting, tax, or vendor records for a specific period
- Open items (TBD):
  - Report file format (PDF vs CSV) and exact columns (Gross Revenue, Deduction, withdrawals, orders, etc.)
  - Whether Start/End support time-of-day or dates only
  - Maximum allowed range length and empty-range behavior

---

### Screen name: Materials Vendor Withdraw Money

- Stage: Opened from Materials Vendor Earning → **Withdraw** action
- Applies to roles: Materials Vendor
- Purpose: Withdraw funds from L2B wallet to vendor payout destination (KYC bank from FR-MAT-004)
- Related FR: FR-MAT-016
- Entry path:
  - **Primary:** Materials Vendor Earning → **Withdraw**
- Header:
  - Back action → Materials Vendor Earning
  - Title: **Withdraw Money**
  - **Help** — rounded outline button, top-right → Help and Support (**TBD**, parallel FR-VENDOR-027)
- Context text:
  - *L2B wallet can be used for your material orders and business payouts.*
- Amount entry:
  - Label: **Enter Amount**
  - Input: placeholder **Enter Amount (in ₹)**
  - Quick-select chips: **₹500**, **₹1000**, **₹2000**, **₹5000**
- **Note** section (light gray box):
  - Bulleted informational copy (**design shows placeholder text** — final policy copy TBD)
- Primary action:
  - **Withdraw Money** — full-width orange button, fixed at bottom
- Validation:
  - Valid positive amount required before submission
  - Amount must not exceed available wallet balance on Earning screen
- Output/state change:
  - Successful withdrawal decreases wallet balance; new entry in **Recent Withdrawals** on Earning (FR-MAT-015)
  - Failed withdrawal keeps prior balance; show error feedback
- User outcomes:
  - Transfer earned balance from L2B wallet to registered bank account
- Open items (TBD):
  - Final **Note** section bullets (withdrawal limits, processing time, fees)
  - Confirmation step or instant submit per policy
  - Help routing for Materials vendor

**Distinction — parallel screens:**


| Aspect         | Materials Withdraw (FR-MAT-016) | Rental Withdraw (FR-VENDOR-022) | Operator Withdraw (FR-DRV-018)                 |
| -------------- | ------------------------------- | ------------------------------- | ---------------------------------------------- |
| Entry          | Earning bottom nav → Withdraw   | Earning tab → Withdraw          | Earning & Incentive → Withdraw (**entry gap**) |
| Add / Transfer | Not available                   | N/A on withdraw screen          | Not available                                  |
| Quick chips    | ₹500–₹5000                      | Same pattern                    | Same pattern                                   |
| Context note   | Material orders and business payouts | Same pattern                    | Same pattern                                   |


---

#### Feature: Materials Vendor Profile {#feature-materials-vendor-profile}

```mermaid
flowchart TD
  home[Materials Vendor Home FR-MAT-007] -->|profile photo| menu[Profile Menu FR-MAT-017]
  menu --> account[Account FR-MAT-018]
  menu --> kyc[KYC View FR-MAT-019]
  menu --> inventory[Your Inventory FR-MAT-008]
  menu --> taxation[Materials Vendor Taxation FR-MAT-020]
  taxation --> dateModal[Select Date and time for GST report]
  dateModal -->|Request Report or Download Report| reportAction[GST report for date range]
  menu --> sharedHelp[Help FAQ Policies Terms Refer Settings shared]
  menu --> logout[Log Out]
```



**Distinction — Materials vs Rental Profile Menu (FR-VENDOR-028):**


| Aspect             | Materials (FR-MAT-017)                      | Rental (FR-VENDOR-028)        |
| ------------------ | ------------------------------------------- | ----------------------------- |
| ID badge           | **Vendor Id** (for example 10298 Vendor Id) | **Company Id**                |
| Fleet / team       | **Your Inventory** (materials catalog)      | Your machines, Manage team    |
| Skills             | Not shown                                   | Your Skills (Individual only) |
| Materials-only row | **Taxation**                                | Not shown                     |
| Account screen     | FR-MAT-018                                  | FR-VENDOR-029                 |


---

### Screen name: Materials Vendor Profile Menu (Navigation Drawer)

- Stage: Opened from **Materials Vendor Home** (and operational screens with profile photo) → tap profile photo
- Applies to roles: Materials Vendor
- Purpose: Central account, catalog, compliance, support, and session hub for materials vendor
- Related FR: FR-MAT-017
- Entry path:
  - **Primary:** Materials Vendor Home Dashboard → header profile photo
- Presentation:
  - Left overlay navigation drawer; portion of underlying screen visible on the right
  - Light peach/beige **identity header** block
  - Each menu row: left icon, label, right chevron (`>`)
- Identity header:
  - Circular profile photo
  - Display name (for example **Ramesh Reddy**)
  - **Vendor Id** badge/pill (for example **10298 Vendor Id**) — platform materials vendor account ID
- Menu items (in order):
  1. **Account** → **Materials Vendor Account** (FR-MAT-018)
  2. **KYC** → **Materials Vendor KYC (View)** (FR-MAT-019)
  3. **Your Inventory** → **Materials Vendor Inventory** (FR-MAT-008)
  4. **Taxation** → **Materials Vendor Taxation** (FR-MAT-020)
  5. **Help** → shared **Help and Support** (FR-VENDOR-027)
  6. **Language** → language change (FR-COMMON-001 pattern; in-app behavior **TBD**)
  7. **Refer & Earn** → shared (FR-VENDOR-033); referral scoped to materials vendor account
  8. **FAQ** → shared (FR-VENDOR-031)
  9. **Terms & Services** → shared (FR-VENDOR-032)
  10. **Policies** → shared (FR-VENDOR-031)
  11. **Settings** → shared (FR-VENDOR-031)
- Footer:
  - **Log Out** — bordered button with exit icon; opens confirmation dialog; confirmed logout clears session
- User outcomes:
  - Access account, KYC review, inventory, taxation, support, legal, settings, and logout from one hub
- Open items (TBD):
  - Whether Earning **Taxation** KPI card (FR-MAT-015) deep-links to Taxation screen
  - In-app **Language** change vs first-launch flow
  - Whether profile photo on Earning / Order Lifecycle headers also opens this drawer

---

### Screen name: Materials Vendor KYC (View)

- Stage: Opened from Profile Menu → **KYC**
- Applies to roles: Materials Vendor
- Purpose: Review submitted KYC and bank/payout details in read-only form (distinct from onboarding **Materials Vendor KYC** capture, FR-MAT-003)
- Related FR: FR-MAT-019, FR-MAT-003, FR-MAT-004
- Entry path:
  - **Primary:** Materials Vendor Profile Menu → **KYC**
- Header:
  - Back action
  - Title: **KYC**
- Presentation:
  - Light off-white/cream page background
  - Two rounded white cards with subtle elevation
  - Label-value rows: label left (lighter grey), value right (darker text)
  - **No** Edit, Update, or Save actions — view-only
- Section 1 — **Kyc details** (card):
  - Section title: **Kyc details** (bold)
  - Rows:
    - **Document type** — for example Company PAN card
    - **Document number** — for example KPA57GP38
    - **GST number** — for example #PMNMPB121212
- Section 2 — **Bank details** (card):
  - Section title: **Bank details** (bold)
  - Rows:
    - **Bank Name** — for example ICICI
    - **Account no.** — masked (for example ********9294; last digits visible per policy)
    - **IFSC Code** — for example BKID0000618
    - **Branch Address** — for example Bel road, Sanjay Nagar
    - **Mobile Linked to Bank** — masked (for example *******09)
    - **UPI Id** — for example Samadhan@okicici (from FR-MAT-004 validation)
- Data alignment:
  - Values correspond to vendor's **Materials Vendor KYC** onboarding submission (FR-MAT-003/004)
  - Approval status remains on **Materials Vendor Profile Verification Status** (FR-MAT-005), not merged into this view
- Related screens:
  - Onboarding capture: **Materials Vendor KYC** (FR-MAT-003)
  - Verification tracking: **Materials Vendor Profile Verification Status** (FR-MAT-005)
- User outcomes:
  - Review compliance and payout destination details without editing
- Open items (TBD):
  - Whether **Aadhar Card** and separate **PAN card** rows from onboarding (FR-MAT-003) also appear in operational view or only Company PAN + GST summary as designed

**Distinction — Materials vs Rental KYC (View):**


| Aspect            | Materials (FR-MAT-019)                 | Rental Company (FR-VENDOR-030) | Rental Individual |
| ----------------- | -------------------------------------- | ------------------------------ | ----------------- |
| Kyc details rows  | Company PAN card, Document number, GST | Same pattern                   | Aadhar + PAN rows |
| Bank details      | Masked account/mobile + UPI            | Same structure                 | Same structure    |
| Onboarding source | FR-MAT-003 (Aadhar, PAN, GST, bank)    | Vendor KYC                     | Vendor KYC        |


---

### Screen name: Materials Vendor Account

- Stage: Opened from Profile Menu → **Account**
- Applies to roles: Materials Vendor
- Purpose: View and update personal profile and registered company/business contact information
- Related FR: FR-MAT-018, FR-MAT-001
- Entry path:
  - **Primary:** Materials Vendor Profile Menu → **Account**
- Header:
  - Back action → prior screen (typically Profile Menu / Home context)
  - Title: **Account**
- Content (white elevated card on light background):
  - **Profile photo** — large circular image, centered; **camera icon** overlay bottom-right → change profile picture
  - **Profile Info** section:
    - Section title **Profile Info**; green **Edit** (top-right)
    - **Name** — rounded bordered field (for example Adesh malegaon)
    - **Phone** — rounded bordered field with country code (for example +91 9292929292)
  - **Company info** section:
    - Section title **Company info**; green **Update** (top-right)
    - **Company name** — (for example Vedapixel Tech Solutions Pvt Ltd.)
    - **Email** — (for example [Shruti@vedapixel.com](mailto:Shruti@vedapixel.com))
- Behavior:
  - Default read-only presentation in bordered inputs
  - **Edit** enables Profile Info field changes; **Update** enables Company info field changes (save flow **TBD** — inline vs dedicated form)
- User outcomes:
  - Review and maintain contact details tied to materials vendor account and company registration
- Open items (TBD):
  - Edit/Update save confirmation and validation rules
  - Profile photo upload constraints (align FR-MAT-001 / KYC upload policy)
  - Email field editability vs verification

---

### Screen name: Materials Vendor Taxation

- Stage: Opened from Profile Menu → **Taxation**
- Applies to roles: Materials Vendor
- Purpose: Access GST report types, request or download tax reports for a date range, and review report history
- Related FR: FR-MAT-020, FR-MAT-017
- Entry path:
  - **Primary:** Materials Vendor Profile Menu → **Taxation**
- Header:
  - Back action
  - Title: **Taxation**
- Section: GST report type cards (white, rounded, stacked)
  1. **GST Monthly Reports**
     - Copy: automatically generated reports (MTR and STR) available on the **5th** of each month
     - Action: green **Download Report** → opens date-range modal (FR-MAT-020)
  2. **GST On Demand Report**
     - Copy: may be requested for any duration within the **last 45 days**
     - Action: green **Request Report** → opens date-range modal; footer primary **Request Report**
  3. **GST On Demand Report (Ready-to-File)**
     - Copy: automatically generated for monthly and quarterly filing
     - Action: green **Download Report** → opens date-range modal
- Section: Report history table
  - Column headers: **Document Name** | **Reports**
  - Per row:
    - Document title (for example Monthly Tax Report for Apr 2017)
    - Date range subtitle (for example 1/02/26 - 18/02/26)
    - **Reports** column: green **Download Report** link **or** orange **Request Pending** status
  - Row **Download Report** → date-range modal when report is ready
  - **Request Pending** — no download until generation completes
- User outcomes:
  - Download monthly or ready-to-file GST reports for a chosen period
  - Request on-demand GST reports within policy window
  - Track pending vs available reports in history list
- Open items (TBD):
  - GST report file format (PDF/CSV) and delivery mechanism
  - Whether monthly auto-reports skip date picker when period is fixed
  - Earning screen **Taxation** metric deep-link to this screen

---

### Screen name: Materials Vendor Taxation Report Date Range (Modal)

- Stage: Bottom sheet on **Materials Vendor Taxation** → **Download Report** or **Request Report** (FR-MAT-020)
- Applies to roles: Materials Vendor
- Purpose: Let vendor choose **Start date** and **End date** so GST report data covers only that period
- Related FR: FR-MAT-020
- Entry path:
  - Taxation GST cards → **Download Report** or **Request Report**
  - History table row → **Download Report** (when not pending)
- Presentation:
  - White bottom sheet over dimmed Taxation screen
  - Title: **Select Date & time** (top-left)
  - **Start date** and **End date** dropdown fields (side by side, carets)
  - Inline **calendar:** month/year navigation (for example Aug 2025); day grid; selected day orange highlight (for example 17); calendar **Cancel** / **OK** (orange text, right-aligned)
  - Footer:
    - **Cancel** — outlined orange (left)
    - Primary CTA — solid orange (right): **Request Report** when flow started from Request Report; **Download Report** when started from Download Report (per design parity **TBD** if always one label)
- Behavior:
  - **OK** on calendar commits selected day to active Start or End field
  - Primary CTA generates/downloads or submits request for GST data **from Start date through End date** (inclusive)
- Validation:
  - Both dates required; Start ≤ End
  - On-demand requests: range within last **45 days** per product policy
- Output/state change:
  - **Download Report** → file delivered or opened per platform
  - **Request Report** → async generation; history row may show **Request Pending** until ready
- User outcomes:
  - Export GST-compliant reports for accounting and filing for exact periods
- Open items (TBD):
  - Shared modal component reuse with Earning **Download Report** modal (FR-MAT-015) — same UI shell, different report backend
  - Maximum range length for on-demand vs monthly reports

**Distinction — Taxation date modal vs Earning Download Report modal:**

| Aspect | Taxation (FR-MAT-020) | Earning (FR-MAT-015) |
| ------ | --------------------- | -------------------- |
| Entry | Profile Menu → Taxation | Earning tab → Download Report |
| Report type | GST / tax reports | Earnings/financial report |
| Footer CTA | Request Report or Download Report | Download |
| Policy | 45-day window for on-demand GST | Range-scoped earnings export |

---

#### Feature: Vendor Category and Basic Information

---

### Screen name: Vendor Category Selection

- Stage: Post **Vendor/Owner** selection on Role Selection; pre-vendor registration details — **first vendor-specific screen for both Materials and Rental paths**
- Applies to roles: Company vendor, Individual vendor/seller (shared; branch continues to Materials Vendor onboarding path or Rental Vendor Shared Onboarding Path based on selection)
- Purpose: Identify what vendor will provide through the app and branch onboarding flow
- Related FR: FR-VENDOR-001
- Presentation:
  - Top hero image (construction/excavator scene)
  - Headline overlay: Easily track bookings, manage availability, and receive payments securely and promptly.
  - Prompt: **Please select the category**
  - Two large selectable cards (radio, single-select) with category icons:
    - **Materials Vendor** — illustration (materials/bulk aggregate)
    - **Rental Vendor** — illustration (earth-moving equipment)
  - **Dynamic category description** — text panel below options updates to show copy for the **currently selected** category only
  - Materials Vendor description (when selected): Effortlessly connect with buyers needing bulk materials. Simplify order management, streamline transactions, and secure prompt, reliable payments.
  - Rental Vendor description: TBD — pending Rental category selection mock copy
- Options:
  - Materials Vendor
  - Rental Vendor
- Primary action: **Continue** (full-width orange button) — disabled until exactly one category is selected
- Validation: Exactly one category must be selected before Continue is enabled (FR-VENDOR-001)
- Output/state change:
  - Materials Vendor selected -> **Materials Vendor Tell Us About Yourself** (FR-MAT-001)
  - Rental Vendor selected -> route to **Rental Vendor Shared Onboarding Path** (Vendor Basic Information)

---

#### Feature: Rental Vendor Onboarding

```mermaid
flowchart TD
  BasicInfo[Vendor Basic Information] --> MachineList[List All Your Machineries]
  MachineList --> SelfOpDialog[Self-Operator Skill Declaration Dialog]
  SelfOpDialog --> VendorKyc[Vendor KYC]
  VendorKyc --> VerifyStatus[Profile Verification Status]
  VerifyStatus -->|All Approved| RentalHome[Rental Vendor Home]
```



### Screen name: Vendor Basic Information

- Stage: Post-vendor category selection, pre-document verification
- Applies to roles: Rental Vendor (Company vendor, Individual vendor/seller) when Rental category selected; shared screen with registration-type fork
- Purpose: Capture foundational vendor identity details and registration type declaration
- Inputs/actions:
  - Profile photo (optional/required policy to be finalized)
  - Name (individual path) or company name (company path)
  - Email ID
  - Is this a company? — dropdown (registration type declaration):
    - Yes, it's a company -> Company vendor registration path
    - No, it is not a company -> Individual vendor/seller registration path
  - Number of machines to list
  - Company type selector (shown only when "Yes, it's a company" is selected)
  - Primary CTA: Continue
- Validation:
  - Required text fields must be completed
  - Exactly one option must be selected on Is this a company? dropdown
  - Machine count must follow registration type policy (Company: no cap, Individual: max 5)
  - Company type is mandatory when "Yes, it's a company" is selected
- Output/state change:
  - Yes, it's a company -> Company vendor; route to company-specific onboarding policy with declared machine volume (uncapped count)
  - No, it is not a company -> Individual vendor/seller; route to individual onboarding policy with max machine count limit of 5

#### Rental Vendor Shared Onboarding Path (Company + Individual)

**Product rule:** From **Splash** and **Language Selection** through **KYC** (inclusive), plus **Vendor Profile Verification Status**, **Company vendor** and **Individual vendor/seller** on the **Rental** path use the **same screens**. Operational app screens after verification are **not** part of this shared path (Company documented below; Individual TBD).

**Path (end-to-end):**

1. Splash Screen (Section 9.4 — all roles)
2. Language Selection (Section 9.4 — all roles)
3. Common Onboarding Walkthrough
4. Sign Up (Mobile Number)
5. Verify OTP
6. Post-OTP Registration Choice Dialog
7. Role Selection -> Vendor/Owner
8. Vendor Category Selection -> Rental Vendor
9. Vendor Basic Information (Is this a company? — Yes = Company, No = Individual)
10. Rental Machine Listing
11. Vendor Self-Operator Skill Declaration Dialog
12. Vendor KYC
13. Vendor Profile Verification Status

**Not shared with:**

- Materials Vendor branch (after Vendor Category Selection)
- Driver/Operator onboarding (after Role Selection -> Operator/Driver; see Section 9.6)

**Fork points only (same screens, different rules/data):**


| Step                     | Company                                                                       | Individual                                                                                                     |
| ------------------------ | ----------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| Vendor Basic Information | Select **Yes, it's a company**; company type required; machine count uncapped | Select **No, it is not a company**; no company type; machine count max 5                                       |
| Vendor KYC               | Company PAN/GST and related uploads                                           | Individual: Aadhar + PAN (operational KYC view); full onboarding capture fields TBD                            |
| After verification       | Rental Vendor Operational Screens                                             | Individual Vendor Operational Screens — **shared screens indexed in Rental Vendor Shared Operational Screens** |


#### Rental Vendor Common Flow (Company + Individual)

> Screens in this subsection are the **rental-specific tail** of the shared path (steps 9–12 above). Company and Individual vendor/seller use the same UI; differences are registration-type rules (machine count cap, KYC field set).

### Screen name: Rental Machine Listing (List All Your Machineries)

- Stage: Post-vendor basic information in Rental Vendor branch
- Applies to roles: Rental Vendor (Company vendor, Individual vendor/seller)
- Purpose: Capture every machine that vendor wants to rent out through the app
- Entry structure:
  - Repeating machine blocks based on declared machine count
  - Each block captures one machine's details and required documents
- Inputs per machine:
  - Machine name/type
  - Machine capacity
  - Registration/serial number
  - RC document upload
  - Insurance document upload
  - Applicable compliance certificate upload (for example TPI certificate, policy-driven)
- Validation:
  - All mandatory fields must be completed for each machine block
  - Required documents must be uploaded for each machine and satisfy allowed size/type constraints
- Output/state change:
  - Valid entries -> proceed to next rental-vendor onboarding step
  - Invalid/incomplete entries -> remain on screen with targeted validation feedback
- Post-onboarding (rental vendor):
  - Add Machine from Rental Vendor Fleet (Your Fleet) should align with this screen's field and document requirements unless product defines a lighter variant (see FR-VENDOR-025)

### Screen name: Vendor Self-Operator Skill Declaration Dialog

- Stage: Immediately after rental machine listing completion
- Applies to roles: Rental Vendor (Company vendor, Individual vendor/seller)
- Purpose: Determine whether vendor can self-operate listed machines
- Prompt intent: Ask if vendor has required skills and legal documents to operate/drive equipment
- Options/actions:
  - Yes, I have the skill
  - No, I don't have the skill
- Validation: Exactly one option must be selected before proceeding
- Output/state change:
  - Yes path -> mark vendor as potential self-operator candidate (subject to legal verification policy); Individual vendor maintains skill records on **Individual Vendor Your Skills** post-onboarding
  - No path -> route machines to non-self operation model requiring driver/operator assignment

### Screen name: Vendor KYC

- Stage: Post-rental onboarding details, pre-order eligibility
- Applies to roles: Rental Vendor (Company vendor, Individual vendor/seller)
- Purpose: Capture and verify KYC details/documents required for order eligibility
- Shared screen: Same UI and actions for Company and Individual; mandatory **field set** depends on registration type selected in Vendor Basic Information
- Actions:
  - Complete KYC now
  - Skip for now
- KYC form fields when "Complete KYC now" is selected:
  - Shared (both registration types):
    - Aadhaar number
    - Aadhaar card upload
    - Bank name
    - Bank branch name
    - IFSC code
    - Mobile number linked to bank account
    - Cancelled cheque upload
    - UPI ID
  - Company vendor only:
    - Company PAN number
    - PAN card upload
    - Company GST number
  - Individual vendor/seller only:
    - Individual PAN number and PAN card upload (operational KYC view displays Aadhar Card + PAN card document rows — align full onboarding capture with this when Individual KYC design is finalized)
    - Additional Individual identity/tax fields per policy TBD pending Individual rental KYC design; company PAN/GST fields do not apply
- Upload constraints:
  - Accepted document types: JPG/PDF
  - Maximum file size per upload: 6 MB
- Validation/policy:
  - Skip is allowed for onboarding progression
  - All mandatory KYC fields and required uploads must be completed to submit "Complete KYC now" path
  - Order eligibility remains locked until KYC is completed and verified
- Output/state change:
  - KYC completed -> vendor becomes eligible to receive orders (subject to verification status)
  - KYC skipped/incomplete -> vendor account remains active but order reception is blocked
- Post-onboarding operational KYC view (shared; not part of onboarding capture form):
  - Profile Menu -> Rental Vendor KYC (View); FR-VENDOR-030 — see Rental Vendor Shared Operational Screens; Company vs Individual fork on Kyc details rows

### Screen name: Vendor Profile Verification Status

- Stage: Post-submission tracking screen in rental vendor onboarding lifecycle
- Applies to roles: Rental Vendor (Company vendor, Individual vendor/seller)
- Purpose: Let vendor track whether submitted details are approved or pending
- Sections shown:
  - Profile Details status
  - Your Machine status
  - KYC & Payment Details status
- Status model:
  - At minimum: Approved, Pending
  - Optional policy extension: Rejected/Needs Correction
- Output/state change:
  - Fully approved required sections -> vendor becomes operationally eligible for order reception per policy
  - Any pending/non-approved required section -> vendor remains in verification-wait state for impacted capabilities

#### Rental Vendor Operational Screens (Company + Individual)

- Scope: Post-verification rental vendor operations. **Fully shared screens** (Home, Quick Booking flows, Schedule Booking queue, Upcoming Booking lifecycle pages (including Active Booking detail), Extension Request dialog, Earning and wallet flows, FAQ, Policies, Terms, Help flows, Refer & Earn, Manage Team flows) apply identically to Company and Individual unless fork table noted — see index in **Rental Vendor Shared Operational Screens**. **Individual Calendar TBD** (Company-documented below until Individual confirms same).
- Onboarding: Uses **Rental Vendor Shared Onboarding Path (Company + Individual)** above—not duplicated here

#### Feature: Home Dashboard and Bottom Navigation

```mermaid
flowchart LR
  bottomNav[RentalVendor_BottomNav] --> calendar[Calendar]
  bottomNav --> home[Home]
  bottomNav --> earning[Earning]
  bottomNav --> fleet[Fleet]
```



```mermaid
flowchart TD
  homeDash[RentalVendor_HomeDashboard] --> kpis[KPI cards]
  homeDash --> upcoming[Upcoming Booking section]
  homeDash --> orders[Booking Orders queue]
  upcoming -->|See all| lifecycle[Booking Lifecycle hub]
  orders -->|Accept| acceptFlow[Accept or Assign flow]
  orders -->|Decline| declineDialog[Decline Booking dialog]
  homeDash -->|profile photo| profileMenu[Profile Menu drawer]
```



---

### Screen name: Rental Vendor Home Dashboard

- Stage: Post-login/post-verification operational landing screen; default **Home** bottom-nav tab
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Provide rental vendor with real-time business snapshot, booking worklists, and quick operational actions
- Entry:
  - Post-verification login lands on Home tab
  - Bottom navigation -> Home
- Header and controls:
  - Profile photo (top-left; tap opens **Rental Vendor Profile Menu** drawer; FR-VENDOR-028)
  - Greeting (for example Good Morning!)
  - Time filter selector dropdown (for example Monthly)
  - Notification bell with unread count badge (for example 6)
- Earnings banner:
  - Orange gradient hero strip below header
  - **Current Earning** label with amount (for example ₹ 6,00,000)
- Key metrics grid (2x2 white cards; each with info (i) icon):
  - **Active Fleet** — available/total count (for example 1/2); machine thumbnail; **See all** link -> Fleet tab / Rental Vendor Fleet
  - **Total Completed Task** — count (for example 12) with period trend (for example +14% Last Months, green)
  - **Upcoming Booking** — count (for example 10) with period trend (for example -8% Last Months, red)
  - **Earning Projected** — amount (for example ₹ 1,00,000) with period trend (for example -8% Last Months, red)
- Section: Upcoming Booking
  - Section header with green **See all** link
  - Horizontal scroll of booking cards
  - Per card: machine image, name/spec (for example BullDozer · Dozer · Small), date range and duration (for example 10 Jan - 13 Jan 2025 (3 days)), location with map pin and address
- Section: Booking Orders
  - Section header: Booking Orders
  - Schedule booking request cards awaiting vendor decision
  - Per card: machine image, name/spec (for example Tipper · 6 wheel), date range, amount and payment mode (for example Amount · Online Mode ₹20,000), pickup address (red marker) and drop-off address (green marker), **Decline** and **Accept** actions
  - Decline -> Decline Booking dialog (FR-VENDOR-026)
  - Accept -> assignment/booking acceptance flow per booking type policy
- Navigation context:
  - Bottom navigation tabs: Calendar, **Home** (active), Earning, Fleet (FR-VENDOR-009)
  - Fleet tab / Active Fleet See all -> Rental Vendor Fleet (Your Fleet)
- Company vs Individual fork:

  | Aspect                  | Company            | Individual                               |
  | ----------------------- | ------------------ | ---------------------------------------- |
  | Home UI layout          | Same               | Same                                     |
  | Active Fleet total cap  | Unlimited listings | Max 5 machines                           |
  | Profile Menu from photo | Standard menu      | Includes Your Skills row (FR-VENDOR-036) |

- User outcomes:
  - Monitor earnings and operational KPIs at a glance
  - Review upcoming confirmed bookings
  - Accept or decline new booking orders from Home
  - Navigate to Fleet, Calendar, Earning, or profile menu
- **Shared screens (Company + Individual):** Profile Menu, Account, KYC (View), Your Fleet, Fleet confirmation dialogs, Settings, FAQs, Policies, Terms & Services, Help and Support (Raise Ticket, Ticket History, Live Chat), Refer & Earn, Manage Team (Team Member Detail, Select Machine modal, Invite Team Member), and Log Out — Profile Menu / Account / KYC / Fleet / Settings / **Home** in shared specs; legal, help, growth, and team screens in this section (identical UI, both roles). Not duplicated under Individual section.

### Screen name: Rental Vendor FAQs

- Stage: Opened from Profile Menu (Navigation Drawer) -> FAQ
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Provide self-serve answers to common vendor questions without opening a support ticket
- Entry:
  - Rental Vendor Profile Menu -> FAQ
- Header:
  - Back action
  - Title: FAQs
- Content:
  - Accordion list of question cards (rounded cards on light background)
  - Each card: question title + expand/collapse chevron
  - Expanded card shows answer text below question
- Example questions (from design):
  - What is this app?
  - Who can use it?
  - Which cities are supported?
  - What's included in equipment rental?
  - What's the minimum rental duration?
  - What should I arrange before delivery?
- Interaction:
  - Tap card to expand (show answer) or collapse (hide answer)
  - Only one or multiple expanded at a time per product policy (TBD)
- Distinction from Help and Support:
  - FAQ is static Q&A content; Help hub provides ticket, call, and live chat (FR-VENDOR-027)
- User outcomes:
  - Find quick answers to common operational questions
- Open items (TBD):
  - Final FAQ copy for each question/answer (CMS or remote config)
  - Whether multiple accordion items can be open simultaneously

### Screen name: Rental Vendor Policies

- Stage: Opened from Profile Menu (Navigation Drawer) -> Policies
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Display L2B legal and privacy policy content for vendor review
- Entry:
  - Rental Vendor Profile Menu -> Policies
- Header:
  - Back action
  - Title: Policies
- Content presentation:
  - Scrollable vertical list of rounded content cards on light background
  - Section cards with bold titles and body text (bullets where applicable)
- Example sections (from design):
  - Introduction — L2B marketplace description and privacy policy scope (app, website, services)
  - What Information We Collect
    - A. Information You Provide Directly (registration, profile, booking/transaction, communication, payment data)
    - B. Information We Collect Automatically (device, usage, location data)
- User outcomes:
  - Review privacy and data-collection policies in-app
- Open items (TBD):
  - Full policy text source (static in-app vs remote/CMS)
- Related screen:
  - Terms & Services (FR-VENDOR-032) — separate menu item for terms of use; content may overlap in places

### Screen name: Rental Vendor Terms & Services

- Stage: Opened from Profile Menu (Navigation Drawer) -> Terms & Services
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Display L2B terms of use and service rules for vendor review
- Entry:
  - Rental Vendor Profile Menu -> Terms & Services
- Header:
  - Back action
  - Title: Terms & Services
- Content presentation:
  - Scrollable list of rounded content cards on light background
  - Read-only section cards with title and body text (bullets where applicable)
- Sections (from design):
  - About This App — L2B marketplace connecting professionals with equipment rental and material suppliers; L2B is not equipment owner/supplier; vendors responsible for delivery, quality, and service
  - Registration and Account — accurate signup information, login security, no password sharing, report unauthorized access, account suspension/deletion for violations
  - Account & Registration — same content as Registration and Account section in current design (document as shown; product may consolidate later)
  - Equipment Rentals — bullets: real-time availability at booking; rental rates with possible extra charges (delivery, fuel, operator overtime, standby, damage); vendor-specific minimum duration, cancellation deadlines, and SLAs shown before checkout
- User outcomes:
  - Review terms governing app use and rentals
- Related screen:
  - Policies (FR-VENDOR-031) — privacy-focused legal content

### Screen name: Rental Vendor Refer & Earn

- Stage: Opened from Profile Menu (Navigation Drawer) -> Refer & Earn
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let vendor share referral code and earn rewards when referred users join and verify
- Entry:
  - Rental Vendor Profile Menu -> Refer & Earn
- Header:
  - Back action
  - Title: Refer & Earn
- Content:
  - Reward headline (for example Refer friends and earn ₹200 cashback instantly)
  - Illustration/visual for rewards (coins)
  - Referral code box: Your referral code, code value (for example 4JYFFQ), copy icon
  - How to Refer & Earn reward? — three steps:
    1. Share Your Code — via WhatsApp, SMS, or social media
    2. Friend Signs Up — friend downloads app and registers with your code
    3. Earn Your Reward — after account verification, cashback added to wallet (for example ₹200)
- Primary action:
  - Refer now — initiates share/referral flow per policy
- User outcomes:
  - Share referral code and track reward eligibility per program rules
- Open items (TBD):
  - Detailed referral eligibility, caps, and payout timing beyond headline copy

#### Feature: Manage Team

```mermaid
flowchart TD
  profileMenu[Profile Menu Manage team] --> roster[Manage Team roster]
  roster -->|tap member| detail[Team Member Detail]
  detail --> assignModal[Select Machine modal]
  detail --> changeAssign[Change assignment]
  roster -->|Add Member TBD| invite[Invite Team Member]
  invite --> shareCode[Share invite code]
```



---

### Screen name: Rental Vendor Manage Team

- Stage: Opened from Profile Menu (Navigation Drawer) -> Manage team
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: View affiliated team members and assign or update primary, secondary, and tertiary machines per operator/driver
- Entry:
  - Rental Vendor Profile Menu -> Manage team (direct landing screen)
- Navigation note:
  - Profile Menu -> Manage team opens this screen, not Invite Team Member
  - Invite Team Member (FR-VENDOR-035) is a separate invite-onboarding flow, not the parent of Manage team
  - Product clarification: team roster and machine assignment do not live under Invite Team Member
- Header:
  - Back action
  - Title: Manage team
  - Add Member — bordered CTA (navigation target TBD; not Invite Team Member screen per product confirmation)
- Section: Your team member
  - Scrollable list of team member cards
- Per team member card:
  - Profile photo
  - Name (for example Samadhan K)
  - Phone (for example +91 9898989898)
  - Completed order count (for example Completed order 10)
  - Action link (green): Assign machine (no assignments yet) or Change (existing assignments)
  - Machine table — columns: Machines | Capacity
  - Machine rows: machine type/name and capacity; optional green priority labels (for example Bulldozer (Primary Machine), Bulldozer (Secondary Machine), Bulldozer (Tertiary Machine))
- Card tap navigation:
  - Tap team member card (card body; Assign machine and Change links remain separate actions) -> Rental Vendor Team Member Detail for that operator
- Assign/Change flow:
  - Tap Assign machine or Change -> Select Machine for Operator/Driver modal (does not require opening detail screen first)
- User outcomes:
  - View team roster and each member's assigned machines
  - Open full operator/driver profile from a team card
  - Assign or update primary/secondary/tertiary machines for booking readiness
- Policy links:
  - Affiliated team members align with FR-VENDOR-021 (transfer) and Quick Booking assign policies
  - Machine inventory from Rental Vendor Fleet (FR-VENDOR-025); Individual vendor modal lists up to 5 fleet machines
  - Individual vendor team roster cap: max **3** affiliated Driver/Operator members
- Open items (TBD):
  - Add Member navigation and onboarding flow
  - Final UX copy for Individual team cap reached state (max 3 members)

### Screen name: Rental Vendor Team Member Detail

- Stage: Opened from Rental Vendor Manage Team -> tap team member card
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let vendor view read-only profile of a single affiliated Driver/Operator including compliance details and assigned machine skills
- Entry:
  - Manage Team -> tap team member card (not via Assign machine or Change links)
- Header:
  - Back action
  - Operator name (for example Samadhan)
  - Phone (for example 0900909222)
- Section: Kyc details (card)
  - Data sourced from operator onboarding **Driver/Operator KYC** (FR-DRV-004)
  - Document type: Aadhaar card / Aadhaar number (masked, for example ********GP38)
  - Document type: Company PAN card / PAN card number (masked, for example ********GP38) — capture screen label: Your PAN number; align display label in Section 13 if product standardizes
- Section: Bank details (card)
  - Data sourced from operator onboarding **Driver/Operator KYC** (FR-DRV-004)
  - Bank Name (for example ICICI)
  - Account no. (masked, for example *********9294)
  - Branch Address (for example Bel road, Sanjay Nagar)
  - Mobile Linked to Bank (masked, for example ********09)
  - UPI Id (for example Samadhan@okicici)
- Section: Skills & Assigned Machines
  - Data sourced from operator onboarding **List all your skills** (FR-DRV-003) and Manage Team machine assignments (FR-VENDOR-034)
  - Sub-card per machine assignment (primary, secondary, tertiary)
  - Per assignment sub-card fields:
    - Contact/ID line (for example 9898998900)
    - Priority label in green: (Primary), (Secondary), or (Tertiary)
    - Machine type (for example Excavator)
    - Capacity (for example 10 Tones, 20 Tones)
    - Experience (for example 2 year)
    - DL No (for example 0420110145678)
- Presentation:
  - Scrollable white rounded cards on light background
  - Read-only view (no edit on this screen)
- Related screens:
  - Rental Vendor Manage Team (FR-VENDOR-034) — parent list; assignments edited via Assign machine / Change and Select Machine modal
  - **Driver/Operator Assigned Machine** (FR-DRV-016) — operator read-only view of their assigned machines from bottom nav **Assigned**
  - Rental Vendor KYC (View) — vendor-level KYC; this screen is operator-level detail
- User outcomes:
  - Review operator identity, compliance, payout details, and machine qualifications
- Open items (TBD):
  - Exact tap target if limited to avatar/name vs whole card
  - Whether vendor can edit operator profile from this screen
  - Operator KYC correction: operator uses Profile Verification **Edit** (FR-DRV-005), not vendor edit from this screen

### Screen name: Select Machine for Operator/Driver (Manage Team Modal)

- Stage: Modal over Rental Vendor Manage Team when vendor taps Assign machine or Change
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let vendor pick up to three fleet machines in priority order for a team member
- Presentation: Modal overlay (dimmed Manage Team background)
- Title: Select machine for operator/driver
- Machine list:
  - Fleet-style cards from vendor fleet (for example Excavators KA03AP4555, Tipper KA03KN7547, Truck KA03CB9090 with type-specific fields)
- Selection UI:
  - Numbered badges 1, 2, 3 (green) indicate primary, secondary, tertiary selection order
  - Unselected machines show empty checkbox
- Primary action:
  - Select — confirms assignment with ordered priorities
- Outcomes:
  - Team member card updates with assigned machines, capacities, and priority labels
- Context distinction:
  - Fleet screen assigns operators to a machine; Manage Team assigns machines (with priority) to an operator — related but different contexts

### Screen name: Rental Vendor Invite Team Member

- Stage: Separate invite-onboarding flow (not Manage team landing)
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let vendor invite a new Driver/Operator to join under their vendor account; displays team invite code for optional pairing channel (FR-VENDOR-035)
- Entry:
  - TBD — not Profile Menu -> Manage team (Manage team opens Manage Team list per FR-VENDOR-034)
  - Possible future entry: Add Member on Manage Team (TBD; confirmed not this screen today)
- Operator pairing note:
  - **Primary self-registration path:** operator selects Operator/Driver on Role Selection, then on **Tell us about yourself** checks "Are you associated with a company?" and enters the vendor's **Company Id** from Profile Menu badge (FR-DRV-002) — not the L2B invite code shown on this screen
  - This screen's invite code (e.g. L2B-74829) is a separate documented pairing channel; product may align vendor copy later (Section 13)
- Header:
  - Back action
  - Title: Invite team member
- Content:
  - How to invite Team — three steps with icons:
    1. Share your team invite code
    2. They'll use this code to pair your profile
    3. Then you both can use L2B as a team
  - Invite code box (for example L2B-74829) with copy icon
  - Subtext: Share this code with your team member to connect their account with yours
- Actions:
  - Send the code — share invite via messaging/apps per policy
- Policy link:
  - Affiliated operators from this flow are eligible for booking assignment and wallet transfer rules (FR-VENDOR-021)
  - Individual vendor cap: invite/join blocked once **3** affiliated members already exist
- Related screen:
  - Rental Vendor Manage Team (FR-VENDOR-034) — roster and machine assignment for existing members
  - Rental Vendor Team Member Detail — profile view for a joined team member
- User outcomes:
  - Onboard new operators/drivers under vendor team via invite code
- Open items (TBD):
  - Invite code expiry and regeneration policy
  - Definitive entry path from Add Member or elsewhere

### Screen name: Company Vendor Calendar (Schedule)

- Stage: Operational module via bottom navigation -> Calendar
- Applies to roles: Vendor as Company
- Purpose: Track accepted bookings by date and status to monitor started, upcoming, and completed work
- Primary elements:
  - Month/year calendar view
  - Date-wise schedule list of accepted bookings
  - Status-indicator colors on calendar and schedule entries
- Booking density markers:
  - Number of bars on a date corresponds to booking count for that date (up to 3)
  - For dates with more than 3 bookings, show 3-dot overflow indicator to denote additional bookings
- Status color legend:
  - Green -> work started
  - Yellow -> upcoming scheduled booking
  - Red -> work completed
- User value/outcomes:
  - Vendor can identify where bookings are scheduled
  - Vendor can track count and distribution of started/completed/upcoming bookings

#### Feature: Vendor Wallet

```mermaid
flowchart TD
  earningTab[Earning bottom nav] --> earningHub[Earning and Incentive]
  earningHub --> addMoney[Add Money]
  earningHub --> withdraw[Withdraw Money]
  earningHub --> transfer[Transfer Money to operator]
  transfer --> operatorWallet[Operator wallet inbound]
```



---

### Screen name: Rental Vendor Earning & Incentive

- Stage: Operational module via bottom navigation -> Earning
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Manage wallet funds, track incentives, and review financial activity
- Top summary:
  - Wallet Balance
  - Incentive amount
- Incentive progress card:
  - Incentive campaign message (for example order-count bonus target)
  - Progress indicator (current progress vs target)
- Wallet quick actions:
  - Withdraw -> Rental Vendor Withdraw Money (Wallet Payout) screen
  - Transfer -> Rental Vendor Transfer Money (Operator Payout) screen; restricted to affiliated Driver/Operator registered under this vendor
  - Add Money -> Rental Vendor Add Money (Wallet Top-up) screen
- Performance stats:
  - Order count (with period trend, for example month-over-month)
  - Sale amount (with period trend, for example month-over-month)
- Incentive guidance card:
  - How to earn incentive steps/info
- Recent transactions section:
  - Transaction list preview (counterparty, date/time, amount, credit/debit direction, status)
  - See all action for full transaction history
- User outcomes:
  - Monitor wallet and incentive earnings
  - Move funds via withdraw/transfer/add-money actions
  - Review business performance and transaction history

### Screen name: Rental Vendor Add Money (Wallet Top-up)

- Stage: Opened from Earning tab -> Add Money action
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Allow rental vendor to add funds to L2B wallet
- Context text:
  - Wallet usage note (for example usable for orders and operator salaries)
- Inputs/actions:
  - Enter Amount field (currency in ₹)
  - Quick amount chips (for example ₹500, ₹1000, ₹2000, ₹5000)
  - Note/information section
  - Primary CTA: Add Money
  - Help action -> Help and Support (FR-VENDOR-027)
- Validation:
  - Valid positive amount required before submission
- Output/state change:
  - Successful top-up increases wallet balance and reflects in recent transactions
  - Failed top-up keeps prior balance unchanged

### Screen name: Rental Vendor Withdraw Money (Wallet Payout)

- Stage: Opened from Earning tab -> Withdraw action
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Allow rental vendor to withdraw funds from L2B wallet to their payout destination
- Context text:
  - Wallet usage note (for example usable for orders and operator salaries)
- Inputs/actions:
  - Enter Amount field (currency in ₹)
  - Quick amount chips (for example ₹500, ₹1000, ₹2000, ₹5000)
  - Note/information section
  - Primary CTA: Withdraw Money
  - Help action -> Help and Support (FR-VENDOR-027)
- Validation:
  - Valid positive amount required
  - Amount must not exceed available wallet balance
- Output/state change:
  - Successful withdrawal decreases wallet balance and reflects in recent transactions
  - Failed withdrawal keeps prior balance unchanged

### Screen name: Rental Vendor Transfer Money (Operator Payout)

- Stage: Opened from Earning tab -> Transfer action
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Allow rental vendor to pay affiliated Driver/Operator from L2B wallet (for example operator salaries)
- Policy link: FR-VENDOR-021 (affiliated operators only)
- Related screen:
  - Recipients are affiliated team members managed via Rental Vendor Manage Team (FR-VENDOR-034)
- Context text:
  - Wallet usage note (for example usable for orders and operator salaries)
- Inputs/actions:
  - Transfer to dropdown: Select team member (Driver/Operator registered under this vendor only)
  - Enter Amount field (currency in ₹)
  - Quick amount chips (for example ₹500, ₹1000)
  - Note/information section
  - Primary CTA: Transfer Money
  - Help action -> Help and Support (FR-VENDOR-027)
- Validation:
  - Team member selection is mandatory
  - Valid positive amount required
  - Amount must not exceed available wallet balance
  - Non-affiliated recipients must be excluded from picker
- Output/state change:
  - Successful transfer debits vendor wallet and credits selected operator; both appear in transaction history
  - Failed transfer keeps prior balances unchanged
- **Shared — Rental Vendor Fleet (Your Fleet) and Fleet confirmation dialogs:** See **Rental Vendor Shared Operational Screens**. Company deltas: unlimited Add Machine; excavator Primary/Secondary/Tertiary operator slots; License number label on excavators.

#### Feature: Extension Request

```mermaid
flowchart TD
  activeBooking[Active Booking] -->|customer request| extDialog[Extension Request Dialog]
  extDialog -->|Accept| extended[Booking extended]
  extDialog -->|Decline| unchanged[Original end unchanged]
```



---

### Screen name: Rental Vendor Request to Extend Time (Extension Request Dialog)

- Stage: Shown when customer requests rental extension on an active booking
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let rental vendor review and approve or reject customer's request to extend equipment rental period
- Trigger: Customer extension request from customer app while rental is active/nearing end
- Presentation: Modal/dialog overlay on current vendor screen context
- Extension summary shown:
  - Machine/vehicle details (name/category/spec summary and thumbnail)
  - Current/original end date
  - Requested extend-till date and time
  - Extended amount for additional period
- Location and assignment context:
  - Pickup/start address
  - Drop-off/end address
  - Assigned machine registration and operator name
- Optional expanded details:
  - Purpose of work
  - Type of soil
  - Site photos
  - Odometer photos
  - View Logs action
- Primary actions:
  - Decline (reject extension request)
  - Accept (approve extension; updates booking end and extension billing)
- Outcomes:
  - Accept -> booking extended per requested window; extension amount recorded
  - Decline -> extension not applied; booking continues toward original end per policy

#### Feature: Quick Booking

```mermaid
flowchart TD
  anyScreen[Any active screen] -->|incoming| quickOverlay[Quick Booking overlay]
  quickOverlay -->|Decline| declineDialog[Decline Booking dialog]
  quickOverlay -->|Accept| assignSheet[Assign Machine bottom sheet]
  assignSheet --> selectMachine[Select machine]
  assignSheet --> selectOperator[Select operator]
  assignSheet -->|Confirm| activeBooking[Active Booking]
```



---

### Screen name: Rental Vendor Quick Booking

- Stage: Runtime interruption overlay from any active in-app screen
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let rental vendor immediately evaluate and respond to urgent Quick Booking requests
- Header:
  - Close (X) action — dismiss or defer per policy
  - Title: Quick Booking
- Core details shown on booking card:
  - Requested machine spec line (for example Excavators · 10 Tonnes · 14-16 ft)
  - Machine image/thumbnail
  - Quick Booking badge (lightning icon + label)
  - Amount and payment mode (for example Amount · Online Mode)
  - Delivery location map preview (embedded map)
  - Delivery address text
  - View More Details / View Less Details toggle
- Expanded request details (when expanded):
  - Purpose
  - Type of soil
  - Site photos — horizontal scrollable thumbnail gallery
- Primary actions:
  - Decline (light red) -> opens Decline Booking dialog (FR-VENDOR-026)
  - Accept (light green)
- Decline flow:
  - Vendor selects decline reason from predefined list
  - If Other is selected, vendor must enter explanation in free-text field
  - Confirm Decline finalizes rejection; Cancel dismisses without declining
- Accept flow:
  - Opens Rental Vendor Assign Machine bottom sheet (Quick Booking Accept)
  - Vendor selects machine to provide
  - Vendor selects operator/driver for selected machine
  - Vendor confirms assignment to complete acceptance flow
- Company vs Individual fork:


| Aspect                         | Company                                                              | Individual                                                                                                   |
| ------------------------------ | -------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| UI and flow                    | Same                                                                 | Same                                                                                                         |
| Decline dialog                 | Same (FR-VENDOR-026)                                                 | Same                                                                                                         |
| Assign sheet machine list      | All fleet machines                                                   | Up to 5 fleet machines (FR-VENDOR-025)                                                                       |
| Assign sheet operator dropdown | Affiliated operators with fleet labels (for example Adesh (Primary)) | Same team operators plus vendor self as Name (Me) when self-operator eligible (FR-VENDOR-004, FR-VENDOR-036) |


### Screen name: Decline Booking Dialog

- Stage: Modal overlay when vendor chooses Decline on a booking request
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Capture mandatory decline reason before vendor rejects a booking request
- Trigger contexts:
  - Rental Vendor Quick Booking -> Decline
  - Rental Vendor Scheduled Booking Queue (Home > Booking Orders) -> Decline
- Presentation: Modal dialog over current booking context
- Header/copy:
  - Title: Decline Booking?
  - Instruction: Please select a reason for declining this booking.
- Reason selection (dropdown):
  - Machine not available
  - Already booked for another job
  - Location too far
  - Pricing issue
  - Maintenance / Breakdown
  - Operator unavailable
  - Invalid booking details
  - Other
- Conditional field (when Other is selected):
  - Multi-line text input
  - Placeholder: Please explain the reason
  - Required before Confirm Decline
- Actions:
  - Cancel (outlined) — dismiss dialog; booking remains pending
  - Confirm Decline (primary) — submit selected reason (and explanation if Other) and reject booking
- Validation:
  - Reason selection is mandatory
  - Confirm Decline disabled until valid reason is selected
  - If Other: explanation text is mandatory
- Outcomes:
  - Confirm Decline -> booking request marked declined with captured reason for customer/ops visibility per policy
  - Cancel -> no state change on booking request

### Screen name: Rental Vendor Assign Machine Bottom Sheet (Quick Booking Accept)

- Stage: Post-Accept step inside Quick Booking flow
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Bind accepted quick booking to an actual fleet machine and assigned operator/driver before final confirmation
- Presentation: Bottom sheet over Rental Vendor Quick Booking
- Header:
  - Title: Assign Machine
- Assignment details shown per fleet machine option:
  - Radio selection control (one machine selected)
  - Machine name/model (for example L&T - PC 200)
  - Operator/driver dropdown for that machine
- Operator dropdown examples:
  - Individual self: Samadhan (Me) when self-operator eligible
  - Team operator: Adesh (Primary) or equivalent fleet assignment label
- Actions:
  - Confirm (full-width yellow primary) — finalize accept with machine + operator assignment
  - Optional Skip path if enabled by policy (TBD)
- Validation:
  - Confirm blocked until one machine and one operator/driver are selected
- Company vs Individual fork:


| Aspect            | Company                                                           | Individual                                                                     |
| ----------------- | ----------------------------------------------------------------- | ------------------------------------------------------------------------------ |
| UI and flow       | Same                                                              | Same                                                                           |
| Machine options   | All fleet machines                                                | Up to 5 fleet machines (FR-VENDOR-025)                                         |
| Operator dropdown | Affiliated Driver/Operator with assignment labels (Primary, etc.) | Same plus Name (Me) when self-operator eligible (FR-VENDOR-004, FR-VENDOR-036) |


#### Feature: Scheduled Booking Queue

```mermaid
flowchart TD
  homeOrders[Home Booking Orders section] --> scheduleCard[Scheduled booking card]
  scheduleCard -->|Decline| declineDialog[Decline Booking dialog]
  scheduleCard -->|Accept| acceptPolicy[Accept per booking policy]
```



---

### Screen name: Rental Vendor Scheduled Booking Queue (Home > Booking Orders)

- Stage: Operational handling of non-quick bookings on Home dashboard
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let rental vendor review scheduled booking requests without interrupting current navigation context
- Entry path: Home tab -> Booking Orders section
- Core behavior:
  - Scheduled booking cards are shown in Booking Orders list
  - Vendor can review booking details and take Accept/Decline decision from list context
- Decline behavior:
  - Decline opens Decline Booking dialog (same reason-capture flow as Quick Booking; FR-VENDOR-026)
- Accept behavior:
  - Accept -> assignment/booking acceptance flow per booking type policy

#### Feature: Booking Lifecycle

```mermaid
flowchart TD
  homeSeeAll[Home Upcoming See all] --> lifecycleHub[Upcoming Booking See All]
  lifecycleHub --> activeTab[Active Booking]
  lifecycleHub --> upcomingTab[Upcoming Booking]
  lifecycleHub --> completedTab[Completed list]
  completedTab -->|tap card| orderDetail[Completed Booking Detail]
```



---

### Screen name: Rental Vendor Upcoming Booking See All

- Stage: Operational tracking screen launched from Home > Upcoming Booking > See all
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let rental vendor see all bookings in one place by lifecycle stage
- Top controls:
  - Tabs: Upcoming, Active, Completed
  - Help action -> Help and Support (FR-VENDOR-027)
- Booking card information shown:
  - Machine/vehicle details (name/category/spec summary)
  - Booking date range and duration context
  - Booking type label (if applicable)
  - Amount and payment mode context
  - Map preview with route/location context
  - Pickup address
  - Delivery address
  - Optional expanded details: purpose, soil type, site photos
  - Context action: Get Direction (where applicable)
- User outcomes:
  - Track all upcoming bookings from one list
  - Monitor currently active jobs
  - Review completed jobs history

### Screen name: Rental Vendor Active Booking

- Stage: Opened from Active tab on Rental Vendor Upcoming Booking See All when vendor selects an in-progress booking
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let rental vendor monitor and control an active rental task, view location context, end the job, resume paused work, and review odometer evidence
- Entry path: Home > Upcoming Booking > See all -> Active tab -> booking entry
- Header:
  - Back action
  - Title: Active Booking
  - Help action -> Help and Support (FR-VENDOR-027)
- Lifecycle tabs (persistent on this screen):
  - Upcoming, **Active**, Completed — Active tab selected when viewing this screen
- Booking detail card:
  - Machine thumbnail and spec line (for example Tipper · 6 wheel)
  - Booking date range and duration (for example 10 Jan - 13 Jan 2025 (3 days))
  - Extended time note when applicable (for example Extended time till 20 Jan)
  - Assigned machine registration (for example KA03B3B3B181) and payment/online mode label (for example Online Mode)
  - **Resume** action (green, play icon) — shown when task is paused; resumes active work per policy
  - Embedded map preview with vehicle/location pin
  - **Get Direction** action on map
  - **Pick - up from** — red marker icon + full address
  - **Deliver to** — green marker icon + full address
  - **End Task** — full-width primary action (red label); ends active rental task per policy
- Odometer Logs section:
  - Section header: Odometer Logs
  - **Download Logs** action (green link, top-right of section)
  - Log entries grouped by date (for example 16 Dec)
  - Per entry: thumbnail image (odometer photo), event label, reading value, optional pause reason
  - Event types shown in design:
    - Start Reading — odometer value (for example 0910920191)
    - Pause (time, for example 08:30am) — value + reason (for example Lunch Break (default), Day Ended, Break Down, Other with Please Specify — captured by operator via FR-DRV-014)
    - Resume (time, for example 16:30pm) — value (captured by operator via FR-DRV-015)
    - End Reading — odometer value at task completion (captured by operator via FR-DRV-012/013)
    - Additional pause reasons as applicable (for example Day Ended)
- User outcomes:
  - Monitor active job location and assignment context
  - Resume paused work or end task when rental is complete
  - Audit odometer readings and export logs for operational/billing evidence
- Screen variant: Rental Vendor Completed Booking (Completed tab selected)
- Applies to roles: Vendor as Company, Vendor as Individual
- Stage: Completed tab on Rental Vendor Upcoming Booking See All (same screen shell as Active/Upcoming tabs)
- Purpose: Let rental vendor browse historical completed jobs and open order detail for any entry
- Entry path: Home > Upcoming Booking > See all -> Completed tab
- Header:
  - Back action
  - Title: Completed Booking
- Lifecycle tabs (persistent):
  - Upcoming, Active, **Completed** — Completed tab selected
- List format:
  - Scrollable compact cards (white rounded cards on light background)
- Per-entry information shown:
  - Machine thumbnail image
  - Machine/spec line (for example BullDozer · Dozer · Small, Excavators · 10 Tonnes · 14-16 ft, Tipper · 6 wheel)
  - Booking period — multi-day (for example 10 Jan - 13 Jan 2025 (3 days)) or same-day hours (for example 10 Jan 2025 8:00am - 3:00pm (7hrs))
  - Amount and payment mode (for example Amount · Online Mode ₹2,00,000 or ₹20,000)
  - Optional dispute status label (for disputed completed orders)
- Interaction:
  - Tap card -> Rental Vendor Completed Booking Detail (Order Detail)
- Behavior notes:
  - No takeover behavior in this view
  - Focus is history/review, not live assignment workflow

### Screen name: Rental Vendor Completed Booking Detail (Order Detail)

- Stage: Opened from Completed tab booking entry on Rental Vendor Upcoming Booking See All
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Provide full detail view of a completed order for audit, payment verification, dispute/reference, and customer feedback review
- Entry path: Rental Vendor Upcoming Booking See All -> Completed tab -> booking card
- Header:
  - Back action
  - Order ID (for example #PMNMPB121212)
  - Machine/job title summary (for example BullDozer · Dozer · Small)
  - Help action -> Help and Support (FR-VENDOR-027)
- Booking details card:
  - Assignment line: registration | operator name (for example KA-01-MN-4489 | Samadhan (Me))
  - Started On — date and time (for example 10 Jan, 1:58PM)
  - Ended On — date and time (for example 13 Feb, 10:21AM)
  - What is the Purpose? — value (for example Dozing)
  - Type of Soil — value (for example Dry Soil)
  - Site Photos — horizontal row of thumbnail images
- Location card:
  - Section title: Booking for
  - Map pin icon + full delivery/booking address
- Machine odometer card:
  - Section title: Machine odometer image
  - Odometer photo thumbnails (multiple when captured)
  - View Logs action (green link) — opens odometer log history per policy
- Bill summary card:
  - Download Invoice action (green link)
  - Line items:
    - Total bill
    - Booking paid amount
    - Extend time amount
    - CGST Tax
    - SGST Tax
  - Total amount — prominent final total (for example ₹20,000)
- Experience section:
  - Title: How was your experience?
  - Star rating (for example 3.5 stars)
  - Customer review/feedback text
- Company vs Individual fork:


| Aspect                      | Company                                                                        | Individual                                                                                          |
| --------------------------- | ------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------- |
| UI and flow                 | Same                                                                           | Same                                                                                                |
| Operator on assignment line | Affiliated operator name (for example with Primary label where shown in fleet) | Same team operators; **Name (Me)** when vendor self-operated the job (FR-VENDOR-004, FR-VENDOR-036) |


- User outcomes:
  - Verify closed job timestamps, assignment, and site evidence
  - Download invoice and review billing breakdown including extension charges
  - Read customer rating and feedback for the completed order

#### Feature: Help and Support

```mermaid
flowchart TD
  helpHub[Help and Support hub] --> raiseTicket[Raise Support Ticket]
  helpHub --> callSupport[Call Support]
  helpHub --> liveChatSubmit[Live Chat Submit Query]
  liveChatSubmit -->|Chat now| liveChatActive[Live Chat Active Session]
  helpHub --> ticketHistory[Ticket History]
```



---

### Screen name: Help and Support

- Stage: Opened from Help action on operational screens (for example wallet flows, booking lists, order detail) or Profile Menu -> Help
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Give vendor self-serve and assisted channels to resolve issues with L2B support
- Entry:
  - Help icon/action on screens that expose Help
  - Rental Vendor Profile Menu (Navigation Drawer) -> Help
- Distinction from FAQ:
  - Help and Support is for tickets, phone, and live chat; FAQ (Profile Menu) is static accordion Q&A only
- Primary options:
  - Raise a Ticket -> Raise Support Ticket screen
  - Call Support — contact L2B support by phone
  - Live Chat -> Live Chat submit screen then Live chat bot session
  - Ticket History -> Ticket History screen
- User outcomes:
  - Vendor can report issues asynchronously via ticket
  - Vendor can get immediate help via call or chat
  - Vendor can track status of past support requests

### Screen name: Raise Support Ticket

- Stage: Opened from Help and Support -> Raise a Ticket
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let vendor submit a structured support request to L2B
- Entry:
  - Help and Support -> Raise a Ticket
- Header:
  - Back action
  - Title: Raise Ticket
- Form section — Submit a query:
  - Ticket Concern — expandable single-select radio list:
    - Payment & Billing Issues
    - Delivery Partner Issues
    - Rental Machine Issues
    - Material Order Issues
    - Account & Profile Issues
    - Operator issue
    - Vendor Support issue
    - Document & Invoice Issues
    - Offers / Cashback Issues
    - Security & Safety
    - Location / Address Issues
    - Other
  - Order ID — text field
  - Issue description — multiline text area
- Primary action:
  - Submit — disabled until ticket concern, order ID, and issue description are completed
- Output/state change:
  - Successful submit creates vendor-scoped ticket (for example TKT-2451) and appears in Ticket History
- User outcomes:
  - Escalate order/account issues asynchronously to L2B support

### Screen name: Ticket History

- Stage: Opened from Help and Support -> Ticket History
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Let vendor review support tickets they have raised
- Entry:
  - Help and Support -> Ticket History
- Header:
  - Back action
  - Title: Ticket history
- Empty state:
  - Ticket icon illustration
  - Message: No tickets
- List state:
  - Recent tickets section with See all link
  - Past tickets section with See all link
  - Per ticket card:
    - Ticket ID (for example TKT-2451)
    - Status badge: Pending (yellow), On Hold (red), Resolved (green)
    - Date (for example 14-11-2025)
    - Order ID (for example #PMNMPB121212)
    - Topic of Concern (matches selected ticket concern)
- Actions:
  - Tap ticket card -> ticket detail/thread (TBD)
- User outcomes:
  - Track open and resolved support requests

### Screen name: Live Chat — Submit Query

- Stage: Opened from Help and Support -> Live Chat
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Capture ticket concern and order context before starting live chat session
- Entry:
  - Help and Support -> Live Chat
- Header:
  - Back action
  - Title: Live Chat
- Form section — Submit a query:
  - Ticket Concern — dropdown/single-select (same taxonomy as Raise Support Ticket)
  - Order ID — text field (for example #PM47247842324)
- Primary action:
  - Chat now — enabled when required fields are complete; disabled when incomplete (greyed)
- Output/state change:
  - Chat now -> Live chat bot active session screen

### Screen name: Live Chat Bot (Active Session)

- Stage: Opened after Live Chat — Submit Query -> Chat now
- Applies to roles: Vendor as Company, Vendor as Individual
- Purpose: Real-time messaging with L2B support for selected order/concern
- Header:
  - Title: Live chat bot
  - End Chat action (ends session)
- Pinned order context card:
  - Machine thumbnail
  - Machine name/spec summary (for example BullDozer · Dozer · Small)
  - Booking date range and duration (for example 10 Jan - 13 Jan 2025 (3 days))
  - Amount and payment mode (for example Amount · Online Mode ₹2,00,000)
- Chat thread:
  - User messages (right-aligned bubbles with avatar and timestamp)
  - Bot/support messages (left-aligned bubbles with avatar and timestamp)
  - System status message (for example You'll get a response in under 3 minutes)
  - Message input with keyboard
- User outcomes:
  - Resolve urgent issues in real time with order context visible to support
- Open items (TBD):
  - Live chat offline hours and human-agent handoff policy
  - Whether live chat creates a linked ticket record in Ticket History

### 9.6 Driver/Operator Screens (Role-Specific)

- Scope: User selected **Operator/Driver** on Role Selection and chose self-registration. All screens **before** Role Selection are common (Section 9.4). Vendor rental operational screens (Section 9.5 / Rental Vendor Operational Screens) do **not** apply to Driver/Operator unless the same person also completes a separate Vendor/Owner registration (out of scope here).

**Driver/Operator entry path (from common fork):**

1. Splash Screen (Section 9.4)
2. Language Selection (Section 9.4)
3. Common Onboarding Walkthrough
4. Sign Up (Mobile Number)
5. Verify OTP
6. Post-OTP Registration Choice Dialog -> Register Yourself
7. Role Selection -> **Operator/Driver**
8. **Driver/Operator Tell Us About Yourself** (FR-DRV-002; affiliation per FR-DRV-001)
9. **Driver/Operator List All Your Skills** (FR-DRV-003)
10. **Driver/Operator Skills Successfully Added** dialog (FR-DRV-004)
11. **Driver/Operator KYC** (FR-DRV-004)
12. **Driver/Operator Profile Verification Status** (FR-DRV-005)
13. **Driver/Operator Home Dashboard** (FR-DRV-006) — post-verification operational landing; bottom nav per FR-DRV-007
14. **Independent operator booking intake** (Independent only) — Home **Booking Orders** Accept/Decline (FR-DRV-022); **Quick Booking** screen takeover (FR-DRV-023)
15. **Driver/Operator Assigned Machine** (FR-DRV-016) — bottom nav **Assigned** (Under Vendor); read-only fleet machines assigned to operator
16. **Driver/Operator Earning & Incentive** (FR-DRV-017) and **Withdraw Money** (FR-DRV-018) — operator wallet; **Withdraw only**; Independent entry via Earning tab
17. **Driver/Operator Profile Menu** (FR-DRV-019) and **Account** (FR-DRV-020) — sidebar from Home profile photo tap
18. **Driver/Operator shared help, legal, and referral** (FR-DRV-021) — FAQ, Policies, Terms & Services, Help and Support, Refer & Earn use rental vendor screens

**Affiliation fork (on Tell us about yourself — FR-DRV-001):**


| User action                                                                   | Affiliation                           | Who sends booking work to this operator                                      |
| ----------------------------------------------------------------------------- | ------------------------------------- | ---------------------------------------------------------------------------- |
| Checks **Are you associated with a company?** and enters valid **Company Id** | Under that **vendor**                 | **Vendor** assigns jobs to operator (no Home Accept/Decline intake)        |
| Leaves checkbox **unchecked** (no Company Id)                                 | **L2B** Driver/Operator (Independent) | **L2B** sends booking **requests**; operator **Accepts or Declines** (FR-DRV-022, FR-DRV-023) |



| UI choice                   | FR-DRV-001 mode                 | Company Id                                                 |
| --------------------------- | ------------------------------- | ---------------------------------------------------------- |
| Checkbox unchecked          | Independent L2B Driver/Operator | N/A                                                        |
| Checkbox checked + valid Id | Under Vendor                    | Vendor Profile Menu Company Id badge (not L2B invite code) |


#### Feature: Operator Onboarding {#feature-operator-onboarding}

```mermaid
flowchart TD
  tellUs[Tell us about yourself] --> skills[List All Your Skills]
  skills --> successDialog[Skills Successfully Added]
  successDialog -->|Complete KYC| operatorKyc[Driver Operator KYC]
  successDialog -->|Skip| kycBlocked[Orders blocked until KYC]
  operatorKyc --> verifyStatus[Profile Verification Status]
  verifyStatus -->|Approved| opHome[Driver Operator Home]
```



#### Feature: Operator Affiliation Fork {#feature-operator-affiliation-fork}

```mermaid
flowchart TD
  tellUs[Tell us about yourself] -->|checkbox unchecked| independent[Independent L2B Driver Operator]
  tellUs -->|checkbox plus valid Company Id| underVendor[Under Vendor]
  independent -->|booking requests| l2bIntake[L2B Accept Decline intake FR-DRV-022 023]
  underVendor -->|assigns| vendorAssign[Vendor assignment no intake]
```



---

### Screen name: Driver/Operator Tell Us About Yourself

- Stage: First screen after Role Selection -> Operator/Driver
- Applies to roles: Driver/Operator (Under Vendor or Independent outcome per checkbox + Company Id)
- Purpose: Capture operator identity, compliance document, and optional vendor affiliation before subsequent onboarding
- Entry path: Role Selection -> Operator/Driver -> this screen
- Header:
  - Back action
  - Title: Tell us about yourself?
  - Progress bar (green) — advances on successful Continue
- Profile photo:
  - Circular placeholder with camera icon
  - Tap opens **Driver/Operator Profile Photo Capture** sub-screen
- Inputs:
  - **Your name** — text (required)
  - **Your email id** — text (required)
  - **Upload TPI certificate document** — file upload (required); hint: (upto 5mb jpeg, pdf)
  - Checkbox: **Are you associated with a company?**
  - **Conditional (when checked):**
    - **Company ID** — text (required when checked)
    - Helper text: Please get Company Id from your admin (vendor shares **Company Id** from Rental Vendor Profile Menu badge, not the L2B invite code on Invite Team Member)
- Primary action:
  - **Continue** — disabled (grey) until validation passes; enabled (orange) when complete
- Validation:
  - Name, email, profile photo, and TPI upload are mandatory
  - If association checkbox checked: Company Id required; must match an existing registered vendor's platform Company Id
  - If checkbox unchecked: Company Id field hidden; user registers as Independent L2B Driver/Operator
- Output/state change:
  - **Associated path:** valid Company Id -> operator linked Under Vendor; bookings routed via vendor assignment
  - **Independent path:** checkbox unchecked -> Independent L2B Driver/Operator; bookings routed via L2B direct assignment (FR-BOOK-001)
  - Continue -> **Driver/Operator List All Your Skills** (FR-DRV-003) with affiliation mode stored per FR-DRV-001

### Screen name: Driver/Operator Profile Photo Capture

- Stage: Sub-screen from Tell us about yourself profile photo tap
- Applies to roles: Driver/Operator (during onboarding)
- Purpose: Capture clear face photo for operator profile
- Presentation:
  - Title: Profile Photo
  - Close (X) action — dismiss without saving or return to form
  - Instruction: Please take a clear profile photo facing the camera.
  - Circular viewfinder frame for face alignment
  - Shutter control (camera capture button)
- Output/state change:
  - Captured photo populates profile photo on Tell us about yourself

### Screen name: Driver/Operator List All Your Skills

- Stage: After Driver/Operator Tell Us About Yourself
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI; affiliation already set on FR-DRV-001)
- Purpose: Let operator declare all machinery types they can operate/drive with capacity, experience, and DL proof per skill
- Entry path: Tell us about yourself -> Continue -> this screen
- Header:
  - Back action
  - Title: List all your skills
  - Progress bar (green) — advances on successful Continue
- Repeatable **Skill details** blocks (minimum one):
  - Block header: **Skill details** with red **Remove** link on the right (shown when more than one block; removes that block)
  - **Select Skills** — dropdown (required); examples: Excavator, Tipper, Truck
  - **Capacity of machinery** — dropdown (required); examples: 10 Tonnes, 6 Wheel (options depend on selected skill)
  - **Experience** — dropdown (required); example: 2 year experience
  - **Upload DL document** * — file upload (required per block); placeholder/hint: (upto 6mb jpeg, pdf); shows uploaded filename when complete (for example File name .pdf)
  - Tap upload may open file picker or **Driver/Operator Document Photo Capture** for camera capture
- Actions between blocks:
  - **Add Skills** — centered yellow/orange button; appends new empty Skill details block
- Primary action:
  - **Continue** — full-width; disabled (grey) until all blocks valid; enabled (orange) when complete
- Validation:
  - At least one Skill details block required
  - Every block must have Select Skills, Capacity, Experience, and DL uploaded
  - Remove allowed only when multiple blocks exist; minimum one block remains
- Output/state change:
  - Continue -> **Driver/Operator Skills Successfully Added** dialog (FR-DRV-004)

### Screen name: Driver/Operator Skills Successfully Added (Dialog)

- Stage: Modal immediately after List all your skills -> Continue
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Confirm skills saved and prompt operator to complete KYC for payments, withdrawals, and order eligibility
- Presentation:
  - Modal card over dimmed List all your skills screen
- Copy:
  - Title: Congrats! Skills successfully added
  - Body: For seamless payments and withdrawals, please complete your KYC.
- Actions:
  - **Skip** (outlined orange) — dismiss dialog; KYC deferred; **order reception blocked** until KYC completed and verified (same policy pattern as Vendor KYC Skip for now)
  - **Complete KYC** (solid orange) — open Driver/Operator KYC capture screen
- Output/state change:
  - Complete KYC -> Driver/Operator KYC
  - Skip -> onboarding may continue per policy but operator not eligible for vendor or L2B assignments until KYC complete

### Screen name: Driver/Operator KYC

- Stage: After Complete KYC on Skills Successfully Added dialog (or when operator returns to complete deferred KYC)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI; affiliation FR-DRV-001 unchanged)
- Purpose: Capture identity and bank/payout details required to receive booking assignments and enable payments/withdrawals
- Entry path: Skills Successfully Added dialog -> Complete KYC
- Header:
  - Back action
  - Title: Kyc
  - Progress bar (green)
- Identity section:
  - **Aadhar number** * — text (required)
  - **Upload Aadhar Card** * — file upload (required); hint: (upto 6mb jpeg, pdf)
  - **Your PAN number** * — text (required)
  - **Upload PAN Card** * — file upload (required); hint: (upto 6mb jpeg, pdf)
- Bank Account Details section:
  - **Bank name** — dropdown (required)
  - **Bank branch name** — dropdown (required)
  - **IFSC code** — text (required)
  - **Account number** — text (required); example filled: 9988998899
  - **Mobile no. (Linked to bank)** — text (required)
  - **Upload Cancelled Check** * — file upload (required); hint: (upto 6mb jpeg, pdf)
  - **UPI Id** — text (required); valid UPI shows green checkmark (for example Samadhan@okicici)
- Primary action:
  - **Continue** — disabled (grey) until all mandatory fields and uploads valid; enabled (orange) when complete
- Validation:
  - All starred identity and bank fields required
  - Document uploads: jpeg/pdf, upto 6mb each
  - UPI validated per policy before Continue (checkmark when valid)
- Output/state change:
  - Continue -> **Driver/Operator Profile Verification Status** (FR-DRV-005)
  - Operator eligible for assignments per FR-DRV-001 and FR-BOOK-001 only when all required verification sections show **Approved**
  - Submitted data surfaces on **Rental Vendor Team Member Detail** (Kyc details + Bank details) for Under Vendor operators

### Screen name: Driver/Operator Profile Verification Status

- Stage: After Driver/Operator KYC submit (or when operator checks verification during/after onboarding)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Let operator check whether submitted profile, skills, and KYC/payment details are verified before receiving booking assignments; when rejected, recover via customer care or edit and resubmit
- Entry path: Driver/Operator KYC -> Continue -> this screen; operator may revisit to check updated statuses
- Header:
  - Title: Profile Verification
  - Instruction copy: We are currently verifying your profile and documents. This process usually takes 24 hours (or per policy).
  - **Contact us to Register** (top-right text action) — visible when **any** required section is **Rejected**; connects to L2B customer care (FR-COMMON-007 assisted-support channel)
- Verification sections (card list):
  - **Profile Details** — status from Tell us about yourself submission (FR-DRV-002); icon: person/profile; rejection subtext examples: Your profile photo doesn't match with the DL/PAN; Your name is not as per your PAN/DL
  - **Your Skills** — status from List all your skills and DL documents (FR-DRV-003); icon: skills/gear; rejection subtext example: Your DL not approved
  - **KYC & Payment Details** — status from Driver/Operator KYC submission (FR-DRV-004); icon: document/check; rejection subtext example: Error in your KYC / bank details
- Status model per section:
  - **Approved** — green label
  - **Pending** — yellow label
  - **Rejected** — red label; reason subtext below section title (backend-driven)
- Behavior:
  - Default: read-only status tracking; operator refreshes or re-opens screen to see updated statuses as backend verification progresses
  - **When any section is Rejected** (one, some, or all):
    - **Contact us to Register** — operator may contact L2B customer care directly for assisted resolution
    - **Edit** (primary full-width button at bottom) — operator updates rejected onboarding data and tries again:
      - Profile Details rejected -> **Tell us about yourself** (FR-DRV-002)
      - Your Skills rejected -> **List all your skills** (FR-DRV-003)
      - KYC & Payment Details rejected -> **Driver/Operator KYC** (FR-DRV-004)
      - Multiple rejections -> correction flow covers all rejected sections in sequence before return to this screen
    - After successful resubmit -> affected section(s) return to **Pending**; order reception remains blocked until all required sections **Approved**
  - **Pending-only or Approved states:** no Edit button; no header Contact action (status check only)
- Output/state change:
  - All required sections **Approved** -> operator operationally eligible to receive orders per FR-DRV-001 and FR-BOOK-001; routes to **Driver/Operator Home Dashboard** (FR-DRV-006)
  - Any **Pending** or **Rejected** required section -> order reception remains blocked until resolved
  - Resubmit after rejection -> re-enters verification queue for corrected section(s)

**Distinction — not Vendor Profile Verification Status:**

- Rental vendor uses **Your Machine** section (FR-VENDOR-007); Driver/Operator uses **Your Skills** (not machines). Parallel pattern, separate spec in Section 9.6.

#### Feature: Operator Home and Botto m Navigation

```mermaid
flowchart LR
  opNav[Operator_BottomNav] --> calendar[Calendar Schedule]
  opNav --> home[Home]
  opNav --> assigned[Assigned Machine]
  opNav --> notification["Notification TBD"]
```



---

### Screen name: Driver/Operator Home Dashboard

- Stage: Post-verification operational landing screen; default **Home** bottom-nav tab (FR-DRV-006, FR-DRV-007)
- Applies to roles: Driver/Operator (Under Vendor and Independent — shared shell with mode-specific Home/nav differences; assignment source per FR-DRV-001)
- Purpose: Give operator a daily operations snapshot; **Under Vendor:** list of vendor-assigned upcoming work; **Independent:** accepted upcoming work plus **Booking Orders** intake queue (Accept/Decline, FR-DRV-022)
- Entry:
  - Profile Verification (FR-DRV-005) all required sections **Approved** -> lands on Home tab
  - Post-login return for verified operator -> Home tab
  - Bottom navigation -> Home
- Header and controls:
  - Yellow-to-orange gradient header strip
  - Profile photo (top-left; tap -> **Driver/Operator Profile Menu**, FR-DRV-019)
  - Greeting (for example Good Morning!)
  - Time filter selector dropdown (top-right; for example Monthly) — scopes KPI trends
  - **Design gap — Under Vendor wallet entry missing:** Independent L2B Driver/Operator reaches wallet via **Earning bottom nav tab** (FR-DRV-007), but Under Vendor profile menu currently omits Earning & Incentive row while product still requires FR-DRV-017/018. **Action for UI designer / product:** Add explicit Under Vendor wallet entry (for example Profile Menu row or Home balance strip) — until then Under Vendor FR-DRV-017 entry path remains **incomplete**.
- Key metrics (two side-by-side white cards; each with info (i) icon):
  - **Total Completed Task** — count and hours (for example 1223 (1090 hrs)); period trend below (for example +14% Last Months, green)
  - **Upcoming Booking** — count (for example 0); period trend below (for example -8% Last Months, red)
- Section: Upcoming Order
  - Section header: Upcoming Order
  - **See all** — green link on section header (top-right of section; **required** — vendor parity with Rental Vendor Home Upcoming Booking > See all, FR-VENDOR-008) -> **Driver/Operator Booking Lifecycle** (FR-DRV-009)
  - **Design gap — UI mock missing See all:** Current operator Home design shows Upcoming Order list but **does not include See all** on the section header. Product requires this control so operators can reach Completed / Active / Upcoming lifecycle views. **Action for UI designer:** Add green **See all** link on Upcoming Order section header (same placement and style as rental vendor Home).
  - Vertical scrollable list of committed upcoming order cards (not horizontal scroll; not the Independent Booking Orders intake queue)
  - Per card (fields vary by booking type):
    - Machine/equipment thumbnail
    - Title/spec line (for example Excavators · 10 Tonnes · 14-16 ft; Tipper · 6 wheel; Truck · 6 - 10 FT)
    - Optional **Quick Booking** badge (orange; quick-booking assignments)
    - Model and payment mode line (for example L&T - PC 200 · Online Mode)
    - Date range and duration on scheduled-style cards (for example 10 Jan - 13 Jan 2025 (3 days); or 10 Jan 2025 (8hrs))
    - **Booking for** label with location pin and truncated site address
    - **EST:** estimated distance and travel time (for example EST: 20km, 1hr 12m)
    - Optional amount line on some cards (for example Amount · Online · ₹10,00,000)
    - **View More Details** text action at bottom of card -> **Driver/Operator Booking Lifecycle** Upcoming tab with matching booking expanded (FR-DRV-009)
- Section: **Booking Orders** (**Independent L2B Driver/Operator only** — FR-DRV-022; absent on Under Vendor home)
  - Section header: Booking Orders
  - Vertical list of incoming **Schedule Booking** request cards from L2B (operator not yet committed)
  - Per card: machine thumbnail, spec line, date/duration, location, EST distance/time, amount/payment mode as applicable
  - **Accept** (green) — operator confirms job for self; card removed from queue; booking appears under **Upcoming Booking**
  - **Decline** (red) — opens **Decline Booking** reason dialog (FR-VENDOR-026 pattern); rejection finalizes only after valid reason
  - **No Assign Machine** step — operator accepts for self (contrast rental vendor FR-VENDOR-013)
- Navigation context:
  - Bottom navigation tabs fork by mode (FR-DRV-007):
    - Under Vendor: Calendar, **Home** (active), Assigned, Notification
    - Independent L2B Driver/Operator: Calendar, **Home** (active), Earning, Notification
  - Calendar tab -> **Driver/Operator Schedule** (FR-DRV-008)
  - Under Vendor **Assigned** tab -> **Driver/Operator Assigned Machine** (FR-DRV-016); **not** Booking Lifecycle hub (FR-DRV-009)
  - Independent **Earning** tab -> **Driver/Operator Earning & Incentive** (FR-DRV-017) and **Withdraw Money** (FR-DRV-018)
  - Notification tab shows unread count badge (for example 6)
  - Notification screen spec **TBD**
- Explicit exclusions (to avoid rental-home confusion):
  - Operator Home never uses rental vendor **Fleet** tab
  - **Under Vendor** home has no Current Earning hero and no Booking Orders queue
  - **Independent** home has Earning tab but still does not use rental vendor Fleet module
- Under Vendor vs Independent fork:

  | Aspect                     | Under Vendor                                    | Independent L2B Driver/Operator                 |
  | -------------------------- | ----------------------------------------------- | ----------------------------------------------- |
  | Home UI layout             | Greeting + period filter; KPI (Completed Task, Upcoming Booking); Upcoming Order list | Greeting + period filter; Current Earning hero; KPIs (Completed Task, Incentive, Upcoming Booking, Earning Projected); Upcoming Booking + Booking Orders |
  | Upcoming Order data source | Vendor-assigned committed work (FR-DRV-001)     | **Upcoming Booking:** accepted L2B work; **Booking Orders:** pending L2B requests (FR-DRV-022) |
  | Home action queue          | No Booking Orders queue                         | Booking Orders queue with Accept/Decline (FR-DRV-022) |
  | Bottom nav third tab       | Assigned                                         | Earning                                         |

- User outcomes:
  - Monitor completed task volume and upcoming assignment count at a glance
  - **Under Vendor:** review vendor-assigned upcoming orders on Home preview
  - **Independent:** Accept or Decline incoming Schedule Booking requests from **Booking Orders**; review accepted upcoming work on **Upcoming Booking**
  - Open full Completed / Active / Upcoming lifecycle via **See all**
  - Navigate to Calendar (Schedule), **Assigned Machine** (Under Vendor), Earning (Independent), Profile Menu modules, or Notification tabs
- Open items (TBD):
  - Notification bottom-nav screen spec
  - Card field rules when to show Quick Booking badge vs date range vs amount line
  - Operator wallet entry for Under Vendor (FR-DRV-017) — UI design gap documented above

#### Feature: Independent Operator Booking Intake {#feature-independent-operator-booking-intake}

```mermaid
flowchart TD
  l2bRequest[L2B booking request] -->|Schedule| homeOrders[Home Booking Orders FR-DRV-022]
  l2bRequest -->|Quick| quickTakeover[Quick Booking takeover FR-DRV-023]
  homeOrders -->|Accept| upcoming[Upcoming Booking lifecycle]
  homeOrders -->|Decline| declineDialog[Decline reason FR-VENDOR-026]
  quickTakeover -->|Accept| upcoming
  quickTakeover -->|Decline| declineDialog
```



---

### Screen name: Independent Operator Scheduled Booking Queue (Home > Booking Orders)

- Stage: Operational intake on Independent Home Dashboard (FR-DRV-006, FR-DRV-022)
- Applies to roles: **Independent L2B Driver/Operator only** — not Under Vendor
- Purpose: Let independent operator review and **Accept** or **Decline** non-urgent L2B Schedule Booking requests; operator is **not assigned by vendor or L2B** until Accept
- Entry path: Home tab -> **Booking Orders** section (Independent home layout only)
- Presentation:
  - Section header: Booking Orders
  - Scrollable list of request cards below **Upcoming Booking** section
- Per card:
  - Machine thumbnail and spec line (for example Excavators · 10 Tonnes · 14-16 ft)
  - Date range and duration (for example 10 Jan - 13 Jan 2025 (3 days))
  - **Booking for** location with pin and truncated address
  - **EST:** distance and travel time
  - Amount and payment mode when shown (for example Amount · Online · ₹10,00,000)
- Primary actions:
  - **Accept** (green) — confirms operator for job; **no** Assign Machine bottom sheet
  - **Decline** (red) — opens Decline Booking dialog (FR-VENDOR-026)
- Outcomes:
  - Accept -> request removed from Booking Orders; booking added to **Upcoming Booking** and lifecycle Upcoming tab (FR-DRV-009)
  - Decline -> request rejected with captured reason; card removed from queue

**Distinction — not Rental Vendor Scheduled Booking Queue (FR-VENDOR-015):**


| Aspect        | Independent Operator Booking Orders (FR-DRV-022)     | Rental Vendor Booking Orders (FR-VENDOR-015)      |
| ------------- | -------------------------------------------------- | ------------------------------------------------- |
| Role          | Independent L2B Driver/Operator                    | Rental vendor Company / Individual                |
| Assignee      | Operator accepts **for self**                      | Vendor Accept then Assign Machine + operator      |
| Under Vendor  | **Not shown**                                      | N/A (vendor role)                                 |
| Decline       | Mandatory reason (FR-VENDOR-026 pattern)         | Same FR-VENDOR-026                                |


---

### Screen name: Independent Operator Quick Booking

- Stage: Runtime foreground takeover from any active in-app screen (FR-DRV-023)
- Applies to roles: **Independent L2B Driver/Operator only** — not Under Vendor
- Purpose: Let independent operator immediately evaluate and respond to urgent L2B Quick Booking requests
- Header:
  - Close (X) action — dismiss or defer per policy
  - Title: Quick Booking
- Core details on booking card (shared layout with Rental Vendor Quick Booking where applicable):
  - Requested machine spec line, thumbnail, Quick Booking badge
  - Amount and payment mode
  - Delivery location map preview and address text
  - **View More Details** / **View Less Details** — purpose, soil type, site photos when expanded
- Primary actions:
  - **Decline** (light red) -> Decline Booking dialog (FR-VENDOR-026)
  - **Accept** (light green) — confirms operator for job **directly**; **does not** open Assign Machine bottom sheet (unlike FR-VENDOR-013)
- Outcomes:
  - Accept -> booking added to operator Upcoming/lifecycle; takeover dismisses
  - Decline -> rejection with reason; takeover dismisses

**Distinction — not Rental Vendor Quick Booking (FR-VENDOR-012):**


| Aspect              | Independent Operator Quick Booking (FR-DRV-023) | Rental Vendor Quick Booking (FR-VENDOR-012) |
| ------------------- | --------------------------------------------- | ------------------------------------------- |
| Role                | Independent L2B Driver/Operator                 | Rental vendor Company / Individual          |
| Accept follow-up    | **None** — operator accepts for self          | Assign Machine bottom sheet (FR-VENDOR-013) |
| Under Vendor operator | **Never receives** this flow                | N/A                                         |
| Decline             | FR-VENDOR-026 pattern                         | FR-VENDOR-026                               |


#### Feature: Operator Profile Menu and Shared Modules

```mermaid
flowchart TD
  opProfileMenu[Operator Profile Menu] --> account[Account FR-DRV-020]
  opProfileMenu --> kycView["KYC View TBD"]
  opProfileMenu --> skillsOp["Your Skills TBD"]
  opProfileMenu --> help[Help and Support shared]
  opProfileMenu --> faq[FAQs shared]
  opProfileMenu --> policies[Policies shared]
  opProfileMenu --> terms[Terms shared]
  opProfileMenu --> refer[Refer and Earn shared]
  opProfileMenu --> settings[Settings shared]
  help --> raiseTicket[Raise Ticket]
  help --> ticketHistory[Ticket History]
  help --> liveChat[Live Chat]
```



---

### Screen name: Driver/Operator Profile Menu (Navigation Drawer)

- Stage: Opened from Home dashboard profile photo tap (FR-DRV-006, FR-DRV-019)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Central account and settings hub for operator navigation, support, compliance, and session control — parallel to Rental Vendor Profile Menu (FR-VENDOR-028)
- Entry:
  - Driver/Operator Home Dashboard -> tap profile photo in header
- Presentation:
  - Left overlay navigation drawer; portion of Home remains visible on the right
  - Each menu row shows icon, label, and right chevron indicating navigation to child screen/module
- Identity header:
  - Circular profile photo
  - Operator display name (for example Adesh malegaon)
  - **L2B Id** badge/pill (for example 10298 L2B Id) — platform operator account ID (distinct from vendor **Company Id** badge)
- Menu items (in order, per design):
  - **Account** -> Driver/Operator Account (FR-DRV-020)
  - **KYC** -> Driver/Operator KYC (View) — read-only from submitted FR-DRV-004; parallel Rental Vendor KYC (View) FR-VENDOR-030
  - **Your Skills** -> Driver/Operator Your Skills (**TBD** operational view of FR-DRV-003 onboarding skills; **not** Individual Vendor Your Skills FR-VENDOR-036)
  - **Help** -> Help and Support (FR-VENDOR-027, FR-DRV-021) -> **Raise a Ticket**, **Call Support**, **Live Chat** (Submit Query + Active Session), **Ticket History** — shared rental vendor sub-screens; no operator-specific Help fork
  - **Language** -> Language change (FR-COMMON-001 pattern; in-app vs first-launch behavior TBD)
  - **Refer & Earn** -> Rental Vendor Refer & Earn (FR-VENDOR-033) — shared UI
  - **FAQ** -> Rental Vendor FAQs (FR-VENDOR-031) — shared UI
  - **Terms & Services** -> Rental Vendor Terms & Services (FR-VENDOR-032) — shared UI
  - **Policies** -> Rental Vendor Policies (FR-VENDOR-031) — shared UI
  - **Settings** -> Rental Vendor Settings (FR-VENDOR-031) — shared UI
- Footer action:
  - **Log Out** (bordered button with logout icon) — opens Log Out confirmation dialog; confirmed logout ends session (FR-DRV-019)
- **Design gap — Under Vendor wallet entry missing:** Profile Menu design **does not include Earning & Incentive row** for Under Vendor operator mode. Independent mode uses bottom-nav **Earning** tab (FR-DRV-007). Product still requires FR-DRV-017/018 for both modes, so Under Vendor entry path remains TBD until explicit UI is added.
- User outcomes:
  - Access account, KYC, skills, support, language, growth, legal, and settings from one hub
  - Sign out securely from the app
- **Distinction — Driver/Operator Profile Menu vs Rental Vendor Profile Menu (FR-VENDOR-028):**

  | Aspect        | Driver/Operator (FR-DRV-019)                                          | Rental Vendor (FR-VENDOR-028)          |
  | ------------- | --------------------------------------------------------------------- | -------------------------------------- |
  | ID badge      | **L2B Id**                                                            | **Company Id**                         |
  | Your machines | **Not shown**                                                         | Shown -> Your Fleet                    |
  | Manage team   | **Not shown**                                                         | Shown                                  |
  | Your Skills   | **All operators**                                                     | Individual vendor only                 |
  | Wallet entry  | **Not in sidebar design** — UI gap; vendor uses Earning bottom nav    | Earning bottom nav tab (FR-VENDOR-009) |
  | Shared rows   | Help, Language, Refer & Earn, FAQ, Terms, Policies, Settings, Log Out | Same pattern                           |

- Open items (TBD):
  - Driver/Operator Your Skills operational screen (Profile Menu row destination)
  - Driver/Operator KYC (View) screen body spec
  - In-app Language change behavior

**Driver/Operator Shared Operational Screens (with Rental Vendor)**

- **Shared — identical UI:** FAQs, Policies, Terms & Services, Help and Support (Raise Support Ticket, Ticket History, Live Chat — Submit Query, Live Chat Bot Active Session, Call Support), Refer & Earn — see **Rental Vendor Operational Screens** and **Rental Vendor Shared Operational Screens** (Section 9.3); canonical specs at Rental Vendor FAQs, Policies, Terms & Services, Refer & Earn, and Help and Support (~1980, ~2603); FR-VENDOR-027, FR-VENDOR-031, FR-VENDOR-032, FR-VENDOR-033, FR-DRV-021
- **Entry:** Profile Menu (FR-DRV-019) rows or operational screen **Help** action (Booking Lifecycle, Earning & Incentive, Withdraw Money, etc.)
- **Distinction:** Operator does not duplicate screen specs; reference rental vendor sections only. Tickets, referral codes, and support context scoped to **authenticated operator account** (not a UI fork). Same UI for Under Vendor and Independent operators.

### Screen name: Driver/Operator Account

- Stage: Opened from Profile Menu (Navigation Drawer) -> Account (FR-DRV-020)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Let operator view and update personal profile details and company/contact information per design
- Entry:
  - Driver/Operator Profile Menu -> Account
- Header:
  - Back action (returns to previous screen)
  - Title: **Account**
- Profile photo:
  - Circular profile image (centered at top of content card)
  - Camera/edit icon overlay on bottom-right of photo — change profile picture
- Profile Info section:
  - Section title: Profile Info
  - Section action: **Edit** (green link, top-right of section)
  - Fields displayed:
    - Name (for example Adesh malegaon)
    - Phone number with country code (for example +91 9292929292)
- Company info section:
  - Section title: Company info
  - Section action: **Update** (green link, top-right of section)
  - Fields displayed:
    - Company name (for example Vedapixel Tech Solutions Pvt Ltd)
    - Email (for example [Shruti@vedapixel.com](mailto:Shruti@vedapixel.com))
- Layout/presentation:
  - Single-column card layout on light background
  - Read-only field presentation in rounded bordered inputs unless Edit/Update mode is active
- Under Vendor vs Independent fork:

  | Aspect       | Under Vendor                                        | Independent L2B Driver/Operator              |
  | ------------ | --------------------------------------------------- | -------------------------------------------- |
  | Profile Info | Name, Phone                                         | Name, Phone (same layout)                    |
  | Company info | Likely linked vendor company name/email — rules TBD | Purpose and editable fields TBD (Section 13) |

- User outcomes:
  - Review current profile and company/contact details
  - Update profile photo, name, and phone via Profile Info Edit
  - Update company name or email via Company info Update where policy allows
- Open items (TBD):
  - Company info rules for Independent vs Under Vendor operators
  - Edit/Update sub-flow screens (inline edit vs dedicated form)
  - Profile photo upload constraints (format, size) — align with FR-DRV-002 onboarding policy

#### Feature: Operator Booking Lifecycle

```mermaid
flowchart TD
  homeSeeAll[Home Upcoming Order See all] --> opLifecycle[Booking Lifecycle hub]
  opLifecycle --> activeTab[Active Booking]
  opLifecycle --> upcomingTab[Upcoming Booking]
  opLifecycle --> completedTab[Completed Booking]
  upcomingTab -->|Start Task| startFlow[Start Task flow FR-DRV-010-011]
  activeTab -->|End Task| endFlow[End Task flow FR-DRV-012-013]
  activeTab -->|Pause| pauseFlow[Pause flow FR-DRV-014]
  activeTab -->|Resume| resumeFlow[Resume flow FR-DRV-015]
```



---

### Screen name: Driver/Operator Booking Lifecycle (See All)

- Stage: Operational tracking screen launched from Home > Upcoming Order > **See all** (FR-DRV-009)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI; bookings assigned per FR-DRV-001)
- Purpose: Let operator view all assigned bookings by lifecycle stage — completed history, active in-progress jobs, and upcoming work — and start or manage tasks
- Entry path:
  - **Primary:** Home > Upcoming Order > **See all** (FR-DRV-006)
  - **Secondary:** Home card **View More Details** -> Upcoming tab with matching booking expanded
  - **Not** via Assigned bottom nav tab
- Header:
  - Back action
  - Title by selected tab: **Completed Booking** | **Active Booking** | **Upcoming Booking**
  - **Help** action (top-right) on Upcoming and Active tabs -> Help and Support (FR-VENDOR-027, FR-DRV-021)
- Lifecycle tabs (persistent tab bar below header):
  - **Active** | **Upcoming** | **Completed** — selected tab highlighted (light orange background)
- Tab: **Completed** (Completed Booking title)
  - Scrollable compact card list (white rounded cards)
  - Per card:
    - Machine thumbnail
    - Spec line (for example BullDozer · Dozer · Small; Excavators · 10 Tonnes · 14-16 ft; Tipper · 6 wheel)
    - Booking period — multi-day (for example 10 Jan - 13 Jan 2025 (3 days)) or same-day hours (for example 10 Jan 2025 8:00am - 3:00pm (7hrs))
    - Registration/ID · payment mode (for example KA0989898181 · Online Mode)
    - Optional amount line (for example Amount · Online Mode · ₹2,00,000)
  - Tap card -> Driver/Operator Completed Booking Detail (**TBD**; vendor parallel FR-VENDOR-018)
  - Empty state when no completed jobs
  - Focus: history/review; no Accept/Decline
- Tab: **Upcoming** (Upcoming Booking title)
  - Scrollable list of upcoming assigned bookings
  - **Collapsed card:** thumbnail, spec line, date range, registration/ID · Online Mode; optional **Quick Booking** badge and model line (for example L&T - PC 200)
  - **Expanded card** (inline expand or View More Details from Home):
    - Embedded map preview with location pin
    - **Get Direction** floating action on map
    - **Pick-up from** — red circle icon + full address
    - **Deliver to** — green circle icon + full address
    - **Start Task** — full-width primary green button -> **Start the Task** flow (FR-DRV-010 odometer photo + manual reading, then FR-DRV-011 customer start OTP + success dialog); booking becomes active only after full flow completes
    - **View Less Details** toggle to collapse expanded section
    - Optional expanded fields: **What is the Purpose?** (for example Dozing), **Type of Soil** (for example Dry Soil), **Site Photos** — horizontal thumbnail row
  - Empty state when no upcoming assignments
- Tab: **Active** (Active Booking title)
  - Scrollable list of active and paused in-progress bookings assigned to this operator
  - Entry: booking appears here after successful **Start Task** flow (FR-DRV-010 + FR-DRV-011, including Start Task Success dialog **Ok**); also reachable via Home See all -> **Active** tab
  - **Per card — in progress** (for example Tipper · 6 wheel):
    - Machine thumbnail and spec line
    - Booking date range and duration (for example 10 Jan - 13 Jan 2025 (3 days))
    - Extended time note when applicable (for example Extended time till 20 Jan)
    - Assigned machine registration (for example KA03B3B3B181) and payment/online mode (for example **Online Mode**, **COD (Not paid)**)
    - **Pause** action (red, top-right on card) -> **Pause the Task** flow (FR-DRV-014: odometer photo + manual reading + pause reason); booking enters paused sub-state only after full pause flow; when paused, card shows **Resume** (green, play icon) instead of Pause
    - Embedded map preview with location pin
    - **Get Direction** action on map
    - **Pick-up from** — red circle icon + full address
    - **Deliver to** — green circle icon + full address
    - **End Task** — full-width primary action (light pink background, red label) -> **End the Task** flow (FR-DRV-012 odometer photo + manual reading, then FR-DRV-013 customer end OTP + success dialog); booking completes only after full end flow
    - **View Less Details** toggle when expanded; expanded section includes:
      - **What is the Purpose?** (for example Dozing)
      - **Type of Soil** (for example Dry Soil)
      - **Site Photos** — horizontal thumbnail row
      - **Odometer Photos** — horizontal thumbnail row of captured readings + **View Logs** link (opens or scrolls to Odometer Logs section)
  - **Per card — paused** (for example Excavator): same fields; **Resume** (green, play icon) -> **Resume the Task** flow (FR-DRV-015: odometer photo + manual reading, no reason/OTP) shown instead of Pause until operator resumes work
  - **Odometer Logs** section (on expanded card or dedicated log view via **View Logs**):
    - Section header: Odometer Logs
    - **Download Logs** action (green link)
    - Log entries grouped by date (for example 16 Dec); per entry: thumbnail (odometer photo), event label, reading value, optional reason on Pause
    - Event types: **Start Reading** (FR-DRV-011 — photo + manual from FR-DRV-010); **Pause** (time, for example 08:30am) — reading + *Reason: Lunch Break (default)* or *Reason: Day Ended* / Break Down / Other with Please Specify text (FR-DRV-014); **Resume** (time, for example 16:30pm) — reading (FR-DRV-015); **End Reading** (FR-DRV-013 — photo + manual from FR-DRV-012)
    - Vendor parallel: rental vendor views same log evidence on Active Booking (FR-VENDOR-016); operator captures at start, pause, resume, and end
  - Empty state when no active jobs
  - Open items: extension request dialog visibility for operator; dispute handling

**Distinction — Driver/Operator Active Booking vs Rental Vendor Active Booking (FR-VENDOR-016):**


| Aspect           | Driver/Operator (Active tab)                       | Rental Vendor Active Booking                                            |
| ---------------- | -------------------------------------------------- | ----------------------------------------------------------------------- |
| Role             | Operator executes assigned job                     | Vendor monitors fleet job                                               |
| End Task         | Opens FR-DRV-012/013 (odometer + customer end OTP) | Monitors operator completion; End Task on vendor view per vendor policy |
| Pause            | Opens FR-DRV-014 (odometer + manual + reason)      | Monitors; sees Pause log when operator pauses                           |
| Resume           | Opens FR-DRV-015 (odometer + manual)               | Monitors; sees Resume log when operator resumes                         |
| Payment examples | COD (Not paid), Online Mode                        | Online Mode, amount context on vendor views                             |


#### Feature: Operator Start Task

```mermaid
flowchart TD
  upcomingStart[Upcoming Start Task] --> odometerPhoto[StartTask Odometer Photo]
  odometerPhoto --> manualReading[StartTask Manual Reading]
  manualReading --> startOtp[Enter Start OTP from customer]
  startOtp -->|valid| success[Start Task Success]
  success --> activeTab[Active Booking tab]
  startOtp -->|invalid| startOtp
```



---

### Screen name: Driver/Operator Start the Task (Odometer Photo Capture)

- Stage: Sub-flow from Upcoming tab **Start Task** on Booking Lifecycle (FR-DRV-009, FR-DRV-010)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Capture odometer photo evidence before operator starts assigned work
- Entry path: Booking Lifecycle -> Upcoming tab -> expanded card -> **Start Task**
- Presentation: Full-screen camera overlay (dark background)
- Header:
  - Title: **Start the Task**
  - Instruction: Take a photo of the odometer reading before starting.
  - Close (X) — top-right; exits flow without starting task; booking remains Upcoming
- Camera:
  - Live viewfinder with dashed-circle overlay guiding odometer framing
  - Shutter control — capture photo
- Post-capture controls:
  - Retake (X) — discard capture and return to live camera
  - Confirm (checkmark) — accept photo; proceeds to manual reading step
- Output/state change:
  - Confirmed photo attached to pending start-task odometer record
  - Does **not** activate booking until full start flow completes (manual reading -> customer OTP FR-DRV-011)

### Screen name: Driver/Operator Start Task — Manual Reading (Bottom Sheet)

- Stage: Step after odometer photo confirm in Start Task flow (FR-DRV-010)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Collect manual odometer reading to pair with captured photo before task activation
- Presentation: Bottom sheet modal over odometer capture screen
- Content:
  - Instruction: Please provide manual reading.
  - **Give Reading** — text input field (required)
- Actions:
  - **Continue** — primary full-width orange button; enabled when valid reading entered
- Validation:
  - Continue disabled until **Give Reading** has valid value per policy
- Output/state change:
  - Manual reading stored with pending start-task odometer record
  - **Continue** -> **Driver/Operator Enter Start OTP** modal (FR-DRV-011)
  - Does **not** activate booking until customer OTP verified and success dialog acknowledged

### Screen name: Driver/Operator Enter Start OTP (Modal)

- Stage: Step after manual reading **Continue** in Start Task flow (FR-DRV-010, FR-DRV-011)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Verify customer start OTP before operator activates assigned work; OTP issued to customer on customer app for this booking
- Presentation: Center modal over odometer capture screen (camera context visible behind)
- Content:
  - Title: **Enter start OTP**
  - Instruction: Enter the OTP you received from your Client.
  - **OTP entry** — 4 single-digit fields (one box per digit; pattern similar to common Verify OTP UI)
- Actions:
  - **Start Task** — primary full-width yellow button; enabled when all 4 digits entered; submits OTP for backend verification against booking/customer
- Validation:
  - Invalid or expired OTP blocks activation; show corrective feedback; booking remains Upcoming
  - Operator must obtain OTP from customer on-site (customer received via customer app)
- Output/state change:
  - Valid OTP -> **Driver/Operator Start Task Success** dialog
  - Invalid OTP -> remain on modal for retry per policy

### Screen name: Driver/Operator Start Task Success (Dialog)

- Stage: After valid customer start OTP verification (FR-DRV-011)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Confirm task start and remind operator to pause and log progress during breaks
- Presentation: Center dialog; Active Booking context visible blurred behind
- Content:
  - Icon: green play/success indicator
  - Title: **Great Let's start the task**
  - Body: As we starting this project, please ensure that before you take a break, log your progress and pause the task.
- Actions:
  - **Ok** — primary full-width yellow button
- Output/state change:
  - **Start Reading** odometer log entry persisted (photo + manual reading from FR-DRV-010; timestamp at OTP verify success)
  - Booking transitions to **Active**; operator on **Active Booking** (Active tab)
  - Task in progress; operator may **Pause** (FR-DRV-014), **Resume** (FR-DRV-015), **End Task** (FR-DRV-012 + FR-DRV-013) per Active Booking spec

#### Feature: Operator End Task

```mermaid
flowchart TD
  activeEnd[Active End Task] --> endPhoto[EndTask Odometer Photo]
  endPhoto --> endManual[EndTask Manual Reading]
  endManual --> endOtp[Enter End OTP from customer]
  endOtp -->|valid| endSuccess[End Task Success]
  endSuccess --> completedTab[Completed Booking tab]
  endOtp -->|invalid| endOtp
```



---

### Screen name: Driver/Operator End the Task (Odometer Photo Capture)

- Stage: Sub-flow from Active tab **End Task** on Booking Lifecycle (FR-DRV-009, FR-DRV-012)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Capture end odometer photo evidence before operator completes assigned work
- Entry path: Booking Lifecycle -> Active tab -> expanded card -> **End Task**
- Presentation: Full-screen camera overlay (dark background)
- Header:
  - Title: **End the Task**
  - Instruction: Take a photo of the odometer reading before ending.
  - Close (X) — top-right; exits flow without completing task; booking remains Active
- Camera:
  - Live viewfinder with dashed-circle overlay guiding odometer framing
  - Shutter control — capture photo
- Post-capture controls:
  - Viewfinder overlay changes from dashed circle to **solid blue circle** on captured frame (design confirmation state)
  - Retake (X) — grey circular control, bottom-left; discard capture and return to live camera
  - Confirm (checkmark) — grey circular control, bottom-right; accept photo; proceeds to manual reading step
  - Shutter control remains visible at bottom center during review
- Output/state change:
  - Confirmed photo attached to pending end-task odometer record
  - Does **not** complete booking until full end flow completes (manual reading -> customer end OTP FR-DRV-013)

### Screen name: Driver/Operator End Task — Manual Reading (Bottom Sheet)

- Stage: Step after end odometer photo confirm in End Task flow (FR-DRV-012)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Collect manual end odometer reading to pair with captured photo before task completion
- Presentation: Bottom sheet modal over odometer capture screen
- Content:
  - Instruction: Please provide manual reading.
  - **Give Reading** — text input field (required)
- Actions:
  - **Continue** — primary full-width orange button; enabled when valid reading entered
- Validation:
  - Continue disabled until **Give Reading** has valid value per policy
- Output/state change:
  - Manual reading stored with pending end-task odometer record
  - **Continue** -> **Driver/Operator Enter End OTP** modal (FR-DRV-013)
  - Does **not** complete booking until customer end OTP verified and success dialog acknowledged

### Screen name: Driver/Operator Enter End OTP (Modal)

- Stage: Step after manual reading **Continue** in End Task flow (FR-DRV-012, FR-DRV-013)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Verify customer end OTP before operator completes assigned work; end OTP issued to customer on customer app for this booking
- Presentation: Center modal over dimmed/blurred background (camera context obscured)
- Content:
  - Title: **Enter end OTP**
  - Instruction: Enter the OTP you received from your Client.
  - **OTP entry** — 4 single-digit fields (one box per digit; example 9-8-5-2)
- Actions:
  - **End Task** — primary full-width **orange** button; enabled when all 4 digits entered; submits end OTP for backend verification against booking/customer
- Validation:
  - Invalid or expired OTP blocks completion; show corrective feedback; booking remains Active
  - Operator must obtain end OTP from customer on-site (customer received via customer app)
- Output/state change:
  - Valid OTP -> **Driver/Operator End Task Success** dialog
  - Invalid OTP -> remain on modal for retry per policy

### Screen name: Driver/Operator End Task Success (Dialog)

- Stage: After valid customer end OTP verification (FR-DRV-013)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Confirm task completion and transition operator to completed booking history
- Presentation: Center dialog; Completed Booking context visible blurred behind
- Content:
  - Icon: green success indicator
  - Title: **Great! You have completed the task**
  - Body: Thank you for completing this assignment. The booking has been closed successfully.
- Actions:
  - **Ok** — primary full-width orange button
- Output/state change:
  - **End Reading** odometer log entry persisted (photo + manual reading from FR-DRV-012; timestamp at end OTP verify success)
  - Booking transitions to **Completed**; operator on **Completed Booking** (Completed tab)
  - Booking removed from Active list; appears on Completed tab per FR-DRV-009

#### Feature: Operator Pause and Resume

```mermaid
flowchart TD
  activePause[Active Pause Task] --> pausePhoto[Pause Odometer Photo]
  pausePhoto --> pauseManual[Pause Manual Reading]
  pauseManual --> pauseReason[Reason why pause modal]
  pauseReason --> pausedState[Booking paused]
  pausedState -->|Resume| resumePhoto[Resume Odometer Photo]
  resumePhoto --> resumeManual[Resume Manual Reading]
  resumeManual --> activeAgain[Active again]
```



---

### Screen name: Driver/Operator Pause the Task (Odometer Photo Capture)

- Stage: Sub-flow from Active tab **Pause** on Booking Lifecycle (FR-DRV-009, FR-DRV-014)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Capture odometer photo evidence before operator pauses assigned work
- Entry path: Booking Lifecycle -> Active tab -> in-progress card -> **Pause**
- Presentation: Full-screen camera overlay (dark background)
- Header:
  - Title: **Pause the Task**
  - Instruction: Take a photo of the odometer reading before pause.
  - Close (X) — top-right; exits flow without pausing; booking remains in-progress
- Camera:
  - Live viewfinder with dashed-circle overlay guiding odometer framing
  - Shutter control — capture photo
- Post-capture controls:
  - Retake (X) — grey circular control, bottom-left; discard capture and return to live camera
  - Confirm (checkmark) — grey circular control, bottom-right; accept photo; proceeds to manual reading step
  - Shutter control remains visible at bottom center during review
- Output/state change:
  - Confirmed photo attached to pending pause-task odometer record
  - Does **not** pause task until full pause flow completes (manual reading -> reason FR-DRV-014)

### Screen name: Driver/Operator Pause Task — Manual Reading (Bottom Sheet)

- Stage: Step after odometer photo confirm in Pause Task flow (FR-DRV-014)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Collect manual odometer reading to pair with captured photo before pause reason step
- Presentation: Bottom sheet modal over odometer capture screen
- Content:
  - Instruction: Please provide manual reading.
  - **Give Reading** — text input field (required)
- Actions:
  - **Continue** — primary full-width orange button; enabled when valid reading entered
- Validation:
  - Continue disabled until **Give Reading** has valid value per policy
- Output/state change:
  - Manual reading stored with pending pause-task odometer record
  - **Continue** -> **Driver/Operator Reason why pause** modal (FR-DRV-014)
  - Does **not** pause task until reason confirmed and **Pause now** tapped

### Screen name: Driver/Operator Reason why pause (Modal)

- Stage: Step after manual reading **Continue** in Pause Task flow (FR-DRV-014)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Capture operator-selected pause reason before task enters paused sub-state
- Presentation: Center modal over dimmed/blurred background (camera context obscured)
- Content:
  - Title: **Reason why pause**
  - Instruction: Please specify the reason to pause.
  - **Reason dropdown** — selectable options:
    - **Lunch Break (default)** — pre-selected default
    - **Break Down**
    - **Shift Ended**
    - **Other**
  - **Please Specify** — text input field; shown and required when **Break Down** or **Other** selected; hidden for Lunch Break (default) and Shift Ended
- Actions:
  - **Pause now** — primary full-width yellow button; enabled when reason valid (dropdown selected; Please Specify filled when required)
- Validation:
  - Break Down / Other without Please Specify keeps Pause now disabled
  - Cancel/close keeps task in-progress (not paused)
- Output/state change:
  - **Pause now** success -> **Pause** odometer log entry persisted (photo + manual reading from FR-DRV-014; timestamp + reason label, for example *Reason: Lunch Break (default)* or custom Please Specify text for Break Down/Other)
  - Booking remains on **Active** tab; card shows **Resume** instead of **Pause**
  - Task in paused sub-state until operator taps **Resume** (FR-DRV-015)

### Screen name: Driver/Operator Resume the Task (Odometer Photo Capture)

- Stage: Sub-flow from Active tab **Resume** on Booking Lifecycle (FR-DRV-009, FR-DRV-015)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Capture odometer photo evidence before operator resumes paused assigned work
- Entry path: Booking Lifecycle -> Active tab -> paused card -> **Resume**
- Presentation: Full-screen camera overlay (dark background)
- Header:
  - Title: **Resume the Task**
  - Instruction: Take a photo of the odometer reading before resuming.
  - Close (X) — top-right; exits flow without resuming; booking remains paused
- Camera:
  - Live viewfinder with dashed-circle overlay guiding odometer framing
  - Shutter control — capture photo
- Post-capture controls:
  - Retake (X) — grey circular control, bottom-left; discard capture and return to live camera
  - Confirm (checkmark) — grey circular control, bottom-right; accept photo; proceeds to manual reading step
  - Shutter control remains visible at bottom center during review
- Output/state change:
  - Confirmed photo attached to pending resume-task odometer record
  - Does **not** resume task until manual reading **Continue** completes (no reason or OTP step)

### Screen name: Driver/Operator Resume Task — Manual Reading (Bottom Sheet)

- Stage: Step after odometer photo confirm in Resume Task flow (FR-DRV-015)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Collect manual odometer reading to pair with captured photo before task returns to in-progress
- Presentation: Bottom sheet modal over odometer capture screen
- Content:
  - Instruction: Please provide manual reading.
  - **Give Reading** — text input field (required)
- Actions:
  - **Continue** — primary full-width orange button; enabled when valid reading entered
- Validation:
  - Continue disabled until **Give Reading** has valid value per policy
- Output/state change:
  - Manual reading stored with pending resume-task odometer record
  - **Continue** completes resume flow (no additional modal)
  - **Resume** odometer log entry persisted (photo + manual reading; timestamp at Continue success)
  - Booking remains on **Active** tab; card shows **Pause** instead of **Resume**
  - Task returns to in-progress sub-state

**Distinction — Schedule timeline Start Task vs Upcoming Start Task button:**

- **Upcoming tab Start Task** — tappable button; opens FR-DRV-010 + FR-DRV-011 start flow; only path to activate task
- **Schedule daily timeline Start Task** — **status label only** (for example green text at scheduled time); **not** a button; does not open start flow; actual start via Upcoming **Start Task** only (product review pending — Section 13)
- Under Vendor vs Independent fork:

  | Aspect           | Under Vendor                                             | Independent L2B Driver/Operator |
  | ---------------- | -------------------------------------------------------- | ------------------------------- |
  | Lifecycle UI     | Same                                                     | Same                            |
  | Bookings shown   | Vendor-assigned committed work                   | Accepted L2B work on lifecycle; intake on Home only |
  | Accept/Decline   | No (vendor assigns)                              | **Home Booking Orders** + **Quick Booking** only (FR-DRV-022/023); **not** on lifecycle hub |
  | Start Task flow  | Same FR-DRV-010 odometer + FR-DRV-011 customer start OTP | Same                            |
  | Pause Task flow  | Same FR-DRV-014 odometer + manual + reason               | Same                            |
  | Resume Task flow | Same FR-DRV-015 odometer + manual                        | Same                            |
  | End Task flow    | Same FR-DRV-012 odometer + FR-DRV-013 customer end OTP   | Same                            |

- User outcomes:
  - Browse completed job history
  - Review and start upcoming assigned tasks
  - Monitor and control active jobs (pause/resume with odometer evidence, end with odometer + customer OTP)
- Open items (TBD):
  - Driver/Operator Completed Booking Detail screen (tap from Completed list)
  - Schedule timeline job card deep link to lifecycle detail
  - Extension request dialog on operator Active view

**Distinction — not Rental Vendor Upcoming Booking See All (FR-VENDOR-016):**


| Aspect           | Driver/Operator Booking Lifecycle (FR-DRV-009)                                    | Rental Vendor See All (FR-VENDOR-016)                          |
| ---------------- | --------------------------------------------------------------------------------- | -------------------------------------------------------------- |
| Role             | Driver/Operator (assignee)                                                        | Vendor (fleet/booking manager)                                 |
| Entry            | Home > Upcoming Order > **See all**                                               | Home > Upcoming Booking > See all                              |
| Bottom nav       | Accessed from Home **See all** only (not via Assigned/Earning tabs)              | N/A (vendor uses Earning/Fleet nav)                            |
| Upcoming actions | **Start Task** -> FR-DRV-010 odometer + FR-DRV-011 customer start OTP             | Review/accept context elsewhere                                |
| Active actions   | **Pause** -> FR-DRV-014; **Resume** -> FR-DRV-015; **End Task** -> FR-DRV-012/013 | Monitor Pause/Resume logs; End Task / Resume per vendor policy |
| Accept/Decline   | **Independent only:** Home Booking Orders + Quick Booking (FR-DRV-022/023); **not** on lifecycle | Vendor accepts/declines from Home + Quick Booking flows        |
| Active view      | Operator executes task                                                            | Vendor monitors operator task                                  |


**Driver/Operator operational app shell (bottom navigation) — FR-DRV-007:**

- Scope: Post-verification operator app; distinct from rental vendor FR-VENDOR-009 (Calendar, Home, Earning, Fleet)
- Tabs by mode:
  - **Under Vendor:** Calendar, Home, Assigned, Notification
  - **Independent L2B Driver/Operator:** Calendar, Home, Earning, Notification
- Destination mapping:
  - **Calendar** -> **Driver/Operator Schedule** (FR-DRV-008)
  - **Home** -> Driver/Operator Home Dashboard (FR-DRV-006); default landing tab
  - **Assigned** (Under Vendor) -> **Driver/Operator Assigned Machine** (FR-DRV-016)
  - **Earning** (Independent) -> **Driver/Operator Earning & Incentive** (FR-DRV-017) / **Withdraw Money** (FR-DRV-018)
  - **Notification** -> notification center; unread badge on tab icon (**TBD** screen content)
- Behavior: Mode-appropriate four tabs always visible; Home active after verification; Booking Lifecycle hub (FR-DRV-009) still opens from Home **See all** only

#### Feature: Operator Assigned Machine

```mermaid
flowchart TD
  assignedTab[Assigned bottom nav] --> machineList[Assigned Machine list]
  machineList --> readOnlyCards[Read-only machine cards]
```



---

### Screen name: Driver/Operator Assigned Machine

- Stage: Operational module via bottom navigation -> Assigned (Under Vendor mode; FR-DRV-007, FR-DRV-016)
- Applies to roles: Driver/Operator (Under Vendor)
- Purpose: Let operator view read-only list of fleet machines currently assigned to them (operator slot on linked vendor fleet)
- Entry:
  - Bottom navigation -> **Assigned**
  - Back action returns to prior screen/tab context
- Header:
  - Back action (top-left)
  - Title: **Assigned Machine**
- Machine list:
  - Scrollable vertical list of white rounded cards on light background
  - One card per machine assignment to this operator
  - Read-only — operator cannot edit assignments here (vendor edits via Rental Vendor Fleet / Manage Team, FR-VENDOR-021, FR-VENDOR-034)
- Per-card fields (from design):
  - **Top row:** contact/ID line (for example **9898998900**, bold left); green priority label **(Primary)**, **(Secondary)**, or **(Tertiary)** when assignment uses Company excavator slot model; machine type (for example **Excavator**, bold right)
  - **Capacity** — label left, value right (for example 10 Tones, 20 Tones, 40 Tones)
  - **DL No** — label left, value right (for example 0420110145678); operator DL associated with this machine assignment
- Under Vendor behavior:
  - Entry path: Bottom-nav **Assigned**
  - Data source: Machines where linked vendor assigned this operator on Fleet/Manage Team (FR-VENDOR-021, FR-VENDOR-034)
  - Priority labels: **(Primary)/(Secondary)/(Tertiary)** on Company excavator multi-slot assignments

- User outcomes:
  - See which machines they are currently assigned to operate
  - Confirm capacity and DL context per assignment
  - Distinguish primary vs secondary vs tertiary excavator slots when applicable
- Open items (TBD):
  - Tap card behavior (detail screen vs read-only list only)
  - Pull-to-refresh vs auto-sync when vendor changes assignment
  - Independent L2B machine assignment priority label rules when not Company excavator model

**Distinction — not Booking Lifecycle (FR-DRV-009) or Rental Vendor Fleet (FR-VENDOR-021):**


| Aspect  | Driver/Operator Assigned Machine (FR-DRV-016) | Booking Lifecycle See All (FR-DRV-009) | Rental Vendor Your Fleet               |
| ------- | --------------------------------------------- | -------------------------------------- | -------------------------------------- |
| Role    | Operator (assignee) views own assignments     | Operator views booking jobs            | Vendor manages entire fleet            |
| Entry   | Bottom nav **Assigned**                       | Home Upcoming Order **See all**        | Vendor bottom nav Fleet / Profile Menu |
| Content | Machines assigned to operator                 | Bookings (Active/Upcoming/Completed)   | All vendor machines + edit             |


#### Feature: Operator Wallet

```mermaid
flowchart TD
  earningEntry["Earning entry UI gap"] --> earningHub[Earning and Incentive]
  earningHub --> withdraw[Withdraw Money only]
  vendorTransfer[Vendor Transfer Money inbound] --> earningHub
  withdraw --> bankPayout[Bank payout from KYC]
```



---

### Screen name: Driver/Operator Earning & Incentive

- Stage: Operator wallet and earnings hub; entry **incomplete** — **UI design gap** (no Earning bottom nav; Profile Menu design omits wallet row; see Home Dashboard and Profile Menu specs + Section 13)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Let operator monitor wallet balance, incentives, work performance stats, and withdrawal history; initiate wallet payout via **Withdraw only**
- Entry path:
  - **Incomplete / TBD** until UI design gap resolved — do not invent Profile Menu row not in current design
  - **Not** via bottom navigation (unlike rental vendor Earning tab, FR-VENDOR-009)
  - Back action returns to prior screen
- Header:
  - Back action (top-left)
  - Title: **Earning & Incentive**
  - **Help** action (top-right) -> Help and Support (FR-VENDOR-027, FR-DRV-021)
- Top summary (orange gradient cards):
  - **Wallet Balance** — large card with wallet icon and amount (for example ₹ 6,00,000)
  - **Incentive** — inset card with amount (for example ₹ 1,000)
- Incentive progress section:
  - Campaign headline (for example Grab ₹100 extra! Just finish 10 orders.)
  - Supporting copy (for example Don't just earn—earn extra. Grab a ₹100 bonus today!)
  - Progress bar with count (for example 9/10) and percentage (for example 48%)
- Wallet quick actions:
  - **Withdraw** — single square action button with wallet/mobile icon -> **Driver/Operator Withdraw Money** (FR-DRV-018)
  - **No Add Money** — not shown for operator role (vendor-only FR-VENDOR-022)
  - **No Transfer** — not shown for operator role (vendor-only FR-VENDOR-024; operators receive vendor transfers inbound only)
- Performance stats (two side-by-side cards):
  - **Order** — count and hours (for example 1223 (1090 hrs)); period trend (for example +14% Last Months, green)
  - **Sale** — amount (for example ₹ 1,00,000); period trend (for example -12% Last Months, red)
- **How to Earn Incentive?** section:
  - Numbered/icon steps explaining incentive earning (for example share invite code, pair profile, work as team — copy per campaign)
- **Recent Withdrawals** section:
  - Section header with green **See all** link
  - Scrollable list preview: bank name (for example HDFC Bank), date/time (for example 10 nov 25, 12:30 PM), amount (for example ₹ 1,200); credit/debit direction icon (green plus / orange minus per design)
- Under Vendor vs Independent fork:

  | Aspect                 | Under Vendor                                                                 | Independent L2B Driver/Operator             |
  | ---------------------- | ---------------------------------------------------------------------------- | ------------------------------------------- |
  | Earning & Incentive UI | Same                                                                         | Same                                        |
  | Wallet actions         | Withdraw only                                                                | Withdraw only                               |
  | Inbound funds          | May include vendor **Transfer Money** (FR-VENDOR-024) to affiliated operator | L2B payout/assignment model per FR-BOOK-001 |

- User outcomes:
  - Monitor wallet and incentive earnings
  - Withdraw earned balance to bank
  - Review order/sale performance and withdrawal history
- Open items (TBD):
  - **Entry path incomplete** — UI design gap (Profile Menu / Home); see Section 13
  - Full withdrawal history screen (See all destination)
  - Incentive campaign rules and eligibility backend

### Screen name: Driver/Operator Withdraw Money

- Stage: Opened from Earning & Incentive -> **Withdraw** action (FR-DRV-017, FR-DRV-018)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI)
- Purpose: Let operator withdraw funds from L2B wallet to payout destination (bank from FR-DRV-004 KYC)
- Entry path: Driver/Operator Earning & Incentive -> **Withdraw**
- Header:
  - Back action
  - Title: **Withdraw Money**
  - **Help** action -> Help and Support (FR-VENDOR-027, FR-DRV-021)
- Context text:
  - L2B wallet can be used for all your orders and operators salaries.
- Inputs/actions:
  - **Enter Amount (in ₹)** — text input field
  - Quick amount chips — for example ₹500, ₹1000, ₹2000, ₹5000
  - **Note** — information/bullet section (policy copy per design)
  - Primary CTA: **Withdraw Money** (full-width)
- **Recent Withdrawals** section (below form):
  - Same list pattern as Earning & Incentive preview (bank, date/time, amount, direction icon)
- Validation:
  - Valid positive amount required before submission
  - Amount must not exceed available wallet balance
- Output/state change:
  - Successful withdrawal decreases wallet balance and reflects in Recent Withdrawals
  - Failed withdrawal keeps prior balance unchanged

**Distinction — Driver/Operator Earning & Incentive (FR-DRV-017) vs Rental Vendor Earning & Incentive (FR-VENDOR-020):**


| Aspect                | Driver/Operator (FR-DRV-017)                   | Rental Vendor (FR-VENDOR-020)                    |
| --------------------- | ---------------------------------------------- | ------------------------------------------------ |
| Role                  | Driver/Operator (assignee)                     | Vendor (fleet/booking manager)                   |
| Bottom nav entry      | Under Vendor: no Earning tab; Independent: **Earning** tab (FR-DRV-007) | **Earning** tab (FR-VENDOR-009)                  |
| Wallet actions        | **Withdraw only**                              | Withdraw, Transfer, Add Money                    |
| Transfer              | **Not available** — operator cannot pay others | Transfer to affiliated operators (FR-VENDOR-024) |
| Add Money             | **Not available**                              | Wallet top-up (FR-VENDOR-022)                    |
| Recent activity label | **Recent Withdrawals**                         | Recent transactions (broader)                    |
| Stats labels          | Order (count + hrs), Sale                      | Order, Sale (vendor business view)               |


### Screen name: Driver/Operator Schedule

- Stage: Operational module via bottom navigation -> Calendar (FR-DRV-007, FR-DRV-008)
- Applies to roles: Driver/Operator (Under Vendor and Independent — same UI; jobs assigned per FR-DRV-001)
- Purpose: Let operator see which days have scheduled jobs, how many jobs per day, and open a selected day to review job details on a timeline
- Entry:
  - Bottom navigation -> Calendar
  - Back action returns to prior screen/tab context
- Header:
  - Back action (top-left)
  - Title: **Schedule**
  - Year selector (top-right; for example 2026)
- Calendar section:
  - Month navigation: previous/next month controls (for example < January >)
  - Weekday row: S M T W T F S
  - Date grid for current month
  - **Date selection:** tap a date to select it; selected date highlighted (for example white rounded-square background)
  - **Job count and status on calendar:** dates with assigned jobs show colored horizontal bars under the date number:
    - Each bar represents a job on that date (density/count visualization; overflow handling per policy, aligned with rental vendor FR-VENDOR-011 pattern)
    - **Green** bar — started / in-progress work (as seen in schedule timeline labels)
    - **Orange** bar — upcoming / scheduled job on that date
    - Multiple bars on one date = multiple jobs that day (for example one green + three orange on a busy day)
  - Operator can scan the month to see **which days have work** and **approximate job count** before opening a day
- Daily jobs section (below calendar; updates when date selected):
  - Date header: selected date and weekday (for example 1 January, Monday)
  - Vertical **timeline** on the left connecting job entries
  - Per job card on timeline:
    - Time and/or **status label** on timeline node (for example 1:00 am with **Start Task** in green — **display-only**, not tappable; or **Active** for in-progress job)
    - Equipment thumbnail
    - Title/spec (for example BullDozer · Dozer · Small; Tipper · 6 wheel)
    - Booking period (for example 10 Jan - 13 Jan 2025 (3 days))
    - Location pin and full site address
  - Empty state when selected date has no assigned jobs
- Under Vendor vs Independent fork:

  | Aspect      | Under Vendor                           | Independent L2B Driver/Operator        |
  | ----------- | -------------------------------------- | -------------------------------------- |
  | Schedule UI | Same                                   | Same                                   |
  | Jobs shown  | Assigned by linked vendor (FR-DRV-001) | Assigned directly by L2B (FR-BOOK-001) |

- User outcomes:
  - See monthly overview of scheduled work and per-day job counts
  - Tap any date to view that day's job list and statuses
  - Plan day around scheduled **Start Task** labels and **Active** jobs and locations; activate tasks only via Upcoming **Start Task** button (FR-DRV-010 + FR-DRV-011)
- Open items (TBD):
  - Whether any third color state (for example completed/exception) exists for operator calendar beyond green/orange
  - Maximum visible bars per date and overflow indicator (3-dot) confirmation for operator
  - Tap job card -> order detail screen (link to View More Details / operator booking detail TBD)
  - Whether Schedule back returns to Home or previous tab only
  - Confirm **Start Task** timeline label semantics (status-only vs future interaction — Section 13)

**Distinction — not Company Vendor Calendar (FR-VENDOR-010, FR-VENDOR-011):**


| Aspect         | Driver/Operator Schedule (FR-DRV-008)           | Rental Vendor Calendar (FR-VENDOR-010) |
| -------------- | ----------------------------------------------- | -------------------------------------- |
| Role           | Driver/Operator                                 | Vendor Company (Individual TBD)        |
| Data scope     | Jobs **assigned to this operator**              | **Accepted** vendor bookings           |
| Upcoming color | Orange bars (design)                            | Yellow = upcoming                      |
| Daily list     | Timeline with Start Task / Active status labels | Date-wise schedule list                |
| Entry          | Bottom nav Calendar                             | Bottom nav Calendar                    |


**Distinction — not Rental Vendor Home Dashboard (FR-VENDOR-008):**


| Aspect                   | Driver/Operator Home (FR-DRV-006)                                                                                                    | Rental Vendor Home (FR-VENDOR-008)                             |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------- |
| Role                     | Driver/Operator                                                                                                                      | Vendor Company / Individual                                    |
| Mode fork                | **Under Vendor** vs **Independent** — see fork table on Home Dashboard spec                                                          | Company / Individual vendor deltas on shared shell             |
| Header notification bell | No (notifications via bottom tab)                                                                                                    | Yes (bell with badge on header)                                |
| Earnings hero            | **Independent only:** Current Earning hero                                                                                           | Yes (Current Earning strip)                                    |
| KPI count                | Under Vendor: 2 cards; Independent: 4 cards                                                                                        | 4 cards (+ Active Fleet, Earning Projected)                    |
| Work lists               | **Upcoming Order/Booking** (committed work); **Independent only:** **Booking Orders** Accept/Decline (FR-DRV-022)                  | Upcoming Booking + **Booking Orders** Accept/Decline          |
| Quick Booking            | **Independent only:** full-screen takeover (FR-DRV-023); Under Vendor: **no**                                                      | Yes (FR-VENDOR-012)                                            |
| Bottom nav               | Under Vendor: Calendar, Home, Assigned, Notification; Independent: Calendar, Home, Earning, Notification                           | Calendar, Home, Earning, Fleet                                 |
| Wallet / Earning         | **Earning & Incentive** (FR-DRV-017); **Withdraw only**; Independent via Earning tab; Under Vendor entry UI gap                    | **Earning** tab (FR-VENDOR-020); Withdraw, Transfer, Add Money |
| Profile Menu             | Home photo -> **L2B Id** badge; no fleet/team rows                                                                                   | Home photo -> **Company Id** badge; Your machines, Manage team |


**Distinction — not Materials Vendor Home Dashboard (FR-MAT-007):**


| Aspect            | Materials Vendor Home                                              | Rental Vendor Home (FR-VENDOR-008)                                      |
| ----------------- | ------------------------------------------------------------------ | ----------------------------------------------------------------------- |
| Role              | Materials Vendor                                                   | Vendor Company / Individual                                             |
| Bottom nav        | Orders, Home, Earning, Inventory                                   | Calendar, Home, Earning, Fleet                                          |
| KPI cards         | Upcoming Orders, Earning Orders, Completed Orders, Disputes Orders | Active Fleet, Total Completed Task, Upcoming Booking, Earning Projected |
| Work lists        | Upcoming Orders + Order Placed (materials)                         | Upcoming Booking + Booking Orders (machines)                            |
| Completed history | Order Lifecycle → Completed Order Detail (FR-MAT-014)              | Upcoming Booking See All → Completed Detail (FR-VENDOR-018)             |
| Earning / wallet  | Earning tab → withdraw-only (FR-MAT-015/016)                       | Earning tab → Withdraw, Transfer, Add Money (FR-VENDOR-020–024)         |
| Quick Booking     | No                                                                 | Yes (FR-VENDOR-012)                                                     |


**Status:** Tell us about yourself through Driver/Operator **Start Task** flow (FR-DRV-010/011), **Pause/Resume** flows (FR-DRV-014/015), **End Task** flow (FR-DRV-012/013), **Active Booking** page, **Assigned Machine** (FR-DRV-016, Under Vendor nav path), **Independent booking intake** — Home **Booking Orders** (FR-DRV-022) and **Quick Booking** takeover (FR-DRV-023), **Profile Menu / Account** (FR-DRV-019/020), **shared help/legal/referral with rental vendor** (FR-DRV-021; FAQ, Policies, Terms & Services, Help and Support, Refer & Earn), **Earning & Incentive / Withdraw Money** (FR-DRV-017/018, withdraw-only; Independent entry via Earning tab, Under Vendor entry UI gap), Booking Lifecycle See All, Schedule, and Home Dashboard documented (including **See all UI design gap** and **Under Vendor wallet entry UI gap** on Home). Notification, Driver/Operator Your Skills (operational), KYC (View), and Completed Booking Detail **TBD**.

### Screen name: Driver/Operator Document Photo Capture

- Stage: Sub-screen from List all your skills DL upload (camera path)
- Applies to roles: Driver/Operator (during onboarding)
- Purpose: Capture clear photo of DL or document for skill block upload
- Presentation:
  - Overlay title: Document Photo
  - Instruction: Please take a clear photo of your document.
  - Camera viewfinder showing document
  - Close (X) — top right; exit capture
  - Shutter control — capture photo
  - Discard (X) and Confirm (checkmark) controls after capture — retake or use photo
- Output/state change:
  - Confirmed photo attached to triggering skill block's DL upload field

**Distinction — not Individual Vendor Your Skills (FR-VENDOR-036):****

- **List all your skills** is Driver/Operator **onboarding** (all operators, post Tell us about yourself).
- **Individual Vendor Your Skills** is post-verification **vendor** self-operator skill management from Profile Menu only; different role, fields (includes DL No on cards), and entry.

**Distinction — not Vendor KYC (rental vendor onboarding):**

- **Driver/Operator KYC** (FR-DRV-004) is operator-only in Section 9.6; Aadhar + PAN + bank (no Company GST).
- **Vendor KYC** is rental vendor onboarding (Section 9.5) with Company/Individual forks and Skip for now on the KYC screen itself.
- **Rental Vendor KYC (View)** (FR-VENDOR-030) is post-verification read-only vendor screen—not operator capture.

**Relationship to rental vendor app:** via **Rental Vendor Manage Team**, **Invite Team Member**, fleet operator assignment, and wallet **Transfer Money** (FR-VENDOR-034, FR-VENDOR-035, FR-VENDOR-021, FR-VENDOR-024). Vendor **Transfer Money** pays affiliated operators; operator wallet (**FR-DRV-017/018**) is **withdraw-only** — no Add Money or Transfer on operator app. Operators joining via self-registration enter the vendor's **Company Id** on Tell us about yourself (FR-DRV-002); vendor shares the **Company Id badge** from Profile Menu (not necessarily the L2B invite code string on Invite Team Member).

- Individual rental vendors may appear as **Name (Me)** on assignments when self-operating; that is vendor self-operator policy, not the Driver/Operator role path.

#### Individual Vendor Operational Screens (Rental)

- Scope: Vendor as **Individual** on Rental path, post-verification only
- Onboarding: Uses **Rental Vendor Shared Onboarding Path (Company + Individual)** above (Splash and Language Selection through Profile Verification Status)—same screens as Company rental vendor
- Individual-specific rules already in effect during shared onboarding: max 5 machine listings; Individual KYC operational view shows Aadhar + PAN
- **Shared with Company (identical UI):** Home Dashboard, Quick Booking flows, Schedule Booking queue, Upcoming Booking lifecycle pages, Extension Request dialog, Earning and wallet flows (Earning & Incentive, Add Money, Withdraw, Transfer), Profile Menu, Account, KYC (View), Your Fleet, Fleet confirmation dialogs, Settings, FAQs, Policies, Terms & Services, Help and Support (Raise Ticket, Ticket History, Live Chat), Refer & Earn, Manage Team, Team Member Detail, Select Machine modal, Invite Team Member, and Log Out — see **Rental Vendor Operational Screens** and **Rental Vendor Shared Operational Screens**; **Home UI identical**; Individual data deltas: Active Fleet max 5, Profile Menu Your Skills row; Quick Booking deltas: (Me) in operator dropdown, max 5 machines in assign list
- Status: **Documented shared:** Home, Quick Booking, Schedule Booking, Upcoming Booking lifecycle (including Active Booking), Extension Request, Earning and wallet flows, Profile Menu, Account, KYC, Fleet, Settings, FAQ, Policies, Terms, Help flows, Refer & Earn, Manage Team flows. **Individual-only:** Your Skills (+ Add Skills TBD). **Still TBD:** Calendar
- When sharing designs: if UI/behavior matches Company, reference **Rental Vendor Operational Screens**; if Individual-only, document here
- **Shared — Rental Vendor Profile Menu:** See **Rental Vendor Shared Operational Screens**. Entry: Individual Vendor Home Dashboard -> profile photo. Individual delta: Your Skills row (FR-VENDOR-036).
- **Shared — Rental Vendor Account:** See **Rental Vendor Shared Operational Screens**. Individual delta: Email in Profile Info; Company info section open question (Section 13).
- **Shared — Rental Vendor KYC (View):** See **Rental Vendor Shared Operational Screens**. Individual delta: Aadhar Card + PAN card rows in Kyc details (not Company PAN/GST).
- **Shared — Rental Vendor Fleet (Your Fleet):** See **Rental Vendor Shared Operational Screens**. Individual deltas: max 5 machines; single Operator on excavators (not Primary/Secondary/Tertiary); Invoice number label on excavators.
- **Shared — Rental Vendor Settings:** See **Rental Vendor Shared Operational Screens**. No Individual delta.
- **Shared — legal, help, growth, team (identical UI):** FAQs, Policies, Terms & Services, Help and Support (Raise Ticket, Ticket History, Live Chat), Refer & Earn, Manage Team, Team Member Detail, Select Machine modal, Invite Team Member — see **Rental Vendor Operational Screens**; Individual delta: team size cap **max 3 affiliated Driver/Operator members**.
- **Shared — Rental Vendor Home Dashboard:** See **Rental Vendor Operational Screens**. Individual delta: Active Fleet total capped at 5 machines; Profile Menu includes Your Skills row.
- **Shared — Rental Vendor Quick Booking:** See **Rental Vendor Operational Screens**. Individual deltas: operator dropdown includes Name (Me) when self-operator eligible (FR-VENDOR-004, FR-VENDOR-036); Assign Machine bottom sheet lists up to 5 fleet machines (FR-VENDOR-025). Decline Booking dialog fully shared (FR-VENDOR-026).
- **Shared — Rental Vendor Scheduled Booking Queue, Upcoming Booking See All, Active Booking, Completed Booking list and detail:** See **Rental Vendor Operational Screens**. Completed Booking Detail fork: Individual may show **Name (Me)** on assignment line when self-operated (FR-VENDOR-004, FR-VENDOR-036); otherwise identical UI and flow (FR-VENDOR-015–018).
- **Shared — Rental Vendor Request to Extend Time (Extension Request Dialog):** See **Rental Vendor Operational Screens**. No Individual delta — identical UI and flow to Company (FR-VENDOR-019).
- **Shared — Rental Vendor Earning & Incentive, Add Money, Withdraw Money, Transfer Money:** See **Rental Vendor Operational Screens**. No Individual delta — identical UI and flow to Company (FR-VENDOR-020–024).

### Screen name: Individual Vendor Your Skills

- Stage: Opened from Profile Menu (Navigation Drawer) -> Your Skills
- Applies to roles: Vendor as Individual
- Purpose: Let individual vendor **list, view, and manage machine operating/driving skills** so they can **drive their own fleet vehicles**; operational hub for self-operator skill records linked to onboarding self-operator declaration (FR-VENDOR-004)
- Entry:
  - Rental Vendor Profile Menu -> Your Skills (Individual rental vendor only)
- Header/actions:
  - Back action
  - Screen title: Your Skills
  - Add Skills CTA — outlined button, top-right (add new skill entry)
- Skills list:
  - Scrollable vertical list of white rounded skill cards (label left in grey, value right in bold)
  - One card per listed skill / machine qualification
- Per-card common fields:
  - Machine (for example Excavator, Tipper, Truck)
  - Experience (for example 2 year)
  - DL No (for example 0420110145678)
- Type-specific fields (dynamic by machine):
  - Excavator: Capacity (for example 20 Tones, 40 Tones)
  - Tipper: Wheel Type (for example 6 Wheel)
  - Truck: Body Length (for example 6-10 ft)
- Per-card delete action:
  - Reveal gesture: swipe left on skill card
  - Behind-card action strip (light-orange background): **Delete** (red trash icon + red Delete label)
  - Tap Delete removes skill entry from list (confirmation dialog TBD)
- Relationship to fleet:
  - Individual vendor who drives own vehicles lists matching skills here; skills support self as Operator/Driver on **Rental Vendor Fleet** cards (single Operator/Driver slot per Individual fleet policy) when eligible
  - Machines requiring external operator still use affiliated Driver/Operator assignment on Fleet / Manage team per policy
- User outcomes:
  - Review all declared operating/driving qualifications in one place
  - Add new skills via Add Skills
  - Remove outdated or incorrect skill entries via swipe Delete
- Open items (TBD):
  - **Add Skills** screen/flow (fields, validation, DL upload if required)
  - Delete confirmation dialog (immediate delete vs confirm modal)
  - Minimum skills required before self-assignment on fleet is allowed
  - Whether onboarding self-operator Yes path auto-creates first skill or requires manual Add Skills post-verification

## 10) Metrics and Product Insights

### 10.1 Success Metrics

- North-star metric:
- Business KPIs:
- Product KPIs:

### 10.2 Funnel Definitions

- Onboarding funnel:
- Activation funnel:
- Feature adoption funnel:

## 11) Risk Register

For each risk:

- Risk description:
- Probability:
- Impact:
- Mitigation:
- Contingency:
- Owner:

## 12) Governance and Change Management

- How requirement changes are proposed:
- Who approves changes:
- Versioning rule for this document:
- Communication cadence:

## 13) Open Questions and Pending Decisions

- Question: What are the primary in-app workflows after registration (catalog, orders, payouts, analytics, etc.)?
- Why it matters: It defines feature priority and user journey design.
- Decision owner: Product + Founder
- Target decision date: Pending
- Question: Do company vendors require multi-user access (admin/staff/sub-roles)?
- Why it matters: It impacts role definitions, powers, and account ownership rules.
- Decision owner: Product + Engineering
- Target decision date: Pending
- Question: **Materials Vendor Orders tab:** Full screen UI and whether it duplicates **Materials Vendor Upcoming Order** (FR-MAT-012) or shows a different order list — design pending.
- Why it matters: FR-MAT-009 documents tab presence; Orders tab content undefined.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: **Materials Vendor Earning — Download Report file:** Export format (PDF/CSV), exact columns (Gross Revenue, Deduction, Taxation, Penalties, withdrawals, per-order lines), and delivery (download vs share).
- Why it matters: FR-MAT-015 documents date-range picker and range-scoped export; report schema and file type undefined.
- Decision owner: Product + Engineering
- Target decision date: Pending
- Question: **Materials Vendor Health Vendor status:** Definition of **Health Vendor** category, order-count rules for progress bar (for example 9/10), and benefits when unlocked.
- Why it matters: FR-MAT-015 documents **Unlock Health Vendor Status** card; tier policy undefined.
- Decision owner: Product
- Target decision date: Pending
- Question: **Materials Vendor withdrawal history See all:** Full transaction list screen, filters, and status meanings for green **+** vs orange **-** icons on Recent Withdrawals.
- Why it matters: FR-MAT-015 documents preview list only.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: **Materials Vendor Decline order dialog:** Whether Order Placed **Decline** uses same mandatory reason list as rental Decline Booking (FR-VENDOR-026) or materials-specific reasons.
- Why it matters: FR-MAT-010 documents Decline action; dialog spec TBD.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: **Materials Vendor Taxation — Earning KPI link:** Whether tapping **Taxation** metric on Earning screen (FR-MAT-015) deep-links to Materials Vendor Taxation (FR-MAT-020).
- Why it matters: FR-MAT-020 documents Profile Menu entry only; cross-screen navigation undefined.
- Decision owner: Product + Design
- Target decision date: Pending

- Question: **Materials Vendor GST report file format:** Export format and whether monthly reports use date picker or fixed calendar month.
- Why it matters: FR-MAT-020 documents Download/Request + date modal; delivery and auto-month behavior TBD.
- Decision owner: Product + Engineering
- Target decision date: Pending
- Question: **Materials Vendor Account Edit/Update flow:** Inline edit vs dedicated form screens; email/phone verification on save.
- Why it matters: FR-MAT-018 documents Edit/Update actions; interaction pattern TBD.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: **Materials Vendor KYC (View) — Aadhar/PAN display:** Operational view shows Company PAN card + GST; onboarding FR-MAT-003 also captures Aadhar and PAN uploads — whether view adds separate Aadhar/PAN document rows TBD.
- Why it matters: FR-MAT-019 documents design; full document parity with onboarding capture undefined.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: **Materials Vendor Enter Start OTP modal:** Full UI for Upcoming tab **Enter OTP** (customer start OTP) — mirror end OTP single-field modal or different layout TBD.
- Why it matters: FR-MAT-013 documents policy; only end OTP modal is fully designed.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: **Materials Vendor completed order dispute:** Workflow beyond **Disputed : Open** label on Completed tab cards — resolution UI, vendor actions, and status transitions TBD.
- Why it matters: FR-MAT-012/014 document dispute marker on list; resolution undefined.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: **Materials Vendor Download Invoice:** File format, storage, and error handling for **Download Invoice** on Completed Order Detail (FR-MAT-014).
- Why it matters: Bill summary section documents action; delivery mechanism TBD.
- Decision owner: Product + Engineering
- Target decision date: Pending
- Question: **Materials Vendor inventory CSV schema:** Exact column names, required fields, row limits, and validation error messages for materials catalog import (sample CSV is design reference; engineering schema TBD).
- Why it matters: FR-MAT-008 requires format conformance; QA needs pass/fail cases.
- Decision owner: Product + Engineering
- Target decision date: Pending
- Question: **Materials Vendor Inventory re-import:** When catalog already exists, does new **Import CSV** replace all items, merge by SKU, or prompt vendor — overwrite policy TBD.
- Why it matters: FR-MAT-008 documents re-import on loaded state; merge behavior undefined.
- Decision owner: Product + Engineering
- Target decision date: Pending

- Question: **Materials Vendor Inventory — Save changes on return visit:** After vendor opens Inventory via bottom nav or Profile with existing catalog, does **Save changes** stay on Inventory or navigate to Home (first import always goes Home).
- Why it matters: FR-MAT-008 documents both behaviors; return path affects UX and QA.
- Decision owner: Product + Design
- Target decision date: Pending

- Question: **Materials Vendor Inventory filter button:** Filter sheet fields (category, stock, price, etc.) and interaction with **Search Item..** TBD.
- Why it matters: FR-MAT-008 documents filter control without modal spec.
- Decision owner: Product + Design
- Target decision date: Pending

- Question: **Materials Vendor Profile Verification — rejected recovery:** Whether Rejected sections use Edit / Contact us pattern (parallel FR-DRV-005 / rental verification) for Materials vendor.
- Why it matters: FR-MAT-005 lists open recovery UX for rejected Profile Details or KYC sections.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: **UI design gap — Under Vendor wallet entry missing:** Independent mode now has bottom-nav **Earning** tab (FR-DRV-007), but Under Vendor mode Profile Menu still omits Earning & Incentive row while FR-DRV-017/018 is required. Where should Under Vendor wallet entry live (Profile Menu row, Home balance strip, other)?
- Why it matters: Earning & Incentive screen spec exists but navigation entry is **incomplete** until designer/product adds explicit control.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: Driver/Operator Account **Company info** section — rules for Under Vendor (linked vendor company) vs Independent L2B operator (show/hide/edit)?
- Why it matters: FR-DRV-020 documents layout from design; affiliation fork undefined.
- Decision owner: Product
- Target decision date: Pending
- Question: Driver/Operator Notification bottom-nav tab screen — UI spec pending design. **Note:** **Assigned** tab is **Assigned Machine** (FR-DRV-016), not Booking Lifecycle; lifecycle opens from Home Upcoming Order **See all** (FR-DRV-009).
- Why it matters: Assigned Machine documented; Notification content remains TBD.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: Driver/Operator Assigned Machine — tap card opens detail screen or list-only read-only view?
- Why it matters: FR-DRV-016 documents list cards; interaction on card tap undefined.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: Operator Home Upcoming Order — confirm **See all** placement and style on Home mock (design gap: current mock omits See all required for FR-DRV-009 entry).
- Why it matters: Without See all on Home section header, operators cannot reach Completed/Active/Upcoming lifecycle per product; vendor Home has this control (FR-VENDOR-008).
- Decision owner: Product + Design
- Target decision date: Pending
- Question: Driver/Operator Completed Booking Detail — full order detail screen when tapping Completed tab card (vendor parallel FR-VENDOR-018)?
- Why it matters: Completed list documented; detail page not yet designed for operator role.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: Driver/Operator Schedule timeline **Start Task** label — confirm display-only status text (not tappable button)? Product intent: label tracks scheduled start; actual task activation only via Upcoming **Start Task** + FR-DRV-010/FR-DRV-011 start flow; review pending.
- Why it matters: Design shows green Start Task on timeline; must not duplicate Upcoming Start Task button behavior unless product changes.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: Customer **start OTP** at operator task start (FR-DRV-011) — expiry policy, regenerate/resend on customer app, and retry limits when operator enters wrong OTP?
- Why it matters: Operator must verify OTP from customer before Active; backend and customer-app rules undefined.
- Decision owner: Product + Engineering
- Target decision date: Pending
- Question: Customer start OTP length — fixed 4 digits per design or configurable per booking type?
- Why it matters: FR-DRV-011 UI assumes 4 single-digit fields; validation rules depend on final OTP format.
- Decision owner: Product + Engineering
- Target decision date: Pending
- Question: Customer **end OTP** at operator task completion (FR-DRV-013) — expiry policy, regenerate/resend on customer app, and retry limits when operator enters wrong OTP?
- Why it matters: Operator must verify end OTP from customer before Completed; backend and customer-app rules undefined (separate from start OTP FR-DRV-011).
- Decision owner: Product + Engineering
- Target decision date: Pending
- Question: Customer end OTP length — fixed 4 digits per design (mirrors start OTP) or configurable per booking type?
- Why it matters: FR-DRV-013 UI assumes 4 single-digit fields; validation rules depend on final OTP format.
- Decision owner: Product + Engineering
- Target decision date: Pending
- Question: Driver/Operator pause reason list — confirm fixed options (Lunch Break, Break Down, Shift Ended, Other) or allow backend/vendor-configurable reasons; max pause count per booking?
- Why it matters: FR-DRV-014 documents four dropdown options; extensibility and abuse limits undefined.
- Decision owner: Product + Engineering
- Target decision date: Pending
- Question: Driver/Operator Schedule — confirm red bar meaning and max bars/overflow per date (align with FR-VENDOR-011 or operator-specific)?
- Why it matters: Design shows green/orange/red density markers; vendor Calendar uses yellow for upcoming and red for completed.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: List all your skills — DL upload per skill block: **single** Upload DL document (upto 6mb) vs **two** uploads (front side + back side DL, upto 5mb each)? Design mockups show both patterns.
- Why it matters: FR-DRV-003 and validation rules depend on final upload count and size limits.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: Should Rental Vendor Invite Team Member copy be updated to tell vendors to share **Company Id** (Profile Menu badge) in addition to or instead of the L2B invite code (e.g. L2B-74829), now that operators affiliate via Company Id on Tell us about yourself?
- Why it matters: Two pairing channels are documented (Company Id on operator registration vs invite code on vendor screen); vendor UX may need alignment.
- Decision owner: Product + Design
- Target decision date: Pending
- Question: Should Individual vendor Account retain the "Company info" section (company/business name + email), and if so what fields and edit rules apply for non-company registrations?
- Why it matters: Individual vendor chose "No, it is not a company" at onboarding; Account UI currently mirrors Company layout with Company info section.
- Decision owner: Product
- Target decision date: Pending

## 14) Appendices

### 14.1 Glossary


| Term                                 | Definition                                                                                                                                                                                                                                                   |
| ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **L2B Id**                           | Platform operator account ID badge shown on Driver/Operator Profile Menu (distinct from vendor Company Id).                                                                                                                                                  |
| **Company Id**                       | Platform vendor account ID badge on Rental Vendor Profile Menu; used by operators to affiliate Under Vendor on Tell us about yourself.                                                                                                                       |
| **Under Vendor**                     | Driver/Operator affiliation mode when operator checks company association and enters valid Company Id; vendor **assigns** committed jobs — **no** Home Accept/Decline intake.                                                                                |
| **Independent L2B Driver/Operator**  | Operator registers without vendor affiliation; L2B sends booking **requests**; operator **Accepts or Declines** via Home **Booking Orders** (FR-DRV-022) and **Quick Booking** takeover (FR-DRV-023) — not pre-assigned until Accept.                         |
| **Quick Booking**                    | Urgent rental request requiring immediate Accept/Decline: **rental vendor** overlay (FR-VENDOR-012, then Assign Machine); **Independent operator** overlay accepts for self with no Assign Machine (FR-DRV-023). **Under Vendor operators do not receive operator Quick Booking.** |
| **Scheduled Booking**                | Non-quick booking request: **rental vendor** lists under Home Booking Orders (FR-VENDOR-015); **Independent operator** lists under Home Booking Orders with Accept/Decline for self (FR-DRV-022).                                                           |
| **Shared Operational Screens**       | Pattern documenting identical UI once for Company + Individual rental vendors or shared vendor/operator modules; deltas in fork tables only.                                                                                                                 |
| **FR ID**                            | Functional requirement identifier (for example FR-DRV-009, FR-VENDOR-027) used for traceability across specs, rules, and QA.                                                                                                                                 |
| **UI design gap**                    | Documented missing navigation or control in current design mock; product behavior required but entry path incomplete (Section 13).                                                                                                                           |
| **Materials Vendor**                 | Vendor category; onboarding (FR-MAT-001–008); Home + 4-tab nav; Order Lifecycle + Completed Detail (FR-MAT-012–014); Earning/Withdraw (FR-MAT-015–016); Profile Menu, Account, KYC View, Taxation (FR-MAT-017–020); customer OTP; **Orders tab TBD**. |
| **Materials Vendor Taxation**        | Profile Menu GST hub — report cards, history table, Download/Request Report with date-range modal (FR-MAT-020). |
| **Materials Vendor KYC (View)**      | Read-only Profile Menu KYC — Company PAN, GST, masked bank fields (FR-MAT-019); data from onboarding FR-MAT-003/004.                                                                                                                                         |
| **Vendor Id (Materials)**            | Platform materials vendor account ID badge on Profile Menu (for example 10298 Vendor Id); distinct from rental **Company Id** and operator **L2B Id**.                                                                                                       |
| **Materials Vendor Profile Menu**    | Left drawer from Home profile photo — Account, KYC, Your Inventory, Taxation, Help, Language, Refer & Earn, FAQ, Terms, Policies, Settings, Log Out (FR-MAT-017).                                                                                            |
| **Materials Vendor Earning**         | Bottom-nav Earning hub — wallet, net revenue, financial metrics, Health Vendor progress, Recent Withdrawals (FR-MAT-015).                                                                                                                                    |
| **Materials Earnings Report**        | **Download Report** → **Select Date & time** modal; export includes data within Start–End date range (FR-MAT-015).                                                                                                                                           |
| **Health Vendor (Materials)**        | Vendor tier progress on Earning screen; unlock rules and benefits **TBD**.                                                                                                                                                                                   |
| **Materials Order Lifecycle**        | Home Upcoming Orders **See all**; tabs Upcoming / Active / Completed (FR-MAT-012).                                                                                                                                                                           |
| **Materials Completed Order Detail** | Dedicated page from Completed tab card tap — order line items, bill summary, Download Invoice, customer rating (FR-MAT-014).                                                                                                                                 |
| **Customer OTP (Materials)**         | **Start OTP** and **end OTP** both issued to **customer** via customer app; vendor verifies in vendor app after collecting from customer on-site (FR-MAT-013).                                                                                               |
| **Materials Upcoming Order**         | Alias for Order Lifecycle screen when Upcoming tab selected (FR-MAT-012).                                                                                                                                                                                    |
| **CSV catalog import (Materials)**   | **Materials Vendor Inventory** (FR-MAT-008): pre-import empty state; post-import list with Search Item, qty +/-, swipe-left Delete, Save changes / Delete Inventory; first save → Home; orders blocked until saved (FR-MAT-006). |
| **Materials Vendor Inventory**       | Same screen empty vs loaded; entry via dialog, Profile **Your Inventory**, or bottom-nav **Inventory** tab.                                                                                                                                                      |
| **Type of company (Materials)**      | On Materials Tell Us About Yourself — Sole Proprietorship, LLP, Pvt. Ltd, Others.                                                                                                                                                                            |


### 14.2 References

- Design files:
- Research links:
- Competitive analysis:

### 14.3 Future Sections (Optional)

Add these if relevant for your app:

- **Monetization model** (subscription, transaction fee, ads, etc.)
- **Legal and policy requirements** (terms, consent, data export/delete)
- **Localization plan** (languages, regional content rules)
- **Support strategy** (in-app support, SLA, escalation path)
- **Growth loops** (referrals, notifications, remarketing hooks)
- **Pricing and commission model** (if marketplace-based)
- **Trust and safety rules** (fraud, abuse, account misuse)

---

## Working Rules For This Document

- This file is the **single source of truth** for product and app behavior.
- Any feature change must first update this document.
- Any ambiguity must be resolved here before implementation starts.
- Product approval is required for major changes.
- **Company vs Individual rental:** If a screen or flow matches between Vendor as Company and Individual vendor/seller, document it **once** under a shared section (for example Rental Vendor Shared Onboarding Path or Rental Vendor Shared Operational Screens) with a **Company vs Individual fork table** for deltas. Do not duplicate full specs in both role sections.
- **Common vs role-specific:** **Splash** (every cold start), then Language Selection through Post-OTP Registration Choice and **Role Selection** are **common for all users**. Vendor paths continue in Section 9.5; **Operator/Driver** paths continue in Section 9.6 only after Role Selection.

