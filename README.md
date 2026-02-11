Spring Boot RESTful API Assignment
Student Information
•	Student ID: 26936
•	Name: HIRWA Marcellin
Project Overview
This project contains 5 RESTful API implementations using Spring Boot, covering:
1.	Library Book Management API
2.	Student Registration API
3.	Restaurant Menu API
4.	E-Commerce Product API
5.	Task Management API
Technologies Used
•	Java 17 (or your version)
•	Spring Boot 3.x
•	Spring Web
•	Maven
How to Run the Application
Prerequisites
•	JDK 17 or higher installed
•	Maven installed
•	IDE (IntelliJ IDEA, Eclipse, or VS Code)
Running the Application
1.	Clone the repository
2.	Navigate to project directory
3.	Run: mvn spring-boot:run
4.	Application starts on http://localhost:8080
API Endpoints Documentation
Question 1: Library Book Management API
Base URL: /api/books
Method	Endpoint	Description	Status Code
GET	/api/books	Get all books	200 OK
GET	/api/books/{id}	Get book by ID	200 OK / 404 Not Found
GET	/api/books/search?title={title}	Search books by title	200 OK
POST	/api/books	Add new book	201 Created
DELETE	/api/books/{id}	Delete book	204 No Content / 404 Not Found
Sample Request/Response:
GET /api/books
[
    {
        "id": 1,
        "title": "Clean Code",
        "author": "Robert Martin",
        "isbn": "978-0132350884",
        "publicationYear": 2008
    },
    {
        "id": 2,
        "title": "Effective Java",
        "author": "Joshua Bloch",
        "isbn": "978-0134685991",
        "publicationYear": 2018
    }
]
POST /api/books Request Body:
{
    "title": "Design Patterns",
    "author": "Gang of Four",
    "isbn": "978-0201633610",
    "publicationYear": 1994
}
Response (201 Created):
{
    "id": 4,
    "title": "Design Patterns",
    "author": "Gang of Four",
    "isbn": "978-0201633610",
    "publicationYear": 1994
}
Question 2: Student Registration API
Base URL: /api/students
Method	Endpoint	Description	Status Code
GET	/api/students	Get all students	200 OK
GET	/api/students/{studentId}	Get student by ID	200 OK / 404 Not Found
GET	/api/students/major/{major}	Get students by major	200 OK
GET	/api/students/filter?gpa={minGpa}	Filter by minimum GPA	200 OK
POST	/api/students	Register new student	201 Created
PUT	/api/students/{studentId}	Update student	200 OK / 404 Not Found
Sample Request/Response:
GET /api/students/major/Computer Science
[
    {
        "studentId": 1,
        "firstName": "John",
        "lastName": "Doe",
        "email": "john.doe@university.com",
        "major": "Computer Science",
        "gpa": 3.8
    },
    {
        "studentId": 2,
        "firstName": "Jane",
        "lastName": "Smith",
        "email": "jane.smith@university.com",
        "major": "Computer Science",
        "gpa": 3.9
    }
]
GET /api/students/filter?gpa=3.5
[
    {
        "studentId": 1,
        "firstName": "John",
        "lastName": "Doe",
        "email": "john.doe@university.com",
        "major": "Computer Science",
        "gpa": 3.8
    },
    {
        "studentId": 2,
        "firstName": "Jane",
        "lastName": "Smith",
        "email": "jane.smith@university.com",
        "major": "Computer Science",
        "gpa": 3.9
    },
    {
        "studentId": 4,
        "firstName": "Emily",
        "lastName": "Brown",
        "email": "emily.b@university.com",
        "major": "Engineering",
        "gpa": 3.6
    }
]
Question 3: Restaurant Menu API
Base URL: /api/menu
Method	Endpoint	Description	Status Code
GET	/api/menu	Get all menu items	200 OK
GET	/api/menu/{id}	Get menu item by ID	200 OK / 404 Not Found
GET	/api/menu/category/{category}	Get items by category	200 OK
GET	/api/menu/available?available=true	Get available items	200 OK
GET	/api/menu/search?name={name}	Search by name	200 OK
POST	/api/menu	Add new menu item	201 Created
PUT	/api/menu/{id}/availability	Toggle availability	200 OK / 404 Not Found
DELETE	/api/menu/{id}	Delete menu item	204 No Content / 404 Not Found
Sample Request/Response:
GET /api/menu/category/Dessert
[
    {
        "id": 6,
        "name": "Chocolate Cake",
        "description": "Rich chocolate layer cake",
        "price": 7.99,
        "category": "Dessert",
        "available": true
    },
    {
        "id": 7,
        "name": "Tiramisu",
        "description": "Italian coffee-flavored dessert",
        "price": 8.99,
        "category": "Dessert",
        "available": true
    }
]
PUT /api/menu/5/availability
Response (200 OK):
{
    "id": 5,
    "name": "Margherita Pizza",
    "description": "Classic pizza with tomato and mozzarella",
    "price": 13.99,
    "category": "Main Course",
    "available": true
}
Question 4: E-Commerce Product API
Base URL: /api/products
Method	Endpoint	Description	Status Code
GET	/api/products	Get all products	200 OK
GET	/api/products?page={page}&limit={limit}	Get paginated products	200 OK
GET	/api/products/{productId}	Get product by ID	200 OK / 404 Not Found
GET	/api/products/category/{category}	Get by category	200 OK
GET	/api/products/brand/{brand}	Get by brand	200 OK
GET	/api/products/search?keyword={keyword}	Search products	200 OK
GET	/api/products/price-range?min={min}&max={max}	Filter by price	200 OK
GET	/api/products/in-stock	Get in-stock products	200 OK
POST	/api/products	Add new product	201 Created
PUT	/api/products/{productId}	Update product	200 OK / 404 Not Found
PATCH	/api/products/{productId}/stock?quantity={qty}	Update stock	200 OK / 404 Not Found
DELETE	/api/products/{productId}	Delete product	204 No Content / 404 Not Found
Sample Request/Response:
GET /api/products?page=1&limit=3
[
    {
        "productId": 1,
        "name": "iPhone 15 Pro",
        "description": "Latest Apple smartphone",
        "price": 999.99,
        "category": "Electronics",
        "stockQuantity": 50,
        "brand": "Apple"
    },
    {
        "productId": 2,
        "name": "Samsung Galaxy S24",
        "description": "Android flagship phone",
        "price": 899.99,
        "category": "Electronics",
        "stockQuantity": 40,
        "brand": "Samsung"
    },
    {
        "productId": 3,
        "name": "MacBook Pro",
        "description": "Professional laptop",
        "price": 1999.99,
        "category": "Electronics",
        "stockQuantity": 25,
        "brand": "Apple"
    }
]
GET /api/products/brand/Apple
[
    {
        "productId": 1,
        "name": "iPhone 15 Pro",
        "description": "Latest Apple smartphone",
        "price": 999.99,
        "category": "Electronics",
        "stockQuantity": 50,
        "brand": "Apple"
    },
    {
        "productId": 3,
        "name": "MacBook Pro",
        "description": "Professional laptop",
        "price": 1999.99,
        "category": "Electronics",
        "stockQuantity": 25,
        "brand": "Apple"
    }
]
PATCH /api/products/1/stock?quantity=100
Response (200 OK):
{
    "productId": 1,
    "name": "iPhone 15 Pro",
    "description": "Latest Apple smartphone",
    "price": 999.99,
    "category": "Electronics",
    "stockQuantity": 100,
    "brand": "Apple"
}
Question 5: Task Management API
Base URL: /api/tasks
Method	Endpoint	Description	Status Code
GET	/api/tasks	Get all tasks	200 OK
GET	/api/tasks/{taskId}	Get task by ID	200 OK / 404 Not Found
GET	/api/tasks/status?completed={true/false}	Get by status	200 OK
GET	/api/tasks/priority/{priority}	Get by priority	200 OK
POST	/api/tasks	Create new task	201 Created
PUT	/api/tasks/{taskId}	Update task	200 OK / 404 Not Found
PATCH	/api/tasks/{taskId}/complete	Mark as completed	200 OK / 404 Not Found
DELETE	/api/tasks/{taskId}	Delete task	204 No Content / 404 Not Found
Sample Request/Response:
GET /api/tasks/priority/HIGH
[
    {
        "taskId": 1,
        "title": "Complete Spring Boot Assignment",
        "description": "Finish all 5 questions",
        "completed": false,
        "priority": "HIGH",
        "dueDate": "2026-02-15"
    }
]
POST /api/tasks
Request Body:
{
    "title": "Prepare Presentation",
    "description": "Create slides for project demo",
    "completed": false,
    "priority": "MEDIUM",
    "dueDate": "2026-02-18"
}
Response (201 Created):
{
    "taskId": 4,
    "title": "Prepare Presentation",
    "description": "Create slides for project demo",
    "completed": false,
    "priority": "MEDIUM",
    "dueDate": "2026-02-18"
}
PATCH /api/tasks/1/complete
Response (200 OK):
{
    "taskId": 1,
    "title": "Complete Spring Boot Assignment",
    "description": "Finish all 5 questions",
    "completed": true,
    "priority": "HIGH",
    "dueDate": "2026-02-15"
}
Project Structure
restfullApiAssignment/
├── src/
│   └── main/
│       └── java/
│           └── auca/
|             └──ac/
│               └── rw/
│                   └── restfullApiAssignment/
│                       ├── controller/
│                       │   ├── ecommerce/
│                       │   │   └── ProductController.java
│                       │   ├── library/
│                       │   │   └── BookController.java
│                       │   ├── restaurant/
│                       │   │   └── MenuController.java
│                       │   ├── studentRegistration/
│                       │   │   └── StudentController.java
│                       │   └── taskmanagement/
│                       │       └── TaskController.java
│                       └── model/
│                           ├── ecommerce/
│                           │   └── Product.java
│                           ├── library/
│                           │   └── Book.java
│                           ├── restaurant/
│                           │   └── MenuItem.java
│                           ├── studentRegistration/
│                           │   └── Student.java
│                           └── taskmanagement/
│                               └── Task.java
├── pom.xml
└── README.md
Testing
All endpoints have been tested using Postman. Screenshots are included in the screenshots/ folder.
Test Scenarios Covered
Question 1 - Library:
•	Get all books
•	Get book by ID
•	Search books by title
•	Add new book
•	Delete book
Question 2 - Students:
•	Get all students
•	Filter by major (Computer Science)
•	Filter by GPA (>= 3.5)
•	Register new student
•	Update student information
Question 3 - Restaurant:
•	Get all menu items
•	Filter by category
•	Get available items only
•	Search by name
•	Toggle availability
•	Add/delete menu items
Question 4 - E-Commerce:
•	Get all products with pagination
•	Search by category and brand
•	Price range filtering
•	Get in-stock products
•	Update stock quantity
•	Full CRUD operations
Question 5 - Tasks:
•	Filter by completion status
•	Filter by priority level
•	Mark tasks as completed
•	Full CRUD operations
Notes
•	All endpoints use appropriate HTTP status codes
•	Sample data is initialized in each controller's constructor
•	Error handling returns proper 404 Not Found responses
•	RESTful naming conventions followed throughout

