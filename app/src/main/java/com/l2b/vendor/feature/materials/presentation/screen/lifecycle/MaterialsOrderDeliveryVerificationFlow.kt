package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import android.Manifest
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.ImageCapture
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.zIndex
import com.l2b.vendor.core.designsystem.components.sheet.L2BModalBottomSheet
import androidx.core.content.ContextCompat
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import androidx.compose.runtime.getValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.camera.L2BOdometerCameraPreview
import com.l2b.vendor.core.ui.camera.OdometerDashedCircleOverlay
import com.l2b.vendor.core.ui.camera.captureOdometerPhoto
import java.io.ByteArrayInputStream
import java.io.File

private const val DELIVERY_OTP_LENGTH = 6
private const val DELIVERY_OTP_INVALID_DEMO = "132456"
private val deliveryPhotoPreviewHeight = 120.dp

private enum class DeliveryVerificationStep {
    Form,
    Camera,
    Success,
}

private enum class DeliveryPhotoCaptureStep {
    LiveCapture,
    PhotoReview,
}

/**
 * Active-order delivery verification (UI only): OTP + delivery photo → success.
 * Calls [onDeliveryConfirmed] when the user taps Ok on the success dialog.
 */
@Composable
fun MaterialsOrderDeliveryVerificationHost(
    orderId: String?,
    onDismiss: () -> Unit,
    onDeliveryConfirmed: (orderId: String, otp: String, deliveryPhotoUri: String) -> Unit = { _, _, _ -> },
    modifier: Modifier = Modifier,
) {
    if (orderId == null) return

    var step by remember(orderId) { mutableStateOf(DeliveryVerificationStep.Form) }
    var otp by remember(orderId) { mutableStateOf("") }
    var otpError by remember(orderId) { mutableStateOf<String?>(null) }
    var deliveryPhotoUri by remember(orderId) { mutableStateOf<Uri?>(null) }
    var deliveryPhotoError by remember(orderId) { mutableStateOf(false) }

    when (step) {
        DeliveryVerificationStep.Form -> {
            MaterialsOrderDeliveryVerificationDialog(
                otp = otp,
                otpError = otpError,
                deliveryPhotoUri = deliveryPhotoUri,
                deliveryPhotoError = deliveryPhotoError,
                onOtpChange = { value ->
                    otp = value.filter(Char::isDigit).take(DELIVERY_OTP_LENGTH)
                    otpError = null
                },
                onTakeDeliveryPhotoClick = {
                    deliveryPhotoError = false
                    step = DeliveryVerificationStep.Camera
                },
                onDismiss = onDismiss,
                onContinue = {
                    deliveryPhotoError = deliveryPhotoUri == null
                    when {
                        otp.length < DELIVERY_OTP_LENGTH -> {
                            otpError = "Please enter a valid OTP."
                        }
                        otp == DELIVERY_OTP_INVALID_DEMO -> {
                            otpError = "Invalid OTP. Please try again."
                        }
                        deliveryPhotoUri == null -> Unit
                        else -> step = DeliveryVerificationStep.Success
                    }
                },
                continueEnabled = otp.length >= DELIVERY_OTP_LENGTH &&
                    otp != DELIVERY_OTP_INVALID_DEMO &&
                    deliveryPhotoUri != null,
                modifier = modifier,
            )
        }
        DeliveryVerificationStep.Camera -> {
            MaterialsDeliveryPhotoCaptureScreen(
                onClose = { step = DeliveryVerificationStep.Form },
                onPhotoConfirmed = { uri ->
                    deliveryPhotoUri = uri
                    deliveryPhotoError = false
                    step = DeliveryVerificationStep.Form
                },
                modifier = Modifier
                    .fillMaxSize()
                    .zIndex(2f),
            )
        }
        DeliveryVerificationStep.Success -> {
            MaterialsOrderDeliveredSuccessDialog(
                onOk = {
                    val photoUri = deliveryPhotoUri?.toString() ?: return@MaterialsOrderDeliveredSuccessDialog
                    onDeliveryConfirmed(orderId, otp, photoUri)
                    onDismiss()
                },
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaterialsOrderDeliveryVerificationDialog(
    otp: String,
    onOtpChange: (String) -> Unit,
    onTakeDeliveryPhotoClick: () -> Unit,
    onDismiss: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
    otpError: String? = null,
    deliveryPhotoUri: Uri? = null,
    deliveryPhotoError: Boolean = false,
    continueEnabled: Boolean = false,
) {
    val scrollState = rememberScrollState()
    val showOtpSuccess = otp.length >= DELIVERY_OTP_LENGTH &&
        otp != DELIVERY_OTP_INVALID_DEMO &&
        otpError == null

    LaunchedEffect(deliveryPhotoUri) {
        if (deliveryPhotoUri != null) {
            delay(150)
            scrollState.animateScrollTo(scrollState.maxValue)
        }
    }

    L2BModalBottomSheet(
        visible = true,
        onDismiss = onDismiss,
        modifier = modifier,
        showDragHandle = true,
        skipPartiallyExpanded = true,
        requestExpanded = true,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .navigationBarsPadding()
                .padding(
                    start = L2BDimens.screenPadding,
                    end = L2BDimens.screenPadding,
                    top = L2BDimens.spacingMd,
                    bottom = L2BDimens.spacingXl,
                ),
        ) {
                    Text(
                        text = "Verify OTP and upload delivery proof to complete this order.",
                        style = L2BTheme.typography.title.copy(
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 18.sp,
                            lineHeight = 24.sp,
                        ),
                        color = L2BColors.Neutral1,
                    )

                    DeliveryVerificationFieldLabel(
                        text = "OTP Verification *",
                        modifier = Modifier.padding(top = L2BDimens.spacingLg),
                    )
                    DeliveryOtpInputField(
                        value = otp,
                        onValueChange = onOtpChange,
                        isError = otpError != null,
                        showSuccess = showOtpSuccess,
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                    otpError?.let { message ->
                        Text(
                            text = message,
                            style = L2BTheme.typography.subHeading,
                            color = L2BColors.Danger1,
                            modifier = Modifier.padding(top = L2BDimens.spacingSm),
                        )
                    }

                    DeliveryVerificationFieldLabel(
                        text = "Delivery Photo *",
                        modifier = Modifier.padding(top = L2BDimens.spacingLg),
                    )
                    DeliveryPhotoUploadArea(
                        photoUri = deliveryPhotoUri,
                        onClick = onTakeDeliveryPhotoClick,
                        modifier = Modifier
                            .padding(top = L2BDimens.spacingSm),
                    )
                    if (deliveryPhotoError) {
                        Text(
                            text = "Delivery photo is required.",
                            style = L2BTheme.typography.subHeading,
                            color = L2BColors.Danger1,
                            modifier = Modifier.padding(top = L2BDimens.spacingSm),
                        )
                    }

                    L2BPrimaryButton(
                        text = "Continue",
                        onClick = onContinue,
                        enabled = continueEnabled,
                        containerColor = L2BColors.Primary2,
                        contentColor = L2BColors.Neutral1,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingLg),
                    )
        }
    }
}

@Composable
fun MaterialsOrderDeliveredSuccessDialog(
    onOk: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Dialog(
        onDismissRequest = onOk,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false,
        ),
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(L2BColors.Black.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center,
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = L2BDimens.screenPadding),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .background(L2BColors.Success1, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = L2BColors.White,
                            modifier = Modifier.size(36.dp),
                        )
                    }
                    Text(
                        text = "Order Delivered Successfully",
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingLg),
                    )
                    Text(
                        text = "OTP verified and delivery proof uploaded successfully.",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingSm),
                    )
                    L2BPrimaryButton(
                        text = "Ok",
                        onClick = onOk,
                        containerColor = L2BColors.Primary2,
                        contentColor = L2BColors.Neutral2,
                        modifier = Modifier.padding(top = L2BDimens.spacingXl),
                    )
                }
            }
        }
    }
}

