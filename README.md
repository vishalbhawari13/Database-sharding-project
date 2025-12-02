🚀 Spring Boot Database Sharding Example

This project demonstrates Database Sharding in Spring Boot using two MySQL databases, two datasources, routing logic, and repository separation.
Sharding is a technique used by large-scale systems like Instagram, Netflix, Amazon to distribute data across multiple databases for performance and scalability.

📚 What is Sharding?

Database sharding = splitting a large dataset across multiple smaller databases (shards).

Instead of keeping all users in one database:

some users go to Shard 1

some users go to Shard 2

This reduces load, improves performance, and allows scaling easily.

🏗️ Project Architecture
┌────────────┐
Request  →  API →  │ ShardRouter │
└─────┬──────┘
┌──────────────────┼─────────────────────┐
↓                  ↓                     ↓
Shard 1 DB      Shard 2 DB         (More shards can be added)


Routing is based on:

Math.abs(email.hashCode()) % 2


Even → Shard 1

Odd → Shard 2

✨ Features Implemented

✔ Two independent MySQL databases
✔ Two datasources
✔ Two EntityManagers
✔ Two TransactionManagers
✔ Separate repository packages for each shard
✔ Shard router to decide where to store/fetch data
✔ REST API for saving & fetching users
✔ Thread-safe ID generation

🗂️ Tech Stack

Spring Boot 3+

Spring Data JPA

MySQL

Hibernate

Lombok

⚙️ Project Structure
src/main/java/com/demo/shardingApplicationExample/
├── config/
│   ├── DataSourceConfig.java
│   ├── Shard1Config.java
│   └── Shard2Config.java
├── entity/
│   └── User.java
├── repository/
│   ├── shard1/UserRepositoryShard1.java
│   └── shard2/UserRepositoryShard2.java
├── router/
│   └── ShardRouter.java
├── service/
│   └── UserService.java
└── controller/
└── UserController.java

🔧 Configuration (application.properties)
spring.application.name=shardingApplication
server.port=8080

# Shard 1
spring.datasource.shard1.url=jdbc:mysql://localhost:3306/db_shard1?createDatabaseIfNotExist=true
spring.datasource.shard1.username=root
spring.datasource.shard1.password=yourpassword
spring.datasource.shard1.driver-class-name=com.mysql.cj.jdbc.Driver

# Shard 2
spring.datasource.shard2.url=jdbc:mysql://localhost:3306/db_shard2?createDatabaseIfNotExist=true
spring.datasource.shard2.username=root
spring.datasource.shard2.password=yourpassword
spring.datasource.shard2.driver-class-name=com.mysql.cj.jdbc.Driver

🧪 API Endpoints
➤ 1. Save User
POST /users


Request Body

{
"name": "Sneha",
"email": "sneha@yahoo.com",
"password": "12345"
}


Automatically:

ID is generated

Shard is selected based on email hash

User is saved into correct DB

➤ 2. Get User
GET /users/{id}


Fetches user from the correct shard.

📊 Example Shard Distribution
Email	Hash	Even/Odd	Shard
sneha@yahoo.com
even	✔ Even	Shard 1
vishal@gmail.com
even	✔ Even	Shard 1
rahul123@gmail.com
odd	✘ Odd	Shard 2
🚀 How to Run the Project
1. Create MySQL databases
   CREATE DATABASE db_shard1;
   CREATE DATABASE db_shard2;


(Or let Spring auto-create them using createDatabaseIfNotExist=true)

2. Start the project
   mvn spring-boot:run

🔮 Future Enhancements

Add more shards (Shard 3, 4…)

Use consistent hashing like real distributed systems

Add read/write splitting

Add shard monitoring dashboard

🧑‍💻 Author

Vishal Bhawari
Spring Boot | System Design | Microservices | Java Developer