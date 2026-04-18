package com.smartsarisari.pos.ui.screens.manual

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.smartsarisari.pos.ui.navigation.Screen
import com.smartsarisari.pos.ui.theme.*
import com.smartsarisari.pos.ui.viewmodel.PosViewModel

/**
 * Fully redesigned User Manual with detailed visual mock screenshots
 * that show actual system features, UI elements, and workflows.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserManualScreen(
    navController: NavController,
    viewModel: PosViewModel = viewModel()
) {
    var activeSection by remember { mutableStateOf<Int?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = null,
                            tint = PrimaryGreen,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("User Manual", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate(Screen.Dashboard.route) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back to Dashboard")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Surface,
                    titleContentColor = TextPrimary
                )
            )
        },
        containerColor = Background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            WelcomeBanner()
            QuickNavGrid { sectionIndex ->
                activeSection = if (activeSection == sectionIndex) null else sectionIndex
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 1: GETTING STARTED
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 1, title = "Getting Started",
                icon = Icons.Default.RocketLaunch, color = PrimaryGreen,
                isExpanded = activeSection == 1,
                onToggle = { activeSection = if (activeSection == 1) null else 1 }
            ) {
                StepList(steps = listOf(
                    StepItem("Open the App", "Launch Smart Sari-Sari POS from your home screen. You will see the intro screen with the app logo and feature overview."),
                    StepItem("Tap \"Get Started\"", "Press the white Get Started button at the bottom of the intro screen to enter the app."),
                    StepItem("Explore the Dashboard", "The Dashboard is your home base. It shows today's sales, low stock alerts, and quick action buttons.")
                ))
                Spacer(modifier = Modifier.height(12.dp))
                ScreenshotDashboard()
                Spacer(modifier = Modifier.height(12.dp))
                TipBox(text = "First time? The app comes pre-loaded with sample products so you can explore immediately. Go to Settings to customize your store details.")
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 2: POINT OF SALE (POS)
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 2, title = "Point of Sale (POS)",
                icon = Icons.Default.ShoppingCart, color = SecondaryBlue,
                isExpanded = activeSection == 2,
                onToggle = { activeSection = if (activeSection == 2) null else 2 }
            ) {
                Text("The POS screen is where you process customer purchases. Follow these steps:", style = MaterialTheme.typography.bodySmall, color = TextPrimary, lineHeight = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                StepList(steps = listOf(
                    StepItem("Find the Product", "Use the search bar at the top to search by product name or barcode. Type at least 2 characters and results appear instantly. You can also tap the barcode icon to scan."),
                    StepItem("Add to Cart", "Tap on any product to add it. The cart counter in the top-right updates. Tap + or - buttons to adjust quantities."),
                    StepItem("Review Your Cart", "Scroll down to see the cart section. Each item shows its name, unit price, quantity, and subtotal. The total is shown at the bottom."),
                    StepItem("Choose Payment Type", "Tap the green \"Pay\" button. Choose between Cash and Credit (Utang). For credit, enter the customer name. The transaction is saved and stock is updated."),
                    StepItem("Clear the Cart", "Tap the trash icon to remove all items from the cart if you need to start over.")
                ))
                Spacer(modifier = Modifier.height(12.dp))
                ScreenshotPos()
                Spacer(modifier = Modifier.height(12.dp))
                ScreenshotCheckout()
                Spacer(modifier = Modifier.height(12.dp))
                WarningBox(text = "You cannot edit a transaction after it is created. Double-check items and quantities before confirming payment.")
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 3: INVENTORY MANAGEMENT
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 3, title = "Inventory Management",
                icon = Icons.Default.Inventory2, color = PrimaryGreen,
                isExpanded = activeSection == 3,
                onToggle = { activeSection = if (activeSection == 3) null else 3 }
            ) {
                SubHeading("Viewing Your Products")
                Text("The Inventory screen displays all your products in a searchable list. Each product card shows the item name, price, category badge, and stock quantity with a colored indicator.", style = MaterialTheme.typography.bodySmall, color = TextPrimary, lineHeight = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                SubHeading("Adding a New Product")
                StepList(steps = listOf(
                    StepItem("Open Add Item", "Tap the \"+\" (plus) button in the top-right of the Inventory screen."),
                    StepItem("Fill in Details", "Enter: Product Name, Price, Initial Stock quantity, Category (from dropdown), and optionally a Barcode number."),
                    StepItem("Save the Item", "Tap \"Save Item\". The product is immediately available in POS and Inventory.")
                ))
                Spacer(modifier = Modifier.height(16.dp))
                SubHeading("Editing a Product")
                StepList(steps = listOf(
                    StepItem("Select the Item", "Tap on any product card in the Inventory list."),
                    StepItem("Edit Fields", "You can change the name, price, and category. Tap \"Save Changes\" when done.")
                ))
                Spacer(modifier = Modifier.height(16.dp))
                SubHeading("Restocking (Stock In)")
                StepList(steps = listOf(
                    StepItem("Quick Restock", "Tap the package icon on any product card to instantly add 10 units."),
                    StepItem("Custom Quantity", "Tap the product card, then tap \"Stock In\" and enter the exact number of units to add.")
                ))
                Spacer(modifier = Modifier.height(12.dp))
                ScreenshotInventory()
                Spacer(modifier = Modifier.height(12.dp))
                ScreenshotAddItem()
                Spacer(modifier = Modifier.height(12.dp))
                TipBox(text = "Set up a Low Stock Threshold in Settings (default: 5). Items at or below this level appear with a red badge in your Dashboard alerts.")
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 4: CREDITS (UTANG) TRACKING
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 4, title = "Credits (Utang) Tracking",
                icon = Icons.Default.CreditCard, color = WarningAmber,
                isExpanded = activeSection == 4,
                onToggle = { activeSection = if (activeSection == 4) null else 4 }
            ) {
                Text("The Credits (Utang) feature helps you track what customers owe. This is common in Philippine sari-sari stores where neighbors buy on credit.", style = MaterialTheme.typography.bodySmall, color = TextPrimary, lineHeight = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                SubHeading("Recording a Credit Sale")
                StepList(steps = listOf(
                    StepItem("Add Items to Cart", "Go to POS, add the customer's items to the cart as usual."),
                    StepItem("Choose Credit Payment", "Tap \"Pay\" and select \"Credit (Utang)\" as the payment method."),
                    StepItem("Enter Customer Name", "Type the customer's name. This is required for credit transactions so you can track who owes what."),
                    StepItem("Confirm Transaction", "Tap \"Confirm\". The transaction is saved with a \"Pending\" status and appears in the Credits screen.")
                ))
                Spacer(modifier = Modifier.height(16.dp))
                SubHeading("Settling a Credit")
                StepList(steps = listOf(
                    StepItem("Open Credits Screen", "Tap the \"Credits\" tab in the bottom navigation."),
                    StepItem("Find the Customer", "Use the search bar or scroll through the list to find the customer's pending transaction."),
                    StepItem("Settle the Balance", "Tap \"Settle Credit\" next to the transaction. The status changes to \"Paid\" and the amount is removed from your outstanding receivables.")
                ))
                Spacer(modifier = Modifier.height(12.dp))
                ScreenshotCredits()
                Spacer(modifier = Modifier.height(12.dp))
                WarningBox(text = "Always record the customer name clearly when making a credit sale. This is your only reference for collecting payments later.")
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 5: REPORTS & ANALYTICS
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 5, title = "Reports & Analytics",
                icon = Icons.Default.BarChart, color = SecondaryBlue,
                isExpanded = activeSection == 5,
                onToggle = { activeSection = if (activeSection == 5) null else 5 }
            ) {
                Text("The Reports screen gives you a clear picture of your store's financial performance at a glance.", style = MaterialTheme.typography.bodySmall, color = TextPrimary, lineHeight = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                SubHeading("Income Summary")
                StepList(steps = listOf(
                    StepItem("View Time Ranges", "Four summary cards show income for: Today, This Week, This Month, and This Year. Today's figure is highlighted in green."),
                    StepItem("7-Day Revenue Chart", "A bar chart displays your daily income for the past 7 days. This helps you spot peak sales days and slow periods."),
                    StepItem("Top 5 Best Sellers", "See your most popular products ranked by units sold. The #1 item has a gold badge.")
                ))
                Spacer(modifier = Modifier.height(16.dp))
                SubHeading("Using Reports to Grow")
                Text("Regularly checking your reports helps you:\n  - Identify which products to restock before they run out\n  - Understand your best and worst sales days\n  - Track progress toward your monthly income target\n  - Make smarter buying decisions from suppliers", style = MaterialTheme.typography.bodySmall, color = TextPrimary, lineHeight = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                ScreenshotReports()
                Spacer(modifier = Modifier.height(12.dp))
                TipBox(text = "Check your reports at the end of each day to stay on top of your store's performance. The monthly target default is 15,000 PHP.")
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 6: SETTINGS & CUSTOMIZATION
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 6, title = "Settings & Customization",
                icon = Icons.Default.Settings, color = PrimaryGreen,
                isExpanded = activeSection == 6,
                onToggle = { activeSection = if (activeSection == 6) null else 6 }
            ) {
                SubHeading("Store Information")
                Text("Set your store name, owner name, contact number, and address. These details are displayed on printed receipts.", style = MaterialTheme.typography.bodySmall, color = TextPrimary, lineHeight = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                SubHeading("Receipt Settings")
                Text("Customize the header and footer messages that appear on receipts. You can also enable auto-print so receipts print automatically after every sale.", style = MaterialTheme.typography.bodySmall, color = TextPrimary, lineHeight = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                SubHeading("Inventory Alerts")
                Text("Set the Low Stock Threshold (1-50 units). When an item's stock falls to or below this number, it will be flagged on the Dashboard with a red badge.", style = MaterialTheme.typography.bodySmall, color = TextPrimary, lineHeight = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                SubHeading("Notifications & Sound")
                Text("Toggle sound effects on or off for transaction confirmations. Enable or disable low stock push notifications.", style = MaterialTheme.typography.bodySmall, color = TextPrimary, lineHeight = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                ScreenshotSettings()
                Spacer(modifier = Modifier.height(12.dp))
                WarningBox(text = "The \"Clear All Data\" button permanently deletes ALL your products, transactions, and settings. Use this only if you want to start completely fresh.")
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 7: BARCODE SCANNING
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 7, title = "Barcode Scanning",
                icon = Icons.Default.QrCodeScanner, color = SecondaryBlue,
                isExpanded = activeSection == 7,
                onToggle = { activeSection = if (activeSection == 7) null else 7 }
            ) {
                Text("Speed up your checkout process by scanning product barcodes instead of manually searching.", style = MaterialTheme.typography.bodySmall, color = TextPrimary, lineHeight = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                SubHeading("How to Scan")
                StepList(steps = listOf(
                    StepItem("Set Up Barcodes", "First, make sure your products have barcode numbers. Go to Inventory, edit a product, and enter its barcode in the Barcode field."),
                    StepItem("Open the Scanner", "From the POS screen, tap the barcode icon in the search bar. The camera will open."),
                    StepItem("Scan the Product", "Point your phone's camera at the barcode. The app will automatically detect it and add the matching product to your cart."),
                    StepItem("Confirm Addition", "A toast message confirms the product was added. Repeat for additional items.")
                ))
                Spacer(modifier = Modifier.height(12.dp))
                ScreenshotBarcodeScanner()
                Spacer(modifier = Modifier.height(12.dp))
                TipBox(text = "For best scanning results, hold the barcode 15-20cm away from the camera in good lighting. Avoid glare or shadows on the barcode.")
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 8: TIPS & BEST PRACTICES
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 8, title = "Tips & Best Practices",
                icon = Icons.Default.Lightbulb, color = WarningAmber,
                isExpanded = activeSection == 8,
                onToggle = { activeSection = if (activeSection == 8) null else 8 }
            ) {
                BestPracticeItem(Icons.Default.Schedule, "Check Reports Daily", "Spend 2 minutes each evening reviewing your daily sales and checking for low stock items. This habit prevents stockouts.")
                BestPracticeItem(Icons.Default.Label, "Use Categories", "Organize products into categories (Beverages, Snacks, etc.) so you can find and manage them faster in Inventory.")
                BestPracticeItem(Icons.Default.Person, "Record Customer Names", "Always enter clear, unique customer names for credit transactions. Avoid nicknames that could be confused between different people.")
                BestPracticeItem(Icons.Default.QrCodeScanner, "Add Barcodes", "Adding barcodes to your products speeds up checkout significantly. Scan barcodes directly from the POS search bar.")
                BestPracticeItem(Icons.Default.Backup, "Backup Regularly", "Use the backup feature in Settings to export your data. Keep a copy on an external storage device in case you change phones.")
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 9: FAQ
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 9, title = "Frequently Asked Questions",
                icon = Icons.Default.QuestionAnswer, color = PrimaryGreen,
                isExpanded = activeSection == 9,
                onToggle = { activeSection = if (activeSection == 9) null else 9 }
            ) {
                FaqQuestion("Can I use this app without an internet connection?", "Yes! Smart Sari-Sari POS works completely offline. All data is stored on your device. You only need internet if you want to back up data to cloud storage.")
                Spacer(modifier = Modifier.height(10.dp))
                FaqQuestion("How do I move my data to a new phone?", "Go to Settings > Backup & Restore. Export your data to a file, transfer it to your new phone, and import it there. Alternatively, use the backup feature.")
                Spacer(modifier = Modifier.height(10.dp))
                FaqQuestion("Can I edit a transaction after it is created?", "No, transactions cannot be edited once created to maintain data integrity. However, you can view full transaction details in Transaction History. If a mistake was made, adjust inventory manually.")
                Spacer(modifier = Modifier.height(10.dp))
                FaqQuestion("What happens if I clear all data?", "Clearing all data permanently deletes every product, transaction, credit record, and setting from the app. This action cannot be undone. Always backup first!")
                Spacer(modifier = Modifier.height(10.dp))
                FaqQuestion("How many products can I add?", "There is no hard limit. The app uses a local SQLite database that can handle thousands of products. For best performance, keep your inventory under 10,000 active items.")
                Spacer(modifier = Modifier.height(10.dp))
                FaqQuestion("Does the app support receipt printing?", "The app can generate receipts with your store details. For physical printing, connect a compatible Bluetooth thermal printer and enable auto-print in Settings.")
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// ═══════════════════════════════════════════════════════════════
// DETAILED VISUAL SCREENSHOT COMPOSABLES
// ═══════════════════════════════════════════════════════════════

/** Phone frame wrapper for all screenshots */
@Composable
private fun PhoneFrame(
    title: String,
    label: String,
    heightDp: Int = 420,
    content: @Composable () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Label row
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(SecondaryBlue)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = SecondaryBlue)
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(SecondaryBlueContainer).padding(horizontal = 6.dp, vertical = 2.dp)) {
                Text("SCREENSHOT", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = SecondaryBlue, letterSpacing = 0.5.sp)
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        // Phone body
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(heightDp.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A2E)),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize().padding(4.dp)) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Status bar
                    PhoneStatusBar()
                    // Screen content
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFFF4F6F8)),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        content()
                    }
                    // Bottom nav
                    PhoneBottomNav()
                }
                // Home indicator
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset(y = (-4).dp)
                        .width(80.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(Color.White.copy(alpha = 0.3f))
                )
            }
        }
    }
}

