# Raspic

A music catalogue and playlist manager written in Java, inspired by streaming platforms such as Spotify and Deezer. It runs either in the terminal or with a JavaFX graphical interface, and playback is simulated: no audio is actually played.

Built by a team of two to practise object-oriented programming.

## Features

| Role | What they can do |
|---|---|
| **Visitor** | Search and play tracks, browse albums, artists and groups |
| **Subscriber** | Everything above, plus create playlists, join collaborative playlists, view their listening history, rate and review tracks |
| **Administrator** | Manage artists, groups, albums and tracks, view statistics and all reviews |

## Tech stack

- **Java 22** and **Maven**
- **JavaFX 22** for the graphical interface
- **Gson** for saving data as JSON

## Getting started

You need a JDK 22 or later and Maven.

```bash
git clone https://github.com/arakeri10/Raspic.git
cd Raspic
mvn clean package
java -jar target/Raspic-1.0.jar
```

At startup, choose `1` for the terminal version or `2` for the graphical version. Data is saved as JSON files in a `Data/` folder, created in the directory you run the program from. On first launch, the program creates demo accounts and sample tracks (see the constructor in `Software.java`).

## Project structure

```text
src/main/java/fr/arakeri10/raspik/
├── Raspic.java     entry point: terminal or graphical version
├── artist/         solo artists and groups
├── songs/          tracks, albums, playlists and reviews
├── users/          visitors, subscribers and administrators
├── data/           JSON files and serializers
└── software/       terminal interface (cli) and JavaFX interface (gui)
```

## Known limits

This is a learning project: password storage is not secure (simple `hashCode`), so do not use a real password.
