package ar.edu.dai.robotmonitor

import android.content.Context
import ar.edu.dai.robotmonitor.data.RobotRepository
import ar.edu.dai.robotmonitor.local.RobotDatabase
import ar.edu.dai.robotmonitor.mock.MockSettings
import ar.edu.dai.robotmonitor.remote.ApiClient

object AppContainer {
    @Volatile private var repository: RobotRepository? = null

    fun repository(context: Context): RobotRepository =
        repository ?: synchronized(this) {
            repository ?: run {
                val app = context.applicationContext
                RobotRepository(ApiClient(MockSettings(app)), RobotDatabase.get(app).robotDao())
            }.also { repository = it }
        }
}
