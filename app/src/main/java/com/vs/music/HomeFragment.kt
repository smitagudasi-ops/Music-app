package com.vs.music

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment() {

    private var onSongSelectedListener: ((Song) -> Unit)? = null

    fun setOnSongSelectedListener(listener: (Song) -> Unit) {
        onSongSelectedListener = listener
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        
        val recyclerView = view.findViewById<RecyclerView>(R.id.recent_recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(context)
        
        val songs = listOf(
            Song(1, "Track One", "Retro Artist", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3", 0xFF1976D2.toInt()),
            Song(2, "Track Two", "Cassette Soul", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3", 0xFFE53935.toInt()),
            Song(3, "Track Three", "Pink Vibes", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3", 0xFF43A047.toInt()),
            Song(4, "Track Four", "Vintage Beats", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-4.mp3", 0xFFFB8C00.toInt()),
            Song(5, "Track Five", "Analog Dreams", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-5.mp3", 0xFF1976D2.toInt()),
            Song(6, "Track Six", "Lo-Fi Memory", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-6.mp3", 0xFFE53935.toInt()),
            Song(7, "Track Seven", "Neon Echo", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-7.mp3", 0xFF43A047.toInt()),
            Song(8, "Track Eight", "Synth Wave", "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-8.mp3", 0xFFFB8C00.toInt())
        )

        recyclerView.adapter = SongAdapter(songs) { song ->
            onSongSelectedListener?.invoke(song)
        }

        return view
    }
}