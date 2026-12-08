# Ense-375 Software Testing and Validation 

## Bank Account Simulator

### Team Members
- Robert Calinescu
- Ethan Behl
- Jeremiah Onunkwo

## 2.    Design Problem
### 2.1 Problem Definition:  Bank Account Simulator
           
Bank account users need a safe and reliable way to perform basic financial transactions like depositing funds, withdrawing funds, transferring money between accounts, and checking account balances. These operations must be processed accurately because invalid transactions, incorrect balance calculations, or improper handling of insufficient funds can result in inaccurate account information.

The proposed solution  is to develop a simple Bank Account Simulator that provides a controlled environment for performing and testing basic banking operations. The application will process valid transactions while appropriately rejecting invalid transactions that could place an account in an invalid state. The system will provide consistent and predictable behaviour for deposits, withdrawals, transfers, and balance inquiries while maintaining accurate account balances

### 2.2 Design Requirements

#### 2.2.1 Functions
The Bank Account Simulator will provide the following functions:

- Create a bank account with an initial balance.
- Deposit funds into an account.
- Withdraw funds from an account.
- Transfer funds from one account to another.
- Display the current balance of an account.
- Validate transaction inputs before processing them.
- Reject invalid transactions, such as transactions with invalid amounts or insufficient funds.
- Update account balances after successful transactions.
- Record completed transactions for later viewing.
- Display appropriate confirmation or error messages based on the result of a transaction.

#### 2.2.2 Objectives
The objective of the Bank Account Simulator is to have the majority of the features expected in a regular banking app, scaled down to an appropriate scope for the class and testing goals. The objectives are:
- To provide users with a personal bank account simulation. 
- To provide users with transactional capabilities with their simulated bank account, including but not limited to deposits, withdrawals, and transfers.
- To validate the above transactions before confirmation.
- To provide sub-accounts that the user can create within their overall simulated account.
- To provide a transaction history for users to review and confirm transactions.
- To provide account sign-in and value validation through the implementation of MVC architecture.
- To provide transaction capabilities between multiple user-created accounts.
- To orient the simulator in a way to demonstrate various testing methods as needed.

### 2.2.3 Constraints

The Bank Account Simulator will operate under the following design constraints:

1. **Reliability:** The system shall prevent a withdrawal or transfer from
   being completed when the requested amount exceeds the available balance.

2. **Data Integrity:** A rejected transaction shall not modify the balance
   of any affected account.

3. **Security and Access:** The application shall require users to log in using valid credentials before accessing their simulated bank accounts or performing transactions. Authentication shall be handled within the application without relying on external authentication services.

4. **Economic:** The application shall be developed using freely available
   development and testing tools and shall not require paid third-party
   services to operate.

5. **Sustainability:** The application shall operate entirely as a software
   simulation and shall not require dedicated physical banking hardware.

6. **Ethics:** The application shall use simulated account and transaction
   data and shall not require users to provide real banking credentials or
   real financial account information.

7. **MVC Architecture:** The application shall follow the Model-View-Controller
   (MVC) architecture as required by the project specification.

8. **Testing:** Automated unit tests shall be implemented using JUnit where
   applicable.

## 3. Solution 
Two possible designs were considered for the Bank Account Simulator so far. Both designs use the required Model View Controller architecture but they differ in how application responsibilities are separated. The designs were evaluated according to testability, separation of concerns, reliability and maintainability, and ability to support the required testing techniques. These techniques include path testing, data-flow testing, integration testing, boundary-value analysis, equivalence-class testing, decision-table testing, state-transition testing, and use-case testing. 
### 3.1 Solution 1: Basic MVC Design
#### 3.1.1 Design Description
The first solution uses a basic MVC architecture. 
The View provides a simple interface through which the user can:
- log in
- create or select accounts
- view account balances
- deposit/withdraw/transfer funds
- view transaction history.

The Controller receives user requests from the View and contains the majority of the application’s processing and validation logic. The responsibilities include:
- validates transaction values
- verifies available balances
- processes deposits, withdrawals, and transfers
- performs login validation
- determines whether an operation should be accepted or rejected.
- Coordinating account updates and transaction history

The Model stores application data including: users, accounts, balances, sub-accounts, and transaction history. Successful operations performed through the Controller update the corresponding Model data. 

