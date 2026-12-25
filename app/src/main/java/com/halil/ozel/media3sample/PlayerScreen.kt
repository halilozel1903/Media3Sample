package com.halil.ozel.media3sample

import android.content.res.Configuration
import androidx.annotation.OptIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LifecycleStartEffect
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

@Composable
fun PlayerScreen() {
    val context = LocalContext.current
    var sample by rememberSaveable { mutableStateOf(Sample.Progressive) }
    var position by rememberSaveable { mutableLongStateOf(0L) }
    var playWhenReady by rememberSaveable { mutableStateOf(true) }
    var player by remember { mutableStateOf<ExoPlayer?>(null) }
    var state by remember { mutableIntStateOf(Player.STATE_IDLE) }
    var error by remember { mutableStateOf<String?>(null) }

    // The decoder and the network are only in use while the app is visible.
    LifecycleStartEffect(Unit) {
        val exoPlayer = ExoPlayer.Builder(context).build()
        exoPlayer.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                state = playbackState
            }

            override fun onPlayerErrorChanged(playbackError: PlaybackException?) {
                error = playbackError?.errorCodeName
            }
        })
        // The player finds the right media source from the address. HLS only needs its library.
        exoPlayer.setMediaItem(MediaItem.fromUri(sample.url), position)
        exoPlayer.playWhenReady = playWhenReady
        exoPlayer.prepare()
        player = exoPlayer

        onStopOrDispose {
            position = exoPlayer.currentPosition
            playWhenReady = exoPlayer.playWhenReady
            player = null
            exoPlayer.release()
        }
    }

    if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE) {
        Video(player, Modifier.fillMaxSize())
    } else {
        Scaffold(topBar = { TopBar() }) { padding ->
            Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState())) {
                Video(player, Modifier.fillMaxWidth().aspectRatio(16f / 9f))
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SamplePicker(sample) {
                        sample = it
                        player?.run {
                            setMediaItem(MediaItem.fromUri(it.url))
                            prepare()
                            play()
                        }
                    }
                    Text(sample.title, style = MaterialTheme.typography.headlineSmall)
                    Text(sample.description, style = MaterialTheme.typography.bodyLarge)
                    Text(
                        text = error?.let { "Playback failed: $it" } ?: "State: ${stateName(state)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    when {
                        error != null -> Button(onClick = { player?.prepare() }) { Text("Try again") }
                        state == Player.STATE_ENDED -> Button(
                            onClick = {
                                player?.seekTo(0)
                                player?.play()
                            },
                        ) { Text("Play again") }
                    }
                }
            }
        }
    }
}

/** What the state of the player means. */
internal fun stateName(state: Int): String = when (state) {
    Player.STATE_BUFFERING -> "buffering"
    Player.STATE_READY -> "ready"
    Player.STATE_ENDED -> "ended"
    else -> "idle"
}

@kotlin.OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBar() = TopAppBar(title = { Text("Media3 Sample") })

@Composable
private fun SamplePicker(selected: Sample, onSelect: (Sample) -> Unit) {
    SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
        Sample.entries.forEachIndexed { index, sample ->
            SegmentedButton(
                selected = sample == selected,
                onClick = { if (sample != selected) onSelect(sample) },
                shape = SegmentedButtonDefaults.itemShape(index, Sample.entries.size),
            ) {
                Text(sample.format)
            }
        }
    }
}

@OptIn(UnstableApi::class)
@Composable
private fun Video(player: Player?, modifier: Modifier) {
    AndroidView(
        factory = {
            PlayerView(it).apply {
                setShowSubtitleButton(true)
                setShowNextButton(false)
                setShowPreviousButton(false)
                setShowBuffering(PlayerView.SHOW_BUFFERING_WHEN_PLAYING)
                controllerAutoShow = false
                keepScreenOn = true
            }
        },
        update = { it.player = player },
        modifier = modifier.background(Color.Black),
    )
}
