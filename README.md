# StockPulse

**StockPulse** is a real-time stock monitoring system built in Java that demonstrates **TCP and UDP networking, multithreading, and concurrent data handling**. It simulates live stock prices, broadcasts updates, and sends alerts when stock prices cross critical thresholds.

## Features

- **TCP Alerts**: Reliable notifications for critical stock prices (e.g., TSLA drops below $690).  
- **UDP Multicast Updates**: Broadcast live stock market updates to multiple clients simultaneously.  
- **Thread-Safe Design**: Uses `ConcurrentHashMap` for safe concurrent access.  
- **Real-Time Simulation**: Randomized stock prices simulate a live market environment.  

## Technologies Used

- Java SE (Sockets, Threads, ExecutorService)  
- TCP & UDP Networking  
- Concurrent Data Structures (`ConcurrentHashMap`)  
- Multithreaded Server Design  

## How to Run

1. **Compile all files** in the project folder:

```bash
javac *.java
```
2. **Start the server:**
```bash
java StockServer
```
3. **Start the client(s):**
```bash
java TCPClient
java UDPClient
```
## Author

Ahmad Zarrar  
[GitHub Profile](https://github.com/ahmedzarrar)