#### 3.1.2 Testing Advantages
Solution 1 provides useful opportunities for testing. Because the application follows MVC, Model and Controller logic can be tested separately of the user interface. Deposit, withdrawal, and transfer amounts provide good inputs for boundary-value analysis and equivalence-class testing. Transaction processing also contains conditional branches that make it possible to perform path testing and decision table testing. 

#### 3.1.3 Weaknesses: 
The main weakness of Solution 1 is that too much responsibility is concentrated in the Controller. The Controller is responsible for authentication, transaction validation, transaction processing, balance checking, account management, and transaction history management. This makes unit testing less isolated because everything is mixed together. Validation rules are also harder to test independently because they are not separated into their own component. Integration testing becomes less clearly divided because many application responsibilities depend on the same Controller. Another limitation is that although transaction history is stored, transactions are not represented as strongly separated objects or states. It becomes more difficult to examine and test the lifecycle of a transaction. State transition testing is also limited as this design doesn’t have enough account states to test. 


### 3.2 Solution 2: Improved MVC Design

#### 3.2.1 Design Description

Solution 2 improves the first design by separating transaction processing, validation, authentication, and account management into smaller, more focused functions and classes. This makes the Bank Account Simulator easier to maintain, test, and debug.

Instead of having one Controller handle most of the application logic, the Controller coordinates requests between the View and specialized Model components. These components handle user registration and login, account and sub-account management, deposits, withdrawals, transfers, and transaction history.

Additionally, the design introduces clearer account states, such as Active and Deactivated, to support state-transition testing. This modular approach improves the separation of responsibilities while maintaining the MVC architecture.

#### 3.2.2 Testing Advantages

Solution 2 offers the following testing advantages:

1. **Unit Testing:** Smaller, independent functions make it easier to test individual operations such as deposits, withdrawals, transfers, and authentication.

2. **Boundary-Value and Equivalence-Class Testing:** Transaction amounts, account balances, and password requirements provide clear valid and invalid test cases.

3. **Decision-Table Testing:** Different combinations of conditions, such as available balance, transaction amount, and account status, can be tested systematically.

4. **State-Transition Testing:** Clearly defined account states allow testing of valid and invalid operations under different account conditions.

5. **Integration Testing:** Separate components allow the team to verify how the Controller, account management, and transaction processing work together.

6. **Path and Data-Flow Testing:** Smaller functions make it easier to examine execution paths and track how transaction data moves through the application.

Overall, the modular design makes defects easier to identify and allows more focused and organized testing.

#### 3.2.3 Weaknesses

Despite these improvements, Solution 2 still has some limitations:

1. **Increased Complexity:** More components and classes require additional planning and development effort.

2. **Integration Challenges:** Separate components must communicate correctly, requiring additional integration testing.

3. **Development Time:** Implementing and testing multiple components may take longer than the simpler design.

4. **State Management:** Additional account states require clearly defined rules to prevent inconsistent behaviour.

5. **Transaction Consistency:** Transfers must update both affected accounts correctly to prevent inaccurate balances if an operation fails.

Although Solution 2 improves testability and maintainability, further refinement and testing will be necessary before selecting and implementing the final solution.

### 3.3 Final Solution - All of Us

The final solution is a Java-based Bank Account Simulator that follows the Model-View-Controller (MVC) architectural pattern with an additional service layer. The application supports user authentication, bank account creation, deposits, withdrawals, transfers, balance inquiries, and transaction history retrieval.

The final solution was selected because it provides improved testability, modularity, maintainability, and reliability compared to the previously proposed solutions. Each component has a clearly defined responsibility, reducing dependencies between classes and allowing individual components to be tested independently.

One of the main improvements is the separation of transaction validation from transaction execution. The `TransactionValidator` determines whether a requested transaction is valid without modifying account balances or transaction history. The `TransactionService` executes the transaction only after successful validation. This separation simplifies the identification of test requirements and allows both valid and invalid transaction scenarios to be tested independently.

Account ownership is maintained through the `User` class rather than storing ownership information in multiple components. This reduces coupling and simplifies account creation, retrieval, and unit testing. Authentication and account retrieval are coordinated through the Controller to restrict banking operations to the authenticated user's accounts.

The application also uses `BigDecimal` for monetary calculations to avoid floating-point precision errors. Additional validation within the `BankAccount` class protects account balances from invalid modifications.

