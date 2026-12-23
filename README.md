# Assignment 2 · Playlist

## 1. What the program does

This Java program stores artists, songs and ordered playlists. Each song tracks its own plays and likes. The Morning and Evening playlists share the same song, Nurzhan, so a play in either playlist changes both reports. The demo also moves a song, removes another and shows how a playlist protects its order.

![UML class diagram](docs/classes.png)

[Editable draw.io diagram](docs/classes.drawio)

## 2. Compile and run

Use JDK 17 or newer. From the repository root, run these commands.

```sh
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main output

![Demo showing three plays of Nurzhan in both playlists](docs/screenshots/Main_result.jpg)

### LabTests output

![All 28 checks passed](docs/screenshots/Lab_result.jpg)

## 3. Design and debugging

**Why can getArtist() return the original artist?** An artist has only final fields, and its strings and year cannot be edited through a reference. An array is different. If a caller could write null into the first slot of the playlist’s own array, the count would stay the same while the first song disappeared. The copy from `getSongs()` protects the slots and keeps the same song references so that play counts still update.

**Why aggregation?** Morning and Evening both refer to Nurzhan. Removing it from Morning would leave the song in Evening with all its plays. The song can also exist before it joins any playlist.

**What went wrong during testing?** Two duration checks failed with Arabic regional settings because the default formatter used different digits. Using `java.util.Locale.ROOT` in both `Song.duration()` and `Playlist.toString()` keeps the time format consistent. All 28 checks passed on the next run.

## 4. AI use

OpenAI ChatGPT (Codex) generated Artist, Song, Playlist, Main and LabTests, ran the tests, fixed the formatting issue, and prepared the UML diagram and README. The output images were rendered from actual Java runs. No IDE code completion was used during generation.
