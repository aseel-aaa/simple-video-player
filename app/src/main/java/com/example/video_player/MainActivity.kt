package com.example.video_player

import android.R
import android.net.Uri
import android.net.Uri.*
import android.widget.MediaController
import android.widget.VideoView //play the video files
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import com.example.video_player.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) { //entry point
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val videoView = findViewById<VideoView>(binding.testView.id)
        //Create MediaController
        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)

        //specify the locaion of media file
        val uri: Uri = parse("android.resource://"
                + packageName
                + "/raw/test")

        //Setting MediaController and URI, then starting the videoview
        videoView.setMediaController(mediaController)
        videoView.setVideoURI(uri)
        videoView.requestFocus()
        videoView.start()
    }
    }


