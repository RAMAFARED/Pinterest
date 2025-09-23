# Pinterest Automation Testing  

## 📌 Project Overview  
This project is an **Automation Testing** project built using **Selenium WebDriver with Java** and **TestNG**.  
It focuses on automating different features of the [Pinterest](https://www.pinterest.com/) website such as:  
- Language validation  
- Sign up  
- Login / Invalid Login  
- Search functionality  
- Home Page interactions (Save, Like)  
- Edit profile  
- Explore section  
- Logout  

---

## 🛠️ Tools & Technologies  
- **Java** (Programming Language)  
- **Selenium WebDriver** (Automation Tool)  
- **TestNG** (Testing Framework)  
- **Maven** (Build Management)  
- **Git/GitHub** (Version Control)  
- **ChromeDriver** (Browser Driver)  

---

## 📂 Project Structure  
NewTest.Pinterest/
│── AppTest.java # Main test class with different scenarios
│── TestData.java # Test data (emails, passwords, names…)
│── pom.xml # Maven dependencies
│── README.md # Project documentation



---

## 🚀 Test Scenarios Implemented  
1. **Language Test** – Validate website language attribute.  
2. **Sign Up Test** – Register a new account with random email.  
3. **Login Test** – Login with test credentials.  
4. **Invalid Login Test** – Verify error handling for invalid credentials.  
5. **Search Test** – Search and click random popular item (**with assertion**).  
6. **Home Page Test** – Interact with random item (Save & Like).  
7. **Edit Profile Test** – Navigate to profile and view posts.  
8. **Explore Test** – Navigate to Explore page and select category.  
9. **Like Test** – Like random item from Home Page.  
10. **Logout Test** – Log out from account.  

---

## ⚙️ Setup & Installation  

1. Clone this repository:  
   ```bash
   git clone https://github.com/USERNAME/REPOSITORY.git
Import the project into Eclipse/IntelliJ as a Maven Project.

Install dependencies from pom.xml.

Download and set up ChromeDriver according to your Chrome version.

🔐 Credentials Note

For security, do not use your real email/password.

Use dummy credentials like:

Email: test@example.com
Password: Test@1234


Real credentials should be stored in config.properties (and added to .gitignore).
