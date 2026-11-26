# StreamFlix

A small streaming-service manager written in Java for a university object-oriented programming course. It manages a catalogue of movies and series, registers subscribers, and keeps a watchlist for each subscriber. You can use it through a Swing desktop dashboard or a console menu.

![StreamFlix dashboard](docs/screenshot.png)

## Features

- **Catalogue:** add movies (director, duration) or series (creator, seasons, episodes), list every title, and search by genre.
- **Subscribers:** register subscribers with a plan (Basic, Standard or Premium), date of birth and membership date, and list them all.
- **Watchlists:** add titles to a subscriber's watchlist (duplicates are blocked) and view it.
- **Input checks:** menu choices, numbers, plans and dates are validated, and the app asks again when an entry is invalid.
- **Two interfaces:** a tabbed Swing dashboard (Catalog, Subscribers, Watchlist) and a text menu.

## OOP design

| Class | Role |
| --- | --- |
| `Content` (abstract) | Shared fields for every title: ID, title, genre, rating, release date |
| `Movie`, `Series` | Extend `Content` with their own details |
| `Person` (abstract) | Shared fields for people: name, date of birth |
| `Subscriber` | Extends `Person` and implements `Watchable` |
| `Watchable` (interface) | Watchlist behaviour |
| `Date` | Simple date class for birthdays, membership and release dates |
| `StreamFlix` | Entry point, console menus and sample data |
| `StreamFlixFrame` | Swing user interface |

This shows inheritance, abstract classes, an interface, polymorphism (`toString()` overrides) and encapsulation.

## Run it

You need a Java JDK (version 8 or later).

```bash
javac -d build/classes src/*.java
java -cp build/classes StreamFlix            # Swing dashboard
java -cp build/classes StreamFlix console    # console menu
```

On Windows you can also run `run.ps1` in PowerShell. On macOS or Linux, run `./run.sh`.

The app starts with two sample titles (MOV001, SER001) and one sample subscriber (SUB001), so you can try the watchlist straight away.
