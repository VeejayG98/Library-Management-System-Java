# Library Management System

A comprehensive Spring Boot application demonstrating a complete library management system with user management, book catalog, borrowing system, and administrative features.

## 🚀 Features

### Core Functionality
- **User Management**: Member and Librarian roles with authentication
- **Book Catalog**: Complete book management with genres, ISBN, and availability tracking
- **Borrowing System**: Track book loans, due dates, and overdue fines
- **Genre Management**: Organize books by categories
- **Search & Filter**: Find books by title, author, genre, or availability

### Technical Features
- **RESTful API**: Complete CRUD operations for all entities
- **JPA/Hibernate**: Advanced database operations with custom queries
- **Spring Security**: Role-based access control
- **H2 Database**: In-memory database with console access
- **Validation**: Input validation and business rule enforcement

## 🛠️ Tech Stack

- **Backend**: Spring Boot 3.3.4, Java 17
- **Database**: H2 (in-memory), JPA/Hibernate
- **Security**: Spring Security with BCrypt password encoding
- **Build Tool**: Maven
- **Testing**: JUnit 5, Spring Boot Test

## 📁 Project Structure

```
src/main/java/com/example/library/
├── LibraryApplication.java          # Main application class
├── config/
│   └── SecurityConfig.java         # Security configuration
├── model/                          # JPA entities
│   ├── User.java                   # User management
│   ├── Book.java                   # Book catalog
│   ├── Genre.java                  # Book categories
│   ├── BorrowRecord.java           # Loan tracking
│   └── UserRole.java               # Role enumeration
├── repository/                      # Data access layer
│   ├── UserRepository.java         # User data operations
│   ├── BookRepository.java         # Book data operations
│   ├── GenreRepository.java        # Genre data operations
│   └── BorrowRecordRepository.java # Loan data operations
├── service/                         # Business logic layer
│   └── BorrowService.java          # Book borrowing operations
├── web/                            # REST controllers
│   ├── BookController.java          # Book API endpoints
│   ├── GenreController.java        # Genre API endpoints
│   └── BorrowController.java       # Borrowing API endpoints
├── dto/                            # Data Transfer Objects
│   ├── CheckoutRequest.java        # Checkout request data
│   └── CheckoutResponse.java       # Checkout response data
└── exception/                      # Exception handling
    ├── LibraryException.java       # Custom library exceptions
    └── GlobalExceptionHandler.java # Global exception handler
```

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. **Clone and navigate to the project**
   ```bash
   cd "Library Management System"
   ```

2. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Access the application**
   - **API Base URL**: `http://localhost:8080/api`
   - **H2 Console**: `http://localhost:8080/h2-console`
     - JDBC URL: `jdbc:h2:mem:library`
     - Username: `sa`
     - Password: (empty)

## 📚 API Endpoints

### Books
- `GET /api/books` - List all books
- `GET /api/books/{id}` - Get book by ID
- `GET /api/books/search?keyword={term}` - Search books
- `GET /api/books/available` - Get available books
- `GET /api/books/genre/{genreName}` - Get books by genre
- `POST /api/books` - Create new book
- `PUT /api/books/{id}` - Update book
- `DELETE /api/books/{id}` - Delete book

### Genres
- `GET /api/genres` - List all genres
- `GET /api/genres/{id}` - Get genre by ID
- `GET /api/genres/popular` - Get popular genres
- `GET /api/genres/with-books` - Get genres with books
- `POST /api/genres` - Create new genre
- `PUT /api/genres/{id}` - Update genre
- `DELETE /api/genres/{id}` - Delete genre

### Borrowing System
- `POST /api/borrow/checkout` - Check out a book
- `POST /api/borrow/return/{borrowRecordId}` - Return a borrowed book
- `GET /api/borrow/user/{userId}/active` - Get user's active borrows
- `GET /api/borrow/user/{userId}/overdue` - Get user's overdue books
- `GET /api/borrow/overdue` - Get all overdue books in system

## 🧪 Testing the API

### Book Checkout Example
```bash
# Check out a book
curl -X POST http://localhost:8080/api/borrow/checkout \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "bookId": 1
  }'

# Return a book
curl -X POST http://localhost:8080/api/borrow/return/1

# Get user's active borrows
curl http://localhost:8080/api/borrow/user/1/active

# Get user's overdue books
curl http://localhost:8080/api/borrow/user/1/overdue
```

### Using curl

1. **Get all books**
   ```bash
   curl -s http://localhost:8080/api/books | jq
   ```

2. **Search for books**
   ```bash
   curl -s "http://localhost:8080/api/books/search?keyword=code" | jq
   ```

3. **Get available books**
   ```bash
   curl -s http://localhost:8080/api/books/available | jq
   ```

4. **Get all genres**
   ```bash
   curl -s http://localhost:8080/api/genres | jq
   ```

5. **Create a new book**
   ```bash
   curl -s -X POST http://localhost:8080/api/books \
     -H "Content-Type: application/json" \
     -d '{
       "title": "Spring Boot in Action",
       "author": "Craig Walls",
       "isbn": "978-1617292545",
       "description": "A comprehensive guide to Spring Boot",
       "totalCopies": 2,
       "availableCopies": 2
     }' | jq
   ```

### Using H2 Console

1. Open `http://localhost:8080/h2-console`
2. Connect with:
   - JDBC URL: `jdbc:h2:mem:library`
   - Username: `sa`
   - Password: (leave empty)
3. Execute SQL queries to explore data

## 🔐 Security

- **Basic Authentication**: Admin/admin for protected endpoints
- **Role-based Access**: Member and Librarian roles
- **Password Encryption**: BCrypt hashing
- **CSRF Protection**: Disabled for API testing

## 📊 Sample Data

The application comes pre-loaded with:

- **8 Genres**: Fiction, Non-Fiction, Science Fiction, Mystery, Romance, Biography, History, Technology
- **8 Books**: Classic literature and technical books
- **4 Users**: 3 members and 1 librarian
- **Default Password**: `password` for all users

## 🏗️ Architecture

### Layered Architecture
```
┌─────────────────────────────────────┐
│           Web Layer                 │  ← Controllers (@RestController)
├─────────────────────────────────────┤
│         Repository Layer            │  ← Data Access (@Repository)
├─────────────────────────────────────┤
│         Database                    │  ← H2 (in-memory)
└─────────────────────────────────────┘
```

### Key Design Patterns
- **Repository Pattern**: Abstract data access
- **Entity Relationships**: One-to-Many, Many-to-One
- **Business Logic**: Encapsulated in entity methods
- **Validation**: Bean validation with custom constraints

## 🚧 Future Enhancements

- [ ] User authentication and JWT tokens
- [ ] Borrow/return book functionality
- [ ] Fine calculation and payment
- [ ] Email notifications
- [ ] Advanced search with filters
- [ ] Book reservations
- [ ] Admin dashboard
- [ ] Mobile-responsive web interface
- [ ] Integration tests
- [ ] Docker containerization

## 🧪 Running Tests

```bash
./mvnw clean test
```

## 📝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is for educational purposes and portfolio demonstration.

## 🤝 Support

For questions or issues, please open an issue in the repository.

---

**Built with ❤️ using Spring Boot**