/** Status bar mock */
@Composable
private fun PhoneStatusBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1A1A2E))
            .padding(horizontal = 20.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("9:41", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(Icons.Default.SignalCellularAlt, null, tint = Color.White, modifier = Modifier.size(10.dp))
            Icon(Icons.Default.Wifi, null, tint = Color.White, modifier = Modifier.size(10.dp))
            Icon(Icons.Default.BatteryFull, null, tint = Color.White, modifier = Modifier.size(10.dp))
        }
    }
}

/** Bottom nav bar mock */
@Composable
private fun PhoneBottomNav() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        listOf(
            Icons.Default.Home to "Home",
            Icons.Default.ShoppingCart to "POS",
            Icons.Default.Inventory2 to "Items",
            Icons.Default.CreditCard to "Credits",
            Icons.Default.BarChart to "Reports"
        ).forEachIndexed { index, (icon, label) ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(icon, null, tint = if (index == 0) PrimaryGreen else Color(0xFFAAAAAA), modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.height(1.dp))
                Text(label, fontSize = 7.sp, color = if (index == 0) PrimaryGreen else Color(0xFFAAAAAA))
            }
        }
    }
}

// ─── 1. DASHBOARD SCREENSHOT ────────────────────────────────

@Composable
private fun ScreenshotDashboard() {
    PhoneFrame(title = "Dashboard - Home Screen", label = "DASHBOARD", heightDp = 500) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Greeting
            Text("Good Morning!", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
            Text("Here's your store overview", fontSize = 8.sp, color = TextSubdued)

            // Today's Sales Card (gradient)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(68.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Brush.horizontalGradient(listOf(PrimaryGreen, Color(0xFF00A87D))))
                    .padding(10.dp)
            ) {
                Column {
                    Text("Today's Sales", fontSize = 8.sp, color = Color.White.copy(alpha = 0.85f))
                    Spacer(modifier = Modifier.height(2.dp))
                    Text("2,450.00", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text("15 transactions", fontSize = 8.sp, color = Color.White.copy(alpha = 0.75f))
                }
                // Mini sparkline
                Column(modifier = Modifier.align(Alignment.BottomEnd)) {
                    Icon(Icons.Default.TrendingUp, null, tint = Color.White.copy(alpha = 0.6f), modifier = Modifier.size(16.dp))
                }
            }

            // Low Stock Alert Row
            Row(
                modifier = Modifier.fillMaxWidth().height(36.dp).clip(RoundedCornerShape(8.dp)).background(CriticalRedContainer).padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Warning, null, tint = CriticalRed, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("3 items low on stock", fontSize = 9.sp, fontWeight = FontWeight.Medium, color = CriticalRed)
                Spacer(modifier = Modifier.weight(1f))
                Text("View >", fontSize = 8.sp, fontWeight = FontWeight.SemiBold, color = CriticalRed)
            }

            // Quick Actions 2x2 Grid
            Text("Quick Actions", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
            Row(
                modifier = Modifier.fillMaxWidth().height(58.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                QuickActionCard(Icons.Default.PointOfSale, "New\nTransaction", PrimaryGreen, Modifier.weight(1f))
                QuickActionCard(Icons.Default.History, "Transaction\nHistory", SecondaryBlue, Modifier.weight(1f))
            }
            Row(
                modifier = Modifier.fillMaxWidth().height(58.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                QuickActionCard(Icons.Default.AddBox, "Add\nProduct", Color(0xFF6C5CE7), Modifier.weight(1f))
                QuickActionCard(Icons.Default.Assessment, "View\nReports", WarningAmber, Modifier.weight(1f))
            }

            // Recent Transactions
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Recent Transactions", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                Text("View All", fontSize = 8.sp, color = PrimaryGreen)
            }
            // Transaction items
            MiniTransactionRow("Maria Santos", "2 items", "85.00", "Cash")
            MiniTransactionRow("Juan Dela Cruz", "1 item", "25.00", "Credit")
            MiniTransactionRow("Ana Reyes", "4 items", "150.00", "Cash")
        }
    }
}

@Composable
private fun QuickActionCard(icon: ImageVector, label: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.size(28.dp).clip(RoundedCornerShape(8.dp)).background(color.copy(alpha = 0.12f)), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = color, modifier = Modifier.size(14.dp))
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(label, fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextPrimary, lineHeight = 11.sp)
        }
    }
}

