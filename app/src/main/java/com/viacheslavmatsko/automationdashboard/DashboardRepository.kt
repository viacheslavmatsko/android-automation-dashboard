package com.viacheslavmatsko.automationdashboard

class DashboardRepository {
    fun loadDemoState(): DashboardState {
        return DashboardState(
            status = SystemStatus.RUNNING,
            account = AccountSnapshot(
                balanceUsdt = 1248.42,
                availableUsdt = 931.18
            ),
            strategy = StrategySnapshot(
                symbol = "DEMOUSDT",
                timeframe = "30m",
                leverage = 3,
                allocationPercent = 10.0
            ),
            position = PositionSnapshot(
                side = PositionSide.LONG,
                size = 125.0,
                entryPrice = 1.8425,
                pnlUsdt = 14.72,
                roiPercent = 6.38
            ),
            activeOrders = 3,
            safety = SafetySnapshot(
                tradingEnabled = true,
                dailyLossGuardEnabled = true,
                emergencyStopActive = false
            )
        )
    }
}
