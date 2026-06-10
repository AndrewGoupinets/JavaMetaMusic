# 🎵 Music Metadata CLI Tool

A command-line tool for reading and editing audio file metadata, with support for batch updates across folders.

---

## 🚀 Features

- Read audio metadata from files
- Update common metadata fields (title, artist, album, year, genre)
- Apply changes to entire folders recursively
- Supports nested directory traversal
- Simple interactive command-line interface

---

## ⚙️ Requirements

- Java 25 (or newer recommended)
- Maven 3.8+

Check your setup:

```bash
java -version
mvn -version
```

---

## ▶️ Running the Application

Thanks to the Maven configuration, the entry point is already defined.

Simply run:

```bash
mvn exec:java