@Composable
private fun MiniTransactionRow(name: String, items: String, amount: String, status: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(24.dp).clip(CircleShape).background(PrimaryGreenContainer), contentAlignment = Alignment.Center) {
                    Text(name.first().toString(), fontSize = 9.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                }
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text(name, fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
                    Text(items, fontSize = 7.sp, color = TextSubdued)
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("$amount", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                Box(modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(if (status == "Cash") PrimaryGreenContainer else WarningAmberContainer).padding(horizontal = 4.dp, vertical = 1.dp)) {
                    Text(status, fontSize = 6.sp, fontWeight = FontWeight.Bold, color = if (status == "Cash") PrimaryGreen else WarningAmber)
                }
            }
        }
    }
}

// ─── 2. POS SCREENSHOT ──────────────────────────────────────

@Composable
private fun ScreenshotPos() {
    PhoneFrame(title = "POS - Product Grid & Cart", label = "POS SCREEN", heightDp = 540) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Top bar
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Point of Sale", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                Spacer(modifier = Modifier.weight(1f))
                // Cart badge
                Box(modifier = Modifier.size(22.dp).clip(CircleShape).background(PrimaryGreen), contentAlignment = Alignment.Center) {
                    Text("3", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            // Search bar
            Row(
                modifier = Modifier.fillMaxWidth().height(28.dp).clip(RoundedCornerShape(8.dp)).background(Color.White).border(1.dp, BorderDefault, RoundedCornerShape(8.dp)).padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Search, null, tint = TextDisabled, modifier = Modifier.size(12.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Search products or scan barcode...", fontSize = 8.sp, color = TextDisabled)
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Default.QrCodeScanner, null, tint = PrimaryGreen, modifier = Modifier.size(14.dp))
            }

            // Category chips
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf("All", "Beverages", "Snacks", "Rice", "Canned", "Noodles").forEachIndexed { i, cat ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (i == 0) PrimaryGreen else SurfaceSunken)
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(cat, fontSize = 7.sp, fontWeight = if (i == 0) FontWeight.Bold else FontWeight.Normal, color = if (i == 0) Color.White else TextSubdued)
                    }
                }
            }

            // Product Grid (2 columns)
            Text("Products (15)", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                MiniProductCard("Coca-Cola 1L", "45.00", "24 in stock", Modifier.weight(1f))
                MiniProductCard("Lucky Me Noodles", "12.00", "50 in stock", Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(2.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                MiniProductCard("Rice 5kg", "280.00", "8 in stock", Modifier.weight(1f))
                MiniProductCard("Palmolive Soap", "28.00", "15 in stock", Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.weight(1f))

            // Cart Section Header
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.ShoppingCart, null, tint = PrimaryGreen, modifier = Modifier.size(12.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Cart (3 items)", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Default.Delete, null, tint = CriticalRed, modifier = Modifier.size(12.dp))
            }

            // Cart items
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(containerColor = Surface)) {
                Column(modifier = Modifier.padding(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    MiniCartItemRow("Coca-Cola 1L", "45.00", "x2", "90.00")
                    MiniCartItemRow("Lucky Me Noodles", "12.00", "x3", "36.00")
                    MiniCartItemRow("Palmolive Soap", "28.00", "x1", "28.00")
                    HorizontalDivider(color = BorderDefault)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Total", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text("154.00", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                    }
                }
            }

            // Pay button
            Box(
                modifier = Modifier.fillMaxWidth().height(30.dp).clip(RoundedCornerShape(10.dp)).background(PrimaryGreen),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Pay  154.00", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun MiniProductCard(name: String, price: String, stock: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(52.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Column(modifier = Modifier.padding(6.dp)) {
            // Product icon placeholder
            Box(modifier = Modifier.fillMaxWidth().height(18.dp).clip(RoundedCornerShape(4.dp)).background(PrimaryGreenContainer), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.ShoppingBag, null, tint = PrimaryGreen.copy(alpha = 0.5f), modifier = Modifier.size(10.dp))
            }
            Spacer(modifier = Modifier.height(3.dp))
            Text(name, fontSize = 7.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(price, fontSize = 8.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                Text(stock, fontSize = 6.sp, color = TextSubdued)
            }
        }
    }
}

@Composable
private fun MiniCartItemRow(name: String, price: String, qty: String, subtotal: String) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        Column(modifier = Modifier.weight(1f)) {
            Text(name, fontSize = 7.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
            Text(price, fontSize = 6.sp, color = TextSubdued)
        }
        Box(modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(PrimaryGreenContainer).padding(horizontal = 4.dp, vertical = 1.dp)) {
            Text(qty, fontSize = 7.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
        }
        Text(subtotal, fontSize = 8.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
    }
}

// ─── 3. CHECKOUT SCREENSHOT ─────────────────────────────────

@Composable
private fun ScreenshotCheckout() {
    PhoneFrame(title = "Checkout - Payment Dialog", label = "CHECKOUT", heightDp = 420) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Title bar
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.ArrowBack, null, tint = TextPrimary, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Checkout", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
            }

            // Payment type toggle
            Row(modifier = Modifier.fillMaxWidth().height(34.dp).clip(RoundedCornerShape(8.dp)).background(SurfaceSunken).padding(3.dp)) {
                Box(modifier = Modifier.weight(1f).height(28.dp).clip(RoundedCornerShape(6.dp)).background(PrimaryGreen), contentAlignment = Alignment.Center) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AttachMoney, null, tint = Color.White, modifier = Modifier.size(10.dp))
                        Spacer(modifier = Modifier.width(3.dp))
                        Text("Cash", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
                Box(modifier = Modifier.weight(1f).height(28.dp).clip(RoundedCornerShape(6.dp)), contentAlignment = Alignment.Center) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CreditCard, null, tint = TextSubdued, modifier = Modifier.size(10.dp))
                        Spacer(modifier = Modifier.width(3.dp))
                        Text("Credit (Utang)", fontSize = 9.sp, color = TextSubdued)
                    }
                }
            }

            // Customer name field
            Column {
                Text("Customer Name (Optional)", fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextSubdued)
                Spacer(modifier = Modifier.height(3.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().height(26.dp).clip(RoundedCornerShape(6.dp)).background(Color.White).border(1.dp, BorderDefault, RoundedCornerShape(6.dp)).padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Enter customer name...", fontSize = 8.sp, color = TextDisabled)
                }
            }

            // Order Summary Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = Surface)
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text("Order Summary", fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                    Spacer(modifier = Modifier.height(8.dp))
                    MiniCartItemRow("Coca-Cola 1L", "45.00", "x2", "90.00")
                    MiniCartItemRow("Lucky Me Noodles", "12.00", "x3", "36.00")
                    MiniCartItemRow("Palmolive Soap", "28.00", "x1", "28.00")
                    HorizontalDivider(color = BorderDefault, modifier = Modifier.padding(vertical = 4.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Subtotal", fontSize = 8.sp, color = TextSubdued)
                        Text("154.00", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Total", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text("154.00", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Confirm Button
            Box(
                modifier = Modifier.fillMaxWidth().height(34.dp).clip(RoundedCornerShape(10.dp)).background(PrimaryGreen),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, null, tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Confirm Payment", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

// ─── 4. INVENTORY SCREENSHOT ────────────────────────────────

@Composable
private fun ScreenshotInventory() {
    PhoneFrame(title = "Inventory - Product List", label = "INVENTORY", heightDp = 480) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Title
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Inventory", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                Spacer(modifier = Modifier.weight(1f))
                Text("15 items", fontSize = 8.sp, color = TextSubdued)
                // Add button
                Box(modifier = Modifier.size(22.dp).clip(CircleShape).background(PrimaryGreen), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Add, null, tint = Color.White, modifier = Modifier.size(12.dp))
                }
            }

            // Search bar
            Row(
                modifier = Modifier.fillMaxWidth().height(26.dp).clip(RoundedCornerShape(8.dp)).background(Color.White).border(1.dp, BorderDefault, RoundedCornerShape(8.dp)).padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Search, null, tint = TextDisabled, modifier = Modifier.size(11.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Search inventory...", fontSize = 8.sp, color = TextDisabled)
            }

            // Filter chips
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf("All (15)", "Beverages", "Snacks", "Rice", "Canned").forEachIndexed { i, cat ->
                    Box(
                        modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(if (i == 0) PrimaryGreen else SurfaceSunken).padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(cat, fontSize = 7.sp, fontWeight = if (i == 0) FontWeight.Bold else FontWeight.Normal, color = if (i == 0) Color.White else TextSubdued)
                    }
                }
            }

            // Stat cards row
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(PrimaryGreenContainer).padding(6.dp)) {
                    Column {
                        Text("Total Items", fontSize = 7.sp, color = TextSubdued)
                        Text("15", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                    }
                }
                Box(modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(CriticalRedContainer).padding(6.dp)) {
                    Column {
                        Text("Low Stock", fontSize = 7.sp, color = TextSubdued)
                        Text("3", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = CriticalRed)
                    }
                }
            }

            // Product items
            Text("Products", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
            MiniInventoryItem("Coca-Cola 1L", "45.00", 24, "Beverages", "ACTIVE")
            MiniInventoryItem("Lucky Me Noodles", "12.00", 50, "Noodles", "ACTIVE")
            MiniInventoryItem("Rice 5kg", "280.00", 3, "Rice Meals", "LOW")
            MiniInventoryItem("Corned Beef", "42.00", 8, "Canned Goods", "ACTIVE")
            MiniInventoryItem("Palmolive Soap", "28.00", 15, "Personal Care", "ACTIVE")
        }
    }
}

@Composable
private fun MiniInventoryItem(name: String, price: String, stock: Int, category: String, status: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Product icon
            Box(modifier = Modifier.size(30.dp).clip(RoundedCornerShape(6.dp)).background(PrimaryGreenContainer), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Inventory2, null, tint = PrimaryGreen.copy(alpha = 0.6f), modifier = Modifier.size(14.dp))
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(name, fontSize = 8.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                    if (status == "LOW") {
                        Spacer(modifier = Modifier.width(4.dp))
                        Box(modifier = Modifier.clip(RoundedCornerShape(3.dp)).background(CriticalRedContainer).padding(horizontal = 3.dp, vertical = 1.dp)) {
                            Text("LOW", fontSize = 5.sp, fontWeight = FontWeight.Bold, color = CriticalRed)
                        }
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(category, fontSize = 7.sp, color = TextSubdued)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Stock: $stock", fontSize = 7.sp, color = if (stock <= 5) CriticalRed else TextSubdued, fontWeight = if (stock <= 5) FontWeight.Bold else FontWeight.Normal)
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(price, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                // Restock icon
                Icon(Icons.Default.AddShoppingCart, null, tint = PrimaryGreen.copy(alpha = 0.5f), modifier = Modifier.size(14.dp))
            }
        }
    }
}

// ─── 5. ADD ITEM SCREENSHOT ─────────────────────────────────

@Composable
private fun ScreenshotAddItem() {
    PhoneFrame(title = "Add New Product", label = "ADD ITEM", heightDp = 480) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Title
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.ArrowBack, null, tint = TextPrimary, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Add New Product", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
            }

            // Barcode field
            Column {
                Text("Barcode", fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextSubdued)
                Spacer(modifier = Modifier.height(2.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().height(26.dp).clip(RoundedCornerShape(6.dp)).background(Color.White).border(1.dp, BorderDefault, RoundedCornerShape(6.dp)).padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("4801234567890", fontSize = 8.sp, color = TextPrimary)
                    Spacer(modifier = Modifier.weight(1f))
                    Icon(Icons.Default.QrCodeScanner, null, tint = PrimaryGreen, modifier = Modifier.size(12.dp))
                }
            }

            // Product Name field
            Column {
                Text("Product Name", fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextSubdued)
                Spacer(modifier = Modifier.height(2.dp))
                MiniFormField("Enter product name...")
            }

            // Price & Stock row
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Price", fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextSubdued)
                    Spacer(modifier = Modifier.height(2.dp))
                    MiniFormField("0.00")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Initial Stock", fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextSubdued)
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth().height(26.dp).clip(RoundedCornerShape(6.dp)).background(Color.White).border(1.dp, BorderDefault, RoundedCornerShape(6.dp)).padding(horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(modifier = Modifier.size(18.dp).clip(CircleShape).background(SurfaceSunken), contentAlignment = Alignment.Center) {
                            Text("-", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSubdued)
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("10", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                        Spacer(modifier = Modifier.width(4.dp))
                        Box(modifier = Modifier.size(18.dp).clip(CircleShape).background(PrimaryGreen), contentAlignment = Alignment.Center) {
                            Text("+", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }

            // Category
            Column {
                Text("Category", fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextSubdued)
                Spacer(modifier = Modifier.height(2.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().height(26.dp).clip(RoundedCornerShape(6.dp)).background(Color.White).border(1.dp, BorderDefault, RoundedCornerShape(6.dp)).padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Beverages", fontSize = 8.sp, color = TextPrimary)
                    Spacer(modifier = Modifier.weight(1f))
                    Icon(Icons.Default.KeyboardArrowDown, null, tint = TextSubdued, modifier = Modifier.size(10.dp))
                }
            }

            // Category chips
            Text("Quick Select", fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextSubdued)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf("Beverages", "Snacks", "Rice", "Canned", "Noodles", "Personal Care").forEachIndexed { i, cat ->
                    Box(modifier = Modifier.clip(RoundedCornerShape(10.dp)).background(if (i == 0) PrimaryGreen else SurfaceSunken).padding(horizontal = 6.dp, vertical = 2.dp)) {
                        Text(cat, fontSize = 6.sp, fontWeight = if (i == 0) FontWeight.Bold else FontWeight.Normal, color = if (i == 0) Color.White else TextSubdued)
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Save button
            Box(
                modifier = Modifier.fillMaxWidth().height(32.dp).clip(RoundedCornerShape(10.dp)).background(PrimaryGreen),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Save Item", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun MiniFormField(placeholder: String) {
    Row(
        modifier = Modifier.fillMaxWidth().height(26.dp).clip(RoundedCornerShape(6.dp)).background(Color.White).border(1.dp, BorderDefault, RoundedCornerShape(6.dp)).padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(placeholder, fontSize = 8.sp, color = TextDisabled)
    }
}

// ─── 6. CREDITS SCREENSHOT ──────────────────────────────────

@Composable
private fun ScreenshotCredits() {
    PhoneFrame(title = "Credits (Utang) Tracking", label = "CREDITS", heightDp = 480) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Title
            Text("Credits (Utang)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary)

            // Summary cards
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(modifier = Modifier.weight(1f).height(52.dp).clip(RoundedCornerShape(10.dp)).background(CriticalRedContainer).padding(8.dp)) {
                    Column {
                        Text("Total Receivable", fontSize = 7.sp, color = TextSubdued)
                        Text("1,850.00", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = CriticalRed)
                    }
                }
                Box(modifier = Modifier.weight(1f).height(52.dp).clip(RoundedCornerShape(10.dp)).background(WarningAmberContainer).padding(8.dp)) {
                    Column {
                        Text("Active Debtors", fontSize = 7.sp, color = TextSubdued)
                        Text("5", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = WarningAmber)
                    }
                }
            }

            // Search
            Row(
                modifier = Modifier.fillMaxWidth().height(26.dp).clip(RoundedCornerShape(8.dp)).background(Color.White).border(1.dp, BorderDefault, RoundedCornerShape(8.dp)).padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Search, null, tint = TextDisabled, modifier = Modifier.size(11.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Search by customer name...", fontSize = 8.sp, color = TextDisabled)
            }

            // Credit items
            Text("Pending Credits (5)", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
            MiniCreditItem("Maria Santos", "Apr 15, 2026", "Coca-Cola, Noodles x2", "127.00")
            MiniCreditItem("Juan Dela Cruz", "Apr 14, 2026", "Rice 5kg, Soap", "308.00")
            MiniCreditItem("Ana Reyes", "Apr 13, 2026", "Corned Beef, Sardines", "95.00")
            MiniCreditItem("Pedro Garcia", "Apr 12, 2026", "Coffee, Sugar, Creamer", "230.00")
            MiniCreditItem("Rosa Lim", "Apr 11, 2026", "Shampoo, Soap x3", "156.00")
        }
    }
}

@Composable
private fun MiniCreditItem(name: String, date: String, items: String, amount: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(22.dp).clip(CircleShape).background(WarningAmberContainer), contentAlignment = Alignment.Center) {
                        Text(name.first().toString(), fontSize = 8.sp, fontWeight = FontWeight.Bold, color = WarningAmber)
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text(name, fontSize = 8.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                        Text(date, fontSize = 6.sp, color = TextSubdued)
                    }
                }
                Text(amount, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = CriticalRed)
            }
            Spacer(modifier = Modifier.height(3.dp))
            Text(items, fontSize = 7.sp, color = TextSubdued)
            Spacer(modifier = Modifier.height(4.dp))
            // Settle button
            Box(
                modifier = Modifier.fillMaxWidth().height(20.dp).clip(RoundedCornerShape(6.dp)).background(PrimaryGreen),
                contentAlignment = Alignment.Center
            ) {
                Text("Settle Credit", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}

// ─── 7. REPORTS SCREENSHOT ──────────────────────────────────

@Composable
private fun ScreenshotReports() {
    PhoneFrame(title = "Reports & Analytics", label = "REPORTS", heightDp = 560) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Title
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Reports", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Default.Refresh, null, tint = PrimaryGreen, modifier = Modifier.size(14.dp))
            }

            // Income summary cards (2x2)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                MiniIncomeCard("Today", "2,450", true, Modifier.weight(1f))
                MiniIncomeCard("This Week", "12,800", false, Modifier.weight(1f))
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                MiniIncomeCard("This Month", "48,500", false, Modifier.weight(1f))
                MiniIncomeCard("This Year", "156,200", false, Modifier.weight(1f))
            }

            // 7-Day Revenue Bar Chart
            Text("7-Day Revenue", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
            Card(
                modifier = Modifier.fillMaxWidth().height(100.dp),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = Surface)
            ) {
                MiniBarChart()
            }

            // Top 5 Sellers
            Text("Top 5 Best Sellers", fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
            MiniSellerRow(1, "Coca-Cola 1L", 45, "2,025.00")
            MiniSellerRow(2, "Lucky Me Noodles", 38, "456.00")
            MiniSellerRow(3, "Rice 5kg", 22, "6,160.00")
            MiniSellerRow(4, "Palmolive Soap", 18, "504.00")
            MiniSellerRow(5, "Corned Beef", 15, "630.00")
        }
    }
}

@Composable
private fun MiniIncomeCard(label: String, amount: String, highlight: Boolean, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(46.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = if (highlight) PrimaryGreen else Surface)
    ) {
        Box(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Column {
                Text(label, fontSize = 7.sp, color = if (highlight) Color.White.copy(alpha = 0.8f) else TextSubdued)
                Text(amount, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = if (highlight) Color.White else TextPrimary)
            }
        }
    }
}

@Composable
private fun MiniBarChart() {
    val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    val values = listOf(0.35f, 0.55f, 0.45f, 0.70f, 0.85f, 0.60f, 0.95f)

    Box(
        modifier = Modifier.fillMaxSize().padding(10.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().fillMaxHeight(0.85f),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            days.forEachIndexed { index, day ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom
                ) {
                    Box(
                        modifier = Modifier
                            .width(20.dp)
                            .fillMaxHeight(values[index])
                            .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                            .background(
                                if (index == days.lastIndex) PrimaryGreen
                                else PrimaryGreen.copy(alpha = 0.4f)
                            )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(day, fontSize = 6.sp, color = TextSubdued)
                }
            }
        }
    }
}

@Composable
private fun MiniSellerRow(rank: Int, name: String, units: Int, revenue: String) {
    val medalColor = when (rank) {
        1 -> Color(0xFFFFD700)
        2 -> Color(0xFFC0C0C0)
        3 -> Color(0xFFCD7F32)
        else -> TextSubdued
    }
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Rank badge
        Box(modifier = Modifier.size(18.dp).clip(CircleShape).background(medalColor.copy(alpha = 0.2f)), contentAlignment = Alignment.Center) {
            Text("$rank", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = medalColor)
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text(name, fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextPrimary, modifier = Modifier.weight(1f))
        Text("${units} units", fontSize = 7.sp, color = TextSubdued)
        Spacer(modifier = Modifier.width(6.dp))
        Text(revenue, fontSize = 8.sp, fontWeight = FontWeight.SemiBold, color = PrimaryGreen)
    }
}

// ─── 8. SETTINGS SCREENSHOT ─────────────────────────────────

@Composable
private fun ScreenshotSettings() {
    PhoneFrame(title = "Settings & Preferences", label = "SETTINGS", heightDp = 500) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Title
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.ArrowBack, null, tint = TextPrimary, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Settings", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
            }

            // Store Information
            MiniSettingsSection("Store Information")
            MiniSettingsField("Store Name", "Maria's Sari-Sari Store")
            MiniSettingsField("Owner Name", "Maria Santos")
            MiniSettingsField("Contact", "0912-345-6789")

            // Receipt
            MiniSettingsSection("Receipt")
            MiniSettingsField("Header", "Thank you for shopping!")
            MiniSettingsField("Footer", "Come back again!")

            // Toggle row
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Surface)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Auto-Print Receipt", fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
                    // Toggle mock (ON)
                    Box(
                        modifier = Modifier.width(30.dp).height(16.dp).clip(RoundedCornerShape(8.dp)).background(PrimaryGreen).padding(start = 14.dp, top = 2.dp, bottom = 2.dp, end = 2.dp)
                    ) {
                        Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(Color.White))
                    }
                }
            }

            // Low stock threshold
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Surface)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Low Stock Threshold", fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
                    Box(modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryGreenContainer).padding(horizontal = 8.dp, vertical = 2.dp)) {
                        Text("5 units", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                    }
                }
            }

            // Danger zone
            Spacer(modifier = Modifier.weight(1f))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = CriticalRedContainer)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Default.DeleteForever, null, tint = CriticalRed, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Clear All Data", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = CriticalRed)
                }
            }
        }
    }
}

