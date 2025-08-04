
# ⚠️ Java Remote Access Trojan (RAT)

> **Educational Use Only — Unauthorized use is illegal.**

This is a simple Java-based Remote Access Trojan (RAT) built using socket programming. It allows a server to remotely execute shell commands on a connected client machine.

## 📂 Project Structure

```

├── RATServer.java   # Acts as the Command & Control (C2) server
└── RATClient.java   # Trojan client that connects back to the server

````

## 🚀 Features

- Remote command execution on the victim machine
- Reverse shell mechanism (client initiates the connection)
- Java sockets for communication
- Cross-platform compatible (runs wherever Java runs)

## 🛠️ How to Use

### 1. Compile the Code

```bash
javac RATServer.java
javac RATClient.java
````

### 2. Run the Server (Attacker Side)

```bash
java RATServer
```

> By default, listens on port 1234. You can change it in the code.

### 3. Run the Client (Victim Side)

```bash
java RATClient
```

> Modify the server IP and port in the `RATClient.java` file before compiling.

## ⚠️ Disclaimer

This project is intended **only for educational purposes** such as:

* Ethical hacking training
* Penetration testing in controlled environments
* Cybersecurity research and demonstrations

**Do NOT use** this tool on systems you do not own or without explicit permission.
The author is **not responsible** for any misuse or illegal activities carried out using this code.

## 📄 License

This project is licensed under the [MIT License](https://opensource.org/licenses/MIT).

---

> 👨‍💻 Created by [Karan Sahani](https://github.com/karansahani78)

