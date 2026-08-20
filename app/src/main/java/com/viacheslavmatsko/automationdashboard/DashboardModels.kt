package com.viacheslavmatsko.automationdashboard

enum class SystemStatus {
    RUNNING,
    PAUSED,
    EMERGENCY_STOP
}

enum class PositionSide {
    LONG,
    SHORT,
    NONE
}

data class AccountSnapshot(
    val balanceUsdt: Double,
    val availableUsdt: Double
)

data class StrategySnapshot(
    val symbol: String,
    val timeframe: String,
    val leverage: Int,
    val allocationPercent: Double
)

data class PositionSnapshot(
    val side: PositionSide,
    val size: Double,
    val entryPrice: Double?,
    val pnlUsdt: Double,
    val roiPercent: Double
)

data class SafetySnapshot(
    val tradingEnabled: Boolean,
    val dailyLossGuardEnabled: Boolean,
    val emergencyStopActive: Boolean
)

data class DashboardState(
    val status: SystemStatus,
    val account: AccountSnapshot,
    val strategy: StrategySnapshot,
    val position: PositionSnapshot,
    val activeOrders: Int,
    val safety: SafetySnapshot
)