From a software testing perspective, the final solution provides the following advantages:

| Design characteristic | Testing advantage |
|---|---|
| Separation of responsibilities | Individual components can be tested independently. |
| Separate transaction validator | Simplifies specification-based and structural testing. |
| Separate transaction service | Allows verification of balance changes and transaction history. |
| Reduced coupling | Reduces the number of dependencies required during testing. |
| Explicit transaction results | Provides clearly defined expected outputs for assertions. |
| Authentication state management | Supports state transition testing. |
| Modular service layer | Supports integration testing between components. |
| Automated JUnit tests | Supports repeatable testing and regression testing. |

The final solution was therefore selected because it satisfies the functional requirements while providing a modular architecture suitable for the application of the software testing techniques required by the project.
#### 3.3.1 Components

The Bank Account Simulator follows the Model–View–Controller (MVC) architectural pattern with an additional service layer. The application consists of 12 Java source files with defined responsibilities to improve modularity, maintainability, and testability.

| Component | Layer | Responsibility | Testing Method |
|---|---|---|---|
| `App.java` | Application | Initializes application components and starts the simulator. | Automated application tests and manual execution. |
| `BankView.java` | View | Displays menus, collects user input, and presents results and error messages. | Manual use case and integration testing. |
| `BankController.java` | Controller | Coordinates user requests and interactions between the View and service layer. | Manual integration and use case testing. |
| `BankAccount.java` | Model | Represents bank accounts, balances, and transaction history. | Unit and integration testing. |
| `User.java` | Model | Represents user information used for authentication. | Indirect testing through application and authentication workflows. |
| `Transaction.java` | Model | Represents individual banking transactions. | Unit and integration testing. |
| `TransactionResult.java` | Model | Represents the outcome of a transaction operation. | Indirect unit testing through transaction validation. |
| `TransactionType.java` | Model | Defines the supported transaction types. | Indirect testing through transaction processing. |
| `AccountService.java` | Service | Handles account creation, retrieval, and management. | Unit and integration testing. |
| `AuthenticationService.java` | Service | Handles credential validation and authentication. | Unit testing. |
| `TransactionService.java` | Service | Processes deposits, withdrawals, and transfers. | Unit and integration testing. |
| `TransactionValidator.java` | Service | Validates transaction requests before execution. | Unit and integration testing. |

**Component Interaction**

The App initializes the application components and starts the BankController. The BankView collects user input and displays application results, while the BankController coordinates authentication, account management, and transaction processing through the service layer.

The TransactionService uses the TransactionValidator to validate transaction requests before execution. The model components represent the users, accounts, transactions, transaction types, and transaction results.

Separating these responsibilities allows individual components to be tested independently and supports integration testing to verify that components interact correctly. This architecture also simplifies debugging, regression testing, and future maintenance.

Further details regarding the testing procedures and results are provided in `TESTING.md`.

**Final System Architecture**

```mermaid
flowchart TD
    U[User - Console]
    APP[App.java]
    V[BankView.java]
    C[BankController.java]

    subgraph Services[Service Layer]
        AS[AuthenticationService.java]
        ACS[AccountService.java]
        TS[TransactionService.java]
        TV[TransactionValidator.java]
    end

    subgraph Models[Model Layer]
        UM[User.java]
        BA[BankAccount.java]
        T[Transaction.java]
        TT[TransactionType.java]
        TR[TransactionResult.java]
    end

    APP -->|Starts| C
    U <--> V
    V <-->|Input and output| C

    C --> AS
    C --> ACS
    C --> TS

    TS --> TV

    AS --> UM
    ACS --> UM
    ACS --> BA

    TS --> BA
    TS --> T
    TS --> TT
    TS --> TR

    TV --> BA
    TV --> TR

    C --> UM
    C --> BA
    C --> T
    C --> TR
```

*Fig. 3. Final architecture of the Bank Account Simulator.*

The block diagram illustrates the interaction between the application, View, Controller, service layer, and model components. This separation of responsibilities supports independent component testing and integration testing of the application workflows.


