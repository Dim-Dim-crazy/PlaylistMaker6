package com.example.playlistmaker

data class TrackDto(
    val trackId: Long = 0L,
    val trackName: String? = null,
    val artistName: String? = null,
    val trackTimeMillis: Long = 0L
)