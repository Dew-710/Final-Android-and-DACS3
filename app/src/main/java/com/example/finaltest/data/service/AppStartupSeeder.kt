package com.example.finaltest.data.service

import android.content.Context
import android.util.Log
import android.widget.Toast
import com.example.finaltest.BuildConfig
import com.google.firebase.functions.FirebaseFunctions
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppStartupSeeder @Inject constructor(
    @ApplicationContext context: Context,
    private val functions: FirebaseFunctions,
    private val demoSeeder: DemoSeeder
) {
    private val appContext = context.applicationContext
    private val prefs = context.getSharedPreferences("demo_seed", Context.MODE_PRIVATE)

    suspend fun seedOnce() {
        if (!BuildConfig.DEMO_AUTO_SEED_ENABLED || prefs.getBoolean(KEY_DONE, false)) return

        runCatching {
            forceSeed()
        }.onFailure { error ->
            Log.w(TAG, "Cloud demo seed failed, trying client-side seed...", error)
            runCatching {
                demoSeeder.seed()
                prefs.edit().putBoolean(KEY_DONE, true).apply()
                showToast("Demo client-side seed done")
            }.onFailure { clientError ->
                Log.w(TAG, "Client-side seed also failed", clientError)
                showToast("Demo seed failed: ${clientError.message}")
            }
        }
    }

    suspend fun forceSeed(): String {
        Log.i(TAG, "Calling seedDemoDatabase")
        val result = functions
            .getHttpsCallable("seedDemoDatabase")
            .call(mapOf("confirm" to "SEED_DEMO_DATABASE"))
            .await()

        prefs.edit()
            .putBoolean(KEY_DONE, true)
            .putString(KEY_RESULT, result.data.toString())
            .apply()
        Log.i(TAG, "Demo seed success: ${result.data}")
        showToast("Demo seed done")
        return result.data.toString()
    }


    private fun showToast(message: String) {
        android.os.Handler(android.os.Looper.getMainLooper()).post {
            Toast.makeText(appContext, message, Toast.LENGTH_LONG).show()
        }
    }

    companion object {
        private const val TAG = "AppStartupSeeder"
        private const val KEY_DONE = "seed_demo_database_done"
        private const val KEY_RESULT = "seed_demo_database_result"
    }
}
