package com.smartsarisari.pos.ui.screens.manual

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.smartsarisari.pos.ui.navigation.Screen
import com.smartsarisari.pos.ui.theme.*
import com.smartsarisari.pos.ui.viewmodel.PosViewModel

/**
 * A fully redesigned, user-friendly User Manual with:
 * - Visual welcome banner
 * - Quick-start guide for beginners
 * - Step-by-step walkthroughs with numbered steps
 * - Visual mock-up "screenshots" as composable cards
 * - Tips & tricks callout boxes
 * - FAQ section
 * - Color-coded sections for easy scanning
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
            // ═══════════════════════════════════════════════════════
            // WELCOME BANNER
            // ═══════════════════════════════════════════════════════
            WelcomeBanner()

            // ═══════════════════════════════════════════════════════
            // QUICK NAVIGATION GRID
            // ═══════════════════════════════════════════════════════
            QuickNavGrid { sectionIndex ->
                activeSection = if (activeSection == sectionIndex) null else sectionIndex
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 1: Getting Started
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 1,
                title = "Getting Started",
                icon = Icons.Default.RocketLaunch,
                color = PrimaryGreen,
                isExpanded = activeSection == 1,
                onToggle = { activeSection = if (activeSection == 1) null else 1 }
            ) {
                StepList(
                    steps = listOf(
                        StepItem(
                            "Open the App",
                            "Launch Smart Sari-Sari POS from your home screen. You will see the intro screen with the app logo and feature overview."
                        ),
                        StepItem(
                            "Tap \"Get Started\"",
                            "Press the white Get Started button at the bottom of the intro screen to enter the app."
                        ),
                        StepItem(
                            "Explore the Dashboard",
                            "The Dashboard is your home base. It shows today's sales, low stock alerts, and quick action buttons."
                        )
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Mock screenshot: Dashboard preview
                MockScreenshotCard(
                    title = "Your Dashboard",
                    icon = Icons.Default.Home,
                    contentDescription = "Dashboard shows: Today's sales card, low stock alerts, quick actions, recent transactions, and bottom navigation."
                )

                Spacer(modifier = Modifier.height(12.dp))

                TipBox(
                    text = "First time? The app comes pre-loaded with sample products so you can explore immediately. Go to Settings to customize your store details."
                )
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 2: Point of Sale (POS)
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 2,
                title = "Point of Sale (POS)",
                icon = Icons.Default.ShoppingCart,
                color = SecondaryBlue,
                isExpanded = activeSection == 2,
                onToggle = { activeSection = if (activeSection == 2) null else 2 }
            ) {
                Text(
                    text = "The POS screen is where you process customer purchases. Follow these steps:",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                StepList(
                    steps = listOf(
                        StepItem(
                            "Find the Product",
                            "Use the search bar at the top to search by product name or barcode. Type at least 2 characters and results appear instantly. You can also tap the barcode icon to scan."
                        ),
                        StepItem(
                            "Add to Cart",
                            "Tap on any product to add it. The cart counter in the top-right updates. Tap + or - buttons to adjust quantities."
                        ),
                        StepItem(
                            "Review Your Cart",
                            "Scroll down to see the cart section. Each item shows its name, unit price, quantity, and subtotal. The total is shown at the bottom."
                        ),
                        StepItem(
                            "Choose Payment Type",
                            "Tap the green \"Pay\" button. A dialog appears:\n" +
                                    "  - Cash: Enter customer name (optional) and confirm\n" +
                                    "  - Credit (Utang): Enter customer name (required) and confirm\n" +
                                    "  The transaction is saved and stock is updated."
                        ),
                        StepItem(
                            "Clear the Cart",
                            "Tap the trash icon to remove all items from the cart if you need to start over."
                        )
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                MockScreenshotCard(
                    title = "POS Screen Layout",
                    icon = Icons.Default.PointOfSale,
                    contentDescription = "POS screen shows: Search bar with barcode icon at top, product grid in the middle, cart section at the bottom with item list and Pay button."
                )

                Spacer(modifier = Modifier.height(12.dp))

                WarningBox(
                    text = "You cannot edit a transaction after it is created. Double-check items and quantities before confirming payment."
                )
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 3: Inventory Management
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 3,
                title = "Inventory Management",
                icon = Icons.Default.Inventory2,
                color = PrimaryGreen,
                isExpanded = activeSection == 3,
                onToggle = { activeSection = if (activeSection == 3) null else 3 }
            ) {
                SubHeading("Viewing Your Products")
                Text(
                    text = "The Inventory screen displays all your products in a searchable list. Each product card shows the item name, price, category badge, and stock quantity with a colored indicator.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(12.dp))

                SubHeading("Adding a New Product")
                StepList(
                    steps = listOf(
                        StepItem(
                            "Open Add Item",
                            "Tap the \"+\" (plus) button in the top-right of the Inventory screen."
                        ),
                        StepItem(
                            "Fill in Details",
                            "Enter: Product Name, Price, Initial Stock quantity, Category (from dropdown), and optionally a Barcode number."
                        ),
                        StepItem(
                            "Save the Item",
                            "Tap \"Save Item\". The product is immediately available in POS and Inventory."
                        )
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                SubHeading("Editing a Product")
                StepList(
                    steps = listOf(
                        StepItem(
                            "Select the Item",
                            "Tap on any product card in the Inventory list."
                        ),
                        StepItem(
                            "Edit Fields",
                            "You can change the name, price, and category. Tap \"Save Changes\" when done."
                        )
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                SubHeading("Restocking (Stock In)")
                StepList(
                    steps = listOf(
                        StepItem(
                            "Quick Restock",
                            "Tap the package icon on any product card to instantly add 10 units."
                        ),
                        StepItem(
                            "Custom Quantity",
                            "Tap the product card, then tap \"Stock In\" and enter the exact number of units to add."
                        )
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                MockScreenshotCard(
                    title = "Inventory Screen",
                    icon = Icons.Default.Inventory2,
                    contentDescription = "Inventory shows: Search bar, category filter tabs, product cards with name/price/stock, quick restock icon, and add button."
                )

                Spacer(modifier = Modifier.height(12.dp))

                TipBox(
                    text = "Set up a Low Stock Threshold in Settings (default: 5). Items at or below this level appear with a red badge in your Dashboard alerts."
                )
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 4: Credits (Utang) Tracking
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 4,
                title = "Credits (Utang) Tracking",
                icon = Icons.Default.CreditCard,
                color = WarningAmber,
                isExpanded = activeSection == 4,
                onToggle = { activeSection = if (activeSection == 4) null else 4 }
            ) {
                Text(
                    text = "The Credits (Utang) feature helps you track what customers owe. This is common in Philippine sari-sari stores where neighbors buy on credit.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                SubHeading("Recording a Credit Sale")
                StepList(
                    steps = listOf(
                        StepItem(
                            "Add Items to Cart",
                            "Go to POS, add the customer's items to the cart as usual."
                        ),
                        StepItem(
                            "Choose Credit Payment",
                            "Tap \"Pay\" and select \"Credit (Utang)\" as the payment method."
                        ),
                        StepItem(
                            "Enter Customer Name",
                            "Type the customer's name. This is required for credit transactions so you can track who owes what."
                        ),
                        StepItem(
                            "Confirm Transaction",
                            "Tap \"Confirm\". The transaction is saved with a \"Pending\" status and appears in the Credits screen."
                        )
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                SubHeading("Settling a Credit")
                StepList(
                    steps = listOf(
                        StepItem(
                            "Open Credits Screen",
                            "Tap the \"Credits\" tab in the bottom navigation."
                        ),
                        StepItem(
                            "Find the Customer",
                            "Use the search bar or scroll through the list to find the customer's pending transaction."
                        ),
                        StepItem(
                            "Settle the Balance",
                            "Tap \"Settle Credit\" next to the transaction. The status changes to \"Paid\" and the amount is removed from your outstanding receivables."
                        )
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                MockScreenshotCard(
                    title = "Credits Screen",
                    icon = Icons.Default.CreditCard,
                    contentDescription = "Credits shows: Outstanding balance card at top, search bar, list of pending credit transactions with customer name, date, items, and Settle button."
                )

                Spacer(modifier = Modifier.height(12.dp))

                WarningBox(
                    text = "Always record the customer name clearly when making a credit sale. This is your only reference for collecting payments later."
                )
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 5: Reports & Analytics
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 5,
                title = "Reports & Analytics",
                icon = Icons.Default.BarChart,
                color = SecondaryBlue,
                isExpanded = activeSection == 5,
                onToggle = { activeSection = if (activeSection == 5) null else 5 }
            ) {
                Text(
                    text = "The Reports screen gives you a clear picture of your store's financial performance at a glance.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                SubHeading("Income Summary")
                StepList(
                    steps = listOf(
                        StepItem(
                            "View Time Ranges",
                            "Four summary cards show income for: Today, This Week, This Month, and This Year. Today's figure is highlighted in green."
                        ),
                        StepItem(
                            "7-Day Revenue Chart",
                            "A bar chart displays your daily income for the past 7 days. This helps you spot peak sales days and slow periods."
                        ),
                        StepItem(
                            "Top 5 Best Sellers",
                            "See your most popular products ranked by units sold. The #1 item has a gold badge."
                        )
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                SubHeading("Using Reports to Grow")
                Text(
                    text = "Regularly checking your reports helps you:\n" +
                            "  - Identify which products to restock before they run out\n" +
                            "  - Understand your best and worst sales days\n" +
                            "  - Track progress toward your monthly income target\n" +
                            "  - Make smarter buying decisions from suppliers",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                MockScreenshotCard(
                    title = "Reports Screen",
                    icon = Icons.Default.BarChart,
                    contentDescription = "Reports shows: Income summary cards (Today/Week/Month/Year), 7-day bar chart, Top 5 Sellers list with rankings, Out of Stock alerts."
                )

                Spacer(modifier = Modifier.height(12.dp))

                TipBox(
                    text = "Check your reports at the end of each day to stay on top of your store's performance. The monthly target default is 15,000 PHP."
                )
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 6: Settings & Customization
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 6,
                title = "Settings & Customization",
                icon = Icons.Default.Settings,
                color = PrimaryGreen,
                isExpanded = activeSection == 6,
                onToggle = { activeSection = if (activeSection == 6) null else 6 }
            ) {
                SubHeading("Store Information")
                Text(
                    text = "Set your store name, owner name, contact number, and address. These details are displayed on printed receipts.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                SubHeading("Receipt Settings")
                Text(
                    text = "Customize the header and footer messages that appear on receipts. You can also enable auto-print so receipts print automatically after every sale.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                SubHeading("Inventory Alerts")
                Text(
                    text = "Set the Low Stock Threshold (1-50 units). When an item's stock falls to or below this number, it will be flagged on the Dashboard with a red badge.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                SubHeading("Notifications & Sound")
                Text(
                    text = "Toggle sound effects on or off for transaction confirmations. Enable or disable low stock push notifications.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                MockScreenshotCard(
                    title = "Settings Screen",
                    icon = Icons.Default.Settings,
                    contentDescription = "Settings shows: Store info fields, receipt customization, low stock threshold slider, notification toggles, backup/restore, about section, and clear data button."
                )

                Spacer(modifier = Modifier.height(12.dp))

                WarningBox(
                    text = "The \"Clear All Data\" button permanently deletes ALL your products, transactions, and settings. Use this only if you want to start completely fresh."
                )
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 7: Barcode Scanning
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 7,
                title = "Barcode Scanning",
                icon = Icons.Default.QrCodeScanner,
                color = SecondaryBlue,
                isExpanded = activeSection == 7,
                onToggle = { activeSection = if (activeSection == 7) null else 7 }
            ) {
                Text(
                    text = "Speed up your checkout process by scanning product barcodes instead of manually searching.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                SubHeading("How to Scan")
                StepList(
                    steps = listOf(
                        StepItem(
                            "Set Up Barcodes",
                            "First, make sure your products have barcode numbers. Go to Inventory, edit a product, and enter its barcode in the Barcode field."
                        ),
                        StepItem(
                            "Open the Scanner",
                            "From the POS screen, tap the barcode icon in the search bar. The camera will open."
                        ),
                        StepItem(
                            "Scan the Product",
                            "Point your phone's camera at the barcode. The app will automatically detect it and add the matching product to your cart."
                        ),
                        StepItem(
                            "Confirm Addition",
                            "A toast message confirms the product was added. Repeat for additional items."
                        )
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                TipBox(
                    text = "For best scanning results, hold the barcode 15-20cm away from the camera in good lighting. Avoid glare or shadows on the barcode."
                )
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 8: Tips & Best Practices
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 8,
                title = "Tips & Best Practices",
                icon = Icons.Default.Lightbulb,
                color = WarningAmber,
                isExpanded = activeSection == 8,
                onToggle = { activeSection = if (activeSection == 8) null else 8 }
            ) {
                BestPracticeItem(
                    icon = Icons.Default.Schedule,
                    title = "Check Reports Daily",
                    description = "Spend 2 minutes each evening reviewing your daily sales and checking for low stock items. This habit prevents stockouts."
                )
                BestPracticeItem(
                    icon = Icons.Default.Label,
                    title = "Use Categories",
                    description = "Organize products into categories (Beverages, Snacks, etc.) so you can find and manage them faster in Inventory."
                )
                BestPracticeItem(
                    icon = Icons.Default.Person,
                    title = "Record Customer Names",
                    description = "Always enter clear, unique customer names for credit transactions. Avoid nicknames that could be confused between different people."
                )
                BestPracticeItem(
                    icon = Icons.Default.QrCodeScanner,
                    title = "Add Barcodes",
                    description = "Adding barcodes to your products speeds up checkout significantly. Scan barcodes directly from the POS search bar."
                )
                BestPracticeItem(
                    icon = Icons.Default.Backup,
                    title = "Backup Regularly",
                    description = "Use the backup feature in Settings to export your data. Keep a copy on an external storage device in case you change phones."
                )
            }

            // ═══════════════════════════════════════════════════════
            // SECTION 9: Frequently Asked Questions
            // ═══════════════════════════════════════════════════════
            ManualSection(
                sectionNumber = 9,
                title = "Frequently Asked Questions",
                icon = Icons.Default.QuestionAnswer,
                color = PrimaryGreen,
                isExpanded = activeSection == 9,
                onToggle = { activeSection = if (activeSection == 9) null else 9 }
            ) {
                FaqQuestion(
                    question = "Can I use this app without an internet connection?",
                    answer = "Yes! Smart Sari-Sari POS works completely offline. All data is stored on your device. You only need internet if you want to back up data to cloud storage."
                )
                Spacer(modifier = Modifier.height(10.dp))
                FaqQuestion(
                    question = "How do I move my data to a new phone?",
                    answer = "Go to Settings > Backup & Restore. Export your data to a file, transfer it to your new phone, and import it there. Alternatively, use the backup feature."
                )
                Spacer(modifier = Modifier.height(10.dp))
                FaqQuestion(
                    question = "Can I edit a transaction after it is created?",
                    answer = "No, transactions cannot be edited once created to maintain data integrity. However, you can view full transaction details in Transaction History. If a mistake was made, adjust inventory manually."
                )
                Spacer(modifier = Modifier.height(10.dp))
                FaqQuestion(
                    question = "What happens if I clear all data?",
                    answer = "Clearing all data permanently deletes every product, transaction, credit record, and setting from the app. This action cannot be undone. Always backup first!"
                )
                Spacer(modifier = Modifier.height(10.dp))
                FaqQuestion(
                    question = "How many products can I add?",
                    answer = "There is no hard limit. The app uses a local SQLite database that can handle thousands of products. For best performance, keep your inventory under 10,000 active items."
                )
                Spacer(modifier = Modifier.height(10.dp))
                FaqQuestion(
                    question = "Does the app support receipt printing?",
                    answer = "The app can generate receipts with your store details. For physical printing, connect a compatible Bluetooth thermal printer and enable auto-print in Settings."
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// ═══════════════════════════════════════════════════════════════
// HELPER COMPOSABLES
// ═══════════════════════════════════════════════════════════════

/** Welcome banner with gradient */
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
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(PrimaryGreen, Color(0xFF00A87D))
                    )
                )
                .padding(vertical = 24.dp, horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.9f),
                    modifier = Modifier.size(36.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Smart Sari-Sari POS",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Complete Guide to Managing Your Store",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Tap any section below to expand",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

/** Quick navigation grid of colored icons */
@Composable
private fun QuickNavGrid(onSectionClick: (Int) -> Unit) {
    val navItems = listOf(
        Triple(Icons.Default.RocketLaunch, "Getting Started", PrimaryGreen),
        Triple(Icons.Default.ShoppingCart, "POS", SecondaryBlue),
        Triple(Icons.Default.Inventory2, "Inventory", PrimaryGreen),
        Triple(Icons.Default.CreditCard, "Credits", WarningAmber),
        Triple(Icons.Default.BarChart, "Reports", SecondaryBlue),
        Triple(Icons.Default.Settings, "Settings", PrimaryGreen),
        Triple(Icons.Default.QrCodeScanner, "Scanner", SecondaryBlue),
        Triple(Icons.Default.Lightbulb, "Tips", WarningAmber),
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        navItems.chunked(4).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEachIndexed { index, triple ->
                    val (_, label, color) = triple
                    val sectionIndex = (navItems.indexOf(triple) + 1)
                    QuickNavItem(
                        icon = triple.first,
                        label = label,
                        color = color,
                        modifier = Modifier.weight(1f),
                        onClick = { onSectionClick(sectionIndex) }
                    )
                }
                // Fill remaining space if last row has fewer items
                if (row.size < 4) {
                    repeat(4 - row.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

/** Single quick-nav icon button */
@Composable
private fun QuickNavItem(
    icon: ImageVector,
    label: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.height(64.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = color,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}

/** Expandable manual section with header */
@Composable
private fun ManualSection(
    sectionNumber: Int,
    title: String,
    icon: ImageVector,
    color: Color,
    isExpanded: Boolean,
    onToggle: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
        ) {
            // Header row
            Surface(
                onClick = onToggle,
                modifier = Modifier.fillMaxWidth(),
                color = Color.Transparent
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Numbered circle
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(color),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$sectionNumber",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = color,
                        modifier = Modifier.size(20.dp)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = TextPrimary,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f)
                    )

                    Icon(
                        imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp
                        else Icons.Default.KeyboardArrowDown,
                        contentDescription = if (isExpanded) "Collapse" else "Expand",
                        tint = TextSubdued,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            HorizontalDivider(color = BorderDefault)

            // Expandable content
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(0.dp),
                    content = content
                )
            }
        }
    }
}

/** Numbered step with title and description */
@Composable
private fun StepRow(
    title: String,
    description: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Step number circle
        Text(
            text = "\u2022",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryGreen,
            modifier = Modifier.padding(top = 2.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                lineHeight = 18.sp
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = description,
                fontSize = 12.sp,
                color = TextSubdued,
                lineHeight = 17.sp
            )
        }
    }
}

/** List of steps */
@Composable
private fun StepList(steps: List<StepItem>) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        steps.forEach { step ->
            StepRow(title = step.title, description = step.description)
        }
    }
}

