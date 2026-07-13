package com.l2b.vendor.core.navigation.routes

import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningTransactionFilter

object AppRoutes {
    const val ROOT = "root"
    const val RENTAL_VENDOR_HOME = "rental/home"
    const val MATERIALS_VENDOR_HOME = "materials/home"
    const val MATERIALS_VENDOR_INVENTORY = "materials/inventory"
    const val MATERIALS_VENDOR_ADD_PRODUCT = "materials/inventory/add-product?edit={edit}"
    const val MATERIALS_VENDOR_PRODUCT_DETAIL = "materials/inventory/product/{productId}"
    const val MATERIALS_VENDOR_TAXATION = "materials/taxation"
    const val MATERIALS_EARNING_HISTORY = "materials/earning-history/{filter}"
    const val MATERIALS_ORDER_LIFECYCLE = "materials/order-lifecycle?orderId={orderId}"
    const val MATERIALS_COMPLETED_ORDER_DETAIL = "materials/completed-order/{orderId}"
    const val MATERIALS_ACTIVE_ORDER_DETAIL = "materials/active-order/{orderId}"
    const val MATERIALS_SELECT_VEHICLE = "materials/select-vehicle/{orderId}"
    const val MATERIALS_ACTIVE_ORDER_TRACK = "materials/active-order/{orderId}/track"
    const val OPERATOR_HOME = "operator/home"
    const val OPERATOR_BOOKING_LIFECYCLE = "operator/booking-lifecycle?bookingId={bookingId}"
    const val OPERATOR_START_TASK_GPS = "operator/start-task-gps/{bookingId}"
    const val OPERATOR_START_TASK = "operator/start-task/{bookingId}"
    const val OPERATOR_END_TASK_GPS = "operator/end-task-gps/{bookingId}"
    const val OPERATOR_END_TASK = "operator/end-task/{bookingId}"
    const val OPERATOR_PAUSE_TASK = "operator/pause-task/{bookingId}"
    const val OPERATOR_RESUME_TASK = "operator/resume-task/{bookingId}"
    const val OPERATOR_YOUR_SKILLS = "operator/your-skills"
    const val OPERATOR_EARNINGS = "operator/earnings"
    const val OPERATOR_ADD_SKILLS = "operator/add-skills?fromProfile={fromProfile}"
    const val RENTAL_UPCOMING_BOOKINGS = "rental/upcoming-bookings?bookingId={bookingId}"
    const val RENTAL_ADD_MONEY = "rental/add-money"
    const val RENTAL_WITHDRAW_MONEY = "rental/withdraw-money"
    const val RENTAL_TRANSFER_MONEY = "rental/transfer-money"
    const val RENTAL_NOTIFICATIONS = "rental/notifications"
    const val RENTAL_ACCOUNT = "rental/account"
    const val RENTAL_EDIT_PROFILE = "rental/edit-profile"
    const val RENTAL_KYC = "rental/kyc"
    const val RENTAL_LANGUAGE = "rental/language"
    const val HELP_SUPPORT = "help/support"
    const val HELP_RAISE_TICKET = "help/raise-ticket"
    const val HELP_TICKET_HISTORY = "help/ticket-history"
    const val HELP_LIVE_CHAT = "help/live-chat"
    const val REFER_AND_EARN = "refer/earn"
    const val POLICIES = "legal/policies"
    const val TERMS_AND_SERVICES = "legal/terms"
    const val FAQ = "legal/faq"
    const val RENTAL_MANAGE_TEAM = "rental/manage-team"
    const val RENTAL_INVITE_TEAM_MEMBER = "rental/invite-team-member"
    const val RENTAL_TEAM_MEMBER_DETAIL = "rental/team-member/{memberId}"
    const val RENTAL_SETTINGS = "rental/settings"
    const val RENTAL_COMPLETED_BOOKING_DETAIL = "rental/completed-booking/{bookingId}"
    const val RENTAL_MATERIAL_DELIVERY_ACTIVE_ORDER_DETAIL =
        "rental/material-delivery-active-order/{orderId}"
    const val RENTAL_MATERIAL_DELIVERY_COMPLETED_ORDER_DETAIL =
        "rental/material-delivery-completed-order/{orderId}"
    const val RENTAL_ADD_MACHINE =
        "rental/add-machine/{machineCount}/{isCompany}?fromOnboarding={fromOnboarding}"
    const val DESIGN_COLORS = "design/colors"
    const val DESIGN_TYPOGRAPHY = "design/typography"
    const val DESIGN_COMPONENTS = "design/components"
    /** @deprecated Use [DESIGN_COLORS] */
    const val PLACEHOLDER = DESIGN_COLORS

    fun completedBookingDetail(bookingId: String): String =
        "rental/completed-booking/$bookingId"

    fun rentalMaterialDeliveryActiveOrderDetail(orderId: String): String =
        "rental/material-delivery-active-order/$orderId"

    fun rentalMaterialDeliveryCompletedOrderDetail(orderId: String): String =
        "rental/material-delivery-completed-order/$orderId"

    fun teamMemberDetail(memberId: String): String =
        "rental/team-member/$memberId"

    fun upcomingBookings(expandedBookingId: String? = null): String =
        if (expandedBookingId.isNullOrBlank()) {
            "rental/upcoming-bookings"
        } else {
            "rental/upcoming-bookings?bookingId=$expandedBookingId"
        }

    fun operatorBookingLifecycle(expandedBookingId: String? = null): String =
        if (expandedBookingId.isNullOrBlank()) {
            "operator/booking-lifecycle"
        } else {
            "operator/booking-lifecycle?bookingId=$expandedBookingId"
        }

    fun operatorStartTaskGps(bookingId: String): String =
        "operator/start-task-gps/$bookingId"

    fun operatorStartTask(bookingId: String): String =
        "operator/start-task/$bookingId"

    fun operatorEndTaskGps(bookingId: String): String =
        "operator/end-task-gps/$bookingId"

    fun operatorEndTask(bookingId: String): String =
        "operator/end-task/$bookingId"

    fun operatorPauseTask(bookingId: String): String =
        "operator/pause-task/$bookingId"

    fun operatorResumeTask(bookingId: String): String =
        "operator/resume-task/$bookingId"

    fun operatorAddSkills(fromProfile: Boolean = true): String =
        "operator/add-skills?fromProfile=$fromProfile"

    fun materialsOrderLifecycle(expandedOrderId: String? = null): String =
        if (expandedOrderId.isNullOrBlank()) {
            "materials/order-lifecycle"
        } else {
            "materials/order-lifecycle?orderId=$expandedOrderId"
        }

    fun materialsCompletedOrderDetail(orderId: String): String =
        "materials/completed-order/$orderId"

    fun materialsActiveOrderDetail(orderId: String): String =
        "materials/active-order/$orderId"

    fun materialsSelectVehicle(orderId: String): String =
        "materials/select-vehicle/$orderId"

    fun materialsActiveOrderTrack(orderId: String): String =
        "materials/active-order/$orderId/track"

    fun materialsAddProduct(edit: Boolean = false): String =
        "materials/inventory/add-product?edit=$edit"

    fun materialsProductDetail(productId: String): String =
        "materials/inventory/product/$productId"

    fun materialsEarningHistory(filter: MaterialsEarningTransactionFilter): String =
        "materials/earning-history/${filter.name}"

    fun rentalAddMachine(machineCount: Int = 1, isCompany: Boolean = true): String =
        "rental/add-machine/$machineCount/$isCompany?fromOnboarding=false"
}