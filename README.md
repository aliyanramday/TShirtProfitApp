# 👕 T-Shirt Profit App (Java, Swing + JFreeChart)

A **Java-based Object-Oriented Programming project** designed to calculate and analyze profit margins for T-shirt production and sales.  
The project demonstrates modular design, GUI implementation, and analytical logic using **JFreeChart**.

---

## 🧠 Overview

This application calculates profits based on customizable inputs such as:
- Material cost  
- Selling price  
- Quantity  
- Overheads and margins  

It visualizes results through charts using **JFreeChart** and demonstrates:
- Encapsulation and inheritance in design  
- Separation of concerns between UI, domain, and service layers  
- Unit testing for key modules  

---

## 🧩 Project Structure

```text
TShirtProfitApp/
│
├── src/com/Aliyan/shirtapp/
│   ├── domain/
│   │   ├── PriceModel.java
│   │   ├── ProfitCalculator.java
│   ├── service/
│   │   ├── AnalysisFactory.java
│   ├── ui/
│   │   ├── MainFrame.java
│   │   ├── icons/
│   │       ├── calculator_icon.png
│
├── test/com/Aliyan/shirtapp/domain/
│   ├── PriceModelTest.java
│   ├── ProfitCalculatorTest.java
│
├── lib/
│   ├── jfreechart-1.5.5.jar
│
├── bin/                     ← compiled output (ignored in Git)
├── README.md
├── TShirtProfitApp.jar
└── TShirtProfitApp_Report.docx
```

---

## 🖥️ Core Classes

| Class | Description |
|--------|-------------|
| `PriceModel.java` | Defines the linear demand and price model *(p(x) = k − m·x)* |
| `ProfitCalculator.java` | Handles all profit calculations, maximum profit quantity, and break-even analysis |
| `AnalysisFactory.java` | Builds model and calculator instances from user inputs |
| `MainFrame.java` | Swing GUI class; handles user interaction, displays charts and results |

---

## 🗄️ Data Handling

Although the app is not database-driven, it uses object-oriented data encapsulation:

1. User inputs are captured from GUI components (e.g., `JTextField`, `JSpinner`).  
2. These values are converted into domain model objects.  
3. The results are processed through analytical functions and rendered dynamically on the GUI using **JFreeChart**.

---

## 🖼️ Images and Assets

All icons and chart images are stored under the **`ui/icons/`** folder.  
They are automatically loaded by the GUI for buttons and display components.  
To add new icons, simply place `.png` or `.jpg` files in that directory and update references in `MainFrame.java`.

---

## ▶️ How to Run (Option 1 — Recommended)

### 🧱 Compile

#### **Windows (CMD / PowerShell)**
```bash
javac -cp lib\jfreechart-1.5.5.jar -d bin src\com\Aliyan\shirtapp\**\*.java
```

#### **macOS / Linux**
```bash
javac -cp lib/jfreechart-1.5.5.jar -d bin src/com/Aliyan/shirtapp/**/*.java
```

---

### ▶️ Run

#### **Windows**
```bash
java -cp "bin;lib\jfreechart-1.5.5.jar" com.Aliyan.shirtapp.ui.MainFrame
```

#### **macOS / Linux**
```bash
java -cp "bin:lib/jfreechart-1.5.5.jar" com.Aliyan.shirtapp.ui.MainFrame
```

---

### 🧰 Run via JAR File
```bash
java -jar TShirtProfitApp.jar
```

---

## 🧪 Unit Testing

Unit tests ensure correctness and reliability for core modules:

| Test File | Description |
|------------|-------------|
| `PriceModelTest.java` | Verifies linear pricing function accuracy |
| `ProfitCalculatorTest.java` | Tests profit calculations, break-even roots, and edge cases |

To compile and run tests:

```bash
javac -d bin -cp ".;lib/*;src" test/com/Aliyan/shirtapp/domain/*.java
java -cp "bin;lib/*" org.junit.runner.JUnitCore com.Aliyan.shirtapp.domain.PriceModelTest
```

---

## 🧠 Technologies Used

- **Java 8+**  
- **Swing (GUI)**  
- **JFreeChart 1.5.5**  
- **JUnit 4**  
- **Object-Oriented Design Principles**  
  *(Encapsulation, Inheritance, Abstraction)*  
- **Visual Studio Code / IntelliJ IDEA**

---

## 📄 Documentation

**TShirtProfitApp_Report.docx** includes:  
- System design and objectives  
- UML diagrams and logic flow  
- Implementation details  
- Testing and validation results  

---

## 🖼️ Application Highlights

| Feature | Description |
|----------|-------------|
| **Dynamic Charts** | Visualizes price-demand-profit relationships with live updates |
| **Break-Even Analysis** | Calculates and marks break-even points automatically |
| **Max Profit Finder** | Highlights the production quantity that yields maximum profit |
| **Sensitivity Testing** | Interactive sliders to analyze variable impact |
| **User-Friendly GUI** | Modern, clean layout with interactive controls |

---

## 🪪 License

This project is open-source for **educational purposes**.  
You may reuse or modify it with proper credit.

---

## 👨‍💻 Developed By

**Aliyan Ali Ramday**  
*BSc Computer Science — Aston University*
