
# Financial Batch System for Java (GUI and CLI)
A Java-based financial batch processing program that automatically generates fixed-length records.  
It features automated build-and-test pipelines via GitHub Actions (Continuous Integration).

## Key Features
**Fixed-Length Record**      
Processes and generates 10,000-byte data records with strict zero-byte padding.      
Constant definition (RECORD_LENGTH = 10,000) to completely avoid magic numbers       
and ensure uniform sizing across the header, body, and footer generators.          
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
**Environment:** GUI (IntelliJ IDEA), CLI (Terminal)      
**Encoding Support:** UTF-8, Shift-JIS, MS932      

## How to Run (macOS)      
**Navigate to the project in your terminal to compile and run.**      
1. Move to the project root directory:      
   cd /path/to/financial-batch      
2.Verify your current directory (optional):      
   pwd      
3.Compile the Java source file:      
   javac src/Main.java      
4.Run the program(Optional parameter: e.g., 200, Default is 100):         
   java -cp src Main 200        
   and complete.

![Execution Output](Output.png)



## GitHub Actions (CI) Workflow (Automated Build & Test)         
**Automate build and test pipelines on every push**         
1. Move to the project root directory:         
   cd /path/to/financial-batch      
2. Commit and push to the main branch:      
   git add .   
   git commit -m "Optional your commit message"      
   git push origin main         
3. Verify that the branch is set to "main -> main",      
   check that a green checkmark appears        
   next to your repository on the GitHub Actions page,     
   and complete.





