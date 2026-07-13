package com.l2b.vendor.feature.rental.presentation.state

import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDeliveryStep

data class RentalMaterialDeliveryActiveOrderDetailUiState(
    val orderId: String = "",
    val orderLabel: String = "",
    val customerDateLabel: String = "",
    val vehiclePlateNumber: String = "",
    val driverName: String = "",
    val pickupAddress: String = "",
    val dropAddress: String = "",
    val distanceLabel: String = "",
    val selectedVehicleLabel: String = "",
    val estimatedEarnings: String = "",
    val estimatedDuration: String = "",
    val currentDeliveryStep: MaterialsActiveOrderDeliveryStep = MaterialsActiveOrderDeliveryStep.Ready,
    val isIndividualVendor: Boolean = false,
    /** Company-associated operator/driver executing pickup & delivery on assigned orders. */
    val isOperatorDeliveryFlow: Boolean = false,
    val isPickupConfirmed: Boolean = false,
    val showPickupOtpDialog: Boolean = false,
    val pickupOtpDigits: List<String> = List(OTP_DIGIT_COUNT) { "" },
    val pickupOtpError: String? = null,
    val isVerifyingPickupOtp: Boolean = false,
    val showCompleteDeliveryDialog: Boolean = false,
    val customerOtpDigits: List<String> = List(OTP_DIGIT_COUNT) { "" },
    val customerOtpError: String? = null,
    val hasDeliveryPhoto: Boolean = false,
    val cashCollectionTotal: String = "₹4,850",
    val cashCollectionMode: RentalCashCollectionMode? = null,
    val cashCollectedAmount: String = "",
    val cashNotCollectedReason: RentalCashNotCollectedReason? = null,
    val cashNotCollectedOtherNote: String = "",
    val isCompletingDelivery: Boolean = false,
) {
    val vehicleDriverLabel: String
        get() = "$vehiclePlateNumber | $driverName"

    val footerAction: RentalMaterialDeliveryFooterAction?
        get() = when {
            !isIndividualVendor && !isOperatorDeliveryFlow -> null
            !isPickupConfirmed -> RentalMaterialDeliveryFooterAction.PickupOrder
            else -> RentalMaterialDeliveryFooterAction.CompleteOrder
        }

    val isPickupOtpComplete: Boolean
        get() = pickupOtpDigits.size == OTP_DIGIT_COUNT && pickupOtpDigits.all { it.length == 1 }

    val isCustomerOtpComplete: Boolean
        get() = customerOtpDigits.size == OTP_DIGIT_COUNT && customerOtpDigits.all { it.length == 1 }

    val canConfirmCompleteDelivery: Boolean
        get() {
            if (!isCustomerOtpComplete || !hasDeliveryPhoto || cashCollectionMode == null) return false
            return when (cashCollectionMode) {
                RentalCashCollectionMode.Collected ->
                    cashCollectedAmount.isNotBlank()
                RentalCashCollectionMode.NotCollected -> when (cashNotCollectedReason) {
                    null -> false
                    RentalCashNotCollectedReason.Other ->
                        cashNotCollectedOtherNote.isNotBlank()
                    else -> true
                }
            }
        }

    companion object {
        const val OTP_DIGIT_COUNT = 4
    }
}
