# Media3 Sample

[![CI](https://github.com/halilozel1903/Media3Sample/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/Media3Sample/actions/workflows/ci.yml)

One player, two formats: this app plays an MP4 file and an HLS stream with Jetpack Media3 and Jetpack Compose.

## Screenshots

| MP4 | HLS |
| :---: | :---: |
| <img src="docs/screenshots/mp4.png" width="220" alt="MP4"> | <img src="docs/screenshots/hls.png" width="220" alt="HLS"> |

## MP4 and HLS

| | MP4 | HLS |
| --- | --- | --- |
| On the server | One file | A playlist and many short pieces |
| Quality | Always the same | Changes with the connection |
| Languages and subtitles | Inside the file | Separate, loaded when they are needed |
| Library | `media3-exoplayer` | also `media3-exoplayer-hls` |

The code is the same for both. `ExoPlayer` looks at the address and picks a `ProgressiveMediaSource` or an `HlsMediaSource`:

```kotlin
player.setMediaItem(MediaItem.fromUri(url))
player.prepare()
player.play()
```

## What it shows

- [`Sample`](app/src/main/java/com/halil/ozel/media3sample/Sample.kt) has the two videos
- [`PlayerScreen`](app/src/main/java/com/halil/ozel/media3sample/PlayerScreen.kt) creates and releases the player with the lifecycle of the screen, switches between the videos and shows the state of the player
- Quality and speed in the settings of the player
- Full screen when you turn the phone

The videos are the trailer of [Sintel](https://durian.blender.org/) and Dark Truths, a cartoon about video made from Big Buck Bunny, hosted by the [Shaka Player](https://github.com/shaka-project/shaka-player) project. Both use open movies of the Blender Foundation (CC BY 3.0).

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/Media3Sample.git
cd Media3Sample
./gradlew installDebug
```

## Support

If this project helped you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

MIT, see [LICENSE](LICENSE).