#### 3.3.2 Environmental, Societal, Safety and Economic Consideration - Ethan
##### Environmental:
The Bank Account Simulator does not make use of any servers, heavy computation, or external databases. Tests are created for efficiency and executed as such, reducing resources requied while operating the Banking Simulator. There is very little environmental considerations in relation to this program.
##### Societal:
The Bank Account Simulator represents a simple version of a true banking system, oriented around class content. Its simple and easy to use, not requiring users to have heavy technical experience. Validation was implemented throughout the Banking Simulator to prevent unwanted transations and authentication.
##### Safety:
Despite this program being related to bank accounts, it is a simulator and therefor does not have safety concerns that would be tied to real-world financials. However, reliability was kept in mind when developing and implementing validation. We made use of imports such as BigDecimal to ensure values were consistent accross all functionality. To ensure reliability, we implemented over 100 test cases to snuff out faults and ensure the program continues to function as intended. It should be noted that this does not necessaryily guarentee a faultless Bank Account Simulator.
##### Economic:
The development of Bank Account Similator was performed with free software development and testing tools, including Jave, JUnit 5, GitHub, VisualStudio, and Maven, as used in the class/lab. This software allowed complete avoidance of paid software. The implementation of automated testing reduced fault identification and code verification time, ensuring efficient use of resources. We also impelmented a "modular" design, allowing segmented testing of various components of the application and their associated modification.

#### 3.3.3 Test Cases and Results

The Bank Account Simulator was tested using automated JUnit 5 test suites executed through Maven. Test cases were designed to verify both the expected functionality of individual components and the interactions between components.

Test-driven development was applied during the development of selected components. Test cases were written before implementing the corresponding functionality, executed to identify failures, and executed again after implementation to verify that the expected behaviour was achieved. Additional developer and regression tests were used to verify existing functionality.

The test suites covered the following components:

| Component             | Testing focus                                                                                  |
| --------------------- | ---------------------------------------------------------------------------------------------- |
| Transaction           | Transaction information and readable transaction descriptions                                  |
| BankAccount           | Account creation, balance modification, monetary precision, and transaction history            |
| TransactionValidator  | Valid and invalid transaction requests                                                         |
| TransactionService    | Transaction execution, balance changes, transaction records, and preservation of account state |
| AuthenticationService | Credential validation, authentication states, and session management                           |
| AccountService        | Account creation, account retrieval, duplicate account numbers, and account ownership          |

The following formal software testing techniques were selected to evaluate the application:

| Testing technique         | Application                                                             |
| ------------------------- | ----------------------------------------------------------------------- |
| Boundary Value Analysis   | Withdrawal amount boundaries                                            |
| Equivalence Class Testing | Valid and invalid withdrawal input classes                              |
| Decision Table Testing    | Conditions governing fund transfers                                     |
| State Transition Testing  | User authentication and session states                                  |
| Use Case Testing          | Banking operations from the user's perspective                          |
| Path Testing              | Control-flow paths within withdrawal validation                         |
| Data-flow Testing         | Definitions and uses of variables within withdrawal validation          |
| Integration Testing       | Interactions between banking components                                 |
| Regression Testing        | Verification of existing functionality following implementation changes |

The automated test suites were executed using the following Maven command:

`mvn clean test`

Individual test suites were also executed during development to isolate and verify specific components.

Following implementation and integration of the application into the main branch, the automated test suite produced the following results:

| Metric                         | Result |
| ------------------------------ | -----: |
| Total automated tests executed |    146 |
| Passed                         |    146 |
| Failed                         |      0 |
| Pass rate                      |   100% |

<img width="554" height="142" alt="image" src="https://github.com/user-attachments/assets/93fa2c21-14db-4354-bf8a-e8d4ddc78e83" />

These results demonstrate that the application successfully satisfies the scenarios covered by the executed automated test suite. However, passing all designed test cases does not guarantee the absence of undiscovered defects.

Detailed test requirements, individual test cases, control-flow graphs, data-flow analysis, coverage criteria, and results for the selected testing techniques are documented separately in [TESTING.md](TESTING.md).

#### 3.3.4 Limitation - Robert

Although the Bank Account Simulator satisfies the intended functional requirements, the final solution has several limitations due to the scope of the project.

- **In-memory data storage:** User accounts, balances, and transaction histories are stored in memory. All runtime changes are lost when the application terminates.

- **Console-based interface:** The application uses a command-line interface rather than a graphical user interface or web-based interface.

- **Basic authentication:** Authentication relies on predefined users and basic credential verification. Advanced security mechanisms such as password hashing, multi-factor authentication, and account lockout are not implemented.

