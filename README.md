# Producer Consumer (Java)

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

# Producer_Consumer_java