@Composable
private fun MaterialsDeliveryPhotoCaptureScreen(
    onClose: () -> Unit,
    onPhotoConfirmed: (Uri) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    var cameraPermissionGranted by remember { mutableStateOf(false) }
    var captureStep by remember { mutableStateOf(DeliveryPhotoCaptureStep.LiveCapture) }
    var capturedImageUri by remember { mutableStateOf<Uri?>(null) }
    var imageCapture by remember { mutableStateOf<ImageCapture?>(null) }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        cameraPermissionGranted = granted
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
    ) {
        if (captureStep == DeliveryPhotoCaptureStep.LiveCapture) {
            L2BOdometerCameraPreview(
                enabled = cameraPermissionGranted,
                onImageCaptureReady = { imageCapture = it },
            )
        } else {
            capturedImageUri?.let { uri ->
                val bitmap = remember(uri) { loadOrientedDeliveryPhotoBitmap(context, uri) }
                if (bitmap != null) {
                    Image(
                        painter = BitmapPainter(bitmap.asImageBitmap()),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.35f)),
        )

        if (captureStep == DeliveryPhotoCaptureStep.LiveCapture) {
            OdometerDashedCircleOverlay()
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
        ) {
            Box(modifier = Modifier.padding(L2BDimens.screenPadding)) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 48.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Please take a clear product photo.",
                        style = L2BTheme.typography.title.copy(fontSize = 18.sp),
                        color = L2BColors.White,
                        textAlign = TextAlign.Center,
                    )
                }
                Surface(
                    onClick = onClose,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(40.dp),
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.25f),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = L2BColors.White,
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.BottomCenter,
            ) {
                when (captureStep) {
                    DeliveryPhotoCaptureStep.LiveCapture -> {
                        DeliveryPhotoShutterButton(
                            enabled = cameraPermissionGranted && imageCapture != null,
                            onClick = {
                                val capture = imageCapture ?: return@DeliveryPhotoShutterButton
                                val outputFile = File(
                                    context.cacheDir,
                                    "delivery_photo_${System.currentTimeMillis()}.jpg",
                                )
                                captureOdometerPhoto(
                                    imageCapture = capture,
                                    outputFile = outputFile,
                                    executor = ContextCompat.getMainExecutor(context),
                                    onSuccess = { uri ->
                                        capturedImageUri = uri
                                        captureStep = DeliveryPhotoCaptureStep.PhotoReview
                                    },
                                    onError = {},
                                )
                            },
                            modifier = Modifier.padding(bottom = L2BDimens.spacingXl),
                        )
                    }
                    DeliveryPhotoCaptureStep.PhotoReview -> {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = L2BDimens.screenPadding,
                                    vertical = L2BDimens.spacingXl,
                                ),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            DeliveryPhotoCircleActionButton(
                                icon = Icons.Default.Close,
                                onClick = {
                                    capturedImageUri = null
                                    captureStep = DeliveryPhotoCaptureStep.LiveCapture
                                },
                            )
                            DeliveryPhotoCircleActionButton(
                                icon = Icons.Default.Check,
                                onClick = {
                                    capturedImageUri?.let(onPhotoConfirmed)
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DeliveryVerificationFieldLabel(
    text: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
        color = L2BColors.Neutral1,
        modifier = modifier,
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun DeliveryOtpInputField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    showSuccess: Boolean = false,
) {
    val borderColor = when {
        isError -> L2BColors.Danger1
        else -> L2BColors.Neutral5
    }
    val textStyle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = L2BColors.Neutral1,
    )
    val bringIntoViewRequester = remember { BringIntoViewRequester() }
    val coroutineScope = rememberCoroutineScope()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .bringIntoViewRequester(bringIntoViewRequester)
            .height(L2BDimens.inputFieldHeight)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = borderColor,
                shape = L2BShapes.inputField,
            )
            .background(L2BColors.White, L2BShapes.inputField)
            .padding(horizontal = L2BDimens.inputFieldPadding),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            textStyle = textStyle,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            cursorBrush = SolidColor(L2BColors.Primary1),
            modifier = Modifier
                .weight(1f)
                .onFocusEvent { event ->
                    if (event.isFocused) {
                        coroutineScope.launch {
                            bringIntoViewRequester.bringIntoView()
                        }
                    }
                },
            decorationBox = { innerTextField ->
                Box(modifier = Modifier.fillMaxWidth()) {
                    if (value.isEmpty()) {
                        Text(
                            text = "Enter OTP",
                            style = textStyle.copy(color = L2BColors.Neutral4),
                        )
                    }
                    innerTextField()
                }
            },
        )
        if (showSuccess) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = L2BColors.Success1,
                modifier = Modifier
                    .padding(start = L2BDimens.spacingSm)
                    .size(22.dp),
            )
        }
    }
}

