# 🤖 Chat-AI - Spring Boot AI Chat Application

## 📌 Overview

Chat-AI is a web-based AI chat application built using **Spring Boot (Java 8)** and **Thymeleaf**.
The application integrates external AI APIs using **OkHttp3** for efficient HTTP communication and provides a clean, interactive chat interface for users.

This project demonstrates backend API integration, MVC architecture, and dynamic UI rendering using Thymeleaf templates.

---

## 🚀 Features

* 💬 Real-time AI Chat Interface
* 🌐 External AI API Integration
* ⚡ Fast HTTP Client using OkHttp3
* 🎨 Dynamic UI with Thymeleaf
* 🔄 REST API Communication
* 📋 Centralized Logging
* ⚠️ Exception Handling
* 🧩 Clean MVC Architecture

---

## 🛠️ Tech Stack

* **Java 8**
* **Spring Boot 2.x**
* **Spring MVC**
* **Thymeleaf**
* **OkHttp3**
* **Maven**
* **HTML5 / CSS3 / JavaScript**
* **SLF4J Logging**

---

## 📂 Project Structure

```bash id="4gk8tb"
src/main/java/com/example/chatai
│
├── controller      # MVC Controllers
├── service         # Business Logic
├── config          # Application Configurations
├── model           # Request & Response Models
├── util            # Utility Classes
├── exception       # Global Exception Handling
└── client          # OkHttp3 API Client

src/main/resources
│
├── templates       # Thymeleaf HTML Pages
├── static          # CSS, JS, Images
├── application.properties
└── logback-spring.xml
```

---

## ⚙️ Setup & Installation

### 1️⃣ Clone the Repository

```bash id="5u85be"
git clone https://github.com/your-username/chat-ai.git
cd chat-ai
```

---

### 2️⃣ Configure Application Properties

Update `application.properties`:

```properties id="p0o1m6"
server.port=8080

ai.api.url=https://api.example.com/chat
ai.api.key=YOUR_API_KEY
```

---

### 3️⃣ Build the Project

```bash id="pn6w4z"
mvn clean install
```

---

### 4️⃣ Run the Application

```bash id="3rkr1z"
mvn spring-boot:run
```

Or run:

```bash id="m7z1g4"
Application.java
```

---

## 🌐 Application Access

Open in browser:

```bash id="i6w68y"
http://localhost:8080
```

---

## 🔗 AI API Integration

The application uses **OkHttp3** to communicate with external AI APIs.

### Example Request Flow

1. User enters a message
2. Controller receives request
3. Service calls AI API using OkHttp3
4. AI response is processed
5. Response displayed on UI

---

## ⚡ OkHttp3 Example

```java id="6l0pq6"
OkHttpClient client = new OkHttpClient();

Request request = new Request.Builder()
        .url(apiUrl)
        .addHeader("Authorization", "Bearer " + apiKey)
        .build();

Response response = client.newCall(request).execute();
```

---

## 🎨 Thymeleaf Features

* ✅ Dynamic HTML Rendering
* ✅ Form Handling
* ✅ Template Reusability
* ✅ Server-side Rendering
* ✅ Easy MVC Integration

---

## 📋 Logging

Application uses **SLF4J with Logback** for logging.

### Features:

* ✅ Request Logging
* ✅ Error Logging
* ✅ API Response Tracking
* ✅ Debug & Info Logs

---

## 🧱 Key Features

* ✅ AI Chat Integration
* ✅ Spring Boot MVC Architecture
* ✅ Thymeleaf-based UI
* ✅ OkHttp3 HTTP Communication
* ✅ Exception Handling
* ✅ Logging Support
* ✅ Clean & Maintainable Code

---

## 🧪 Testing

```bash id="qwyv2v"
mvn test
```

---

## 📦 Build JAR

```bash id="0n9shq"
mvn clean package
```

Run:

```bash id="4v0hkp"
java -jar target/chat-ai.jar
```

---

## 🧩 Future Enhancements

* 🔐 Spring Security Integration
* 🤖 Multiple AI Model Support
* 💾 Chat History Storage
* 🌙 Dark Mode UI
* 🐳 Docker Support
* ☁️ Cloud Deployment

---

## 🤝 Contribution

1. Fork the repository
2. Create a feature branch
3. Commit changes
4. Push to GitHub
5. Create a Pull Request

---

## 📄 License

This project is licensed under the **MIT License**.

---

## 👨‍💻 Author

**Vineet Gupta**

---

## ⭐ Support

If you like this project:

* ⭐ Star the repository
* 👍 Share it with others

---
