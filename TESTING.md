# Testing Plan

## 1. Test Environment
Java 25
Maven
JUnit 5

## 2. Unit Testing / TDD
- classes under test
- TDD process
- test naming convention - Osherove test naming convention [UnitOfWork_State_UnderTest_ExpectedBehavior]

## 3. Boundary Value Analysis — Robert

### 3.1 Function Under Test

- Class: `TransactionValidator.java`
- Function: `validateWithdrawal(BankAccount account, BigDecimal amount)`
- Test suite: `TransactionValidatorTest.java`
- Testing technique: Robust Boundary Value Analysis

Boundary Value Analysis (BVA) is a specification-based testing technique that focuses on the extreme values of an input domain. The rationale behind BVA is that errors are more likely to occur near the boundaries of input variables.

Robust Boundary Value Analysis was selected because it includes values immediately below the minimum and immediately above the maximum, allowing both valid and invalid withdrawal amounts to be tested.

### 3.2 Input Domain and Boundaries

A withdrawal must satisfy the following requirements:

- The bank account must exist.
- The withdrawal amount must be positive.
- The withdrawal amount must not contain fractional cents.
- The withdrawal amount must not exceed the available account balance.

For this analysis, the account is initialized with a balance of $500.00. The withdrawal amount is the input variable under consideration, while the account and its initial balance remain fixed.

The valid withdrawal range is $0.01 to $500.00, inclusive, with a minimum monetary increment of $0.01.

| Boundary | Description | Value |
|---|---|---:|
| min− | Immediately below minimum | $0.00 |
| min | Minimum valid amount | $0.01 |
| min+ | Immediately above minimum | $0.02 |
| nom | Nominal amount | $250.00 |
| max− | Immediately below maximum | $499.99 |
| max | Maximum valid amount | $500.00 |
| max+ | Immediately above maximum | $500.01 |

Number of test cases = 7 

### 3.3 Test Requirements

| Requirement ID | Test requirement |
|---|---|
| BVA-01 | Verify that an amount immediately below the minimum is rejected. |
| BVA-02 | Verify that the minimum withdrawal amount is accepted. |
| BVA-03 | Verify that an amount immediately above the minimum is accepted. |
| BVA-04 | Verify that a nominal withdrawal amount is accepted. |
| BVA-05 | Verify that an amount immediately below the maximum is accepted. |
| BVA-06 | Verify that withdrawing the entire account balance is accepted. |
| BVA-07 | Verify that an amount immediately above the maximum is rejected. |

### 3.4 Test Cases and Results

All test cases use account number `0001` with an initial balance of $500.00.

| Test ID | Boundary | Withdrawal amount | Expected result | Actual result | Status |
|---|---|---:|---|---|---|
| BVA-01 | min− | $0.00 | INVALID_AMOUNT | INVALID_AMOUNT | PASS |
| BVA-02 | min | $0.01 | SUCCESS | SUCCESS | PASS |
| BVA-03 | min+ | $0.02 | SUCCESS | SUCCESS | PASS |
| BVA-04 | nom | $250.00 | SUCCESS | SUCCESS | PASS |
| BVA-05 | max− | $499.99 | SUCCESS | SUCCESS | PASS |
| BVA-06 | max | $500.00 | SUCCESS | SUCCESS | PASS |
| BVA-07 | max+ | $500.01 | INSUFFICIENT_FUNDS | INSUFFICIENT_FUNDS | PASS |

### 3.5 JUnit Test Mapping

| Test ID | JUnit test method |
|---|---|
| BVA-01 | `testWithdrawalBelowMinimum()` |
| BVA-02 | `testWithdrawalAtMinimum()` |
| BVA-03 | `testWithdrawalAboveMinimum()` |
| BVA-04 | `testWithdrawalNominalAmount()` |
| BVA-05 | `testWithdrawalBelowMaximum()` |
| BVA-06 | `testWithdrawalAtMaximum()` |
| BVA-07 | `testWithdrawalAboveMaximum()` |

The test cases were implemented in `TransactionValidatorTest.java` and executed using Maven and JUnit 5.

Execution command:

`mvn test -Dtest=TransactionValidatorTest`

### 3.6 Summary

| Metric | Result |
|---|---:|
| Boundary test requirements | 7 |
| Test cases executed | 7 |
| Test cases passed | 7 |
| Test cases failed | 0 |
| Boundary test requirements satisfied | 100% |

All seven Robust Boundary Value Analysis test cases passed successfully. The results confirm that the withdrawal validation function correctly handles the selected minimum and maximum boundary values, including amounts immediately outside the valid range.

