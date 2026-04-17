package com.smartsarisari.pos.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.smartsarisari.pos.ui.theme.*
import com.smartsarisari.pos.ui.viewmodel.PosViewModel

/** Formats a Double as Philippine Peso currency string. */
fun formatPeso(amount: Double): String = "₱%,.2f".format(amount)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: PosViewModel = viewModel()
) {
    // ─── Observe ViewModel state ────────────────────────────────
    val todayIncome by viewModel.todayIncome.collectAsState()
    val lowStockItems by viewModel.lowStockItems.collectAsState()
    val outOfStockItems by viewModel.outOfStockItems.collectAsState()
    val allItems by viewModel.allItems.collectAsState()
    val pendingCredits by viewModel.pendingCredits.collectAsState()
    val allTransactions by viewModel.allTransactions.collectAsState()

    // Refresh dashboard data on first composition
    LaunchedEffect(Unit) {
        viewModel.refreshDashboardData()
    }

    // Derived values
    val hasAlerts = lowStockItems.isNotEmpty() || outOfStockItems.isNotEmpty()
    val activeProductsCount = allItems.count { it.status == "ACTIVE" && it.stock > 0 }
    val outOfStockCount = outOfStockItems.size
    val lowStockCount = lowStockItems.size
    val unpaidCreditsCount = pendingCredits.size

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Dashboard",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = TextPrimary
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Surface
                ),
                actions = {
                    IconButton(onClick = { navController.navigate("transactions") }) {
                        Icon(Icons.Default.Receipt, contentDescription = "Transactions")
                    }
                    IconButton(onClick = { navController.navigate("settings") }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )
        },
        containerColor = Background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // ─── New Transaction Button ──────────────────────────
            Button(
                onClick = { navController.navigate("pos") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryGreen,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.PointOfSale,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "New Transaction",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // ─── Today's Income Card ─────────────────────────────
            IncomeCard(
                amount = todayIncome.amount,
                transactionCount = todayIncome.count,
                topItem = todayIncome.topItem
            )

            // ─── Low Stock Alerts ────────────────────────────────
            if (hasAlerts) {
                LowStockAlertCard(
                    lowStockItems = lowStockItems,
                    outOfStockItems = outOfStockItems,
                    onManageClick = { navController.navigate("inventory") }
                )
            }

            // ─── Stats Grid ──────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.Inventory2,
                    label = "Total Items",
                    value = allItems.size.toString(),
                    iconTint = SecondaryBlue,
                    backgroundColor = SecondaryBlueContainer
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.CreditCard,
                    label = "Pending Credits",
                    value = unpaidCreditsCount.toString(),
                    iconTint = CriticalRed,
                    backgroundColor = CriticalRedContainer
                )
            }

            // ─── Quick Overview Card ─────────────────────────────
            QuickOverviewCard(
                activeProducts = activeProductsCount,
                outOfStock = outOfStockCount,
                lowStock = lowStockCount,
                unpaidCredits = unpaidCreditsCount
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// ─── Income Card ────────────────────────────────────────────────────────

@Composable
private fun IncomeCard(
    amount: Double,
    transactionCount: Int,
    topItem: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.AttachMoney,
                    contentDescription = null,
                    tint = PrimaryGreen,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Today's Income",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextSubdued
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = formatPeso(amount),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Transactions",
                        fontSize = 12.sp,
                        color = TextSubdued
                    )
                    Text(
                        text = "$transactionCount",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Top Item",
                        fontSize = 12.sp,
                        color = TextSubdued
                    )
                    Text(
                        text = topItem,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.widthIn(max = 160.dp)
                    )
                }
            }
        }
    }
}

// ─── Low Stock Alert Card ───────────────────────────────────────────────

@Composable
private fun LowStockAlertCard(
    lowStockItems: List<com.smartsarisari.pos.data.entity.Item>,
    outOfStockItems: List<com.smartsarisari.pos.data.entity.Item>,
    onManageClick: () -> Unit
) {
    val totalAlerts = lowStockItems.size + outOfStockItems.size

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WarningAmberContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.WarningAmber,
                    contentDescription = null,
                    tint = WarningAmber,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Low Stock Alerts",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = WarningAmber
                )
                Spacer(modifier = Modifier.weight(1f))
                Badge(
                    containerColor = WarningAmber
                ) {
                    Text(
                        text = "$totalAlerts",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Out of stock items
            if (outOfStockItems.isNotEmpty()) {
                Text(
                    text = "${outOfStockItems.size} out of stock",
                    fontSize = 13.sp,
                    color = CriticalRed,
                    fontWeight = FontWeight.Medium
                )
            }

            // Low stock items (horizontal list of names)
            if (lowStockItems.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Low stock: ${lowStockItems.joinToString(", ") { it.name }}",
                    fontSize = 13.sp,
                    color = WarningAmber,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(
                onClick = onManageClick,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(
                    text = "Manage Inventory",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = WarningAmber
                )
            }
        }
    }
}

// ─── Stat Card ──────────────────────────────────────────────────────────

@Composable
private fun StatCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    label: String,
    value: String,
    iconTint: Color,
    backgroundColor: Color
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(backgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = value,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = label,
                fontSize = 12.sp,
                color = TextSubdued,
                textAlign = TextAlign.Center
            )
        }
    }
}

// ─── Quick Overview Card ────────────────────────────────────────────────

@Composable
private fun QuickOverviewCard(
    activeProducts: Int,
    outOfStock: Int,
    lowStock: Int,
    unpaidCredits: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Dashboard,
                    contentDescription = null,
                    tint = PrimaryGreen,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Quick Overview",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Four overview items in a 2×2 grid
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OverviewItem(
                        icon = Icons.Default.CheckCircle,
                        label = "Active Products",
                        value = "$activeProducts",
                        color = SuccessGreen
                    )
                    OverviewItem(
                        icon = Icons.Default.RemoveCircleOutline,
                        label = "Out of Stock",
                        value = "$outOfStock",
                        color = if (outOfStock > 0) CriticalRed else TextSubdued
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OverviewItem(
                        icon = Icons.Default.ErrorOutline,
                        label = "Low Stock",
                        value = "$lowStock",
                        color = if (lowStock > 0) WarningAmber else TextSubdued
                    )
                    OverviewItem(
                        icon = Icons.Default.MoneyOff,
                        label = "Unpaid Credits",
                        value = "$unpaidCredits",
                        color = if (unpaidCredits > 0) CriticalRed else TextSubdued
                    )
                }
            }
        }
    }
}

// ─── Overview Item (used inside Quick Overview) ─────────────────────────

@Composable
private fun RowScope.OverviewItem(
    icon: ImageVector,
    label: String,
    value: String,
    color: Color
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = color,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = value,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Text(
                text = label,
                fontSize = 11.sp,
                color = TextSubdued
            )
        }
    }
}
