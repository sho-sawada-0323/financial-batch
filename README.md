
# Financial Batch System for Java (GUI and CLI)
A Java-based financial batch processing program that automatically generates fixed-length records.  
It features automated build-and-test pipelines via GitHub Actions (Continuous Integration).

## Key Features
**Fixed-Length Record**      
Processes and generates 10,000-byte data records,   
with strict zero-byte padding for legacy financial system integration.   

**Cross Platform Compatibility (macOS and Windows)**    
Automated the Handling of Multi-byte character sets      
to eliminate legacy encoding errors(UTF-8, Shift-JIS, MS932, etc.),    
efficiently preventing character corruption in financial legacy environments.       








## 🛠 Tech Stack
* Java 17 (Eclipse Temurin)
* Git / GitHub Actions

## 💻 How to Run

1. Clone or download the repository.
2. Navigate to the project root directory in your terminal and compile:
   ```bash
   javac src/Main.java
