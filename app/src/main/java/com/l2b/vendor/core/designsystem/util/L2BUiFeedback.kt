package com.l2b.vendor.core.designsystem.util

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.SoundPool
import android.provider.Settings
import com.l2b.vendor.app.R
import java.io.File

/**
 * Plays the standard Android UI tick (AOSP [Effect_Tick.ogg]) on tab/button taps.
 * Prefers the device's built-in touch sound when present; otherwise uses the bundled asset.
 */
object L2BClickSoundPlayer {
    private val systemTickPaths = listOf(
        "/system/media/audio/ui/Effect_Tick.ogg",
        "/product/media/audio/ui/Effect_Tick.ogg",
        "/system/product/media/audio/ui/Effect_Tick.ogg",
    )

    private var soundPool: SoundPool? = null
    private var clickSoundId: Int = 0
    private var systemEffectsLoaded = false

    fun init(context: Context) {
        val appContext = context.applicationContext
        if (!systemEffectsLoaded) {
            (appContext.getSystemService(Context.AUDIO_SERVICE) as? AudioManager)?.loadSoundEffects()
            systemEffectsLoaded = true
        }
        if (soundPool != null) return

        soundPool = SoundPool.Builder()
            .setMaxStreams(3)
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build(),
            )
            .build()
            .also { pool ->
                clickSoundId = loadClickSound(appContext, pool)
            }
    }

    fun playClick(context: Context) {
        if (!isTouchSoundEnabled(context)) return

        init(context)
        soundPool?.play(clickSoundId, 0.38f, 0.38f, 1, 0, 1f)
    }

    private fun loadClickSound(context: Context, pool: SoundPool): Int {
        for (path in systemTickPaths) {
            if (File(path).exists()) {
                return pool.load(path, 1)
            }
        }
        return pool.load(context, R.raw.ui_click, 1)
    }

    private fun isTouchSoundEnabled(context: Context): Boolean {
        return Settings.System.getInt(
            context.contentResolver,
            Settings.System.SOUND_EFFECTS_ENABLED,
            1,
        ) == 1
    }
}
