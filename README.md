# Bedan Canteen Ordering System

A Java desktop application for ordering food at a school canteen. Students pick a food stand, build a basket and check out to get an order number. Stand owners log in on a separate seller app to manage their inventory and process orders.

Built with Java Swing and MySQL as a final project for an Object-Oriented Programming course.

## Features

### Customer app
- Choose a food stand (Hen Lin, Famous Belgian Waffles, or Karate Kid)
- Browse the stand's menu and add items with a chosen quantity
- Review the basket and check out
- Get a generated order number on a thank-you screen

### Seller (admin) app
- Secure login (passwords are stored as SHA-256 hashes)
- **Inventory page:** add, edit and delete products and update stock quantities
- **Orders page:** view all orders for your stand with computed totals
- Update an order's status (Pending, Completed, Cancelled); completing an order records a transaction

## Tech stack

- Java 17
- Java Swing (GUI built with the NetBeans form editor)
- MySQL 8 with JDBC (`mysql-connector-java` 8.0.27)
- [org.json](https://github.com/stleary/JSON-java) for storing order and product details as JSON
- Maven

## Project structure

```
OOP_Finals/
├── pom.xml
├── bedan_canteen.sql              # database schema and sample data
└── src/main/java/com/mycompany/
    ├── customerUI/                # Welcome, choice, Menu, AddOrderPage, CheckoutPage, TY
    ├── customerBackend/           # Customer (database logic), DBOperations interface
    ├── adminUI/                   # Login, Inventory, Transaction
    └── adminBackend/              # Admin1 (database logic), DBOperations interface
```

### Object-oriented design

- **Interfaces:** each side defines a `DBOperations` interface, implemented by `Customer` and `Admin1`
- **Separation of concerns:** UI classes (`*UI`) are kept apart from database logic (`*Backend`)
- **Encapsulation:** basket handling is wrapped in `BasketItem` and `BasketManager`

## Requirements

- JDK 17 or newer
- Maven (or an IDE with Maven support, such as NetBeans or IntelliJ)
- MySQL Server 8.x

## Setup

**1. Clone the repository**

```bash
git clone https://github.com/DavidNJB/OOP-Finals.git
cd OOP-Finals
```

**2. Create the database**

Import `bedan_canteen.sql` into MySQL, either with phpMyAdmin or from the command line:

```bash
mysql -u root -p < bedan_canteen.sql
```

If the import complains that the database doesn't exist, create it first:

```sql
CREATE DATABASE bedan_canteen;
```

**3. Set your MySQL login**

The app connects to `jdbc:mysql://localhost:3306/bedan_canteen`. Open these two files and set `dbname` and `dbpass` to your own MySQL username and password:

- `src/main/java/com/mycompany/adminBackend/Admin1.java`
- `src/main/java/com/mycompany/customerBackend/Customer.java`

**4. Create a seller account**

Seller passwords are stored as SHA-256 hashes. Add a demo seller for a stand (store IDs 1 to 3):

```sql
INSERT INTO sellers (store_id, username, password)
VALUES (1, 'demo', SHA2('demo123', 256));
```

**5. Build the project**

```bash
mvn clean package
```

## Running the app

Open the project in your IDE and run the main class of the app you want to try:

| App | Class to run |
|---|---|
| Customer app | `com.mycompany.customerUI.Welcome` |
| Seller app | `com.mycompany.adminUI.Login` |

Start the customer app, place an order, then log in to the seller app with the account from step 4 to see and complete it.

## Database

Tables in `bedan_canteen`: `store`, `sellers`, `products`, `orders` and `transactions`. Product details and order contents are stored as JSON columns.

## Limitations

- Desktop only; the MySQL server must be running locally
- Payment is recorded as Cash only
- No customer accounts: orders are identified by a generated 4-digit order number

## Ideas for improvement

- Move database settings into a config file or environment variables
- Salted password hashing (such as bcrypt) instead of plain SHA-256
- Add screenshots of both apps to this README
- Online payment options

## Authors

Group project by DavidNJB, Deanne and Loui.
