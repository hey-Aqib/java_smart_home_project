# Smart Home Control System

A Java Swing desktop application that simulates a Smart Home Control Panel, allowing users to manage smart devices across multiple rooms including lights, colored lights, air conditioners, and coolers.

---

## Concepts Demonstrated

| Concept | Implementation |
|---|---|
| Event Handling | Buttons, sliders, spinners, color chooser, menu bar with keyboard shortcuts (Ctrl+S, Ctrl+Q) |
| Exception Handling | Input validation with IllegalArgumentException, FileNotFoundException vs IOException handling, JOptionPane error dialogs |
| Code Refactoring | Single-responsibility methods, buildAllRooms() eliminates duplication, validation constants, meaningful naming |
| Unit Testing | 32 JUnit 4 test cases covering all device classes, boundary values, and exception paths |
| Git & GitHub | Version-controlled with meaningful commits |

---

## Features

- 4 Rooms: Living Room, Kitchen, Study, Bedroom
- 4 Device Types: SmartLight, SmartColoredLight, SmartAirConditioner, SmartCooler
- Menu Bar: File (Save All, Export Log, Exit) and Help (About)
- Status Bar showing the last performed action
- Input validation with descriptive error dialogs
- File logging of all device state changes to devices.txt

---

## Project Structure

```
project/
├── SmartHomeApp.java        # Main application (all classes + GUI)
├── SmartHomeAppTest.java    # JUnit 4 unit tests
├── .gitignore
└── README.md
```

---

## Setup and Running

### Prerequisites

- Java 17 or higher (required for pattern matching instanceof)
- Eclipse IDE (recommended)

### Run in Eclipse

1. Clone or download this repository
2. Open Eclipse → File → Open Projects from File System → select the project folder
3. Right-click SmartHomeApp.java → Run As → Java Application

### Run in Terminal

```bash
javac SmartHomeApp.java
java SmartHomeApp
```

### Run Unit Tests in Eclipse

1. Right-click SmartHomeAppTest.java → Run As → JUnit Test
2. If prompted, click "Add JUnit 4 library to build path" and press OK
3. All 32 tests should pass with a green bar

---

## Input Validation

| Input | Handling |
|---|---|
| Letters typed in brightness field | NumberFormatException caught, error dialog shown |
| Value outside 0-100 in brightness | IllegalArgumentException caught, validation dialog shown |
| Temperature outside 16-30 range | IllegalArgumentException caught, validation dialog shown |
| Log file missing on Show All Status | Friendly message displayed, no crash |
| File write permission error | IOException caught, error dialog shown |

---

## Git Commit History

```
feat: add README and gitignore
feat: add JUnit 4 unit tests
feat: refactor GUI with menu bar, status bar, and room factories
feat: add exception handling and input validation
Initial commit: SmartHomeApp with Swing GUI
```

---

## Screenshots

> Run the application and add screenshots here.
