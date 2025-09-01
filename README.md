# Hashira Placements Assignment

## 📌 Problem Statement
We are given polynomial roots in **JSON format**.  
Each root is represented by a **base** and a **value**.  

**Objective:**  
1. Parse JSON input.  
2. Convert each root into decimal form.  
3. Use the first **k roots** (`k = m+1`, where `m` is polynomial degree).  
4. Construct the polynomial from roots.  
5. Expand it and output the coefficients.

---

## 🛠️ Tech Stack
- **Java 17**
- **Maven**
- **Jackson** (for JSON parsing)
- **BigInteger** (to handle very large roots and coefficients)

---

## 🚀 How to Run

### Prerequisites
- Install Java 17+
- Install Maven

### Steps
```bash
# Clone repository
git clone <your-repo-url>
cd hashira-assignment

# Build project
mvn clean install

# Run (default runs sample.json)
mvn exec:java -Dexec.mainClass="com.hashira.PolynomialSolver"
```

### Switching Input
By default, the program uses `input/sample.json`.  
To test with the second case, edit `PolynomialSolver.java` line:
```java
File file = new File("input/testcase2.json");
```

---

## 📂 Project Structure
```
hashira-assignment/
│── pom.xml
│── README.md
│── input/
│   ├── sample.json
│   └── testcase2.json
│── src/
│   └── main/
│       └── java/
│           └── com/hashira/
│               └── PolynomialSolver.java
```

---

## 📊 Sample Input & Output

### Input (`sample.json`)
```json
{
  "keys": { "n": 4, "k": 3 },
  "1": { "base": "10", "value": "4" },
  "2": { "base": "2", "value": "111" },
  "3": { "base": "10", "value": "12" },
  "6": { "base": "4", "value": "213" }
}
```

### Output
```
Roots: [4, 7, 12]
Polynomial coefficients: [1, -23, 160, -336]
```

Which corresponds to the polynomial:
\( P(x) = x^3 - 23x^2 + 160x - 336 \)

---

## ⚡ Notes
- Test Case 2 contains very large numbers, handled using **BigInteger**.  
- Output coefficients for Test Case 2 will also be very large.  
- Polynomial expansion logic uses convolution-style multiplication.

---

## ✅ Deliverables
- `sample.json` for quick validation.  
- `testcase2.json` for final assignment.  
- Code is production-ready with clean structure.  

---

👨‍💻 Author: Ekagra Agrawal
