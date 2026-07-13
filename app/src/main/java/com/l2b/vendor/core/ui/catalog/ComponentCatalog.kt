package com.l2b.vendor.core.ui.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.button.L2BAcceptDeclineRow
import com.l2b.vendor.core.designsystem.components.button.L2BIconButton
import com.l2b.vendor.core.ui.components.button.L2BHelpButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.button.L2BTextButton
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.card.L2BKpiCard
import com.l2b.vendor.core.designsystem.components.card.L2BMachineSummaryCard
import com.l2b.vendor.core.designsystem.components.card.L2BRoleSelectionCard
import com.l2b.vendor.core.designsystem.components.card.L2BWalletGradientCard
import com.l2b.vendor.core.designsystem.components.chip.L2BCountBadge
import com.l2b.vendor.core.designsystem.components.chip.L2BSegmentedChips
import com.l2b.vendor.core.designsystem.components.chip.L2BStatusChip
import com.l2b.vendor.core.designsystem.components.chip.L2BStatusChipStyle
import com.l2b.vendor.core.designsystem.components.control.L2BCheckbox
import com.l2b.vendor.core.designsystem.components.control.L2BRadio
import com.l2b.vendor.core.designsystem.components.control.L2BSwitch
import com.l2b.vendor.core.designsystem.components.input.L2BDocumentUploadField
import com.l2b.vendor.core.designsystem.components.input.L2BAmountChipRow
import com.l2b.vendor.core.designsystem.components.input.L2BNumericStepper
import com.l2b.vendor.core.designsystem.components.input.L2BOtpField
import com.l2b.vendor.core.designsystem.components.input.L2BSearchField
import com.l2b.vendor.core.designsystem.components.navigation.L2BBottomNavBar
import com.l2b.vendor.core.designsystem.components.navigation.L2BBottomNavEntry
import com.l2b.vendor.core.designsystem.components.navigation.L2BPillTabs
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.components.navigation.L2BVerticalActionRail
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.calendar.CalendarDayCell
import com.l2b.vendor.core.ui.calendar.L2BCalendarMonth
import com.l2b.vendor.core.ui.details.BillLineItem
import com.l2b.vendor.core.ui.details.BillSummaryBlock
import com.l2b.vendor.core.ui.details.ExpandableDetailsSection
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import com.l2b.vendor.core.ui.drawer.ProfileMenuDrawerContent
import com.l2b.vendor.core.ui.drawer.ProfileMenuHeaderCard
import com.l2b.vendor.core.ui.drawer.ProfileMenuItem
import com.l2b.vendor.app.R
import com.l2b.vendor.core.ui.importcsv.L2BImportCsvBlock
import com.l2b.vendor.core.ui.layout.SectionHeader
import com.l2b.vendor.core.ui.permission.L2BPermissionToggleRow
import com.l2b.vendor.core.ui.request.L2BRequestActionCard
import com.l2b.vendor.core.ui.state.ScreenState
import com.l2b.vendor.core.ui.state.ScreenStateView
import com.l2b.vendor.core.ui.status.L2BSuccessStatusCard

