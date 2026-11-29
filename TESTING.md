# Testing Plan

## 1. Test Environment
Java 25
Maven
JUnit 5

## 2. Unit Testing / TDD
- classes under test
- TDD process
- test naming convention - Osherove test naming convention [UnitOfWork_State_UnderTest_ExpectedBehavior]

## 3. Boundary Value Analysis - Robert
- function
- boundaries
- test requirements
- test cases
- results

## 4. Equivalence Class Testing - Robert
- partitions/classes
- representatives
- expected outputs
- results

## 5. Decision Table Testing - Ethan
- transferring funds example
- conditions
    - amount > 0
    - source != destination
    - source has enough balance to send the money
- actions
    - transfer processing
    - reject amount
    - reject because of insufficient funds
- decision table
- derived tests
- results

## 6. State Transition Testing - Ethan
- diagram
- transitions
- test requirements
- test cases
- results

## 7. Use Case Testing - Jeremiah

### 7.1 Objective

The objective of use case testing is to verify that the Bank
Account Simulator satisfies its functional requirements from
the user's perspective.

Testing includes successful user interactions, alternative
flows, invalid inputs, and unsuccessful operations.

### 7.2 Identified Use Cases

| Use Case ID | Use Case | Description |
|---|---|---|
| UC01 | Login | Authenticate a registered user. |
| UC02 | Create Account | Create a new bank account. |
| UC03 | View Balance | Display the current account balance. |
| UC04 | Deposit | Add funds to a bank account. |
| UC05 | Withdraw | Remove funds from a bank account. |
| UC06 | Transfer | Transfer funds between accounts. |
| UC07 | Transaction History | Display previous transactions. |
| UC08 | Logout | End the authenticated user session. |

### 7.3 Derived Test Cases

| Test ID | Use Case | Test Scenario | Expected Result | Status |
|---|---|---|---|---|
| UCT01 | UC01 | Login with valid credentials | Login successful | Pending |
| UCT02 | UC01 | Login with invalid password | Login rejected | Pending |
| UCT03 | UC01 | Login with unknown username | Login rejected | Pending |
| UCT04 | UC01 | Login with empty credentials | Login rejected | Pending |
| UCT05 | UC02 | Create account with valid details | Account created successfully | Pending |
| UCT06 | UC02 | Create account with invalid details | Account creation rejected | Pending |
| UCT07 | UC03 | View balance of an authorized account | Correct balance displayed | Pending |
| UCT08 | UC03 | View balance without authentication | Access denied | Pending |
| UCT09 | UC04 | Deposit $50 into an account with $100 | Balance becomes $150 | Pending |
| UCT10 | UC04 | Deposit zero | Deposit rejected; balance unchanged | Pending |
| UCT11 | UC04 | Deposit a negative amount | Deposit rejected; balance unchanged | Pending |
| UCT12 | UC05 | Withdraw $50 from an account with $100 | Balance becomes $50 | Pending |
| UCT13 | UC05 | Withdraw $100 from an account with $100 | Balance becomes $0 | Pending |
| UCT14 | UC05 | Withdraw $150 from an account with $100 | Withdrawal rejected; balance unchanged | Pending |
| UCT15 | UC05 | Withdraw a negative amount | Withdrawal rejected; balance unchanged | Pending |
| UCT16 | UC06 | Transfer $50 from account A ($100) to account B ($20) | A becomes $50; B becomes $70 | Pending |
| UCT17 | UC06 | Transfer with insufficient funds | Transfer rejected; both balances unchanged | Pending |
| UCT18 | UC06 | Transfer to the same account | Transfer rejected; balance unchanged | Pending |
| UCT19 | UC06 | Transfer a negative amount | Transfer rejected; both balances unchanged | Pending |
| UCT20 | UC06 | Transfer to a nonexistent account | Transfer rejected; source balance unchanged | Pending |
| UCT21 | UC07 | View history after successful transactions | Correct transaction records displayed | Pending |
| UCT22 | UC07 | View history with no transactions | Empty transaction history displayed | Pending |
| UCT23 | UC08 | Logout from an authenticated session | User session terminated | Pending |
| UCT24 | UC08 | Attempt a protected operation after logout | Access denied | Pending |

### 7.4 Test Execution Preconditions

- Required account and authentication services are available.
- BankView and BankController are integrated with the services.
- Test accounts and credentials are available.
- Each test starts with a known account and session state.
- Test data is reset between independent test cases.

### 7.5 Results

| Metric | Count |
|---|---:|
| Planned test cases | 24 |
| Executed | 0 |
| Passed | 0 |
| Failed | 0 |
| Pending | 24 |

Actual results will be recorded after implementation and
execution of the use case tests.

The proposed test scenarios will be reviewed against the
final agreed functional requirements before execution.


## 8. Path Testing - Robert
- chosen method
- source/CFG
- coverage criterion
- test requirements/test paths
- JUnit mapping
- results

## 9. Data Flow Testing - Robert
- same chosen function
- defs/uses
- DU pairs / DU paths
- coverage
- results

## 10. Integration Testing - Jeremiah
- selected units
- integration cases
- results

## 12. Test Summary - Ethan
Total tests
Passed
Failed
Known limitations