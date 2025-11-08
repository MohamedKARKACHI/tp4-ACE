# Equipment Management System

A comprehensive Java application for managing equipment and rooms using Hibernate ORM framework.

## Overview

This application provides a complete solution for tracking equipment inventory and room assignments in an enterprise environment. It demonstrates best practices in object-relational mapping, database operations, and service layer architecture.

## Features

- **Room Management**: Create, update, delete, and query room information
- **Equipment Management**: Full CRUD operations for equipment tracking
- **Relationship Management**: Automatic handling of relationships between rooms and equipment
- **Date Range Queries**: Find equipment purchased within specific date ranges
- **Hibernate ORM**: Leverages Hibernate for efficient database operations
- **Comprehensive Testing**: Includes unit tests and integration tests

## Technology Stack

- **Java**: Core programming language
- **Hibernate 5.6.15**: Object-Relational Mapping framework
- **MySQL 8.0**: Database management system
- **Maven**: Build automation and dependency management
- **JUnit 4.13.2**: Testing framework
- **SLF4J & Logback**: Logging framework

## Project Structure

```
equipment-management-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── com/enterprise/equipment/
│   │   │   │   └── EquipmentManagementApp.java
│   │   │   ├── dao/
│   │   │   │   └── IDao.java
│   │   │   ├── entities/
│   │   │   │   ├── Equipment.java
│   │   │   │   └── Room.java
│   │   │   ├── services/
│   │   │   │   ├── EquipmentService.java
│   │   │   │   └── RoomService.java
│   │   │   └── util/
│   │   │       └── HibernateUtil.java
│   │   └── resources/
│   │       └── hibernate.cfg.xml
│   └── test/
│       └── java/
│           ├── EquipmentServiceTest.java
│           ├── RoomServiceTest.java
│           ├── EquipmentManagementTest.java
│           └── com/enterprise/equipment/
│               └── EquipmentManagementAppTest.java
└── pom.xml
```

## Prerequisites

- Java JDK 8 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## Installation

1. **Clone or download the project**

2. **Configure Database**
   - Create a MySQL database named `equipment_db`
   - Update database credentials in `src/main/resources/hibernate.cfg.xml`:
     ```xml
     <property name="hibernate.connection.username">your_username</property>
     <property name="hibernate.connection.password">your_password</property>
     ```

3. **Build the Project**
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn exec:java -Dexec.mainClass="com.enterprise.equipment.EquipmentManagementApp"
   ```

## Database Schema

The application automatically creates the following tables:

### Rooms Table
- `room_id` (Primary Key, Auto Increment)
- `room_code` (Unique, Not Null)

### Equipment Table
- `equipment_id` (Primary Key, Auto Increment)
- `reference` (Unique, Not Null)
- `purchase_date` (Date)
- `room_id` (Foreign Key to Rooms)

## Usage Examples

### Creating a Room
```java
RoomService roomService = new RoomService();
Room room = new Room("LAB-A101");
roomService.create(room);
```

### Creating Equipment
```java
EquipmentService equipmentService = new EquipmentService();
Equipment equipment = new Equipment("EQ-001", new Date(), room);
equipmentService.create(equipment);
```

### Finding Equipment by Date Range
```java
Date startDate = new Date(System.currentTimeMillis() - 86400000L);
Date endDate = new Date();
List<Equipment> equipmentList = equipmentService.findEquipmentByPurchaseDateRange(startDate, endDate);
```

## Running Tests

Execute all tests:
```bash
mvn test
```

Run specific test class:
```bash
mvn test -Dtest=EquipmentServiceTest
```

## Configuration

The Hibernate configuration is located in `src/main/resources/hibernate.cfg.xml`. Key settings:

- **Database URL**: `jdbc:mysql://localhost:3306/equipment_db`
- **HBM2DDL**: Set to `update` for automatic schema updates
- **Show SQL**: Enabled for debugging purposes

## Dependencies

All dependencies are managed through Maven and defined in `pom.xml`:

- Hibernate Core 5.6.15.Final
- MySQL Connector 8.0.33
- JPA API 2.2
- JUnit 4.13.2
- SLF4J API 1.7.36
- Logback Classic 1.2.12

## Contributing

This is a standalone project. For modifications:

1. Follow Java coding conventions
2. Maintain proper documentation
3. Write unit tests for new features
4. Ensure all tests pass before committing

## License

This project is provided as-is for educational and development purposes.

## Author

Enterprise Development Team

## Version

2.0-SNAPSHOT

# tp4-ACE
