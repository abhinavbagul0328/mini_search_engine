# OS Labs Workspace

This repository contains operating systems lab exercises organized by lab number. Each folder includes sample code and shell scripts implementing common CPU scheduling and utility tasks.

## Structure

- `2/`: text processing exercises (capitals, lists, passwd reading) using shell scripts and data files
- `3/`: basic shell scripts for calculator and palindrome checks, plus `calculator_project` with arithmetic operations (add/sub/mul/div)
- `4/`: page replacement algorithms (`fifo.sh`, `lru.sh`, `optimal.sh`)
- `5/`: Java project scaffold with `Main.java` and IntelliJ module files
- `6/`: scheduling algorithms in separate folders
  - `FCFS/` (First-Come First-Served)
  - `priority_scheduling/`
  - `round_robin/`
  - `SJF/` (Shortest Job First)

## Quick start

1. Open a terminal in this workspace:
   - `cd /home/doctor/OS/labs`
2. Run scripts directly where applicable:
   - `bash 3/calculator.sh`
   - `bash 3/palindrome.sh`
   - `bash 4/fifo.sh`
3. For Java labs (`5/`, `6/*`) open in IntelliJ or compile with `javac` and run with `java`.

## Lab 2 examples

- `capitals`, `capitals1`, `capitals2`, `capitals3`, `f1`, `f2`, `list`, `mycapitals`, `mydat`, `mystates` are shell-based data processors.
- `passwd.txt` is sample input data for user listing exercises.

## Lab 3 examples

- `calculator.sh`: interactive calculator script
- `palindrome.sh`: checks if string is palindrome
- `calculator_project/`: modular arithmetic operations using separate scripts.

## Lab 4 examples

- `fifo.sh`: first-in-first-out page replacement
- `lru.sh`: least-recently-used page replacement
- `optimal.sh`: optimal page replacement

## Lab 5 and 6

- Java implementations of algorithms. Most likely executed with an IDE or command line:
  - `javac src/Main.java`
  - `java -cp src Main`

## Notes

- Keep versions of `.docx` files as experiment instructions and reports.
- If you need README updates for a specific lab or script details, ask and I can provide per-folder commands.
