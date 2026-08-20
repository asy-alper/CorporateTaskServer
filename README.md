# 🖥️ Corporate Task Server & JDBC Engine (Core Java)

A robust, multi-client TCP server simulating a corporate task management system. Built entirely from scratch using Core Java without any high-level frameworks (like Spring), this project demonstrates a deep understanding of networking, concurrency, and database connectivity at the lowest level.

## 🚀 Key Technologies & Concepts
- **Java Networking (Sockets):** Custom TCP/IP server handling multiple continuous client connections.
- **Advanced Concurrency:** Utilized `ExecutorService` thread pools to manage up to 50 concurrent client handlers without blocking the main server thread.
- **Raw JDBC:** Direct database connectivity utilizing `PreparedStatement` to prevent SQL injection, managing CRUD operations natively.
- **In-Memory/Embedded DB:** Configured with H2 Database for seamless, zero-setup local deployment.
- **Synchronized File I/O:** Implemented a thread-safe custom logger (`ServerLogger`) capturing all network traffic and system events in real-time.

## ⚙️ Core Features
- Port listener architecture (Daemon-like behavior).
- Bi-directional client-server communication over TCP.
- Persistent task storage parsing raw string commands (`ADD_TASK: <desc>`).
- Clean code architecture (Strictly no comments, single-responsibility principle applied).

## 💻 Local Setup
```bash
# Clone the repository
git clone [https://github.com/bardaktalper/CorporateTaskServer.git](https://github.com/bardaktalper/CorporateTaskServer.git)

# 1. Run the Server (Main.java) first to start the daemon and initialize the H2 Database.
# 2. Run the TaskClient.java in a separate terminal to connect and send commands.