private data class StepItem(
    val title: String,
    val description: String
)

/** Sub-heading text */
@Composable
private fun SubHeading(text: String) {
    Text(
        text = text,
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold,
        color = PrimaryGreen,
        modifier = Modifier.padding(top = 4.dp)
    )
}

/** Mock screenshot card with phone frame illustration */
@Composable
private fun MockScreenshotCard(
    title: String,
    icon: ImageVector,
    contentDescription: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8FAFB)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header with icon and label
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = SecondaryBlue,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = SecondaryBlue,
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                // "Screenshot" badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(SecondaryBlueContainer)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "PREVIEW",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = SecondaryBlue,
                        letterSpacing = 0.5.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Phone mockup frame
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
                    .border(
                        width = 1.dp,
                        color = BorderDefault,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Status bar mock
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "9:41",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(
                                imageVector = Icons.Default.SignalCellularAlt,
                                contentDescription = null,
                                tint = TextSubdued,
                                modifier = Modifier.size(12.dp)
                            )
                            Icon(
                                imageVector = Icons.Default.Wifi,
                                contentDescription = null,
                                tint = TextSubdued,
                                modifier = Modifier.size(12.dp)
                            )
                            Icon(
                                imageVector = Icons.Default.BatteryFull,
                                contentDescription = null,
                                tint = TextSubdued,
                                modifier = Modifier.size(12.dp)
                            )
                        }
                    }

                    HorizontalDivider(color = BorderDefault)

                    Spacer(modifier = Modifier.height(8.dp))

                    // Content placeholder
                    Text(
                        text = contentDescription,
                        fontSize = 11.sp,
                        color = TextSubdued,
                        textAlign = TextAlign.Center,
                        lineHeight = 16.sp,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    HorizontalDivider(color = BorderDefault)

                    Spacer(modifier = Modifier.height(6.dp))

                    // Bottom nav mock
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        listOf("Home", "POS", "Items", "Credits", "Reports").forEach { tab ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(4.dp)
                                        .clip(CircleShape)
                                        .background(TextSubdued)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = tab,
                                    fontSize = 8.sp,
                                    color = TextSubdued
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/** Green tip callout box */
@Composable
private fun TipBox(text: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = PrimaryGreenContainer.copy(alpha = 0.6f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Lightbulb,
                contentDescription = "Tip",
                tint = PrimaryGreen,
                modifier = Modifier.size(18.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "TIP",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = text,
                    fontSize = 12.sp,
                    color = TextPrimary,
                    lineHeight = 17.sp
                )
            }
        }
    }
}