@Composable
fun ComponentCatalog(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        Text("L2B Component Catalog", style = L2BTheme.typography.pageTitle)
        catalogSection("Buttons") {
            L2BPrimaryButton(text = "Primary", onClick = {})
            L2BHelpButton(onClick = {}, modifier = Modifier.padding(top = 8.dp))
            L2BTextButton(text = "Text action", onClick = {})
            L2BAcceptDeclineRow(onDecline = {}, onAccept = {}, modifier = Modifier.padding(top = 8.dp))
        }
        catalogSection("Inputs") {
            L2BSearchField(value = "", onValueChange = {}, placeholder = "Search")
            var otpDigits by remember { mutableStateOf(List(4) { "" }) }
            L2BOtpField(
                digits = otpDigits,
                onDigitChange = { i, v ->
                    otpDigits = otpDigits.toMutableList().also { it[i] = v }
                },
                modifier = Modifier.padding(top = 8.dp),
            )
            L2BAmountChipRow(
                amounts = listOf("500", "1000", "2000"),
                selectedAmount = "500",
                onAmountSelected = {},
                modifier = Modifier.padding(top = 8.dp),
            )
            var stepperValue by remember { mutableIntStateOf(2000) }
            L2BNumericStepper(
                value = stepperValue,
                onIncrement = { stepperValue += 100 },
                onDecrement = { stepperValue = (stepperValue - 100).coerceAtLeast(0) },
                modifier = Modifier.padding(top = 8.dp),
            )
            L2BDocumentUploadField(
                label = "Upload PAN Card *",
                onClick = {},
                modifier = Modifier.padding(top = 8.dp),
            )
            L2BDocumentUploadField(
                label = "Upload Aadhar Card *",
                uploaded = true,
                uploadedLabel = "aadhar_front.pdf",
                onClick = {},
                modifier = Modifier.padding(top = 8.dp),
            )
        }
        catalogSection("Controls") {
            var checked by remember { mutableStateOf(true) }
            L2BSwitch(checked = checked, onCheckedChange = { checked = it })
            L2BCheckbox(checked = checked, onCheckedChange = { checked = it })
            L2BRadio(selected = checked, onClick = { checked = true })
        }
        catalogSection("Navigation") {
            var tab by remember { mutableIntStateOf(0) }
            L2BPillTabs(
                tabs = listOf("Upcoming", "Active", "Completed"),
                selectedIndex = tab,
                onTabSelected = { tab = it },
            )
            L2BTopBar(title = "Screen title", onBackClick = {}, onHelpClick = {})
            val navItems = listOf(
                L2BBottomNavEntry("Home", Icons.Default.Home),
                L2BBottomNavEntry("Profile", Icons.Default.Person),
            )
            L2BBottomNavBar(items = navItems, selectedIndex = 0, onItemClick = {})
            L2BVerticalActionRail(
                actions = listOf(Icons.Default.Edit to {}, Icons.Default.Build to {}),
                modifier = Modifier.padding(top = 8.dp),
            )
        }
        catalogSection("Chips & badges") {
            var segment by remember { mutableIntStateOf(0) }
            L2BSegmentedChips(
                labels = listOf("Upcoming", "Active", "Completed"),
                selectedIndex = segment,
                onSelected = { segment = it },
            )
            L2BStatusChip("Active", L2BStatusChipStyle.Active, modifier = Modifier.padding(top = 8.dp))
            L2BStatusChip("Pending", L2BStatusChipStyle.Pending, modifier = Modifier.padding(top = 8.dp))
            L2BCountBadge("3", modifier = Modifier.padding(top = 8.dp))
        }
        catalogSection("Cards") {
            L2BKpiCard(label = "Revenue", value = "₹12,400")
            L2BWalletGradientCard(label = "Wallet balance", amount = "₹8,200", modifier = Modifier.padding(top = 8.dp))
            L2BMachineSummaryCard(
                title = "Excavator XL",
                subtitle = "Booking #1042",
                location = "Site A",
                modifier = Modifier.padding(top = 8.dp),
            )
            L2BRoleSelectionCard(title = "Vendor", onClick = {}, modifier = Modifier.padding(top = 8.dp))
            L2BElevatedListCard(modifier = Modifier.padding(top = 8.dp)) {
                Text("Generic elevated card", style = L2BTheme.typography.subTitle)
            }
        }
        catalogSection("Patterns") {
            SectionHeader(title = "Recent bookings", actionLabel = "See all", onActionClick = {})
            L2BSuccessStatusCard(
                title = "Success",
                message = "Your request was submitted.",
                onOk = {},
                modifier = Modifier.padding(top = 8.dp),
            )
            L2BRequestActionCard(
                title = "Crane 200T",
                subtitle = "Extension request",
                message = "Customer requested 2 extra days.",
                onAccept = {},
                onDecline = {},
                modifier = Modifier.padding(top = 8.dp),
            )
            BillSummaryBlock(
                items = listOf(
                    BillLineItem("Subtotal", "₹1,000"),
                    BillLineItem("Tax", "₹180"),
                ),
                totalLabel = "Total",
                totalAmount = "₹1,180",
                modifier = Modifier.padding(top = 8.dp),
            )
            ExpandableDetailsSection(
                title = "Details",
                modifier = Modifier.padding(top = 8.dp),
                expandedContent = {
                    Text("Expanded line items and notes.", style = L2BTheme.typography.subTitle)
                },
            )
            L2BImportCsvBlock(onBrowseClick = {}, onSampleLinkClick = {}, modifier = Modifier.padding(top = 8.dp))
            val days = (1..28).map { CalendarDayCell(day = it, selected = it == 14) } +
                List(7) { CalendarDayCell(day = 0, inMonth = false) }
            L2BCalendarMonth(monthLabel = "June 2026", days = days, modifier = Modifier.padding(top = 8.dp))
            ProfileMenuDrawerContent(
                menuItems = listOf(
                    ProfileMenuItem("Account", Icons.Outlined.Person, {}),
                    ProfileMenuItem("Settings", Icons.Outlined.Settings, {}),
                ),
                onLogout = {},
                header = {
                    ProfileMenuHeaderCard(
                        name = "Ramesh Reddy",
                        companyId = "10298",
                        photoRes = R.drawable.ic_vendor_profile_photo,
                    )
                },
                modifier = Modifier.padding(top = 8.dp),
            )
            L2BPermissionToggleRow(
                title = "Notifications",
                subtitle = "Booking updates",
                checked = true,
                onCheckedChange = {},
                modifier = Modifier.padding(top = 8.dp),
            )
            ScreenStateView(
                state = ScreenState.Empty,
                emptyMessage = "No items",
                modifier = Modifier.padding(top = 8.dp),
            )
            L2BIconButton(icon = Icons.Default.Search, onClick = {}, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

@Composable
private fun catalogSection(title: String, content: @Composable () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = title, style = L2BTheme.typography.title, color = MaterialTheme.colorScheme.primary)
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        content()
    }
}

@Preview(showBackground = true)
@Composable
private fun ComponentCatalogPreview() {
    AppTheme { ComponentCatalog() }
}
