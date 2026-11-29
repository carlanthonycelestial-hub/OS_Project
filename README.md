# OS Scheduling Simulator

A Java Swing desktop simulator for CPU and Disk scheduling algorithms, developed for **ICS26012 - Operating Systems** (Group 5).

## Implemented Algorithms

### CPU Scheduling
- **Shortest Job First (SJF)** (`src/SJFAlgo`): Non-preemptive scheduling based on shortest burst time (ties broken by arrival time, then input order).
- **Multilevel Queue (MLQ)** (`src/MultipleLevelAlgo`): Two-level queue with strict priority for Queue 1 (Round Robin with configurable time quantum) over Queue 2 (FCFS).
- **Priority Scheduling** (`src/PriorityAlgo`): Preemptive priority scheduling where a lower priority number indicates higher priority.

### Disk Scheduling
- **SCAN (Elevator)** (`src/ScanAlgo`): Moves the disk head in the selected direction up to the disk boundary (`0` or `maxTrack`) before reversing to serve remaining requests.
- **LOOK** (`src/LookAlgo`): Moves the disk head in the selected direction only up to the farthest pending request before reversing.

## Features
- Interactive input tables (add, remove, bulk-add rows, load sample data, reset)
- Input validation for process IDs, arrival/burst times, priorities, queue assignments, and disk track bounds
- CPU output metrics table (CT, TAT, WT, and RT/utilization/throughput for MLQ) with a scaled Gantt chart
- Disk output step table (seek sequence, total head movement, average seek distance) with a head movement graph

## Project Structure

```text
OS_Project/
├── build.bat
├── OS_Project.jar
├── README.md
└── src/
    ├── Gui/
    │   ├── MainApp.java
    │   ├── GanttChartPanel.java
    │   └── DiskResultPanel.java
    ├── Scheduler/
    │   ├── CPUScheduler.java
    │   └── DiskScheduler.java
    ├── SJFAlgo/
    │   ├── SJF.java
    │   └── SJFScheduler.java
    ├── MultipleLevelAlgo/
    │   ├── MultiLevel.java
    │   └── MultiLevelScheduler.java
    ├── PriorityAlgo/
    │   ├── Priority.java
    │   └── PriorityScheduler.java
    ├── ScanAlgo/
    │   ├── Scan.java
    │   └── ScanScheduler.java
    └── LookAlgo/
        ├── Look.java
        └── LookScheduler.java
```

## Requirements
- **Run**: Java Runtime Environment (JRE) 8 or newer
- **Build**: Java Development Kit (JDK) 8 or newer

## Build and Run

### Run the Prebuilt JAR
```bat
java -jar OS_Project.jar
```

### Build from Source (Windows)
Run `build.bat` to compile all sources (targeting Java 8 bytecode) and package `OS_Project.jar`:
```bat
build.bat
java -jar OS_Project.jar
```

### Manual Compile and Run
```bat
mkdir out
javac --release 8 -encoding UTF-8 -d out src\Gui\*.java src\Scheduler\*.java src\SJFAlgo\*.java src\MultipleLevelAlgo\*.java src\PriorityAlgo\*.java src\ScanAlgo\*.java src\LookAlgo\*.java
java -cp out src.Gui.MainApp
```

## Group 5 Contributors
- **Zach** - Shortest Job First (SJF)
- **Roman** - Multilevel Queue
- **Kent** - Priority (Preemptive)
- **Pierre** - SCAN Disk Scheduling
- **Carl** - LOOK Disk Scheduling