- **Sequential transaction processing:** The application is designed for sequential banking operations and does not support concurrent transactions or simultaneous user sessions.

- **Limited transaction recovery:** Invalid transactions are rejected before account modification. However, the application does not implement database-backed rollback or recovery mechanisms for unexpected execution failures.

- **Restricted banking functionality:** The application supports basic banking operations but does not implement additional features such as interest calculations, loans, overdrafts, or external bank transfers.

- **Testing limitations:** The designed test suites cover selected functional requirements, input conditions, execution paths, and component interactions. Successful execution of all test cases does not guarantee that every possible input combination or software defect has been identified.

These limitations are acceptable for the intended educational scope of the simulator. Future improvements could include persistent data storage, enhanced authentication, graphical user interaction, concurrent transaction processing, and additional security and performance testing.

### 4 Team Work

The team collaborated throughout the project using Discord for communication, meetings, task allocation, and progress reviews. GitHub was used for version control, collaborative development, documentation, and code integration. Responsibilities were distributed among the three team members: Jeremiah, Robert, and Ethan.

#### 4.1 Meeting 1

**Time:** September 13, 2026, 2:12 PM to 2:24 PM\
**Duration:** 12 minutes\
**Platform:** Discord\
**Agenda:** Project selection, problem definition, and distribution of project tasks.

| Team Member | Previous Task | Completion State | Next Task |
|---|---|---|---|
| Jeremiah | N/A | N/A | Repository setup and constraints (Section 2.2.3) |
| Robert | N/A | N/A | Functional requirements (Section 2.2.1) |
| Ethan | N/A | N/A | Design objectives (Section 2.2.2) |

**Discussion and outcomes:**

- Selected the Bank Account Simulator as the project topic.
- Discussed project feasibility and suitability for software testing.
- Created a shared document for the problem definition.
- Coordinated the preparation of the first project deliverable.

**Follow-up activities:**

- Jeremiah created the GitHub repository and coordinated collaborator access.
- The team clarified that an ATM-style interface was sufficient because the primary focus was software testing.
- The problem definition was updated, and the repository link and commit hash were communicated to the instructor.

#### 4.2 Meeting 2

**Time:** October 8, 2026, 6:59 PM to approximately 8:59 PM\
**Duration:** Approximately 2 hours\
**Platform:** Discord\
**Agenda:** Review of design requirements and evaluation of alternative solutions.

| Team Member | Previous Task | Completion State | Next Task |
|---|---|---|---|
| Jeremiah | Repository setup and constraints | Completed | Solution 2 documentation |
| Robert | Functional requirements | Reviewed | Contribute to solution design |
| Ethan | Design objectives | Reviewed | Contribute to solution design |

**Discussion and outcomes:**

- Discussed alternative solutions for the Bank Account Simulator.
- Evaluated the functionality, testability, and limitations of the proposed designs.
- Discussed separating the application into View, Controller, authentication, account management, and transaction components.
- Developed a preliminary architectural diagram.
- Coordinated the completion of Sections 3.1 and 3.2.

**Follow-up activities:**

- Completed the proposed solution documentation.
- Jeremiah committed Section 3.2 and communicated the report link to the instructor.

#### 4.3 Meeting 3

**Time:** November 11, 2026, 7:14 PM to approximately 8:14 PM\
**Duration:** Approximately 1 hour\
**Platform:** Discord\
**Agenda:** Implementation planning, distribution of development responsibilities, and establishment of project deadlines.

| Team Member | Previous Task | Completion State | Next Task |
|---|---|---|---|
| Jeremiah | Solution 2 documentation | Completed | BankView, BankController, use case testing, and integration testing |
| Robert | Solution design | Reviewed | Assigned component development, boundary value analysis, equivalence class, path, and data flow testing |
| Ethan | Solution design | Reviewed | Assigned component development, decision table testing, and state transition testing |

**Discussion and outcomes:**

- Distributed development and testing responsibilities among the team members.
- Coordinated the use of individual GitHub branches.
- Shared repository cloning instructions.
- Planned component testing, code integration, and completion of the remaining deliverables.

**Planned milestones:**

