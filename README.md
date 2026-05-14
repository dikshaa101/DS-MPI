# MPI Program - Sum of N Array Elements using MPJ Express

## 🎯 Aim
To develop a distributed system application to find the sum of N elements in an array by distributing N/n elements to n processors using MPI (MPJ Express), and display intermediate sums from each processor.

---

## 🧰 Tools / Requirements

- Java JDK 1.8 or higher
- MPJ Express (mpj.jar)
- Windows OS / Command Prompt

Download MPJ Express:
https://mpj-express.org/

---

## 📁 Project Structure
MPI-Sum/
│
├── ArraySumMPI.java
└── README.md


---

## ⚙️ Setup Instructions

### 1. Install Java
Make sure Java is installed.

Check:
```bash
java -version
javac -version

2. Download and Extract MPJ Express

Extract MPJ Express to:

C:\mpj-v0_44

Make sure this file exists:

C:\mpj-v0_44\lib\mpj.jar

3. Set Environment Variables (CMD)

Open Command Prompt in project folder:

E:\LP5\MPI

Run:

set MPJ_HOME=C:\mpj-v0_44
set PATH=%MPJ_HOME%\bin;%PATH%

🧾 Compilation

Compile the Java program using:
javac -cp %MPJ_HOME%\lib\mpj.jar ArraySumMPI.java

🚀 Execution

Run the program using 4 processors:

mpjrun.bat -np 4 ArraySumMPI

📌 Output (Sample)
Original Array:
10 20 30 40 50 60 70 80

Processor 0 received elements: 10 20
Processor 0 local sum = 30

Processor 1 received elements: 30 40
Processor 1 local sum = 70

Processor 2 received elements: 50 60
Processor 2 local sum = 110

Processor 3 received elements: 70 80
Processor 3 local sum = 150

Intermediate sums:
Processor 0 sum = 30
Processor 1 sum = 70
Processor 2 sum = 110
Processor 3 sum = 150

Final Sum = 360