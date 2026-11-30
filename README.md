# Piano_Program

A piano tutorial finder that helps users find songs tailored to their difficulty level.

## The Problem

Currently, it's difficult finding piano songs that match my level and that also 
contain actual video tutorials that show you how to play. This program makes it easier to find these songs without having to search through multiple websites and videos.

## How It Works
The program loads songs from a CSV file and stores them in an ArrayList. Each song contains a title, artist, difficulty level, and YouTube tutorial link.

Through a terminal-based menu, users can:

- View all available songs.

- Search for songs by title.

- Filter songs by difficulty.

- Save songs for later.

- View previously saved songs.

Saved songs are stored in a separate CSV file so that users can access them even after closing the program.


![System Diagram](docs/PianoProgram.drawio.png)

## Tech Stack

- **Language:** Java (JDK 25.0 or newer)
- **Data Storage:** CSV File
- **Data Structures:** ArrayLists
- **Libraries:** Java I/O
- **Development Environment:** Visual Studio Code
- **Version Control:** Git and GitHub
- **External Dependencies:** None

## Setup

### Requirements
- Java JDK 25 or newer
- Git

### Clone the Repository
```bash
git clone https://github.com/zackkassie1/Piano_Program.git 
cd Piano_Program
```

### Compile the program
``` bash
javac -d out src/*.java
```

## Usage
Run the program from the project's root directory:

``` bash
java -cp out Main
```

The program will display a menu where users can enter a number to select an option.

### Example

``` text
===== Piano Program =====
1. View all songs
2. Search by title
3. Filter by difficulty
4. Save a song
5. View saved songs
6. Exit

Enter your choice: 3
Enter the difficulty level (Easy, Medium, Hard): Hard

HARD songs:

Title: Blinding Lights
Artist: The Weeknd
Difficulty: hard
Link: https://www.youtube.com/watch?v=P0UaaJE7k8Q
```

Users can copy the tutorial link into their browser to watch the piano tutorial.

## Roadmap

- [X] Create a piano song library

- [X] Add YouTube tutorial links

- [X] Search songs by title

- [X] Filter songs by difficulty

- [X] Create an interactive terminal menu

- [X] Add saved songs

- [X] Store saved songs between program sessions

- [ ] Integrate the YouTube API

- [ ] Create a more user-friendly graphical interface

- [ ] Expand the song library

## Demo

[Demonstration Video](https://youtu.be/pedh_dWiU4M)

## Author

Zack Kassie — [GitHub](https://github.com/zackkassie1)

