# Linux System Resource Monitor

A lightweight **Linux system monitoring tool written in C++** that displays real-time information about system resources such as CPU usage, memory consumption, GPU activity, network statistics, and running processes.

This project demonstrates how system information can be collected directly from Linux system interfaces (e.g., `/proc` and related sources) and organized using a modular C++ architecture.

---

## Features

* Real-time **CPU usage monitoring**
* **Memory usage tracking**
* **GPU activity information**
* **Network statistics monitoring**
* Display of **running processes**
* Modular design with separate components for each resource
* Built using **CMake**
* Runs on **Linux environments**

---

## Project Structure

```
resource-monitor
├── include
│   ├── cpu.h
│   ├── gpu.h
│   ├── memory.h
│   ├── network.h
│   ├── process.h
│   ├── ui.h
│   └── utils.h
│
├── src
│   ├── cpu.cpp
│   ├── gpu.cpp
│   ├── main.cpp
│   ├── memory.cpp
│   ├── network.cpp
│   ├── process.cpp
│   ├── ui.cpp
│   └── utils.cpp
│
├── CMakeLists.txt
└── build/
```

Each module is responsible for collecting and processing a specific type of system resource data.

---

## Requirements

* Linux operating system
* C++ compiler (GCC / Clang)
* **CMake**

Example installation (Ubuntu):

```
sudo apt install build-essential cmake
```

---

## Build Instructions

```
git clone https://github.com/devenbagul/linux-system-resource-monitor.git

cd linux-system-resource-monitor/resource-monitor

mkdir build
cd build

cmake ..
make
```

---

## Run the Program

```
./monitor
```

The program will start displaying system resource information in real time.

---

## Learning Goals

This project was created to explore:

* Linux system information sources such as `/proc`
* Modular C++ project design
* Building C++ projects with **CMake**
* Concepts behind tools similar to **top** and **htop**

---

## Future Improvements

Possible extensions include:

* Improved terminal UI
* Graph-based resource visualization
* Disk usage monitoring
* Process filtering and sorting
* Logging and performance statistics

---

## License

This project is open source. You may add an MIT or GPL license depending on your preference.
