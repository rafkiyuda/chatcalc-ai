# Calculator with AI

A Java Swing-based calculator application with arithmetic, trigonometric operations, and an AI question interface.

## Features

### Calculator Tab
- **Arithmetic Operations**: Addition (+), Subtraction (-), Multiplication (×), Division (/)
- **Trigonometric Functions**: Sine, Cosine, Tangent (calculations in degrees)
- **Additional Functions**:
  - Clear (C) - Reset calculator
  - Backspace (←) - Delete last digit
  - Decimal point (.) support
- **Display**: Shows current value and expression history

### Ask with AI Tab
- Input field for asking questions
- Response area for AI answers
- **Powered by Google Gemini API** - Real-time AI responses
- Asynchronous API calls (non-blocking UI)

## Project Structure

```
CalculatorWithAi/
├── src/
│   └── com/
│       └── calculator/
│           ├── Main.java                    # Entry point
│           ├── constants/
│           │   └── DesignSystem.java       # UI design constants
│           ├── model/
│           │   └── Calculator.java         # Calculation logic
│           ├── service/
│           │   └── GeminiService.java      # Google Gemini API integration
│           └── ui/
│               ├── CalculatorPanel.java    # Calculator UI
│               └── AskAIPanel.java         # Ask AI UI
├── bin/                                     # Compiled classes
├── pom.xml                                  # Maven configuration
├── run.bat                                  # Windows run script
└── README.md                                # This file
```

## Design System

The application follows a consistent design system with:
- **Primary Color**: #00C853 (Green)
- **Secondary Color**: #E8E8E8 (Light Gray)
- **Display Background**: #F5F5F5
- **Font**: Roboto (system fallback)
- **Button Radius**: 8px rounded corners

## Setup

### 1. Get Google Gemini API Key

1. Visit [Google AI Studio](https://ai.google.dev/)
2. Click "Get API Key"
3. Create a new API key or use an existing one
4. Copy your API key

### 2. Set Environment Variable

**Windows (Command Prompt):**
```batch
set GEMINI_API_KEY=your_api_key_here
```

**Windows (PowerShell):**
```powershell
$env:GEMINI_API_KEY="your_api_key_here"
```

**Windows (Permanent - System Environment Variables):**
1. Right-click "This PC" → Properties → Advanced System Settings
2. Click "Environment Variables"
3. Under "User variables", click "New"
4. Variable name: `GEMINI_API_KEY`
5. Variable value: your API key
6. Click OK

**Linux/Mac:**
```bash
export GEMINI_API_KEY=your_api_key_here
```

### 3. Install Dependencies

This project uses Maven for dependency management:

```batch
mvn clean install
```

## How to Run

### Using Maven
```batch
mvn clean compile exec:java -Dexec.mainClass="com.calculator.Main"
```

### Using the Batch File (Windows)
Double-click `run.bat` or run from command line:
```batch
run.bat
```

### Manual Compilation and Execution
```batch
# Compile (with dependencies from Maven)
javac -cp "target/classes;%USERPROFILE%\.m2\repository\com\google\genai\google-genai\1.0.0\google-genai-1.0.0.jar" -d bin src/com/calculator/*.java src/com/calculator/model/*.java src/com/calculator/ui/*.java src/com/calculator/constants/*.java src/com/calculator/service/*.java

# Run
java -cp "bin;%USERPROFILE%\.m2\repository\com\google\genai\google-genai\1.0.0\google-genai-1.0.0.jar" com.calculator.Main
```

## OOP Design Patterns

The project implements good OOP practices:

1. **Separation of Concerns**:
   - `model/` - Business logic (Calculator calculations)
   - `ui/` - User interface components
   - `service/` - External API integration (Gemini AI)
   - `constants/` - Configuration and design system

2. **Encapsulation**:
   - Calculator logic separated from UI
   - Each panel is self-contained
   - API calls abstracted in service layer

3. **Single Responsibility**:
   - Each class has one clear purpose
   - CalculatorPanel handles UI, Calculator handles logic
   - GeminiService handles API communication

4. **Modularity**:
   - Easy to extend with new operations
   - AI integration through loosely coupled service layer
   - Asynchronous operations using SwingWorker

## Requirements

- Java Development Kit (JDK) 8 or higher
- Maven 3.6 or higher
- Google Gemini API key (free tier available)
- Internet connection (for AI features)

## Future Enhancements

- Add more scientific functions (sqrt, power, log, etc.)
- Add calculation history
- Support keyboard input
- Add dark mode theme
- Implement memory functions (M+, M-, MR, MC)
- Add conversation history in AI tab
- Support for image-based questions (Gemini multimodal)

## License

This is a demonstration project.
