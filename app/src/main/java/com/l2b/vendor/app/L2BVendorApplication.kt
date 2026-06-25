package com.l2b.vendor.app

import android.app.Application
import com.l2b.vendor.core.designsystem.util.L2BClickSoundPlayer
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class L2BVendorApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        L2BClickSoundPlayer.init(this)
    }
}
