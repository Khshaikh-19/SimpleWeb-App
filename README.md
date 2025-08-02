# SimpleWebApp - Spring Boot REST API

This is a simple RESTful web service built using **Spring Boot**. It allows you to perform basic CRUD operations (Create, Read, Update, Delete) on a list of products.

## 🛠 Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Lombok
- Maven

## 📦 Features

- `GET /products` – Retrieve all products
- `POST /products` – Add a new product
- `PUT /products/{id}` – Update an existing product
- `DELETE /products/{id}` – Delete a product by ID

## 📮 Sample JSON for POST/PUT

```json
{
  "id": 1,
  "name": "Smartphone",
  "price": 999
}
# Step 1: Clone the repo
git clone https://github.com/khshaikh-19/SimpleWebApp.git
cd SimpleWebApp

# Step 2: Build and run
./mvnw spring-boot:run
