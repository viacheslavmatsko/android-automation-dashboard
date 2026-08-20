package com.viacheslavmatsko.automationdashboard

sealed interface DashboardAction {
    data object Pause : DashboardAction
    data object Resume : DashboardAction
    data object EmergencyStop : DashboardAction
    data object ClearEmergencyStop : DashboardAction
}

object DashboardReducer {
    fun reduce(state: DashboardState, action: DashboardAction): DashboardState {
        return when (action) {
            DashboardAction.Pause -> {
                if (state.safety.emergencyStopActive) {
                    state
                } else {
                    state.copy(
                        status = SystemStatus.PAUSED,
                        safety = state.safety.copy(tradingEnabled = false)
                    )
                }
            }

            DashboardAction.Resume -> {
                if (state.safety.emergencyStopActive) {
                    state
                } else {
                    state.copy(
                        status = SystemStatus.RUNNING,
                        safety = state.safety.copy(tradingEnabled = true)
                    )
                }
            }

            DashboardAction.EmergencyStop -> state.copy(
                status = SystemStatus.EMERGENCY_STOP,
                safety = state.safety.copy(
                    tradingEnabled = false,
                    emergencyStopActive = true
                )
            )

            DashboardAction.ClearEmergencyStop -> state.copy(
                status = SystemStatus.PAUSED,
                safety = state.safety.copy(
                    tradingEnabled = false,
                    emergencyStopActive = false
                )
            )
        }
    }
}
