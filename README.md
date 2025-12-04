# Banking System

A RESTful banking system built with Java, Spring Boot, and SQL.

## Features

- Account creation and management
- Deposit and withdrawal operations
- Fund transfers between accounts
- Transaction history tracking
- RESTful API endpoints

## Technologies Used

- Java 17
- Spring Boot 3.1.0
- Spring Data JPA
- H2 Database (for development)
- Maven for dependency management

## Project Structure

```
src/
├── main/
│   ├── java/com/banking/
│   │   ├── controller/     # REST controllers
│   │   ├── dto/           # Data Transfer Objects
│   │   ├── entity/        # JPA entities
│   │   ├── repository/    # Spring Data JPA repositories
│   │   ├── service/       # Business logic implementations
│   │   └── BankingSystemApplication.java  # Main application class
│   └── resources/
│       └── application.properties         # Application configuration
└── test/                  # Unit and integration tests
```

## API Endpoints

### Account Management

- `POST /api/accounts` - Create a new account
- `GET /api/accounts` - Get all accounts
- `GET /api/accounts/{accountNumber}` - Get account by account number
- `DELETE /api/accounts/{accountNumber}` - Delete an account

### Transactions

- `POST /api/accounts/{accountNumber}/deposit?amount={amount}` - Deposit funds
- `POST /api/accounts/{accountNumber}/withdraw?amount={amount}` - Withdraw funds
- `POST /api/accounts/transfer` - Transfer funds between accounts

### Transaction History

- `GET /api/transactions` - Get all transactions
- `GET /api/transactions/account/{accountNumber}` - Get transactions for an account

## Getting Started

1. Clone the repository
2. Navigate to the project directory
3. Build the project: `mvn clean install`
4. Run the application: `mvn spring-boot:run`
5. Access the application at `http://localhost:8080`

## Testing

Run unit tests with: `mvn test`

## H2 Database Console

Access the H2 database console at `http://localhost:8080/h2-console` during development.

## Sample Requests

### Create Account
```json
POST /api/accounts
{
  "accountHolderName": "John Doe",
  "initialDeposit": 1000.00,
  "accountType": "SAVINGS"
}
```

### Deposit
```
POST /api/accounts/ACC123456789/deposit?amount=500.00
```

### Withdraw
```
POST /api/accounts/ACC123456789/withdraw?amount=200.00
```

### Transfer
```json
POST /api/accounts/transfer
{
  "fromAccountNumber": "ACC123456789",
  "toAccountNumber": "ACC987654321",
  "amount": 300.00
}
```

## Database Schema

The application uses two main tables:

1. **accounts** - Stores account information
2. **transactions** - Records all financial transactions

Tables are automatically created by Hibernate based on the entity definitions.

## License

This project is for educational purposes only.