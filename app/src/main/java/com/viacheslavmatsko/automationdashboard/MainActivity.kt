package com.viacheslavmatsko.automationdashboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    private val repository = DashboardRepository()
    private var dashboardState by mutableStateOf(repository.loadDemoState())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface {
                    DashboardScreen(
                        state = dashboardState,
                        onPause = {
                            dashboardState = DashboardReducer.reduce(
                                dashboardState,
                                DashboardAction.Pause
                            )
                        },
                        onResume = {
                            dashboardState = DashboardReducer.reduce(
                                dashboardState,
                                DashboardAction.Resume
                            )
                        },
                        onEmergencyStop = {
                            dashboardState = DashboardReducer.reduce(
                                dashboardState,
                                DashboardAction.EmergencyStop
                            )
                        }
                    )
                }
            }
        }
    }
}
