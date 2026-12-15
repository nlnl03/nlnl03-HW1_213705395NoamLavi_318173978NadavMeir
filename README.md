# Message Management System (Java OOP)

A console application in Java that manages different kinds of messages (**email**, **SMS** and **notice-board** messages) through an interactive menu. The project was built as an object-oriented programming assignment and focuses on **inheritance, abstraction, interfaces, encapsulation and custom exceptions**.

## Features

- **Add** a board, email or SMS message interactively, with validation on every field
- **Delete** a message
- **Print** all messages
- **Search** messages by keywords (case-insensitive)
- **List digital messages only** (email and SMS), together with their communication method
- **Print previews** of all messages, each type with its own preview format
- Sample data is loaded on start-up

### Message types

| Class          | Extends / implements          | Extra data |
|----------------|-------------------------------|------------|
| `Message`      | *abstract base class*         | sender, recipient, content, send date; keyword search and word count; abstract `generatePreview()` |
| `EmailMessage` | `Message`, `IDigital`         | subject and a list of file attachments (add / remove) |
| `SMSMessage`   | `Message`, `IDigital`         | phone number, validated on creation |
| `BoardMessage` | `Message`                     | priority (`REGULAR` / `URGENT` / `CRITICAL`) and an expiration date |

### Supporting types

- `IDigital` – interface for messages sent over a digital channel (`printCommunicationMethod()`)
- `File` – attachment model (name and type)
- `AttachmentException`, `SMSFormatException` – custom checked exceptions
- `PriorityType` – enum for board-message priority

## OOP Concepts Demonstrated

- Abstract classes and abstract methods
- Interfaces and polymorphism (`instanceof` filtering, overridden previews)
- Encapsulation with validating setters
- `final` classes
- Constructor chaining
- Custom exceptions and exception handling
- Enums
- Date handling with `java.time` (`LocalDate`, `LocalDateTime`, custom `DateTimeFormatter`)

## Project Structure

```
├── main.java               # Entry point (class Main) and interactive menu
├── Message.java            # Abstract base class
├── EmailMessage.java
├── SMSMessage.java
├── BoardMessage.java       # Also defines the PriorityType enum
├── IDigital.java
├── File.java
├── AttachmentException.java
└── SMSFormatException.java
```

## Running

Requires **Java 8+**. Open the folder in an IDE (IntelliJ IDEA, Eclipse or VS Code with the Java extension) and run the `Main` class, or from the command line:

```bash
javac *.java
java Main
```

## Authors

**Noam Lavi** · [GitHub](https://github.com/nlnl03)
**Nadav Meir** · [GitHub](https://github.com/nadavxmeir)
