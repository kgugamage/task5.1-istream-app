package com.example.istream

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etVideoUrl = view.findViewById<EditText>(R.id.etVideoUrl)
        val btnPlay = view.findViewById<Button>(R.id.btnPlay)
        val btnAddToPlaylist = view.findViewById<Button>(R.id.btnAddToPlaylist)
        val btnMyPlaylist = view.findViewById<Button>(R.id.btnMyPlaylist)
        val btnLogout = view.findViewById<Button>(R.id.btnLogout)
        val webView = view.findViewById<WebView>(R.id.webViewPlayer)

        webView.visibility = View.GONE

        val passedUrl = arguments?.getString("videoUrl")
        if (!passedUrl.isNullOrEmpty()) {
            etVideoUrl.setText(passedUrl)
        }

        btnPlay.setOnClickListener {
            val url = etVideoUrl.text.toString().trim()

            when {
                url.isEmpty() -> {
                    Toast.makeText(requireContext(), "Enter a YouTube URL", Toast.LENGTH_SHORT).show()
                }
                !isValidYoutubeUrl(url) -> {
                    Toast.makeText(requireContext(), "Invalid YouTube URL", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    openVideo(url)
                }
            }
        }

        btnAddToPlaylist.setOnClickListener {
            val url = etVideoUrl.text.toString().trim()

            when {
                url.isEmpty() -> {
                    Toast.makeText(requireContext(), "Enter a YouTube URL", Toast.LENGTH_SHORT).show()
                }
                !isValidYoutubeUrl(url) -> {
                    Toast.makeText(requireContext(), "Invalid YouTube URL", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    PlaylistStorage.saveUrl(requireContext(), url)
                    Toast.makeText(requireContext(), "Added to playlist", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnMyPlaylist.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_playlistFragment)
        }

        btnLogout.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_loginFragment)
        }
    }

    private fun isValidYoutubeUrl(url: String): Boolean {
        return url.contains("youtube.com/watch?v=") || url.contains("youtu.be/")
    }

    private fun openVideo(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
}
