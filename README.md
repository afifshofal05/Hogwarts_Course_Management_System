# Hogwarts University Course Management System

A Hogwarts-themed desktop application developed using Java Swing, designed to provide a simple and interactive university course management experience with a magical user interface.

## Features

### Student Panel
- Student registration and secure login.
- Personalized student dashboard.
- View available courses and course credits.
- Enroll in courses without prerequisites.
- Search courses by course name or course code.
- Real-time search results.
- Duplicate course enrollment prevention.
- Edit personal information and change passwords.
- Upload and update profile pictures.

### Administrator Panel
- View and manage student records.
- Manage course information.
- Add, update and remove courses.
- Reset student passwords.
- Manage university data.

## Available Courses

| Course Name | Course Code | Credits |
|---|---|---|
| Charms | CHM101 | 3 |
| Potions | POT101 | 3 |
| Transfiguration | TRN101 | 3 |
| Defence Against the Dark Arts | DADA101 | 3 |
| Herbology | HER101 | 3 |
| Astronomy | AST101 | 3 |
| History of Magic | HOM101 | 3 |
| Care of Magical Creatures | CMC101 | 3 |

## System Requirements

- Java Development Kit (JDK) 22 or newer.
- Visual Studio Code or any Java-supported IDE (optional).
- Command Prompt, PowerShell or Terminal.

## How to Run

Download or clone the repository and open the project folder. Open a terminal in the directory where `Main.java` and `Admin.java` are located.

### Run the Student Application

**Step 1:** Compile the Java program.

```bash
javac Main.java
```

Press Enter.

**Step 2:** Run the application.

```bash
java Main
```

Press Enter. Register a new student account or log in with an existing account.

### Run the Administrator Application

**Step 1:** Compile the administrator program.

```bash
javac Admin.java
```

Press Enter.

**Step 2:** Run the application.

```bash
java Admin
```

Press Enter and log in using the default administrator credentials.

### Default Administrator Credentials

| Username | Password |
|---|---|
| admin | admin |

## Technologies Used

- Java
- Java Swing
- Java AWT
- Object-Oriented Programming (OOP)
- File Handling
- PBKDF2 Password Hashing
- Adobe Photoshop — Interface Design

## Project Highlights

- Custom Hogwarts-themed graphical user interface.
- Modern dark interface with gold accents.
- Interactive navigation and live course searching.
- Local file-based data storage.
- Secure student password hashing.
- Separate student and administrator applications.
- No external database required.

## Data Storage

The application uses local text files to manage student records, course information and enrollments. Personal student data, uploaded profile pictures and unnecessary development files are excluded from the GitHub repository using `.gitignore`.

## Author

**Afif Ahmad Shofal**

## License

MIT License. See [LICENSE](LICENSE) for details.

Copyright © 2026 Afif Ahmad Shofal.