This analysis is limited to withdrawal amounts for a fixed account balance. Additional input conditions, such as null values and fractional cents, are addressed through Equivalence Class Testing.

## 4. Equivalence Class Testing — Robert

### 4.1 Function Under Test

- Class: `TransactionValidator.java`
- Function: `validateWithdrawal(BankAccount account, BigDecimal amount)`
- Test suite: `TransactionValidatorTest.java`
- Testing technique: Weak Robust Equivalence Class Testing

Equivalence Class Testing (ECT) is a specification-based testing technique that partitions the input domain into equivalence classes. At least one representative value is selected from each class to verify the expected behaviour.

The partitions must satisfy two properties:

- Non-redundancy: Equivalence classes must not overlap.
- Completeness: The equivalence classes must collectively cover the input domain under consideration.

Weak Robust Equivalence Class Testing was selected because it considers both valid and invalid input classes while following the single fault assumption.

### 4.2 Input Domain Partitioning

The function receives two inputs:

- `account`: The bank account from which money is being withdrawn.
- `amount`: The requested withdrawal amount.

For the amount partitions, a valid bank account with a balance of $500.00 is used.

#### Account equivalence classes

| Class ID | Equivalence class | Validity | Representative |
|---|---|---|---|
| A1 | Existing bank account | Valid | Account 0001 |
| A2 | Null bank account | Invalid | `null` |

#### Withdrawal amount equivalence classes

| Class ID | Equivalence class | Validity | Representative |
|---|---|---|---|
| W1 | Non-null amount less than zero | Invalid | -$50.00 |
| W2 | Amount equal to zero | Invalid | $0.00 |
| W3 | Positive amount without fractional cents, not exceeding the balance | Valid | $100.00 |
| W4 | Positive amount without fractional cents, exceeding the balance | Invalid | $600.00 |
| W5 | Positive amount containing fractional cents | Invalid | $10.001 |
| W6 | Null amount | Invalid | `null` |

These amount partitions are mutually exclusive and collectively cover the possible `BigDecimal` values and null input for the selected account balance.

### 4.3 Test Requirements

| Requirement ID | Test requirement |
|---|---|
| ECT-01 | Verify that negative withdrawal amounts are rejected. |
| ECT-02 | Verify that zero withdrawal amounts are rejected. |
| ECT-03 | Verify that valid withdrawal amounts are accepted. |
| ECT-04 | Verify that amounts exceeding the available balance are rejected. |
| ECT-05 | Verify that amounts containing positive fractional cents are rejected. |
| ECT-06 | Verify that null withdrawal amounts are rejected. |
| ECT-07 | Verify that withdrawals from null accounts are rejected. |

### 4.4 Test Cases and Results

Weak Robust Equivalence Class Testing is applied by selecting one representative from each equivalence class while keeping the other input valid.

The valid account used in the following test cases has an initial balance of $500.00.

| Test ID | Account class | Amount class | Withdrawal amount | Expected result | Actual result | Status |
|---|---|---|---|---|---|---|
| ECT-01 | A1 | W1 | -$50.00 | INVALID_AMOUNT | INVALID_AMOUNT | PASS |
| ECT-02 | A1 | W2 | $0.00 | INVALID_AMOUNT | INVALID_AMOUNT | PASS |
| ECT-03 | A1 | W3 | $100.00 | SUCCESS | SUCCESS | PASS |
| ECT-04 | A1 | W4 | $600.00 | INSUFFICIENT_FUNDS | INSUFFICIENT_FUNDS | PASS |
| ECT-05 | A1 | W5 | $10.001 | INVALID_AMOUNT | INVALID_AMOUNT | PASS |
| ECT-06 | A1 | W6 | `null` | INVALID_AMOUNT | INVALID_AMOUNT | PASS |
| ECT-07 | A2 | W3 | $100.00 | INVALID_ACCOUNT | INVALID_ACCOUNT | PASS |

For ECT-07, the amount is selected from the normally valid range established using the reference account balance, allowing the null account condition to be tested independently.

### 4.5 JUnit Test Mapping

| Test ID | JUnit test method |
|---|---|
| ECT-01 | `testNegativeWithdrawal()` |
| ECT-02 | `testWithdrawalBelowMinimum()` |
| ECT-03 | `testValidWithdrawal()` |
| ECT-04 | `testWithdrawalInsufficientFunds()` |
| ECT-05 | `testWithdrawalWithFractionalCents()` |
| ECT-06 | `testNullWithdrawalAmount()` |
| ECT-07 | `testWithdrawalFromNullAccount()` |

