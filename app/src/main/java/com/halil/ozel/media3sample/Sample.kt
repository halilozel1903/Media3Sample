package com.halil.ozel.media3sample

import androidx.media3.exoplayer.ExoPlayer

/** A video in one of the two formats that this app shows. */
enum class Sample(val format: String, val title: String, val description: String, val url: String) {
    Progressive(
        format = "MP4",
        title = "Sintel, trailer",
        description = "One file in one quality. ExoPlayer plays it with a ProgressiveMediaSource.",
        url = "https://media.w3.org/2010/05/sintel/trailer.mp4",
    ),
    Hls(
        format = "HLS",
        title = "Tears of Steel",
        description = "A playlist with the same video in several qualities, with subtitles. " +
            "ExoPlayer plays it with an HlsMediaSource and adapts to the connection.",
        url = "https://storage.googleapis.com/shaka-demo-assets/tos/hls.m3u8",
    ),
}
