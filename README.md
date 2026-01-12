# DSA Labs

A comprehensive collection of Data Structures and Algorithms implementations in Java, covering fundamental concepts and problem-solving techniques.

## 📋 Table of Contents

- [Overview](#overview)
- [Project Structure](#project-structure)
- [Implemented Data Structures & Algorithms](#implemented-data-structures--algorithms)
- [Getting Started](#getting-started)
- [Usage Examples](#usage-examples)
- [Features](#features)
- [Requirements](#requirements)
- [Contributing](#contributing)
- [License](#license)

## 🎯 Overview

This repository contains practical implementations of various data structures and algorithms commonly used in computer science and software engineering. Each implementation is designed to be educational, demonstrating both the theory and practical application of fundamental DSA concepts.

## 📁 Project Structure

```
DSA/
├── src/
│   ├── Main.java              # Entry point with test cases
│   ├── Array.java             # Dynamic array implementation
│   ├── LinearSearch.java      # Linear search algorithm
│   ├── BinarySearch.java      # Binary search algorithm
│   ├── Sorting.java           # Sorting algorithms (Bubble Sort)
│   ├── Stacks.java            # Stack-based problems
│   ├── Queues.java            # Queue-based problems (BFS)
│   ├── Assignment.java        # Algorithm challenges and solutions
│   ├── EmployeeSearch.java    # Employee search implementation
│   └── StringUtils.java       # String utility functions
├── out/                       # Compiled class files
├── .gitignore                 # Git ignore rules
└── DSA.iml                    # IntelliJ IDEA module file
```

## 🔧 Implemented Data Structures & Algorithms

### Data Structures

#### **Dynamic Array** (`Array.java`)
A custom implementation of a resizable array with the following operations:
- `insert(int number)` - Add elements with automatic resizing
- `indexOf(int number)` - Find element index
- `removeAt(int index)` - Remove element at specific index
- `toString()` - String representation of the array

**Time Complexity:**
- Insert: O(1) amortized, O(n) worst case (when resizing)
- Search: O(n)
- Remove: O(n)

### Algorithms

#### **Search Algorithms**

##### Linear Search (`LinearSearch.java`)
- Searches for an element in an unsorted array
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)
- Handles null checks for robustness

##### Binary Search (`BinarySearch.java`)
- Efficient search in sorted arrays
- **Time Complexity:** O(log n)
- **Space Complexity:** O(1)
- Iterative implementation to avoid stack overflow

#### **Sorting Algorithms**

##### Bubble Sort (`Sorting.java`)
- Optimized implementation with early termination
- **Time Complexity:** O(n²) worst case, O(n) best case
- **Space Complexity:** O(1)
- In-place sorting algorithm

#### **Stack Problems** (`Stacks.java`)

##### Daily Temperatures
Solves the problem of finding how many days until a warmer temperature.
- Uses monotonic stack approach
- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

**Example:**
```
Input: [73, 74, 75, 71, 69, 72, 76, 73]
Output: [1, 1, 4, 2, 1, 1, 0, 0]
```

#### **Queue Problems** (`Queues.java`)

##### Rotting Oranges (BFS)
Determines the minimum time for all oranges to rot using breadth-first search.
- **Time Complexity:** O(m × n)
- **Space Complexity:** O(m × n)
- Grid-based BFS implementation

**Example:**
```
Input: [[2,1,1],
        [1,1,0],
        [0,1,1]]
Output: 4
```

### Algorithm Challenges (`Assignment.java`)

#### 1. **Maximum Subarray Sum** (Kadane's Algorithm)
Finds the contiguous subarray with the largest sum.
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

**Example:**
```java
int[] nums = {2, 3, -8, 7, -1, 2, 3};
int result = Assignment.maxSubarraySum(nums); // Output: 11
```

#### 2. **Rotate Array**
Efficiently rotates an array k steps to the right using the reversal algorithm.
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

**Example:**
```java
int[] nums = {1, 2, 3, 4, 5, 6, 7};
int k = 3;
int[] result = Assignment.rotateArray(nums, k); // Output: [5, 6, 7, 1, 2, 3, 4]
```

#### 3. **Move Zeroes**
Moves all zeros to the end while maintaining relative order of non-zero elements.
- **Time Complexity:** O(n²) (can be optimized to O(n))
- **Space Complexity:** O(1)

**Example:**
```java
int[] nums = {0, 1, 0, 3, 12};
int[] result = Assignment.moveZeros(nums); // Output: [1, 3, 12, 0, 0]
```

#### 4. **Generate Parentheses**
Generates all combinations of well-formed parentheses using backtracking.
- **Time Complexity:** O(4ⁿ / √n) - Catalan number
- **Space Complexity:** O(n)

**Example:**
```java
List<String> result = Assignment.generateParenthesis(3);
// Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]
```

## 🚀 Getting Started

### Prerequisites

- **Java Development Kit (JDK)** 8 or higher
- **IDE** (IntelliJ IDEA recommended) or any text editor
- Basic understanding of Java and data structures

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/eugeneanokye99/dsa-labs.git
   cd dsa-labs
   ```

2. **Open in your IDE:**
   - For IntelliJ IDEA: Open the project folder directly
   - For Eclipse: Import as existing Java project
   - For VS Code: Open folder and ensure Java extension is installed

3. **Compile the project:**
   ```bash
   javac -d out src/*.java
   ```

4. **Run the main class:**
   ```bash
   java -cp out Main
   ```

## 💡 Usage Examples

### Using the Dynamic Array

```java
Array arr = new Array(5);
arr.insert(10);
arr.insert(20);
arr.insert(30);
System.out.println(arr); // Output: [10, 20, 30]

int index = arr.indexOf(20); // Returns: 1
arr.removeAt(1);
System.out.println(arr); // Output: [10, 30]
```

### Using Search Algorithms

```java
// Linear Search
String[] receipt = {"Mango", "Tomatoes", "Milk", "Avocado"};
int index = LinearSearch.findItem(receipt, "Avocado"); // Returns: 3

// Binary Search
int[] sortedArray = new int[100]; // Array from 0 to 99
int position = BinarySearch.binarySearch(sortedArray, 42); // Returns: 42
```

### Using Sorting

```java
int[] nums = {64, 34, 25, 12, 22, 11, 90};
int[] sorted = Sorting.bubbleSort(nums);
System.out.println(Arrays.toString(sorted));
// Output: [11, 12, 22, 25, 34, 64, 90]
```

## ✨ Features

- ✅ **Clean, well-documented code** with inline comments
- ✅ **Efficient implementations** with optimal time and space complexity
- ✅ **Comprehensive test cases** in `Main.java`
- ✅ **Educational focus** - designed for learning and understanding
- ✅ **Modular design** - each algorithm/data structure in separate files
- ✅ **Error handling** - includes validation and edge case handling

## 📚 Requirements

- **Java:** JDK 8 or higher
- **Build Tool:** None required (plain Java project)
- **IDE:** IntelliJ IDEA, Eclipse, VS Code, or any Java-compatible IDE

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-algorithm`)
3. Commit your changes (`git commit -m 'Add new sorting algorithm'`)
4. Push to the branch (`git push origin feature/new-algorithm`)
5. Open a Pull Request

### Contribution Guidelines

- Follow existing code style and conventions
- Add comments explaining complex logic
- Include time and space complexity analysis
- Add test cases for new implementations
- Update this README with new features

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

**Eugene Anokye**

- GitHub: [@eugeneanokye99](https://github.com/eugeneanokye99)

## 🙏 Acknowledgments

- Inspired by common DSA interview problems
- Educational resources from various algorithm courses
- Community contributions and feedback

---

**Happy Coding! 🚀**

*Last Updated: January 2026*