@Composable
private fun MiniSettingsSection(title: String) {
    Text(title, fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = PrimaryGreen)
}

@Composable
private fun MiniSettingsField(label: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(6.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
            Text(label, fontSize = 7.sp, color = TextSubdued)
            Text(value, fontSize = 8.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
        }
    }
}

// ─── 9. BARCODE SCANNER SCREENSHOT ──────────────────────────

@Composable
private fun ScreenshotBarcodeScanner() {
    PhoneFrame(title = "Barcode Scanner", label = "SCANNER", heightDp = 420) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1A1A1A)),
            contentAlignment = Alignment.Center
        ) {
            // Dark camera background
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(40.dp))

                // Scanner overlay area
                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .border(2.dp, Color.White.copy(alpha = 0.7f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    // Corner brackets
                    // Top-left
                    Box(modifier = Modifier.align(Alignment.TopStart).offset(x = (-4).dp, y = (-4).dp).size(24.dp).border(width = 3.dp, color = PrimaryGreen, shape = RoundedCornerShape(topStart = 8.dp)))
                    // Top-right
                    Box(modifier = Modifier.align(Alignment.TopEnd).offset(x = 4.dp, y = (-4).dp).size(24.dp).border(width = 3.dp, color = PrimaryGreen, shape = RoundedCornerShape(topEnd = 8.dp)))
                    // Bottom-left
                    Box(modifier = Modifier.align(Alignment.BottomStart).offset(x = (-4).dp, y = 4.dp).size(24.dp).border(width = 3.dp, color = PrimaryGreen, shape = RoundedCornerShape(bottomStart = 8.dp)))
                    // Bottom-right
                    Box(modifier = Modifier.align(Alignment.BottomEnd).offset(x = 4.dp, y = 4.dp).size(24.dp).border(width = 3.dp, color = PrimaryGreen, shape = RoundedCornerShape(bottomEnd = 8.dp)))

                    // Scanning line animation
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .height(2.dp)
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(Color.Transparent, PrimaryGreen, Color.Transparent)
                                )
                            )
                            .align(Alignment.Center)
                    )

                    // Barcode icon
                    Icon(
                        Icons.Default.QrCode2,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.3f),
                        modifier = Modifier.size(40.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Instructions
                Text(
                    "Point camera at the barcode",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Hold 15-20cm away in good lighting",
                    fontSize = 9.sp,
                    color = Color.White.copy(alpha = 0.6f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Flash toggle
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White.copy(alpha = 0.15f))
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.FlashOn, null, tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Flash", fontSize = 9.sp, color = Color.White)
                }
            }

            // Back button overlay
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.ArrowBack, null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════════
// SHARED HELPER COMPOSABLES
// ═══════════════════════════════════════════════════════════════

