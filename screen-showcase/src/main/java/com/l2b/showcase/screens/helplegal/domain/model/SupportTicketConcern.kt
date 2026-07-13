package com.l2b.showcase.screens.helplegal.domain.model

enum class SupportTicketConcern(val label: String) {
    PAYMENT_BILLING("Payment & Billing Issues"),
    DELIVERY_PARTNER("Delivery Partner Issues"),
    RENTAL_MACHINE("Rental Machine Issues"),
    MATERIAL_ORDER("Material Order Issues"),
    ACCOUNT_PROFILE("Account & Profile Issues"),
    OPERATOR("Operator issue"),
    VENDOR_SUPPORT("Vendor Support issue"),
    DOCUMENT_INVOICE("Document & Invoice Issues"),
    OFFERS_CASHBACK("Offers / Cashback Issues"),
    SECURITY_SAFETY("Security & Safety"),
    LOCATION_ADDRESS("Location / Address Issues"),
    OTHER("Other"),
}
