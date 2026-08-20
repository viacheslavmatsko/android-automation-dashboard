package com.viacheslavmatsko.automationdashboard

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DashboardReducerTest {
    private val initial = DashboardRepository().loadDemoState()

    @Test
    fun pauseDisablesTrading() {
        val result = DashboardReducer.reduce(initial, DashboardAction.Pause)

        assertEquals(SystemStatus.PAUSED, result.status)
        assertFalse(result.safety.tradingEnabled)
    }

    @Test
    fun resumeEnablesTradingWhenNoEmergencyStopIsActive() {
        val paused = DashboardReducer.reduce(initial, DashboardAction.Pause)
        val resumed = DashboardReducer.reduce(paused, DashboardAction.Resume)

        assertEquals(SystemStatus.RUNNING, resumed.status)
        assertTrue(resumed.safety.tradingEnabled)
    }

    @Test
    fun emergencyStopBlocksResume() {
        val stopped = DashboardReducer.reduce(initial, DashboardAction.EmergencyStop)
        val attemptedResume = DashboardReducer.reduce(stopped, DashboardAction.Resume)

        assertEquals(SystemStatus.EMERGENCY_STOP, attemptedResume.status)
        assertTrue(attemptedResume.safety.emergencyStopActive)
        assertFalse(attemptedResume.safety.tradingEnabled)
    }
}