@Composable
private fun WelcomeBanner() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(PrimaryGreen, Color(0xFF00A87D))))
                .padding(vertical = 24.dp, horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.AutoAwesome, null, tint = Color.White.copy(alpha = 0.9f), modifier = Modifier.size(36.dp))
                Spacer(modifier = Modifier.height(10.dp))
                Text("Smart Sari-Sari POS", style = MaterialTheme.typography.titleLarge, color = Color.White, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Complete Guide to Managing Your Store", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.85f), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Tap any section below to expand", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.7f), textAlign = TextAlign.Center)
            }
        }
    }
}

@Composable
private fun QuickNavGrid(onSectionClick: (Int) -> Unit) {
    val navItems = listOf(
        Triple(Icons.Default.RocketLaunch, "Getting\nStarted", PrimaryGreen),
        Triple(Icons.Default.ShoppingCart, "POS", SecondaryBlue),
        Triple(Icons.Default.Inventory2, "Inventory", PrimaryGreen),
        Triple(Icons.Default.CreditCard, "Credits", WarningAmber),
        Triple(Icons.Default.BarChart, "Reports", SecondaryBlue),
        Triple(Icons.Default.Settings, "Settings", PrimaryGreen),
        Triple(Icons.Default.QrCodeScanner, "Scanner", SecondaryBlue),
        Triple(Icons.Default.Lightbulb, "Tips", WarningAmber),
    )
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        navItems.chunked(4).forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { triple ->
                    val sectionIndex = navItems.indexOf(triple) + 1
                    Card(
                        onClick = { onSectionClick(sectionIndex) },
                        modifier = Modifier.weight(1f).height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 4.dp, vertical = 4.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                            Icon(triple.first, null, tint = triple.third, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(triple.second, fontSize = 9.sp, fontWeight = FontWeight.Medium, color = TextPrimary, textAlign = TextAlign.Center, lineHeight = 11.sp)
                        }
                    }
                }
                if (row.size < 4) repeat(4 - row.size) { Spacer(Modifier.weight(1f)) }
            }
        }
    }
}

