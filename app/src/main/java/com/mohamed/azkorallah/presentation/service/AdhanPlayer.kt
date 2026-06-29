package com.mohamed.azkorallah.presentation.service

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaPlayer
import android.os.Build
import com.mohamed.azkorallah.R

class AdhanPlayer(private val context: Context) {

    private var mediaPlayer: MediaPlayer? = null
    private var audioManager: AudioManager? = null
    private var focusRequest: AudioFocusRequest? = null

    // Callback لما الأذان يخلص
    var onAdhanFinished: (() -> Unit)? = null

    fun play(prayerName: String) {
        val prayerIsFajr: Boolean = prayerName == "الفجر"

        stop() // if already playing, stop it first

        audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

        val audioAttributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ALARM)
            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
            .build()

        val focusResult = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            focusRequest = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
                .setAudioAttributes(audioAttributes)
                .setAcceptsDelayedFocusGain(false)
                .setOnAudioFocusChangeListener { }
                .build()

            audioManager?.requestAudioFocus(focusRequest!!)
        } else {
            audioManager?.requestAudioFocus(
                null,
                AudioManager.STREAM_ALARM,
                AudioManager.AUDIOFOCUS_GAIN_TRANSIENT
            )
        }

        if (focusResult == AudioManager.AUDIOFOCUS_REQUEST_GRANTED) {

            mediaPlayer =
                MediaPlayer.create(context, if (prayerIsFajr) R.raw.azan_fagr else R.raw.adhan)
                    .apply {
                        setAudioAttributes(audioAttributes)
                        isLooping = false
                        setOnCompletionListener {
                            stop()
                            onAdhanFinished?.invoke()
                        }
                        start()
                    }
        }
    }

    fun stop() {

        mediaPlayer?.apply {
            if (isPlaying) stop()
            release()
        }

        mediaPlayer = null

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            focusRequest?.let { audioManager?.abandonAudioFocusRequest(it) }
        } else {
            audioManager?.abandonAudioFocus(null)
        }
    }
}
