# 📚 Library Management System

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-IDE-000000?style=flat-square&logo=intellijidea&logoColor=white)
![Interface](https://img.shields.io/badge/Interface-CLI-0078D4?style=flat-square)
![Status](https://img.shields.io/badge/Status-In_Development-yellow?style=flat-square)

A Java-based, command-line library management system designed to model everyday library operations, including book cataloging, member registration, borrowing, returns, and reporting.

The project demonstrates core Java programming, object-oriented design, and the implementation of a custom dynamic array. It provides a foundation for a more complete library management application, with book sales and persistent data storage as possible future extensions.

## Table of Contents

- [Features](#features)
- [Technologies](#technologies)
- [Project Structure](#project-structure)
- [Class Design](#class-design)
- [Getting Started](#getting-started)
- [Usage](#usage)
- [Example](#example)
- [Programming Concepts](#programming-concepts)
- [Current Limitations](#current-limitations)
- [Future Improvements](#future-improvements)
- [Contributing](#contributing)
- [Author](#author)
- [License](#license)

## Features

| Feature | Description | Status |
| --- | --- | --- |
| Member registration | Register members with a name, generated ID, and address. | Implemented |
| Book registration | Store book titles, publication years, IDs, and one or more authors. | Implemented |
| Borrowing | Create borrowing records for members and associate books with them. | In development |
| Book returns | Remove books from borrowing records and update availability. | In development |
| Member reports | Display registered members. | Implemented |
| Book reports | Request reports for all, available, or borrowed books. | In development |
| Borrowing reports | Look up borrowing records by ID. | In development |
| Book sales | Support purchases and sales transactions. | Planned extension |

## Technologies

- **Java 17 (JDK 17)** — the Java version configured in the project.
- **Java Standard Library** — including `Scanner` for console input and `Arrays` for formatting.
- **IntelliJ IDEA** — project configuration and development environment.
- **Command-line interface (CLI)** — interaction through text commands.
- **Custom data structure** — `MyArrayList`, an array-backed collection that expands as elements are added.

The reviewed source files do not require external libraries or a database to compile.

## Project Structure

```text
Library/
├── .idea/                       # IntelliJ IDEA configuration
├── out/production/Ketabkhone2/    # Compiled output
├── src/
│   ├── Main.java                # Application entry point and command handling
│   ├── Library.java             # Library collections and operations
│   ├── Book.java                # Book model
│   ├── Writer.java              # Author model
│   ├── Member.java              # Library member model
│   ├── Address.java             # Member address model
│   ├── Borrow.java              # Borrowing record model
│   └── MyArrayList.java          # Custom dynamic array implementation
├── Ketabkhone2.iml              # IntelliJ IDEA module configuration
└── README.md                    # Project documentation
```

## Class Design

| Class | Responsibility |
| --- | --- |
| `Main` | Reads console commands and coordinates application operations. |
| `Library` | Maintains collections of books, members, and borrowing records. |
| `Book` | Represents a book, its authors, publication year, ID, and borrowing flag. |
| `Writer` | Stores an author's first and last names. |
| `Member` | Represents a registered library user. |
| `Address` | Stores province, town, street, and building number information. |
| `Borrow` | Associates a member with a collection of books and a borrowing ID. |
| `MyArrayList` | Manages an expandable array of objects, including insertion, retrieval, and removal. |

### Class Relationships

```mermaid
classDiagram
    Main ..> Library : uses
    Library o-- Book : manages
    Library o-- Member : registers
    Library o-- Borrow : tracks
    Book --> "0..*" Writer : authors
    Member --> Address : address
    Borrow --> Member : borrower
    Borrow o-- Book : items
    Library --> MyArrayList : storage
    Borrow --> MyArrayList : storage
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 17
- Git (for cloning the repository)
- IntelliJ IDEA or a terminal with Java available on the system PATH

Check your Java installation:

```bash
java -version
javac -version
```

### 1. Clone the Repository

```bash
git clone https://github.com/atakalloo1386-creator/Library.git
cd Library
```

### 2. Run with IntelliJ IDEA

1. Open IntelliJ IDEA and select **Open**.
2. Select the cloned `Library` directory.
3. Set the project SDK to JDK 17 if necessary.
4. Open `src/Main.java`.
5. Run the `main` method using the IDE's Run button.
6. Enter commands in the Run console.

### 3. Run from the Terminal

From the repository root, compile the Java source files into a separate build directory:

```bash
javac -encoding UTF-8 -d build src/*.java
```

Then start the application:

```bash
java -cp build Main
```

## Usage

The application reads commands from the console. Commands are case-sensitive; use the lowercase forms below. Enter the requested values when prompted.

| Command | Purpose |
| --- | --- |
| `add member` | Register a new member and their address. |
| `add book` | Add a book and its authors to the catalog. |
| `borrow` | Start a borrowing record for a member. The current flow first requests a borrowing ID, then a member ID. |
| `item` | Request to attach an available book to a borrowing record using IDs. |
| `report customers` | Display registered members. |
| `report book` | Select a book report: 1 for all books, 2 for available books, or 3 for borrowed books. |
| `report borrow` | Request details for a borrowing ID. |
| `remove` | Request a book return by entering the borrowing ID followed by the book ID. |
| `terminate` | Exit the application. |

IDs for new books, members, and borrowing records are generated by the application. The borrowing, return, and book-report commands are present but still require fixes before reliable use.

## Example

The following illustrative console session registers a member, adds a book, and requests a member report. The generated member ID will vary each time.

```text
enter command
add member
Enter name:
Sara
Enter province name
Lombardy
Enter townName:
Milan
Enter streetName:
Roma
enter plaque:
12
member add successfully.your id is 1234

enter command
add book
Enter name
Clean_Code
Enter number of writers:
1
firstName:
Robert
lastName:
Martin
Enter year:
2008
book add successfully

enter command
report customers
```

To close the program, enter `terminate`.

> **Input note:** The current implementation reads text one whitespace-delimited token at a time. Use single-word values or underscores for multi-word titles, names, and street names.

## Programming Concepts

This project explores several foundational Java and software development concepts:

- **Object-oriented programming (OOP):** modeling domain entities as separate classes and objects.
- **Encapsulation:** using fields, constructors, getters, and setters to organize object state.
- **Composition and association:** linking books to authors, members to addresses, and borrowing records to members and books.
- **Custom data structures:** implementing an expandable object array with insertion, access, and removal operations.
- **Control flow:** using loops, conditional statements, and switch statements to handle commands.
- **Exception handling:** using `try-catch` blocks during collection operations.
- **Console input:** processing user commands and values through `Scanner`.

## Current Limitations

This repository is a learning-oriented implementation rather than a production-ready library system.

- Data is maintained in memory and is lost when the application exits.
- Borrowing and return operations need corrections to collection handling and book availability updates.
- Some reporting and member-history methods are incomplete. In particular, `Borrow.getItems()` currently returns `null`, and some book reports print the array rather than individual book details.
- The custom array's removal logic needs bounds and index corrections.
- Randomly generated IDs do not guarantee uniqueness, and input validation is limited.
- A dedicated sales workflow is not implemented in the current console interface.

## Future Improvements

- [ ] Correct borrowing, return, and book-report logic.
- [ ] Improve the custom collection or introduce type-safe generic collections.
- [ ] Add unique ID generation and comprehensive input validation.
- [ ] Add book search by title, author, and ID.
- [ ] Implement borrowing history, due dates, and overdue notifications.
- [ ] Add book sales, prices, inventory quantities, and transaction records.
- [ ] Introduce persistent storage using JDBC and a relational database.
- [ ] Add automated tests using JUnit.
- [ ] Introduce Maven or Gradle for build management.
- [ ] Add a graphical interface or develop a web-based version using Spring Boot.
- [ ] Add a `.gitignore` for generated build output and local IDE files.

## Contributing

Suggestions and improvements are welcome. To propose a change:

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature/my-improvement`.
3. Commit your changes: `git commit -m "Describe the improvement"`.
4. Push your branch: `git push origin feature/my-improvement`.
5. Open a pull request describing your changes.

## Author

Developed by [atakalloo1386-creator](https://github.com/atakalloo1386-creator).

**Repository:** [Library](https://github.com/atakalloo1386-creator/Library)

## License

No explicit license is currently included in this repository. A license should be added before granting permissions for reuse or redistribution.