| Date | Milestone |
|---|---|
| November 11–27, 2026 | Implementation and completion of individual development branches |
| November 27, 2026 | Planned follow-up meeting and progress review |
| December 2, 2026 | Target completion of Section 3.3 and TESTING.md |
| December 7, 2026 | Target completion of REPORT.md and video presentation |

The team continued communicating through Discord during development to provide progress updates, coordinate testing, and adjust internal deadlines when necessary.

#### 4.4 Meeting 4

**Time:** December 2, 2026, 7:15 PM to 7:37 PM\
**Duration:** 22 minutes\
**Platform:** Discord\
**Agenda:** Review of implementation progress, component integration, testing, and final project deliverables.

| Team Member | Previous Task | Completion State | Next Task |
|---|---|---|---|
| Jeremiah | BankView, BankController, use case testing, and integration testing | In progress | Complete testing documentation, component descriptions, and teamwork section |
| Robert | Component implementation and assigned testing activities | Integration progress reported | Finalize assigned testing and documentation |
| Ethan | Component implementation and assigned testing activities | Additional unit tests completed | Finalize assigned testing, test summary, and report sections |

**Discussion and outcomes:**

- Reviewed the progress of individual development branches.
- Discussed component integration and implementation differences.
- Reviewed automated testing progress and additional unit tests.
- Reviewed the instructor's requirements for Section 3.3.
- Coordinated the completion of the final solution documentation and remaining project deliverables.

**Follow-up activities:**

- Complete the remaining component integration and testing activities.
- Finalize TESTING.md and REPORT.md.
- Prepare the final project presentation and video recording.

### 5 Gantt Chart

The following Gantt chart illustrates the development timeline of the Bank Account Simulator project, including requirements analysis, solution design, implementation, testing, integration, documentation, and presentation preparation.

The timeline was reconstructed using team meeting records, project milestones, and GitHub commit history.

```mermaid
gantt
    title Bank Account Simulator - Project Timeline
    dateFormat YYYY-MM-DD
    axisFormat %b %d

    section Planning and Design
    Project initialization       :done, 2026-09-17, 1d
    Requirements analysis        :done, 2026-09-17, 2026-09-24
    Solution design              :done, 2026-10-08, 1d

    section Implementation
    Development planning         :done, 2026-11-11, 1d
    Individual development       :done, 2026-11-12, 2026-12-03
    Component integration        :done, 2026-12-01, 2026-12-03

    section Testing
    Unit testing                 :done, 2026-11-12, 2026-12-03
    Use case and integration testing :done, 2026-12-03, 1d
    Testing documentation        :done, 2026-12-03, 2026-12-04
    Final automated verification :done, 2026-12-06, 1d

        section Final Deliverables
    Report finalization      :done, 2026-12-03, 2026-12-07
    Presentation recording   :done, 2026-12-06, 2026-12-07
    Jeremiah's recording     :done, 2026-12-07, 1d
    Final video compilation  :done, 2026-12-07, 1d
    Final submission target  :milestone, 2026-12-07, 0d
```

*Fig. 4. Project development and testing timeline.*

The original implementation deadline was November 27, 2026, while the target completion date for Section 3.3 and TESTING.md was December 2, 2026. Implementation, integration, and testing activities continued into early December.

The team used individual GitHub branches, pull requests, Discord meetings, and automated testing to coordinate development and monitor project progress.

The final automated verification resulted in 146 successful tests, with no failures, errors, or skipped tests.
### 6 Conclusion

The Bank Account Simulator was developed to demonstrate the application of software engineering, testing, and validation principles to a simulated banking system. The application supports user authentication, account management, deposits, withdrawals, transfers, and transaction history.

The final solution uses the Model–View–Controller (MVC) architectural pattern with an additional service layer. This separation of responsibilities improves modularity, maintainability, and testability by allowing individual components to be tested independently and collectively.

The team applied automated unit testing, integration testing, and manual use case testing to evaluate the functionality and reliability of the application. The testing activities verified successful banking operations, invalid input handling, insufficient funds validation, and the preservation of account balances when transactions were rejected.

The project also demonstrated the importance of teamwork, version control, collaborative development, and systematic testing throughout the software development lifecycle.

Although the application has limitations, including the absence of persistent database storage and production-level security, it provides a functional prototype for demonstrating software testing and validation techniques. Future improvements could include persistent data storage, enhanced authentication, and a graphical user interface.

### References
### Appendix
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
