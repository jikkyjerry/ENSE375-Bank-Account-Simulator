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

Use case testing was performed manually through the command-line interface to verify that the Bank Account Simulator correctly handles normal user operations and invalid transactions.

### 7.2 Test Cases and Results

| Test ID | Use Case | Test Input | Expected Result | Actual Result | Status |
|---|---|---|---|---|---|
| UC2-01 | Create account | Account 1002, $100.00 | Account created successfully | As expected | PASS |
| UC2-02 | Duplicate account | Account 1001 | Account creation rejected | As expected | PASS |
| UC3-01 | Deposit | $200.00 into 1001 | Balance increases to $700.00 | $700.00 | PASS |
| UC4-01 | Withdraw | $150.00 from 1001 | Balance decreases to $550.00 | $550.00 | PASS |
| UC4-02 | Insufficient funds | Withdraw $600.00 | Rejected; balance remains $550.00 | As expected | PASS |
| UC5-01 | Transfer | $200.00 from 1001 to 1002 | Balances become $350.00 and $300.00 | As expected | PASS |
| UC5-02 | Invalid transfer | Transfer $400.00 from 1001 | Rejected; both balances unchanged | As expected | PASS |
| UC6-01 | Transaction history | Account 1001 | Displays deposit, withdrawal and transfer | As expected | PASS |
| UC6-02 | Transaction history | Account 1002 | Displays incoming transfer | As expected | PASS |
| UC7-01 | Negative deposit | -$50.00 | Invalid amount; balance unchanged | As expected | PASS |
| UC7-02 | Non-numeric deposit | abc | Invalid amount; balance unchanged | As expected | PASS |
| UC7-03 | Zero deposit | $0.00 | Invalid amount; balance unchanged | As expected | PASS |
| UC7-04 | Small positive deposit | $0.01 | Balance increases to $350.01 | $350.01 | PASS |
| UC7-05 | Small negative deposit | -$0.01 | Invalid amount; balance remains $350.01 | As expected | PASS |

### 7.3 Results

All 14 documented manual test cases passed. The application correctly processed valid transactions, rejected invalid inputs, maintained consistent account balances and displayed the expected transaction history.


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

### 10.1 Objective

Integration testing was performed to verify that the application components work together correctly when processing banking operations and maintaining consistent account balances.

### 10.2 Selected Units

- BankView
- BankController
- AccountService
- TransactionService
- TransactionValidator
- BankAccount
- Transaction

### 10.3 Integration Test Cases and Results

| Test ID | Test Scenario | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| IT1 | Deposit $200.00 into account 1001 | Balance increases from $500.00 to $700.00 | $700.00 | PASS |
| IT2 | Withdraw $150.00 from account 1001 | Balance decreases to $550.00 and withdrawal appears in history | As expected | PASS |
| IT3 | Withdraw $600.00 with a balance of $550.00 | Transaction rejected; balance and history remain unchanged | As expected | PASS |
| IT4 | Transfer $200.00 from account 1001 to account 1002 | Source balance becomes $350.00 and destination balance becomes $300.00 | As expected | PASS |
| IT5 | Transfer $400.00 from account 1001 with a balance of $350.00 | Transaction rejected; both account balances remain unchanged | As expected | PASS |

### 10.4 Results

All five documented manual integration test cases passed. The application correctly coordinated user input, transaction processing, account balance updates, validation and transaction history.

Successful transactions updated the relevant accounts correctly, while rejected transactions preserved the existing account balances.

## 12. Test Summary - Ethan
Total tests
Passed
Failed
Known limitations