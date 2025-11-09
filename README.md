# Bank Wallet API

This project is a Spring Boot application designed to manage basic user accounts, balances, and deposits, including functionality to fetch real-time exchange rates for currency conversion.

#### Requirements

- User entity that represents a user account in the system. Each user should have basic
fields like id, name or username, etc.
- Wallet entity that represents the user’s money balance in EUR. Each user must have
exactly one wallet created when the user is created.
- Implement an endpoint to create a user and automatically create a wallet with initial balance 0 EUR.
- Implement an endpoint to deposit money into the user’s wallet in EUR.
- Implement an endpoint to withdraw money from the user’s wallet in EUR.
- Implement an endpoint to transfer money from one user’s wallet to another user’s wallet in EUR.
- Add a simple security layer.
- Integrate a currency rates API so deposits can be made in different currencies but stored as EUR.

#### Installation and Run

##### 1. Clone the Repository
`git clone <REPOSITORY_URL>`
`cd bank-wallet-api`

##### 2. Run the project
`mvn springboot:run`


#### API Access and Testing 

###### Swagger UI
<http://localhost:8080/swagger-ui/index.html>

###### Authentication Credentials
username: *admin*
password: *admin*







