# Setup Instructions

## JDK Version Used
- JDK: `17` 
- OS: Windows

## Install JDK
1. Download JDK from an official source (Temurin/Oracle/OpenJDK).
2. Run installer and complete setup.

## Configure Environment Variables (Windows)
1. Set `JAVA_HOME` to your JDK path  
   (example: `C:\Program Files\Java\jdk-17`)
2. Add `%JAVA_HOME%\bin` to `Path`.
3. Restart terminal/IDE.

## Verify Installation (PowerShell)
    java -version
    javac -version
    echo $env:JAVA_HOME

##  Hello, World!
1. Create `Main.java` with the following content:
```
    public class Main {
        public static void main(String[] args) {
            System.out.println("Hello, World!");
        }
    }
   ```
2. Compile and run: 
```
    javac Main.java
    java Main
```
3. Output:
```
    Hello, World!
```

## Screenshots
### 1. Main.java file in IDE
![img.png](img.png)

### 2. Compile and Run terminal output of the Main.java program
![img_1.png](img_1.png)