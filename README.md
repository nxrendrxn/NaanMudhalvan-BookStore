# Online Bookstore Application

A complete online bookstore web application built with Spring Boot (no database - uses in-memory storage).

## Features

### Customer Features

- **Browse Books**: View all available books with search and category filtering
- **Book Details**: View detailed information about each book
- **Shopping Cart**: Add books to cart, update quantities, and remove items
- **Checkout**: Place orders with shipping information
- **Order History**: View past and current orders
- **Order Management**: Cancel pending orders

### Admin Features

- **Book Management**: Add, view, and delete books
- **Inventory Management**: Manage stock quantities and pricing
- **Order Management**: View all orders and update order status
- **User Management**: View and manage user accounts

## Technology Stack

- **Backend**: Spring Boot 3.5.7
- **Frontend**: Thymeleaf templates with HTML/CSS/JavaScript
- **Java Version**: 21
- **Build Tool**: Maven
- **Data Storage**: In-memory (ConcurrentHashMap - no database required)

## Project Structure

```
bookstore/
├── src/
│   ├── main/
│   │   ├── java/com/example/bookstore/
│   │   │   ├── BookstoreApplication.java
│   │   │   ├── controller/
│   │   │   │   ├── BookController.java      (REST API for books)
│   │   │   │   ├── CartController.java      (REST API for cart)
│   │   │   │   ├── OrderController.java     (REST API for orders)
│   │   │   │   ├── UserController.java      (REST API for users)
│   │   │   │   └── WebController.java       (Web pages controller)
│   │   │   ├── model/
│   │   │   │   ├── Book.java
│   │   │   │   ├── CartItem.java
│   │   │   │   ├── Order.java
│   │   │   │   ├── OrderItem.java
│   │   │   │   └── User.java
│   │   │   └── service/
│   │   │       ├── BookService.java         (In-memory book management)
│   │   │       ├── CartService.java         (In-memory cart management)
│   │   │       ├── OrderService.java        (In-memory order management)
│   │   │       └── UserService.java         (In-memory user management)
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/
│   │           ├── index.html               (Home page)
│   │           ├── books.html               (Browse books)
│   │           ├── book-detail.html         (Book details)
│   │           ├── cart.html                (Shopping cart)
│   │           ├── checkout.html            (Checkout page)
│   │           ├── orders.html              (Order history)
│   │           ├── admin.html               (Admin panel)
│   │           └── login.html               (Login page)
│   └── test/
└── pom.xml
```

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven (or use the included Maven wrapper)

### Running the Application

1. **Using Maven Wrapper (Windows)**:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

2. **Using Maven Wrapper (Linux/Mac)**:

   ```bash
   ./mvnw spring-boot:run
   ```

3. **Using Maven directly**:

   ```bash
   mvn spring-boot:run
   ```

4. **Running the JAR**:

   ```powershell
   .\mvnw.cmd clean package
   java -jar target/bookstore-0.0.1-SNAPSHOT.jar
   ```

### Accessing the Application

Once started, open your browser and navigate to:

- **Home Page**: http://localhost:8080
- **Browse Books**: http://localhost:8080/books
- **Shopping Cart**: http://localhost:8080/cart
- **Admin Panel**: http://localhost:8080/admin
- **Login**: http://localhost:8080/login

## Demo Credentials

### Admin Account

- Username: `admin`
- Password: `admin123`

### User Accounts

- Username: `john` | Password: `pass123`
- Username: `jane` | Password: `pass123`

## REST API Endpoints

### Books API

- `GET /api/books` - Get all books
- `GET /api/books/{id}` - Get book by ID
- `GET /api/books/search?keyword={keyword}` - Search books
- `GET /api/books/category/{category}` - Get books by category
- `GET /api/books/categories` - Get all categories
- `POST /api/books` - Add new book (Admin)
- `PUT /api/books/{id}` - Update book (Admin)
- `DELETE /api/books/{id}` - Delete book (Admin)

### Cart API

- `GET /api/cart/{userId}` - Get user's cart
- `GET /api/cart/{userId}/total` - Get cart summary
- `POST /api/cart/{userId}` - Add item to cart
- `PUT /api/cart/{userId}/{bookId}?quantity={qty}` - Update cart item
- `DELETE /api/cart/{userId}/{bookId}` - Remove item from cart
- `DELETE /api/cart/{userId}` - Clear cart

### Orders API

- `GET /api/orders` - Get all orders (Admin)
- `GET /api/orders/{id}` - Get order by ID
- `GET /api/orders/user/{userId}` - Get user's orders
- `POST /api/orders` - Create new order
- `PUT /api/orders/{id}/status?status={status}` - Update order status (Admin)
- `POST /api/orders/{id}/cancel` - Cancel order

### Users API

- `GET /api/users` - Get all users (Admin)
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users/login` - User login
- `POST /api/users/register` - Register new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user (Admin)

## Sample Books

The application comes pre-loaded with 8 sample books:

1. The Great Gatsby - F. Scott Fitzgerald ($10.99)
2. To Kill a Mockingbird - Harper Lee ($12.99)
3. 1984 - George Orwell ($13.99)
4. Pride and Prejudice - Jane Austen ($9.99)
5. The Hobbit - J.R.R. Tolkien ($14.99)
6. Harry Potter and the Sorcerer's Stone - J.K. Rowling ($15.99)
7. The Catcher in the Rye - J.D. Salinger ($11.99)
8. The Lord of the Rings - J.R.R. Tolkien ($25.99)

## Features Details

### In-Memory Storage

All data is stored in-memory using `ConcurrentHashMap` for thread-safety:
- Books are initialized on application startup
- Cart items are stored per user
- Orders are persisted until application restart
- No database configuration needed

### Shopping Cart

- Add books with custom quantities
- Update quantities or remove items
- View cart total and item count
- Cart persists across page navigation (per session)

### Order Processing

- Orders are created from cart items
- Stock is automatically updated when orders are placed
- Order status can be tracked and updated
- Pending orders can be cancelled (restores stock)

### Admin Panel

- Tabbed interface for managing books, orders, and users
- Add new books with all details
- Update order status (PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED)
- View all users and orders

## Building for Production

```powershell
# Build the JAR file
.\mvnw.cmd clean package

# The JAR will be created at:
# target/bookstore-0.0.1-SNAPSHOT.jar

# Run the JAR
java -jar target/bookstore-0.0.1-SNAPSHOT.jar
```

## Notes

- **No Database Required**: All data is stored in-memory and will be reset on application restart
- **Session Management**: User sessions are managed via localStorage in the browser
- **Thread-Safe**: Uses `ConcurrentHashMap` for thread-safe in-memory storage
- **RESTful API**: Complete REST API for programmatic access
- **Responsive Design**: Web interface works on desktop and mobile devices

## Future Enhancements

Potential improvements (would require database):

- Persistent data storage with MySQL/PostgreSQL
- User authentication with Spring Security
- Session management with JWT tokens
- Image upload for book covers
- Advanced search with filters
- Payment gateway integration
- Email notifications
- Reviews and ratings
- Wishlist functionality

## License

This is a demo project for educational purposes.
