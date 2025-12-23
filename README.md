# Intuit Build Challenge

---

## Assignment 1 – Producer Consumer

## Overview
This assignment implements the classic Producer–Consumer concurrency pattern using core Java.
It demonstrates thread synchronization and safe communication between multiple threads.

---

## Approach
- Implemented Producer and Consumer as separate threads using the `Runnable` interface.
- Used `ArrayBlockingQueue` as a shared buffer between threads.
- `BlockingQueue` provides built-in thread safety and handles synchronization internally
  using wait/notify mechanisms.
- This approach avoids busy waiting and ensures efficient CPU utilization.

---

## Setup Instructions
- Java 11 or above
- Maven

Clone the repository and navigate to the project root directory.

---

## How to Run
### Run Application
Run the `Main` class from the IDE.
### Run Unit Tests
Run the `ProducerConsumerTest` from the IDE.

### Sample Input
[10, 20, 30]
### Sample Output
```
Produced: 10
Consumed: 10
Produced: 20
Consumed: 20
Produced: 30
Consumed: 30
```

---

## Assumptions
- Single producer and single consumer are used. 
- Fixed-size blocking queue is used.


---


## Assignment 2 – CSV Data Analysis
## Overview
This assignment performs data analysis on sales data provided in CSV format.
The objective is to demonstrate proficiency with Java **Streams API**, **lambda expressions**,
and **functional-style data aggregation**.

The application reads CSV data, converts it into Java objects, and executes
analytical queries such as aggregation and grouping.

---

## Approach
- CSV data is read using Java NIO APIs (`Files`, `Path`).
- Each CSV row is mapped to a domain object (`SalesRecord`).
- Java Streams and lambda expressions are used to:
    - Calculate total sales
    - Group sales by category
    - Count orders per category
- No external CSV libraries are used to keep the solution lightweight and focused
  on core Java APIs.

---

## How to Run

### Run Application
Run the `CsvAnalysisMain` class from the IDE.

### Run Unit Tests
Run the `SalesAnalyticsTest` class from the IDE.


### Sample Input
```csv
orderId,product,category,amount
1,Laptop,Electronics,75000
2,Phone,Electronics,30000
3,Shoes,Fashion,4000
4,TShirt,Fashion,1500
5,Headphones,Electronics,2000
```

### Sample Output
```
Total Sales: 112500
Sales By Category: {Electronics=107000, Fashion=5500}
Order Count By Category: {Electronics=3, Fashion=2}
```

---

## Assumptions
1. CSV file is well-formed and follows the expected schema.
2. The first row of the CSV file is treated as a header.
3. Numeric fields contain valid values.
4. The dataset is small enough to be processed in memory using Java Streams.

---