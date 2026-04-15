package com.example.istream

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PlaylistFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_playlist, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val btnBackToHome = view.findViewById<Button>(R.id.btnBackToHome)
        val btnPlaylistLogout = view.findViewById<Button>(R.id.btnPlaylistLogout)
        val rvPlaylist = view.findViewById<RecyclerView>(R.id.rvPlaylist)

        val urls = PlaylistStorage.getUrls(requireContext())

        rvPlaylist.layoutManager = LinearLayoutManager(requireContext())
        rvPlaylist.adapter = PlaylistAdapter(urls) { clickedUrl ->
            findNavController().navigate(
                R.id.action_playlistFragment_to_homeFragment,
                bundleOf("videoUrl" to clickedUrl)
            )
        }

        btnBackToHome.setOnClickListener {
            findNavController().navigate(R.id.action_playlistFragment_to_homeFragment)
        }

        btnPlaylistLogout.setOnClickListener {
            findNavController().navigate(R.id.action_playlistFragment_to_loginFragment)
        }
    }
}
