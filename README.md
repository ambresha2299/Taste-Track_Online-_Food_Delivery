# 🍽️ Online Food Delivery Application

A complete **Java-based Online Food Delivery System** built using **JDBC, Servlets, JSP, DAO, DAOImpl, and MVC architecture**.  
This project allows users to browse restaurants, explore menus, add items to a cart, proceed to checkout, place orders, and complete the purchase.

---

## 🚀 Features

### 👤 User Functionality
- User Registration  
- User Login / Logout  
- Session Management  

### 🍽️ Restaurant & Menu
- View list of restaurants  
- View menu items for each restaurant  

### 🛒 Cart Module
- Add items to cart  
- Update quantities  
- Remove items  
- View cart summary  

### 💳 Checkout & Payment
- Proceed to checkout  
- Select payment method  
- Place final order  
- View order success page  

### 📦 Order Management
- Save order details to database  
- Order summary display  

---

## 🛠️ Tech Stack

### Backend
- Java Servlets  
- JSP  
- JDBC  
- DAO & DAOImpl  
- MVC Architecture  

### Frontend
- HTML  
- CSS  
- Bootstrap  

### Database
- MySQL

---

## 📁 Project Structure

src/
├── com.tap.model/ # POJO classes (User, Restaurant, Menu, Cart, Order)
├── com.tap.dao/ # DAO Interfaces
├── com.tap.daoImpl/ # DAO Implementation classes
├── com.tap.servlet/ # All Servlets (Controllers)
├── com.tap.utility/ # DBConnection Utility
WebContent/
├── *.jsp # JSP pages
├── css/ # Stylesheets
├── images/ # App images


---

## 🗄️ Database Schema (MySQL)

Tables used in the project:

- `users`
- `restaurants`
- `menu`
- `cart`
- `orders`
- `order_items`

Each table is connected to maintain referential integrity.

*(If you want, I can also generate the complete SQL schema.)*

---

## ▶️ How to Run the Project Locally

### **1. Clone the Repository**
```bash
git clone https://github.com/your-username/food-delivery-app.git
2. Import Into IDE

Open Eclipse / IntelliJ

Import as Dynamic Web Project

3. Setup Database

Create a MySQL database

Import the SQL file (if available)

Update DBConnection.java with:

url = "jdbc:mysql://localhost:3306/your_database";
username = "root";
password = "your_mysql_password";

4. Start Server

Run on Apache Tomcat 9+

5. Access Application

Open browser:

http://localhost:8080/FoodDelivery/
