package com.viacheslavmatsko.automationdashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(
    state: DashboardState,
    onPause: () -> Unit,
    onResume: () -> Unit,
    onEmergencyStop: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Automation Dashboard",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        InfoCard(
            title = "SYSTEM",
            lines = listOf(
                "Status: ${state.status}",
                "Trading enabled: ${yesNo(state.safety.tradingEnabled)}"
            )
        )

        InfoCard(
            title = "ACCOUNT",
            lines = listOf(
                "Balance: ${money(state.account.balanceUsdt)}",
                "Available: ${money(state.account.availableUsdt)}"
            )
        )

        InfoCard(
            title = "STRATEGY",
            lines = listOf(
                "Symbol: ${state.strategy.symbol}",
                "Timeframe: ${state.strategy.timeframe}",
                "Leverage: ${state.strategy.leverage}x",
                "Allocation: ${format(state.strategy.allocationPercent)}%"
            )
        )

        InfoCard(
            title = "POSITION",
            lines = listOf(
                "Side: ${state.position.side}",
                "Size: ${format(state.position.size)}",
                "Entry: ${state.position.entryPrice?.let(::price) ?: "—"}",
                "PnL: ${money(state.position.pnlUsdt)}",
                "ROI: ${format(state.position.roiPercent)}%"
            )
        )

        InfoCard(
            title = "ORDERS",
            lines = listOf("Active orders: ${state.activeOrders}")
        )

        InfoCard(
            title = "SAFETY",
            lines = listOf(
                "Daily-loss guard: ${yesNo(state.safety.dailyLossGuardEnabled)}",
                "Emergency stop: ${yesNo(state.safety.emergencyStopActive)}"
            )
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onPause,
                modifier = Modifier.weight(1f)
            ) {
                Text("Pause")
            }

            Button(
                onClick = onResume,
                modifier = Modifier.weight(1f)
            ) {
                Text("Resume")
            }
        }

        Button(
            onClick = onEmergencyStop,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Emergency stop")
        }
    }
}

@Composable
private fun InfoCard(
    title: String,
    lines: List<String>
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            lines.forEach { line ->
                Text(text = line)
            }
        }
    }
}

private fun yesNo(value: Boolean): String = if (value) "YES" else "NO"
private fun money(value: Double): String = "$" + format(value)
private fun price(value: Double): String = format(value)

private fun format(value: Double): String =
    String.format(java.util.Locale.US, "%.2f", value)
