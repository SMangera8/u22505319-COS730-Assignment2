# COS 730 Assignment 2 – From Behavioural Models to Optimised Implementation

## Saeed Mangera [u22505319]

---

## Overview

This project implements and analyses a research submission and review workflow based on a provided sequence diagram. The assignment includes:

- Baseline implementation of the original sequence diagram
- Design analysis and critique
- Decision table modelling
- Sequence diagram optimisation
- Redesigned implementation
- Empirical comparison between the original and redesigned systems

---

## Project Structure

```text
original/    -> Baseline implementation based directly on the provided sequence diagram
optimised/   -> Redesigned and optimised implementation
shared/      -> Shared classes and infrastructure
comparison/  -> Benchmarking and empirical comparison utilities
```

---

## Technologies Used

- Java 21
- Maven
- H2 In-Memory Database

---

## Running the Project

### Prerequisites

- Java 21 or later
- An IDE with Java support (e.g. VS Code or IntelliJ IDEA)

---

### Setup

1. Clone the GitHub repository.
2. Open the project in your IDE.
3. Ensure the project root directory is opened.

---

### Running the Baseline Implementation

Run:

```text
original.Main
```

---

### Running the Redesigned Implementation

Run:

```text
optimised.Main
```

---

### Running the Benchmark Comparison

Run:

```text
comparison.Comparison
```

Note: Update the ```RUNS``` variable to adjust the number of simulations you want to execute

---

## Benchmarking

The comparison benchmark measures:

- Method call interactions
- SQL query executions
- Execution time across repeated runs

The benchmark executes both implementations using identical randomly generated reviewer datasets to ensure fair comparison conditions.

---

## Additional Notes

- Reviewer data is generated using deterministic random seeds to ensure reproducible execution and benchmarking results.
- Console output statements are used throughout the implementations to demonstrate behavioural flow and interaction sequencing.
- Shared infrastructure components such as the `Data` record, `DBConnection`, `Counter`, and `Error` classes are located under the `shared` package.

---
