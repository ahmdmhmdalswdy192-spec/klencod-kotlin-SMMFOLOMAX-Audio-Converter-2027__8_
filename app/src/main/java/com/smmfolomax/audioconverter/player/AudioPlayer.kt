package com.smmfolomax.audioconverter.player

import android.content.Context
import android.media.AudioManager
import android.media.MediaPlayer
import android.net.Uri
import java.io.IOException

class AudioPlayer(private val context: Context) {

    private val mediaPlayer = MediaPlayer()
    private var isPlaying = false
    private var currentUri: Uri? = null

    init {
        mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC)
    }

    fun play(uri: Uri, onCompletion: (() -> Unit)? = null) {
        stop()
        currentUri = uri
        try {
            mediaPlayer.setDataSource(context, uri)
            mediaPlayer.prepare()
            mediaPlayer.start()
            isPlaying = true
            mediaPlayer.setOnCompletionListener {
                isPlaying = false
                onCompletion?.invoke()
            }
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    fun pause() {
        if (isPlaying) {
            mediaPlayer.pause()
            isPlaying = false
        }
    }

    fun resume() {
        if (!isPlaying && currentUri != null) {
            mediaPlayer.start()
            isPlaying = true
        }
    }

    fun stop() {
        if (mediaPlayer.isPlaying) {
            mediaPlayer.stop()
        }
        isPlaying = false
        mediaPlayer.reset()
        currentUri = null
    }

    fun seekTo(progress: Int) {
        mediaPlayer.seekTo(progress)
    }

    fun getDuration(): Int = mediaPlayer.duration

    fun getCurrentPosition(): Int = mediaPlayer.currentPosition

    fun setVolume(volume: Float) {
        mediaPlayer.setVolume(volume, volume)
    }

    fun isPlaying(): Boolean = isPlaying

    fun release() {
        stop()
        mediaPlayer.release()
    }
}