The test cases were implemented in `TransactionValidatorTest.java` and executed using Maven and JUnit 5.

Execution command:

`mvn test -Dtest=TransactionValidatorTest`

The zero-amount test case is reused from Boundary Value Analysis because it also represents a distinct invalid equivalence class. This avoids unnecessary duplication of automated tests.

### 4.6 Summary

| Metric | Result |
|---|---:|
| Account equivalence classes | 2 |
| Amount equivalence classes | 6 |
| Equivalence classes represented | 8 |
| Test cases executed | 7 |
| Test cases passed | 7 |
| Test cases failed | 0 |
| Equivalence class coverage | 100% |

All seven selected test cases passed successfully. Every identified equivalence class was represented by at least one test case.

Equivalence Class Testing complements Boundary Value Analysis by testing additional input categories that cannot be adequately represented by numerical boundaries alone, such as null accounts, null amounts, and amounts containing fractional cents.

The analysis follows the single fault assumption and does not test every possible combination of invalid account and amount inputs.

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


## 8. Path Testing — Robert

### 8.1 Function Under Test

- Class: `TransactionValidator.java`
- Function: `validateWithdrawal(BankAccount account, BigDecimal amount)`
- Test suite: `TransactionValidatorTest.java`
- Primary coverage criterion: Prime Path Coverage (PPC)

Path Testing is a structure-based testing technique that examines the execution paths within a software artifact. A Control Flow Graph (CFG) is constructed to represent the flow of execution through the selected function.

The withdrawal validation function was selected because it contains multiple conditional decisions and different execution outcomes, making it suitable for structural graph coverage analysis.

### 8.2 Source Code

```java
public TransactionResult validateWithdrawal(
        BankAccount account, BigDecimal amount) {

    if (account == null) {
        return TransactionResult.INVALID_ACCOUNT;
    }

    if (!isValidAmount(amount)) {
        return TransactionResult.INVALID_AMOUNT;
    }

    BigDecimal balance = account.getBalance();

    if (amount.compareTo(balance) > 0) {
        return TransactionResult.INSUFFICIENT_FUNDS;
    }

    return TransactionResult.SUCCESS;
}
```

### 8.3 Control Flow Graph

```mermaid
flowchart TD
    N1((1)) --> N2((2))
    N2 -->|True| N3((3))
    N2 -->|False| N4((4))
    N4 -->|True| N5((5))
    N4 -->|False| N6((6))
    N6 --> N7((7))
    N7 -->|True| N8((8))
    N7 -->|False| N9((9))
    N3 --> N10((10))
    N5 --> N10
    N8 --> N10
    N9 --> N10
```

#### Node descriptions

| Node | Description |
|---|---|
| 1 | Method entry and parameter initialization |
| 2 | Check whether `account == null` |
| 3 | Return INVALID_ACCOUNT |
| 4 | Check whether `!isValidAmount(amount)` |
| 5 | Return INVALID_AMOUNT |
| 6 | Assign `balance = account.getBalance()` |
| 7 | Check whether `amount.compareTo(balance) > 0` |
| 8 | Return INSUFFICIENT_FUNDS |
| 9 | Return SUCCESS |
| 10 | Method exit |

#### Graph representation

Initial node:

N₀ = {1}

Final node:

Nf = {10}

Node set:

N = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}

Edge set:

E = {(1,2), (2,3), (2,4), (3,10), (4,5), (4,6), (5,10), (6,7), (7,8), (7,9), (8,10), (9,10)}

The control flow graph contains 10 nodes and 12 edges.

### 8.4 Coverage Criteria and Test Requirements

#### Node Coverage (NC)

Node Coverage requires every reachable node in the graph to be visited by at least one test path.

TR = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}

Total node coverage requirements: 10.

#### Edge Coverage (EC)

Edge Coverage requires every reachable edge in the graph to be toured by at least one test path.

TR = {(1,2), (2,3), (2,4), (3,10), (4,5), (4,6), (5,10), (6,7), (7,8), (7,9), (8,10), (9,10)}

Total edge coverage requirements: 12.

#### Edge-Pair Coverage (EPC)

Edge-Pair Coverage requires all reachable paths of length up to two edges to be toured.

The maximal edge-pair test requirements are:

| ID | Edge-pair requirement |
|---|---|
| EP1 | [1,2,3] |
| EP2 | [1,2,4] |
| EP3 | [2,3,10] |
| EP4 | [2,4,5] |
| EP5 | [2,4,6] |
| EP6 | [4,5,10] |
| EP7 | [4,6,7] |
| EP8 | [6,7,8] |
| EP9 | [6,7,9] |
| EP10 | [7,8,10] |
| EP11 | [7,9,10] |

