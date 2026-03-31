# 💱 Currency Converter using Spring Boot

A backend-based **Currency Converter Application** built using **Spring Boot** that allows users to convert one currency to another using exchange rates. This project demonstrates REST API development, clean architecture, and backend integration.

---

## 🚀 Features

* 🔄 Convert currency from one type to another
* 🌍 Supports multiple international currencies
* ⚡ Fast and efficient REST API responses
* 🧩 Modular and scalable Spring Boot architecture
* 📡 API-based design (can be integrated with frontend apps)

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot
* **Build Tool:** Maven
* **API Testing:** Postman
* **Version Control:** Git & GitHub

---

## 📂 Project Structure

```
Currency-Converter-using-SpringBoot/
│── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/currencyconverter/
│   │   ├── resources/
│── pom.xml
│── README.md
```

---

## ⚙️ How It Works

1. User sends a request with:

   * Source currency (e.g., USD)
   * Target currency (e.g., INR)
   * Amount
2. Backend processes the request
3. Returns converted value based on exchange logic/API

---

## ▶️ How to Run the Project

### 🔹 Prerequisites

* Java 8 or above
* Maven installed
* IDE (IntelliJ / Eclipse / VS Code)

### 🔹 Steps

```bash
# Clone the repository
git clone https://github.com/Vish-Dev04/Currency-Converter-using-SpringBoot.git

# Navigate into the project folder
cd Currency-Converter-using-SpringBoot

# Run the application
mvn spring-boot:run
```

---

## 📬 API Endpoints

### 🔹 Convert Currency

```
GET /convert?from=USD&to=INR&amount=100
```

### 🔹 Example Response

```json
{
  "from": "USD",
  "to": "INR",
  "amount": 100,
  "convertedAmount": 8300
}
```

---

## 🧪 Testing

You can test the API using:

* Postman
* Browser (for GET requests)

---

## 📌 Future Enhancements

* 🌐 Integrate real-time exchange rate API
* 🔐 Add authentication (JWT)
* 📊 Add frontend using React
* 📈 Add caching for performance

---

## 👨‍💻 Author

**Vishal R K**

* GitHub: https://github.com/Vish-Dev04
* LinkedIn: https://linkedin.com/in/vishal04082004

---

## ⭐ Show Your Support

If you like this project, give it a ⭐ on GitHub!

---