@Composable
private fun ManualSection(
    sectionNumber: Int, title: String, icon: ImageVector, color: Color,
    isExpanded: Boolean, onToggle: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Surface), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Column(modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(16.dp))) {
            Surface(onClick = onToggle, modifier = Modifier.fillMaxWidth(), color = Color.Transparent) {
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(color), contentAlignment = Alignment.Center) {
                        Text("$sectionNumber", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(title, style = MaterialTheme.typography.titleSmall, color = TextPrimary, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    Icon(if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = TextSubdued, modifier = Modifier.size(24.dp))
                }
            }
            HorizontalDivider(color = BorderDefault)
            AnimatedVisibility(visible = isExpanded, enter = expandVertically(), exit = shrinkVertically()) {
                Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 16.dp), content = content)
            }
        }
    }
}

private data class StepItem(val title: String, val description: String)

@Composable
private fun StepList(steps: List<StepItem>) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        steps.forEach { step ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(modifier = Modifier.size(18.dp).clip(CircleShape).background(PrimaryGreenContainer), contentAlignment = Alignment.Center) {
                    Text("${steps.indexOf(step) + 1}", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(step.title, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary, lineHeight = 16.sp)
                    Text(step.description, fontSize = 11.sp, color = TextSubdued, lineHeight = 16.sp)
                }
            }
        }
    }
}