All shorter paths are contained within these requirements.

Total maximal edge-pair requirements: 11.

#### Prime Path Coverage (PPC)

A simple path is a path in which no node appears more than once, except that the initial and final nodes may be identical.

A prime path is a simple path that is not a proper subpath of another simple path.

Prime Path Coverage requires every prime path in the graph to be toured by at least one test path.

The selected function contains no loops. Consequently, every maximal simple path extends from the initial node to the final node.

| Prime path ID | Prime path | Outcome |
|---|---|---|
| PP1 | [1,2,3,10] | INVALID_ACCOUNT |
| PP2 | [1,2,4,5,10] | INVALID_AMOUNT |
| PP3 | [1,2,4,6,7,8,10] | INSUFFICIENT_FUNDS |
| PP4 | [1,2,4,6,7,9,10] | SUCCESS |

Total prime path requirements: 4.

### 8.5 Obtaining Test Paths

The test paths are obtained by starting with the longest prime paths and extending them to the initial and final nodes where necessary.

In this graph, all four prime paths already begin at node 1 and end at node 10. Therefore, no additional extension is required.

| Test path ID | Test path | Prime path toured |
|---|---|---|
| TP1 | [1,2,3,10] | PP1 |
| TP2 | [1,2,4,5,10] | PP2 |
| TP3 | [1,2,4,6,7,8,10] | PP3 |
| TP4 | [1,2,4,6,7,9,10] | PP4 |

All four test paths are feasible and can be executed using appropriate account and amount inputs.

### 8.6 Test Cases and JUnit Mapping

For non-null accounts, the initial account balance is $500.00.

| Test ID | Account | Amount | Test path | Expected result | JUnit test method |
|---|---|---:|---|---|---|
| PT-01 | `null` | $100.00 | TP1 | INVALID_ACCOUNT | `testWithdrawalFromNullAccount()` |
| PT-02 | 0001 | $0.00 | TP2 | INVALID_AMOUNT | `testWithdrawalBelowMinimum()` |
| PT-03 | 0001 | $500.01 | TP3 | INSUFFICIENT_FUNDS | `testWithdrawalAboveMaximum()` |
| PT-04 | 0001 | $100.00 | TP4 | SUCCESS | `testValidWithdrawal()` |

### 8.7 Coverage Results

| Test path | Nodes toured | Edges toured | Maximal edge-pairs toured |
|---|---|---|---|
| TP1 | 1,2,3,10 | (1,2), (2,3), (3,10) | EP1, EP3 |
| TP2 | 1,2,4,5,10 | (1,2), (2,4), (4,5), (5,10) | EP2, EP4, EP6 |
| TP3 | 1,2,4,6,7,8,10 | (1,2), (2,4), (4,6), (6,7), (7,8), (8,10) | EP2, EP5, EP7, EP8, EP10 |
| TP4 | 1,2,4,6,7,9,10 | (1,2), (2,4), (4,6), (6,7), (7,9), (9,10) | EP2, EP5, EP7, EP9, EP11 |

Coverage is calculated as:

Coverage = (Satisfied test requirements / Total test requirements) × 100%

| Coverage criterion | Requirements | Satisfied | Coverage |
|---|---:|---:|---:|
| Node Coverage | 10 | 10 | 100% |
| Edge Coverage | 12 | 12 | 100% |
| Edge-Pair Coverage (maximal requirements) | 11 | 11 | 100% |
| Prime Path Coverage | 4 | 4 | 100% |

### 8.8 Test Execution Results

| Test ID | Expected result | Actual result | Status |
|---|---|---|---|
| PT-01 | INVALID_ACCOUNT | INVALID_ACCOUNT | PASS |
| PT-02 | INVALID_AMOUNT | INVALID_AMOUNT | PASS |
| PT-03 | INSUFFICIENT_FUNDS | INSUFFICIENT_FUNDS | PASS |
| PT-04 | SUCCESS | SUCCESS | PASS |

Execution command:

`mvn test -Dtest=TransactionValidatorTest`

All four selected test cases passed successfully. The four test paths collectively tour every reachable node, edge, edge-pair and prime path in the constructed control flow graph.

The coverage percentages were determined through manual control flow analysis and mapping of the JUnit test inputs to the corresponding execution paths.

These results apply specifically to the intraprocedural control flow graph of `validateWithdrawal()` and do not represent structural coverage of the entire application.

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
