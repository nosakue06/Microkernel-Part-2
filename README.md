# Microkernel Part 2 — Process Scheduling and Multitasking

## Overview
An extension of a Java-based microkernel developed as part of ICSI-412: Operating Systems at the University at Albany, SUNY.

This project builds upon Microkernel Part 1 by introducing process scheduling, cooperative multitasking, process state management, and semaphore-based synchronization.

## Features
- Round-robin process scheduling
- Cooperative multitasking
- Process state management
- Time quantum management
- Semaphore-based process synchronization
- Dynamic process creation
- Interprocess communication (IPC)
- Idle process management
- Process initialization and execution

## Project Components

| Class | Purpose |
|---|---|
| Kernel | Manages processes and scheduling |
| Process | Provides the foundation for individual processes |
| UserProcess | Supports process execution, yielding, and synchronization |
| PCB | Stores process information and scheduling states |
| Message | Represents messages exchanged between processes |
| MessageQueue | Manages incoming and outgoing messages |
| MessageExchange | Routes messages between processes |
| Init | Initializes user processes |
| Idle | Runs when no other user process is runnable |
| Console | Handles console output |
| HelloWorld | Demonstrates process execution |
| GoodbyeWorld | Demonstrates process execution |
| Main | Initializes and starts the microkernel |

## Technologies
- Java
- IntelliJ IDEA
- Multithreading
- Semaphores
- Process Scheduling
- Interprocess Communication
- Object-Oriented Programming
- Git and GitHub

## How to Run
1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure a Java Development Kit (JDK).
4. Mark the src folder as the Sources Root if necessary.
5. Run Main.java.

## Academic Context
Course: ICSI-412 — Operating Systems  
University: University at Albany, SUNY  
Semester: Fall 2026
