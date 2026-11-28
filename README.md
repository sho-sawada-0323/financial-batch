
# Financial Batch System for Java(GUI and CLI)

A Java-based financial batch processing mock program that generates fixed-length records. This project demonstrates robust file I/O handling using `try-with-resources` and automated build/test pipelines via GitHub Actions (CI).

## 🚀 Key Features
* **Fixed-Length Record Generation**: Accurately formats and outputs headers, data records (with sequential IDs), and footers (total record counts).
* **Secure File I/O**: Implements Java's standard `try-with-resources` to ensure proper resource management and exception handling.
* **CI/CD Pipeline (GitHub Actions)**: Automated compilation and testing (`javac` / `java`) running on a Linux (Ubuntu) cloud environment upon every push.

## 🛠 Tech Stack
* Java 17 (Eclipse Temurin)
* Git / GitHub Actions

## 💻 How to Run

1. Clone or download the repository.
2. Navigate to the project root directory in your terminal and compile:
   ```bash
   javac src/Main.java
