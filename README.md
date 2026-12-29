# ATM Interface

## Project Overview
ATM Interface is a simple banking application developed using Java and Spring Boot. It allows users to perform basic ATM operations through a web-based interface.

## Features
- **Transaction History:** View previous transactions.
- **Withdraw:** Withdraw money from the account.
- **Deposit:** Deposit money into the account.
- **Transfer:** Transfer money to another demo bank account.
- **Quit:** End the ATM session.

## Technologies Used
- Java
- Spring Boot
- Spring Web
- HTML
- CSS
- JavaScript
- REST API
- Maven

## Demo Account Details

| Account Number | Initial Balance |
|---|---:|
| 1001 | ₹10,000 |
| 1002 | ₹5,000 |

## Project Structure
```text
ATM/
├── README.md
└── atm-interface/
    ├── pom.xml
    └── src/
        └── main/
            ├── java/
            │   └── com/abhay/atm_interface/
            │       ├── AtmController.java
            │       ├── AtmService.java
            │       └── AtmInterfaceApplication.java
            └── resources/
                └── static/
                    ├── index.html
                    ├── style.css
                    └── script.js
```

## How to Run the Project

1. Clone the repository:
```bash
git clone https://github.com/Abhay0417/ATM-Interface.git
```

2. Open the project folder:
```bash
cd ATM-Interface/atm-interface
```

3. Run the Spring Boot application:
```bash
.\mvnw.cmd spring-boot:run
```

4. Open your browser and visit:
```text
http://localhost:8080
```

## Note
This is an educational demonstration project. It uses in-memory demo account data and is not intended for real banking transactions.

## Author
**Abhay Dubey**

GitHub: https://github.com/Abhay0417