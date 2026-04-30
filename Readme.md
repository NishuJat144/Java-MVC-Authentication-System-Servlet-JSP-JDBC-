# Java MVC Authentication System (Servlet + JSP + JDBC)

This is a simple web application built using **Java Servlets, JSP, HTML, CSS, and JDBC** following the **MVC (Model-View-Controller)** architecture.

---

## 🚀 Features

* User Registration
* User Login
* Profile Page (JSP-based)
* Logout Functionality
* Session Management
* Clean UI using HTML & CSS

---

## 🛠️ Tech Stack

* Java (Core + Advanced)
* Servlet API (Controller Layer)
* JSP (Dynamic View - Profile Page)
* HTML + CSS (Static UI Pages)
* JDBC (Database Connectivity)
* MySQL Database
* Apache Tomcat Server

---

## 📂 Project Structure (MVC)

```
src/
│
├── controllers/       -> Servlet classes (Controller)
├── dbcon/             -> Database connection logic
│
WebContent/
│
├── index.html         -> Home Page
├── login.html         -> Login Page
├── register.html      -> Registration Page
├── profile.jsp        -> Profile Page (Session-based)
├── css/               -> Styling files
└── WEB-INF/
```

---

## ⚙️ How It Works

1. User opens **index.html**
2. Registers via **register.html**
3. Data is sent to Servlet and stored in MySQL using JDBC
4. User logs in via **login.html**
5. Servlet validates credentials
6. On success → Session is created
7. User redirected to **profile.jsp**
8. Logout → Session invalidated

---

## 🔐 Session Handling

* Session is used to store logged-in user data
* Data is displayed in `profile.jsp`
* Prevents unauthorized access to protected pages

---

## ⚠️ Database Setup Important

> **Note:** The database password provided in the source code is intentionally incorrect for security reasons.

To run this project on your system:

1. Create your own MySQL database
2. Create the required table using the schema below
3. Open:

   ```
   Db_Connect.java
   ```
4. Replace:

   * Database URL
   * Username
   * Password (use your correct password)

---

## 🗄️ Database Schema

```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100)
);
```

---

## ▶️ How to Run

1. Clone the repository:

```
git clone https://github.com/your-username/your-repo-name.git
```

2. Import project into Eclipse / IntelliJ

3. Configure Apache Tomcat Server

4. Update database credentials in:

```
Db_Connect.java
```

5. Run the project on server

---

## 🎨 UI Layer Info

* Static Pages → HTML (`index.html`, `login.html`, `register.html`)
* Dynamic Page → JSP (`profile.jsp`)
* Styling → CSS

---

## ⚠️ Important Notes

* Do NOT upload your real database credentials
* This project uses plain text passwords (for learning only)
* In production, always hash passwords (e.g., BCrypt)

---

## 📌 Future Improvements

* Use Spring Boot for better MVC structure
* Add password encryption (BCrypt)
* Add form validation (client + server side)
* Convert frontend to React / Thymeleaf
* Improve UI/UX

---

## 👨‍💻 Author

* Yogesh Choudhary

---

## 📄 License

This project is created for learning purposes.