@Composable
private fun DeliveryPhotoUploadArea(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    photoUri: Uri? = null,
) {
    val context = LocalContext.current
    val outlineColor = L2BColors.Neutral5

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(deliveryPhotoPreviewHeight)
            .clip(L2BShapes.card)
            .drawBehind {
                val stroke = Stroke(
                    width = 1.5.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f)),
                )
                drawRoundRect(
                    color = outlineColor,
                    style = stroke,
                    cornerRadius = CornerRadius(12.dp.toPx()),
                )
            }
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        if (photoUri != null) {
            val bitmap = remember(photoUri) { loadOrientedDeliveryPhotoBitmap(context, photoUri) }
            if (bitmap != null) {
                Image(
                    painter = BitmapPainter(bitmap.asImageBitmap()),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(deliveryPhotoPreviewHeight)
                        .clip(L2BShapes.card),
                    contentScale = ContentScale.Crop,
                )
            }
        } else {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(L2BDimens.spacingLg),
            ) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = null,
                    tint = L2BColors.Neutral1,
                    modifier = Modifier.size(32.dp),
                )
                Text(
                    text = "Tap to take a delivery photo.",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
                )
            }
        }
    }
}

private fun loadOrientedDeliveryPhotoBitmap(
    context: android.content.Context,
    uri: Uri,
): Bitmap? {
    return runCatching {
        val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
            ?: uri.path?.let { File(it).takeIf(File::exists)?.readBytes() }
            ?: return null

        val rotationDegrees = runCatching {
            ExifInterface(ByteArrayInputStream(bytes)).getAttributeInt(
                ExifInterface.TAG_ORIENTATION,
                ExifInterface.ORIENTATION_NORMAL,
            )
        }.getOrElse {
            uri.path?.let { path ->
                ExifInterface(path).getAttributeInt(
                    ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL,
                )
            } ?: ExifInterface.ORIENTATION_NORMAL
        }.let(::exifOrientationToDegrees)

        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
        val sampleSize = calculateDeliveryPhotoSampleSize(
            width = bounds.outWidth,
            height = bounds.outHeight,
            maxDimension = 960,
        )
        val decodeOptions = BitmapFactory.Options().apply { inSampleSize = sampleSize }
        val decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, decodeOptions)
            ?: return null

        if (rotationDegrees == 0) {
            decoded
        } else {
            val matrix = Matrix().apply { postRotate(rotationDegrees.toFloat()) }
            Bitmap.createBitmap(decoded, 0, 0, decoded.width, decoded.height, matrix, true)
        }
    }.getOrNull()
}

