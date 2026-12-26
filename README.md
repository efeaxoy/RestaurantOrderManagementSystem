# Restaurant Order Management System


## Project information

- Course: Data Structures And Algorithms
- Student: Efe Aksoy
- Student ID: 230446020
- Programming language: Java 17


## Project Description
- The purpose of this project is to manage restaurant orders and food preparation requests. 
- I used Linked List, Queue, Stack and Bubble Sort algorithm. I implemented the data structures manually. No built-in Java collection classes are used for the data structures.
- The system provides an interactive Console menu. This menu provides: adding order, cancelling, searching and completing, viewing restaurant statistics. 


## Data Structures and Algorithms

 ### Linked List
- Storing, searching, adding and deleting active order
 ### Queue
- processing food preparation requests according to FIFO  principle
 ### Stack
- Storing completed orders according to LIFO principle
 ### Bubble Sort
- Sorting orders by their creation time. Longest waiting orders has high priority


## Additional Features
 ### Interactive Console menu
 - Manage the system on terminal by user

 ### Restaurant Statistics
 - Showing the active, waiting, completed and total order information

 ### Order Cancellation
 - Deletion of preparation request associated with order

 ### Duplicate ID prevention
 - Block to use of same ID again for active and completed orders

 ### Input Validation
 - Control of invalid data types, negative numbers, zero and empty customer names

 ### Separate Test Mode
 - Execute system of interactive test scenarios independent

## Project Structure
 - 'src/': Java Source files
 - 'tests/': Test Output files
 - 'report/': Analysis Report
 - 'README.md': Project Documentation
 - '.gitignore': Ignored files and directories

## Requirements
 - Java Development Kit (JDK) 17 or higher
 - Terminal or command prompt
 - No external libraries required

## How to run
 - Open a terminal in the project directory
 -  '''bash
    mkdir -p out
    javac -d out src/*.java
    java -cp out Main
    '''
 ### Menu Options
 - 1: Run all tests
 - 2: Start Restaurant System
 - 0: Exit

## Testing 
 - Task 1: Linked List tests
 - Task 2: Queue tests
 - Task 3: Stack tests
 - Task 4: Integration and sorting tests
 - Edge Case Tests
 - Interactive Menu Tests
 - Duplicate ID Tests

 - All test outputs are stored in the tests/

