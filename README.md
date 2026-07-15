# CPU Scheduling Simulator

A Java implementation of several CPU scheduling algorithms developed for an Operating Systems coursework assignment.

## Overview

The aim of this project was to extend a CPU scheduling simulator by implementing and comparing different scheduling algorithms. Each algorithm was tested using a range of experiments to evaluate how well it performed under different workloads and configurations.

The following scheduling algorithms were implemented:

- First Come First Served (FCFS)
- Round Robin (RR)
- Shortest Job First (SJF)
- Ideal Shortest Job First
- Multi-Level Feedback Queue (MLFQ)

## Features

- Implementation of multiple CPU scheduling algorithms
- CPU scheduling simulation
- Performance metric calculation
- Configurable simulation experiments
- Comparison of scheduling algorithm performance

## Technologies Used

- Java
- Maven
- Object-Oriented Programming (OOP)

## Performance Metrics

The scheduling algorithms were evaluated using the following metrics:

- Turnaround Time
- Waiting Time
- Response Time
- CPU Utilisation
- Throughput

## Project Structure

```text
src/
experiment1/
experiment2/
experiment3/
docs/
```

## Results

The experiments compare the performance of each scheduling algorithm across different workloads. The results highlight the trade-offs between fairness, response time, waiting time, throughput, and CPU utilisation.

## Future Improvements

Possible improvements for this project include:

- Adding a graphical user interface (GUI)
- Implementing additional scheduling algorithms
- Supporting multi-core CPU scheduling
- Adding real-time scheduling functionality