/** Amber warning callout box */
@Composable
private fun WarningBox(text: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = WarningAmberContainer.copy(alpha = 0.6f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = "Warning",
                tint = WarningAmber,
                modifier = Modifier.size(18.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "NOTE",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = WarningAmber,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = text,
                    fontSize = 12.sp,
                    color = TextPrimary,
                    lineHeight = 17.sp
                )
            }
        }
    }
}

/** Best practice item with icon */
@Composable
private fun BestPracticeItem(
    icon: ImageVector,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(PrimaryGreenContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = PrimaryGreen,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = description,
                    fontSize = 12.sp,
                    color = TextSubdued,
                    lineHeight = 17.sp
                )
            }
        }
    }
}

/** FAQ question with expandable answer */
@Composable
private fun FaqQuestion(
    question: String,
    answer: String
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceSunken.copy(alpha = 0.5f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = question,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = { expanded = !expanded },
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = if (expanded) Icons.Default.KeyboardArrowUp
                        else Icons.Default.KeyboardArrowDown,
                        contentDescription = if (expanded) "Collapse" else "Expand",
                        tint = TextSubdued,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column {
                    HorizontalDivider(
                        color = BorderDefault,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    Text(
                        text = answer,
                        fontSize = 12.sp,
                        color = TextSubdued,
                        lineHeight = 17.sp
                    )
                }
            }
        }
    }
}
