
# Financial Batch System for Java (GUI and CLI)
A Java-based financial batch processing program that automatically generates fixed-length records.  
It features automated build-and-test pipelines via GitHub Actions (Continuous Integration).

## Key Features
**Fixed-Length Record**      
Processes and generates 10,000-byte data records with strict zero-byte padding.      
Supports flexible CLI arguments to dynamically generate custom record counts(e.g., 100 to 1000)      
for legacy financial system integration.   

**Cross Platform Compatibility (macOS and Windows)**    
Automated the Handling of Multi-byte character sets      
to eliminate legacy encoding errors(UTF-8, Shift-JIS, MS932, etc.).   
Refactored from standard "FileWriter" to a combination of 
FileOutputStream and OutputStreamWriter with "StandardCharsets.UTF_8",
efficiently preventing character corruption in financial legacy environments. 

## Tech Stack   　　　
**Language:** Java                　　
**Runtime / JDK:** Java 17 (Eclipse Temurin)           
**Tools & CI/CD:** Git, GitHub Actions      
**Environment:** GUI (Eclipse), CLI (Terminal)      
**Encoding Support:** UTF-8, Shift-JIS, MS932      

## How to Run
1. Clone or download the repository.
2. Navigate to the project root directory in your terminal and compile:
   ```bash
   javac src/Main.java
