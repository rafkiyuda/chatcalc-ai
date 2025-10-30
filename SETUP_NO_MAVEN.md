# Manual Setup (Without Maven)

This guide shows how to set up the project without Maven by manually downloading JAR files.

## Step 1: Download Required JAR Files

Create a `lib` folder in your project directory and download these JAR files:

### Main Library
1. **google-genai-1.0.0.jar**
   - URL: https://repo1.maven.org/maven2/com/google/genai/google-genai/1.0.0/google-genai-1.0.0.jar
   - Save to: `lib/google-genai-1.0.0.jar`

### Dependencies (Required)

The google-genai library has dependencies. Download all of these:

2. **gson-2.10.1.jar** (JSON parsing)
   - URL: https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar
   - Save to: `lib/gson-2.10.1.jar`

3. **okhttp-4.12.0.jar** (HTTP client)
   - URL: https://repo1.maven.org/maven2/com/squareup/okhttp3/okhttp/4.12.0/okhttp-4.12.0.jar
   - Save to: `lib/okhttp-4.12.0.jar`

4. **okio-3.6.0.jar** (Required by okhttp)
   - URL: https://repo1.maven.org/maven2/com/squareup/okio/okio/3.6.0/okio-3.6.0.jar
   - Save to: `lib/okio-3.6.0.jar`

5. **kotlin-stdlib-1.9.20.jar** (Required by okio)
   - URL: https://repo1.maven.org/maven2/org/jetbrains/kotlin/kotlin-stdlib/1.9.20/kotlin-stdlib-1.9.20.jar
   - Save to: `lib/kotlin-stdlib-1.9.20.jar`

## Step 2: Quick Download Using PowerShell

Run this PowerShell script to download all JARs automatically:

```powershell
# Navigate to project directory
cd C:\Users\Leonovo\Documents\CalculatorWithAi

# Create lib directory if it doesn't exist
New-Item -ItemType Directory -Force -Path lib

# Download all required JARs
$urls = @{
    "lib/google-genai-1.0.0.jar" = "https://repo1.maven.org/maven2/com/google/genai/google-genai/1.0.0/google-genai-1.0.0.jar"
    "lib/gson-2.10.1.jar" = "https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar"
    "lib/okhttp-4.12.0.jar" = "https://repo1.maven.org/maven2/com/squareup/okhttp3/okhttp/4.12.0/okhttp-4.12.0.jar"
    "lib/okio-3.6.0.jar" = "https://repo1.maven.org/maven2/com/squareup/okio/okio/3.6.0/okio-3.6.0.jar"
    "lib/kotlin-stdlib-1.9.20.jar" = "https://repo1.maven.org/maven2/org/jetbrains/kotlin/kotlin-stdlib/1.9.20/kotlin-stdlib-1.9.20.jar"
}

foreach ($file in $urls.Keys) {
    Write-Host "Downloading $file..."
    Invoke-WebRequest -Uri $urls[$file] -OutFile $file
}

Write-Host "All dependencies downloaded successfully!"
```

## Step 3: Set Your API Key

1. Open `src/com/calculator/constants/ApiConfig.java`
2. Replace `"YOUR_API_KEY_HERE"` with your actual Gemini API key

## Step 4: Compile and Run

Use the updated `run.bat` file to compile and run the application.

```batch
run.bat
```

The batch file will automatically use all JAR files in the `lib` folder.
