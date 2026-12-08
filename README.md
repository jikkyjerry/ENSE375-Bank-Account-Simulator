# ENSE375-Bank-Account-Simulator
ENSE 375 Software Testing and Validation Project -- Bank Account Simulator

Watch our Presentation on Youtube: https://www.youtube.com/watch?v=frGt_QL2tBU

#### Run Instructions

The Bank Account Simulator is a Java-based console application developed using Java 21 and Apache Maven.

**Prerequisites**

- Java Development Kit (JDK) 21.
- Apache Maven.
- Access to the project GitHub repository.
- A terminal or the configured VS Code Dev Container.

**1. Compile the Application**

Open a terminal in the project root directory containing the `pom.xml` file and execute:

```bash
mvn clean compile
```

A successful compilation displays `BUILD SUCCESS`.

**2. Run the Application**

Execute the following command:

```bash
java -cp target/classes ca.uregina.ense375.bank.App
```

The application displays the Bank Account Simulator menu with the following options:

1. Login
2. Create Account
3. View Balance
4. Deposit
5. Withdraw
6. Transfer
7. Transaction History
8. Logout

**3. Login Credentials**

The application provides a predefined demonstration account for testing purposes.

- Username: `demo`
- Password: `Password123!`

Select option 1 and enter the demonstration credentials to access the banking functionality.

**4. Execute Automated Tests**

To execute the automated JUnit 5 tests, run:

```bash
mvn test
```

During the verification performed on December 3, 2026, the following results were obtained:

| Metric | Result |
|---|---:|
| Tests executed | 146 |
| Tests passed | 146 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Pass rate | 100% |

Detailed testing procedures and results are documented in [TESTING.md](TESTING.md).

**5. Stop the Application**

Press `Ctrl + C` in the terminal to terminate the application.