private fun calculateDeliveryPhotoSampleSize(
    width: Int,
    height: Int,
    maxDimension: Int,
): Int {
    var sampleSize = 1
    var longest = maxOf(width, height)
    while (longest / sampleSize > maxDimension) {
        sampleSize *= 2
    }
    return sampleSize
}

private fun exifOrientationToDegrees(orientation: Int): Int = when (orientation) {
    ExifInterface.ORIENTATION_ROTATE_90 -> 90
    ExifInterface.ORIENTATION_ROTATE_180 -> 180
    ExifInterface.ORIENTATION_ROTATE_270 -> 270
    else -> 0
}

@Composable
private fun DeliveryPhotoShutterButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.size(72.dp),
        shape = CircleShape,
        color = L2BColors.White,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = "Capture photo",
                tint = L2BColors.Neutral1,
                modifier = Modifier.size(28.dp),
            )
        }
    }
}

@Composable
private fun DeliveryPhotoCircleActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.size(52.dp),
        shape = CircleShape,
        color = Color.White.copy(alpha = 0.25f),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = L2BColors.White,
            )
        }
    }
}

@Preview
@Composable
private fun MaterialsOrderDeliveryVerificationDialogPreview() {
    AppTheme {
        MaterialsOrderDeliveryVerificationDialog(
            otp = "123456",
            onOtpChange = {},
            onTakeDeliveryPhotoClick = {},
            onDismiss = {},
            onContinue = {},
            continueEnabled = true,
        )
    }
}

@Preview
@Composable
private fun MaterialsOrderDeliveredSuccessDialogPreview() {
    AppTheme {
        MaterialsOrderDeliveredSuccessDialog(onOk = {})
    }
}
