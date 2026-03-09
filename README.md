# Network Security Algorithms – Mini Project

## Student Details

| Field          | Details            |
| -------------- | ------------------ |
| **Name**       | Sharvi Negi        |
| **Roll No**    | 2021911            |
| **Course**     | B.Tech CSE (AI-ML) |
| **Semester**   | 8th Semester       |
| **Batch**      | 2026               |
| **University** | Graphic Era University  |

---

# Project Description

This mini-project is a consolidated implementation of nine fundamental **Cryptography and Network Security** algorithms written in Java.

The project provides an **interactive terminal-based menu** where the user can select any algorithm, run it individually, observe its output, and return to the menu. This design makes it easy to demonstrate and compare different encryption and key exchange techniques.

The goal of this project is to provide a practical understanding of how classical and modern cryptographic algorithms work.

---

# Algorithms Implemented

| # | Algorithm              | Category                    |
| - | ---------------------- | --------------------------- |
| 1 | Caesar Cipher          | Classical Substitution      |
| 2 | Hill Cipher            | Matrix-based Substitution   |
| 3 | Playfair Cipher        | Digraph Substitution        |
| 4 | RSA Algorithm          | Asymmetric / Public-Key     |
| 5 | Diffie-Hellman         | Key Exchange Protocol       |
| 6 | Simplified DES (S-DES) | Symmetric Block Cipher      |
| 7 | Simplified AES (S-AES) | Symmetric Block Cipher      |
| 8 | Transposition Cipher   | Classical Transposition     |
| 9 | Vigenere Cipher        | Polyalphabetic Substitution |

---

# Technologies Used

* **Programming Language:** Java (JDK 8 or above)
* **IDE:** VS Code / IntelliJ IDEA / Eclipse
* **Compilation:** Command-line `javac`
* **Execution:** Command-line `java`

---

# Project Structure

```
Network-Security-Mini-Project/
│
├── src/
│   ├── MainMenu.java
│   ├── CaesarCipher.java
│   ├── HillCipher.java
│   ├── PlayfairCipher.java
│   ├── RSA.java
│   ├── DiffieHellman.java
│   ├── SDES.java
│   ├── SAES.java
│   ├── TranspositionCipher.java
│   └── VigenereCipher.java
│
├── outputs/     (Screenshots of program outputs)
│
├── README.md
└── project-report-template.md
```

---

# How to Run the Project

### Step 1 – Compile all Java files

Open a terminal in the project root folder and run:

```bash
javac src/*.java
```

---

### Step 2 – Run the Main Menu

```bash
java -cp src MainMenu
```

---

### Step 3 – Select an Algorithm

After running the program, the menu will appear:

```
====================================
 Network Security Algorithms Project
 B.Tech CSE (AI-ML) | Semester 8
 Sharvi Negi | Roll No: 2021911
====================================

Select an algorithm to run:

1. Caesar Cipher
2. Hill Cipher
3. Playfair Cipher
4. RSA Algorithm
5. Diffie-Hellman
6. Simplified DES (S-DES)
7. Simplified AES (S-AES)
8. Transposition Cipher
9. Vigenere Cipher
0. Exit
```

Enter a number and press **Enter** to run the selected algorithm.

After the output is displayed, press **Enter** to return to the menu.

---

# Sample Output (Caesar Cipher)

```
------------------------------------
 Output of Caesar Cipher Algorithm
------------------------------------

Original text  : byeworld
Key            : 3
Encoded message: ebhzruog
Decoded message: byeworld
```

---

# Learning Outcomes

Through this project, I gained practical knowledge of:

* Classical cryptographic techniques such as **Caesar, Vigenere, Hill, Playfair, and Transposition ciphers**
* Symmetric encryption algorithms like **Simplified DES and Simplified AES**
* Public-key cryptography using **RSA**
* Secure key exchange using the **Diffie-Hellman protocol**
* Java programming concepts such as **modular arithmetic, matrix operations, bit manipulation, and data structures**

---

# Notes

* All algorithms use **pre-defined sample inputs** for demonstration purposes.
* Inputs can be modified directly in the respective `.java` files.
* The **outputs/** folder is used to store screenshots of terminal outputs for submission.
* The **S-DES algorithm uses a 10-bit key** and performs encryption character-by-character.

---

Submitted in partial fulfillment of the requirements of the **Network Security Lab** course.
