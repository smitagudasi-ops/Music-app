package com.vs.music

import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? = null
    private var currentSong: Song? = null
    private var isPlaying: Boolean = false

    private lateinit var miniPlayerTitle: TextView
    private lateinit var miniPlayerArtist: TextView
    private lateinit var playPauseBtn: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        miniPlayerTitle = findViewById(R.id.mini_player_title)
        miniPlayerArtist = findViewById(R.id.mini_player_artist)
        playPauseBtn = findViewById(R.id.mini_player_play_pause)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        playPauseBtn.setOnClickListener {
            togglePlayback()
        }

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    setupHomeFragment()
                    true
                }
                else -> false
            }
        }

        if (savedInstanceState == null) {
            setupHomeFragment()
        }
    }

    private fun setupHomeFragment() {
        val fragment = HomeFragment()
        fragment.setOnSongSelectedListener { song ->
            playSong(song)
        }
        loadFragment(fragment)
    }

    private fun playSong(song: Song) {
        currentSong = song
        miniPlayerTitle.text = song.title
        miniPlayerArtist.text = song.artist

        mediaPlayer?.stop()
        mediaPlayer?.release()

        val mp = MediaPlayer()
        mediaPlayer = mp
        mp.apply {
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build()
            )
            try {
                setDataSource(song.audioUrl)
                prepareAsync()
                setOnPreparedListener { player ->
                    player.start()
                    this@MainActivity.isPlaying = true
                    playPauseBtn.setImageResource(android.R.drawable.ic_media_pause)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun togglePlayback() {
        val mp = mediaPlayer ?: return

        if (isPlaying) {
            mp.pause()
            playPauseBtn.setImageResource(android.R.drawable.ic_media_play)
        } else {
            mp.start()
            playPauseBtn.setImageResource(android.R.drawable.ic_media_pause)
        }
        isPlaying = !isPlaying
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, fragment)
            .commit()
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}