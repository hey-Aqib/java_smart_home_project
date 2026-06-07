# Smart Home Control System

A Java Swing desktop application that simulates a **Smart Home Control Panel**, allowing users to manage smart devices (lights, colored lights, air conditioners, coolers) across multiple rooms.

Built as an SCD (Software Construction & Development) Lab project demonstrating five core software engineering concepts.

---

## 🛠 Concepts Demonstrated

| Concept | Implementation |
|---|---|
| **Event Handling** | Buttons, sliders, spinners, color chooser, JMenuBar with keyboard shortcuts (Ctrl+S, Ctrl+Q) |
| **Exception Handling** | Input validation with `IllegalArgumentException`, separate `FileNotFoundException` vs `IOException` handling, `JOptionPane` error dialogs |
| **Code Refactoring** | Single-responsibility methods, `buildAllRooms()` eliminates duplication, validation constants, meaningful naming |
| **Unit Testing** | 35+ JUnit 4 test cases covering all device classes, boundary values, and exception paths |
| **Git & GitHub** | Version-controlled with meaningful commits and this README |

---

## 📋 Features

- **4 Rooms**: Living Room, Kitchen, Study, Bedroom
- **4 Device Types**:
  - `SmartLight` — brightness control (0–100%)
  - `SmartColoredLight` — brightness + color picker
  - `SmartAirConditioner` — temperature control (16–30°C)
  - `SmartCooler` — fan speed control (1–5)
- **Menu Bar**: File → Save All Status, Export Log, Exit | Help → About
- **Status Bar**: Shows last action at the bottom of the window
- **Input Validation**: Text fields validate non-numeric and out-of-range inputs with descriptive error dialogs
- **File Logging**: Device state changes are appended to `devices.txt`

---

## 🚀 Setup & Running

### Prerequisites
- Java 17+ (for pattern matching `instanceof`)
- Eclipse IDE (recommended) or any Java IDE

### Run in Eclipse
1. Clone or download this repository
2. Open Eclipse → File → Open Projects from File System → select the `project` folder
3. Right-click `SmartHomeApp.java` → **Run As → Java Application**

### Run in Terminal
```bash
javac SmartHomeApp.java
java SmartHomeApp
```

### Run Unit Tests in Eclipse
1. Right-click `SmartHomeAppTest.java` → **Run As → JUnit Test**
2. If prompted: click **"Add JUnit 4 library to build path"** → OK
3. All 35+ tests should pass (green bar)

---

## 📂 Project Structure

```
project/
├── SmartHomeApp.java        # Main application (all classes + GUI)
├── SmartHomeAppTest.java    # JUnit 4 unit tests
├── .gitignore
└── README.md
```

---

## 📸 Screenshots

> _Run the application and take screenshots here._

---

## ✅ Exception Handling Examples

| Scenario | Handling |
|---|---|
| Type letters in brightness field | `NumberFormatException` → "is not a valid number" dialog |
| Type `150` in brightness field | `IllegalArgumentException` → "must be between 0 and 100" dialog |
| Type `5` in temperature field | `IllegalArgumentException` → "must be between 16°C and 30°C" dialog |
| Log file missing on "Show All" | Friendly message (no crash, no dialog spam) |
| File write permission error | `IOException` → error dialog shown to user |

---

## 🔀 Git Commit History

```
feat: add README and .gitignore
feat: add JUnit 4 unit tests (35+ test cases)
feat: refactor GUI with menu bar, status bar, and room factories
feat: add exception handling and input validation
Initial commit: SmartHomeApp with Swing GUI
```
