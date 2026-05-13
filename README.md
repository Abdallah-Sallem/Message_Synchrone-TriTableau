# Minimum Common Value Between 3 Arrays (Synchronous Message Passing)

This project is a Java-based multithreaded application that demonstrates synchronous message passing using `java.util.concurrent.SynchronousQueue`. It finds the first common value across three separate arrays distributed among three independent threads (P, Q, and R).

## Overview

The application simulates a pipeline where three threads cooperate to identify an element present in all three of their respective arrays (`Tp`, `Tq`, `Tr`). 

Communication between the threads is strictly synchronous, meaning a thread trying to send a message will block until the receiving thread is ready to accept it, and vice-versa.

### Architecture & Thread Responsibilities

The system uses two synchronous channels (`c1` and `c2`) to pass messages between the threads:

* **Thread P:** The initiator. It iterates through its array (`Tp`). For each element, it sends the value to thread **Q** via queue `c1` and waits for a response on the same queue. If the response is `1` (meaning "found in all"), it prints the element and terminates.
* **Thread Q:** Receives an element from **P** via `c1`. It searches for this element in its own array (`Tq`). 
  * If found, it forwards the element to thread **R** via queue `c2`, waits for **R**'s response on `c2`, and then forwards that response back to **P** via `c1`.
  * If not found, it immediately sends a `0` (meaning "not found") back to **P** via `c1`.
* **Thread R:** Receives an element from **Q** via `c2`. It searches for the element in its array (`Tr`) and sends the result (`1` if found, `0` if not) back to **Q** via `c2`.

## Project Structure

* `src/Test.java`: The main entry point. Initializes the arrays, creates the synchronous queues, instantiates the threads, and starts the process.
* `src/P.java`: Implementation of Thread P.
* `src/Q.java`: Implementation of Thread Q.
* `src/R.java`: Implementation of Thread R.

## How to Run

1. Ensure you have the Java Development Kit (JDK) installed.
2. Compile the Java files from the root of the project:
   ```bash
   javac src/*.java
   ```
3. Run the `Test` class:
   ```bash
   java -cp src Test
   ```

## Example Execution

Given the hardcoded arrays in `Test.java`:
* `Tp = {3, 6, 8}`
* `Tq = {0, 8, 9}`
* `Tr = {2, 8, 10}`

The program will check `3`, then `6`, and finally `8`. Since `8` is the first element in `Tp` that also exists in both `Tq` and `Tr`, the expected output is:
```text
min element 8
```
