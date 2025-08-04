# JZ (Java Swing Quiz Application)

A desktop quiz application built with Java Swing and PostgreSQL as the backend database.  
Supports multiple IDE setups with dedicated branches for **NetBeans** and **VS Code**.

---

## Features

- User authentication (signup/signin)
- Category-based quizzes with randomized questions
- Tracks quiz results and stores them in PostgreSQL
- View quiz history with detailed stats
- Clean, modern UI with custom components and navigation
- Easily extensible with additional categories and questions

---

## Branches

- **netbeans** — Project setup and configuration for NetBeans IDE  
- **vscode** — Setup and configuration for VS Code with manual build/run scripts

---

## Requirements

- Java 17 or higher
- PostgreSQL database
- JDBC PostgreSQL driver (included in `lib/` folder or managed by build tool)
- Optional: Maven or Gradle (if you add build scripts)

---

## Setup

1. Clone the repository  
2. Checkout the branch matching your IDE:  
   ```bash
   git checkout netbeans
   # or
   git checkout vscode
