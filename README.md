# BMI Calculator — Java Swing

A sleek, dark-themed Body Mass Index calculator built with Java Swing.

## Features
- **Metric & Imperial** unit support (kg/cm and lb/in)
- **Live BMI gauge** with color-coded needle indicator
- **4 BMI categories**: Underweight, Normal, Overweight, Obese
- **Personalized advice** based on your result
- **Input validation** with shake animation on error
- Dark modern UI with accent colors per category

## Project Structure
```
bmi-calculator/
├── src/
│   └── bmi/
│       └── BMICalculator.java   ← All source code
├── bin/                         ← Compiled classes (auto-generated)
├── .vscode/
│   ├── launch.json              ← Run config
│   └── settings.json            ← Java source/output paths
└── README.md
```

## Requirements
- Java JDK 11 or higher
- VS Code with **Extension Pack for Java** installed

## How to Run

### Option 1 — VS Code (Recommended)
1. Open the `bmi-calculator` folder in VS Code
2. Press **F5** or click **Run > Start Debugging**
3. The app launches automatically

### Option 2 — Terminal
```bash
# From the bmi-calculator directory:
mkdir -p bin
javac -d bin src/bmi/BMICalculator.java
java -cp bin bmi.BMICalculator
```

## BMI Formula
- **Metric**: BMI = weight(kg) / height(m)²
- **Imperial**: BMI = (weight(lb) / height(in)²) × 703

## BMI Categories
| BMI Range   | Category     |
|-------------|--------------|
| < 18.5      | Underweight  |
| 18.5 – 24.9 | Normal       |
| 25.0 – 29.9 | Overweight   |
| ≥ 30.0      | Obese        |