@Composable
private fun SubHeading(text: String) {
    Text(text, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = PrimaryGreen, modifier = Modifier.padding(top = 4.dp))
}

@Composable
private fun TipBox(text: String) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = PrimaryGreenContainer.copy(alpha = 0.6f))) {
        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(Icons.Default.Lightbulb, null, tint = PrimaryGreen, modifier = Modifier.size(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("TIP", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = PrimaryGreen, letterSpacing = 1.sp)
                Text(text, fontSize = 11.sp, color = TextPrimary, lineHeight = 16.sp)
            }
        }
    }
}

@Composable
private fun WarningBox(text: String) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = WarningAmberContainer.copy(alpha = 0.6f))) {
        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(Icons.Default.Warning, null, tint = WarningAmber, modifier = Modifier.size(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("NOTE", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = WarningAmber, letterSpacing = 1.sp)
                Text(text, fontSize = 11.sp, color = TextPrimary, lineHeight = 16.sp)
            }
        }
    }
}

@Composable
private fun BestPracticeItem(icon: ImageVector, title: String, description: String) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Surface)) {
        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(modifier = Modifier.size(34.dp).clip(RoundedCornerShape(10.dp)).background(PrimaryGreenContainer), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = PrimaryGreen, modifier = Modifier.size(16.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                Text(description, fontSize = 11.sp, color = TextSubdued, lineHeight = 16.sp)
            }
        }
    }
}

@Composable
private fun FaqQuestion(question: String, answer: String) {
    var expanded by remember { mutableStateOf(false) }
    Card(shape = RoundedCornerShape(10.dp), colors = CardDefaults.cardColors(containerColor = SurfaceSunken.copy(alpha = 0.5f))) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(question, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = TextPrimary, modifier = Modifier.weight(1f))
                IconButton(onClick = { expanded = !expanded }, modifier = Modifier.size(26.dp)) {
                    Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = TextSubdued, modifier = Modifier.size(18.dp))
                }
            }
            AnimatedVisibility(visible = expanded, enter = expandVertically(), exit = shrinkVertically()) {
                Column {
                    HorizontalDivider(color = BorderDefault, modifier = Modifier.padding(vertical = 6.dp))
                    Text(answer, fontSize = 11.sp, color = TextSubdued, lineHeight = 16.sp)
                }
            }
        }
    }
}
