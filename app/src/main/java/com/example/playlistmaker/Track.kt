package com.example.playlistmaker

data class Track(
    val trackId: Long, // <-- ИЗМЕНИЛИ НА LONG
    val trackName: String,
    val artistName: String,
    val trackTime: String
)