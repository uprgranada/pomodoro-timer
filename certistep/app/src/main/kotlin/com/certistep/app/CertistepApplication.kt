package com.certistep.app

import android.app.Application
import com.certistep.core.database.seed.SeedImporter
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

@HiltAndroidApp
class CertistepApplication : Application() {

    @Inject lateinit var seedImporter: SeedImporter

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        applicationScope.launch { seedImporter.importIfNeeded() }
    }
}
