# Testing Plan

## 1. Test Environment
Java 25
Maven
JUnit 5

## 2. Unit Testing / TDD

### 2.1 Unit Testing

Unit testing was performed using JUnit 5 to verify the behaviour of individual application components. Test cases were designed to evaluate valid inputs, invalid inputs, expected outputs, and changes to application state.

| Test suite | Testing focus |
|---|---|
| `BankAccountTest.java` | Account creation, balance updates, monetary precision, and transaction history |
| `TransactionTest.java` | Transaction information and transaction descriptions |
| `TransactionValidatorTest.java` | Validation of deposits, withdrawals, and transfers |
| `TransactionServiceTest.java` | Transaction execution, balance updates, transaction history, and data integrity |
| `AuthenticationServiceTest.java` | Credential validation, login, logout, and authentication states |
| `AccountServiceTest.java` | Account creation, retrieval, ownership, and duplicate account validation |

Some test suites also exercise interactions between multiple components, such as `TransactionService`, `TransactionValidator`, and `BankAccount`.

The `@BeforeEach` annotation is used where necessary to initialize fresh objects before each test case. This ensures that tests remain independent and that changes made during one test do not affect subsequent tests.

JUnit assertions such as `assertEquals()`, `assertTrue()`, `assertFalse()`, `assertNull()`, `assertSame()`, and `assertThrows()` are used to verify expected behaviour.

### 2.2 Test-Driven Development

Test-Driven Development (TDD) was applied during the development of selected application components using the Red-Green-Refactor methodology.

1. **Red:** Test cases were designed based on the functional requirements. An initial implementation was created, and the tests were executed to identify missing functionality.
2. **Green:** The required functionality was implemented until the corresponding test cases passed.
3. **Refactor:** The implementation was reviewed to improve readability, reduce code duplication, and maintain separation of responsibilities. Existing tests were executed again to ensure that functionality remained unchanged.

This process was applied during the development of components such as `BankAccount`, `TransactionValidator`, and `TransactionService`.

Additional tests were developed for existing components to verify their functionality and support regression testing.

### 2.3 Test Naming Convention

Descriptive test method names were used to identify the functionality being tested, the input condition, or the expected behaviour.

The naming approach was inspired by the Osherove test naming convention:

`UnitOfWork_StateUnderTest_ExpectedBehavior`

The implementation uses a simplified descriptive naming convention, as demonstrated by the following examples:

| Test method | Purpose |
|---|---|
| `testSuccessfulDeposit()` | Verify successful deposit execution |
| `testWithdrawalAtMaximum()` | Verify withdrawal of the entire available balance |
| `testTransferWithInsufficientFunds()` | Verify rejection of a transfer exceeding the available balance |
| `testLoginWhileAlreadyLoggedIn()` | Verify that an existing authentication session is preserved |
| `testFailedCreationPreservesExistingAccounts()` | Verify that unsuccessful account creation does not modify existing accounts |

### 2.4 Test Execution and Results

Individual test suites were executed during development using Maven. For example:

```bash
mvn test -Dtest=TransactionValidatorTest
```

The complete automated test suite was executed following implementation and integration using:

```bash
mvn clean test
```

| Metric | Result |
|---|---:|
| Total automated tests | 146 |
| Passed | 146 |
| Failed | 0 |
| Test pass rate | 100% |

Existing automated test cases were reused where applicable to satisfy the requirements of the formal testing techniques described in the following sections.

The successful execution of the complete automated test suite also supports regression testing by verifying that previously implemented functionality remains operational following integration.

## 3. Boundary Value Analysis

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

## 4. Equivalence Class Testing 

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

## 5. Decision Table Testing 

### 5.1 Function Under Test

- Class: `TransactionService.java`
- Function: `transfer(BankAccount source, BankAccount destination, BigDecimal amount)`
- Test suite: `TransactionServiceTest.java`
- Testing technique: Decision Table Testing

Decision Table Testing is a specification-based testing technique that takes advantage of conditions and their associated actions.

### 5.2 Conditions and Actions

The following conditions must be satisfied for a transfer to be successfully processed.

| Condition ID | Description |
|---|---|
| C1 | The transfer amount is greater than zero. |
| C2 | The source and destination accounts are different. |
| C3 | The source account contains sufficient funds. |

The following actions were identified:

| Action ID | Description | Expected result |
|---|---|---|
| A1 | Successfully process transfer | SUCCESS |
| A2 | Reject invalid amount | INVALID_AMOUNT |
| A3 | Reject identical accounts | SAME_ACCOUNT |
| A4 | Reject insufficient funds | INSUFFICIENT_FUNDS |

This decision table assumes that both accounts exist and the transfer amount is non-null and does not contain fractional cents.

### 5.3 Decision Table

Three Boolean conditions produce a theoretical maximum of eight condition combinations.

Number of combinations = 2³ = 8

A reduced decision table was constructed by combining condition combinations where certain conditions do not influence the expected result.

| Conditions and Actions | R1 | R2 | R3 | R4 |
|---|:---:|:---:|:---:|:---:|
| C1: Amount greater than zero | F | – | T | T |
| C2: Different accounts | T | F | T | T |
| C3: Sufficient funds | – | – | F | T |
| **Actions** | | | | |
| A1: Process transfer | | | | X |
| A2: Reject invalid amount | X | | | |
| A3: Reject identical accounts | | X | | |
| A4: Reject insufficient funds | | | X | |

T represents true, F represents false, and a dash represents a condition that does not influence the selected action.

The reduced decision table prioritizes identical source and destination accounts over invalid transfer amounts, followed
by insufficient funds. Null accounts are outside the scope of this decision table and are evaluated through separate
unit tests.

### 5.4 Test Requirements

| Requirement ID | Test requirement |
|---|---|
| DTT-01 | Verify that transferring zero dollars is rejected. |
| DTT-02 | Verify that transferring a negative amount is rejected. |
| DTT-03 | Verify that transferring funds to the same account is rejected. |
| DTT-04 | Verify that transferring more than the available balance is rejected. |
| DTT-05 | Verify that a valid transfer between different accounts is accepted. |
| DTT-06 | Verify that transferring the entire available balance is accepted. |

The selected test cases evaluate each decision rule while also verifying that unsuccessful transfers do not modify account balances or transaction histories.

#### Test Case Selection

- DTT-01 was selected to verify that a transfer must involve a positive monetary amount.
- DTT-02 was selected to prevent invalid or reversed monetary operations caused by negative amounts.
- DTT-03 was selected to ensure that transfers occur between distinct accounts and do not generate unnecessary transaction records.
- DTT-04 was selected to ensure that the source account cannot be overdrawn, even by one cent.
- DTT-05 was selected to verify normal transfer functionality, including updating both account balances and recording the transaction.
- DTT-06 was selected to verify that the maximum valid transfer amount is accepted, allowing the source account balance to reach zero.

### 5.5 Test Cases and Results

Account `0001` is initialized with a balance of $500.00, while account `0002` is initialized with a balance of $200.00. Both accounts are reinitialized before each test case using the JUnit `@BeforeEach` annotation.

| Test ID | Rule | Source | Destination | Amount | Expected result | Actual result | Status |
|---|---|---|---|---:|---|---|---|
| DTT-01 | R1 | 0001 | 0002 | $0.00 | INVALID_AMOUNT | INVALID_AMOUNT | PASS |
| DTT-02 | R1 | 0001 | 0002 | -$100.00 | INVALID_AMOUNT | INVALID_AMOUNT | PASS |
| DTT-03 | R2 | 0001 | 0001 | $100.00 | SAME_ACCOUNT | SAME_ACCOUNT | PASS |
| DTT-04 | R3 | 0001 | 0002 | $500.01 | INSUFFICIENT_FUNDS | INSUFFICIENT_FUNDS | PASS |
| DTT-05 | R4 | 0001 | 0002 | $100.00 | SUCCESS | SUCCESS | PASS |
| DTT-06 | R4 | 0001 | 0002 | $500.00 | SUCCESS | SUCCESS | PASS |

#### Expected Account Balances and Transaction Histories

| Test ID | Account 0001 | Account 0002 | Expected history entries per account |
|---|---:|---:|---:|
| DTT-01 | $500.00 | $200.00 | 0 |
| DTT-02 | $500.00 | $200.00 | 0 |
| DTT-03 | $500.00 | $200.00 | 0 |
| DTT-04 | $500.00 | $200.00 | 0 |
| DTT-05 | $400.00 | $300.00 | 1 |
| DTT-06 | $0.00 | $700.00 | 1 |

For successful transfers, the transfer amount must be subtracted from the source account and added to the destination account. The transaction must also be recorded in both account histories.

For unsuccessful transfers, the account balances and transaction histories must remain unchanged.

The `assertAccountsUnchanged()` helper method within `TransactionServiceTest.java` is utilized to verify that rejected transfers do not produce unintended changes to account balances or transaction histories. This is important because returning the correct error result does not necessarily guarantee that the account information has remained unchanged.

### 5.6 JUnit Test Mapping

| Test ID | JUnit test method |
|---|---|
| DTT-01 | `testZeroTransfer()` |
| DTT-02 | `testNegativeTransfer()` |
| DTT-03 | `testTransferToSameAccount()` |
| DTT-04 | `testTransferWithInsufficientFunds()` |
| DTT-05 | `testSuccessfulTransfer()` |
| DTT-06 | `testTransferOfEntireBalance()` |

Existing automated test cases from `TransactionServiceTest.java` were reused to satisfy the Decision Table Testing requirements. This avoids unnecessary duplication of automated test cases.

Execution command:

`mvn test -Dtest=TransactionServiceTest`

### 5.7 Decision Rule Coverage

Decision rule coverage is calculated as:

Coverage = (Decision rules covered / Total decision rules) × 100%

| Decision rule | Corresponding test cases | Status |
|---|---|---|
| R1 | DTT-01, DTT-02 | Satisfied |
| R2 | DTT-03 | Satisfied |
| R3 | DTT-04 | Satisfied |
| R4 | DTT-05, DTT-06 | Satisfied |

Decision rule coverage = (4 / 4) × 100% = 100%

All four reduced decision rules were represented by successfully executed test cases. Therefore, complete decision rule coverage was achieved for the defined decision table.

### 5.8 Summary

| Metric | Result |
|---|---:|
| Conditions identified | 3 |
| Actions identified | 4 |
| Theoretical condition combinations | 8 |
| Reduced decision rules | 4 |
| Selected test cases | 6 |
| Test cases executed | 6 |
| Test cases passed | 6 |
| Test cases failed | 0 |
| Decision rules satisfied | 4 |
| Decision rule coverage | 100% |
| Test pass rate | 100% |

All six selected Decision Table Testing test cases passed successfully. The results demonstrate that the transfer function correctly processes valid transfers and rejects transfers involving invalid amounts, identical accounts, or insufficient funds.

Successful transfers correctly updated both account balances and transaction histories, while unsuccessful transfers preserved the existing account information.

The complete TransactionServiceTest.java test suite was executed using Maven and JUnit 5, with all 31 tests passing and no failures, errors, or skipped tests.

The analysis is limited to the three selected conditions and four reduced decision rules. Combinations involving multiple simultaneously invalid conditions were not explicitly tested within this analysis.

## 6. State Transition Testing

### 6.1 Function Under Test

- Class: `AuthenticationService.java`
- Functions:
    - `authenticate(String username, String password)`
    - `logout()`
    - `isLoggedIn()`
    - `getCurrentUser()`
- Test suite: `AuthenticationServiceTest.java`
- Testing technique: State Transition Testing
- Coverage criteria:
    - All-States Coverage
    - All-Transitions Coverage

State Transition Testing is a model-based testing technique that evaluates the behaviour of a system based on its current state and the events that cause transitions between states.

The authentication functionality was selected because the outcome of an authentication attempt depends on the current state of the system. 

State Transition Testing was selected to ensure that the system maintains the correct authentication state throughout repeated user interactions.

### 6.2 State Identification

Two states were identified within the authentication service.

| State ID | State | Description | Condition |
|---|---|---|---|
| S0 | Logged Out | No user is currently authenticated. | `currentUser == null` |
| S1 | Logged In | A user is currently authenticated. | `currentUser != null` |

The initial state of the authentication service is S0, as no user is authenticated when the service is initialized.

A successful authentication attempt causes the system to transition from S0 to S1. A logout operation causes the system to transition from S1 to S0.

### 6.3 State Transition Diagram

```mermaid
stateDiagram-v2
    [*] --> S0
    state "S0: Logged Out" as S0
    state "S1: Logged In" as S1

    S0 --> S1: T1 - Valid login
    S0 --> S0: T2 - Invalid login
    S1 --> S0: T3 - Logout
    S0 --> S0: T4 - Repeated logout
    S1 --> S1: T5 - Additional login rejected
```

The state transition diagram represents the two identified authentication states and the five possible transitions within the selected model.

### 6.4 State Transition Table

| Transition ID | Initial state | Event | Expected action | Final state |
|---|---|---|---|---|
| T1 | S0 | Valid credentials | Authenticate user and return true | S1 |
| T2 | S0 | Invalid credentials | Reject authentication and return false | S0 |
| T3 | S1 | Logout | Set currentUser to null | S0 |
| T4 | S0 | Logout | Retain null currentUser | S0 |
| T5 | S1 | Additional login attempt | Return false and retain the authenticated user | S1 |

Transitions T2, T4, and T5 are self-transitions because the system remains in its current state following the associated event.

Transition T5 applies to both valid and invalid credentials because additional authentication attempts are rejected whenever a user is already logged in.

### 6.5 Coverage Criteria and Test Requirements

#### All-States Coverage

All-States Coverage requires every identified state within the state transition model to be visited by at least one test case.

TR = {S0, S1}

Total state coverage requirements: 2.

#### All-Transitions Coverage

All-Transitions Coverage requires every identified transition within the state transition model to be executed by at least one test case.

TR = {T1, T2, T3, T4, T5}

Total transition coverage requirements: 5.

#### Derived Test Requirements

| Requirement ID | Test requirement |
|---|---|
| STT-01 | Verify that the authentication service is initially logged out. |
| STT-02 | Verify that valid credentials successfully authenticate a user. |
| STT-03 | Verify that an incorrect password does not authenticate a user. |
| STT-04 | Verify that an unregistered username does not authenticate a user. |
| STT-05 | Verify that logout clears the authenticated user. |
| STT-06 | Verify that logout while already logged out does not change the authentication state. |
| STT-07 | Verify that an additional valid login attempt does not replace the currently authenticated user. |
| STT-08 | Verify that an additional invalid login attempt does not affect the currently authenticated user. |
| STT-09 | Verify that a different user can successfully authenticate following logout. |
| STT-10 | Verify that a valid login attempt is accepted following an unsuccessful login attempt. |

#### Test Case Selection

- STT-01 was selected to ensure that no user is authenticated when the system is initialized.
- STT-02 was selected to verify the primary authentication functionality.
- STT-03 and STT-04 were selected to evaluate different causes of unsuccessful authentication.
- STT-05 was selected to ensure that authentication information is cleared following logout.
- STT-06 was selected to ensure that unnecessary logout operations do not corrupt the authentication state.
- STT-07 was selected to prevent an authenticated user from being replaced without first logging out.
- STT-08 was selected to ensure that unsuccessful authentication attempts do not terminate or modify an existing authenticated session.
- STT-09 was selected to ensure that repeated authentication cycles work correctly and that a different user can authenticate following logout.
- STT-10 was selected to ensure that previous unsuccessful login attempts do not prevent subsequent valid authentication.

### 6.6 Test Cases and Results

The authentication service is reinitialized before each test case using the JUnit `@BeforeEach` annotation.

Two registered users are provided to the authentication service.

| User | Username | Password |
|---|---|---|
| User 1 | demo | Pass123 |
| User 2 | ethan | Pass456 |

All credentials used in the test suite are simulated credentials.

| Test ID | Event sequence | Transitions | Expected final state | Actual final state | Status |
|---|---|---|---|---|---|
| STT-01 | Initialize authentication service | None | S0 | S0 | PASS |
| STT-02 | Valid login | T1 | S1 | S1 | PASS |
| STT-03 | Login with incorrect password | T2 | S0 | S0 | PASS |
| STT-04 | Login with unknown username | T2 | S0 | S0 | PASS |
| STT-05 | Valid login, logout | T1, T3 | S0 | S0 | PASS |
| STT-06 | Logout while logged out | T4 | S0 | S0 | PASS |
| STT-07 | Valid login, additional valid login | T1, T5 | S1 | S1 | PASS |
| STT-08 | Valid login, additional invalid login | T1, T5 | S1 | S1 | PASS |
| STT-09 | Valid login, logout, login as another user | T1, T3, T1 | S1 | S1 | PASS |
| STT-10 | Invalid login, valid login | T2, T1 | S1 | S1 | PASS |

The following table identifies the expected and actual authenticated users following each test case.

| Test ID | Expected current user | Actual current user |
|---|---|---|
| STT-01 | null | null |
| STT-02 | User 1 | User 1 |
| STT-03 | null | null |
| STT-04 | null | null |
| STT-05 | null | null |
| STT-06 | null | null |
| STT-07 | User 1 | User 1 |
| STT-08 | User 1 | User 1 |
| STT-09 | User 2 | User 2 |
| STT-10 | User 1 | User 1 |

Verifying the identity of the authenticated user is particularly important for STT-07, STT-08, and STT-09. Checking only whether a user is logged in would not identify faults where the currently authenticated user was incorrectly replaced or retained.

The `assertLoggedOut()` helper method within `AuthenticationServiceTest.java` verifies that both the login status is false and the current user is null.

### 6.7 JUnit Test Mapping

| Test ID | JUnit test method |
|---|---|
| STT-01 | `testInitiallyLoggedOut()` |
| STT-02 | `testValidLogin()` |
| STT-03 | `testIncorrectPassword()` |
| STT-04 | `testIncorrectUsername()` |
| STT-05 | `testLogoutAfterSuccessfulLogin()` |
| STT-06 | `testLogoutWhileAlreadyLoggedOut()` |
| STT-07 | `testLoginWhileAlreadyLoggedIn()` |
| STT-08 | `testInvalidLoginWhileAlreadyLoggedIn()` |
| STT-09 | `testLoginAfterLogout()` |
| STT-10 | `testValidLoginAfterFailedLogin()` |

Existing automated test cases from `AuthenticationServiceTest.java` were reused to satisfy the State Transition Testing requirements. This avoids unnecessary duplication of automated test cases.

Execution command:

`mvn test -Dtest=AuthenticationServiceTest`

The complete authentication test suite was executed using Maven and JUnit 5. All 26 tests passed successfully, including the ten selected State Transition Testing test cases.

### 6.8 State and Transition Coverage

| Test ID | States visited | Transitions executed |
|---|---|---|
| STT-01 | S0 | None |
| STT-02 | S0, S1 | T1 |
| STT-03 | S0 | T2 |
| STT-04 | S0 | T2 |
| STT-05 | S0, S1 | T1, T3 |
| STT-06 | S0 | T4 |
| STT-07 | S0, S1 | T1, T5 |
| STT-08 | S0, S1 | T1, T5 |
| STT-09 | S0, S1 | T1, T3 |
| STT-10 | S0, S1 | T2, T1 |

#### Transition Mapping

| Transition ID | Corresponding test cases |
|---|---|
| T1 | STT-02, STT-05, STT-07, STT-08, STT-09, STT-10 |
| T2 | STT-03, STT-04, STT-10 |
| T3 | STT-05, STT-09 |
| T4 | STT-06 |
| T5 | STT-07, STT-08 |

Coverage is calculated as:

Coverage = (Satisfied test requirements / Total test requirements) × 100%

All-States Coverage = (2 / 2) × 100% = 100%

All-Transitions Coverage = (5 / 5) × 100% = 100%

| Coverage criterion | Requirements | Satisfied | Coverage |
|---|---:|---:|---:|
| All-States Coverage | 2 | 2 | 100% |
| All-Transitions Coverage | 5 | 5 | 100% |

The coverage percentages were determined through manual analysis of the state transition model and mapping of the successfully executed JUnit test cases to the corresponding states and transitions.

### 6.9 Summary

| Metric | Result |
|---|---:|
| Identified states | 2 |
| Identified transitions | 5 |
| Selected test cases | 10 |
| Test cases executed | 10 |
| Test cases passed | 10 |
| Test cases failed | 0 |
| State requirements satisfied | 2 |
| Transition requirements satisfied | 5 |
| All-States Coverage | 100% |
| All-Transitions Coverage | 100% |
| Test pass rate | 100% |

All ten selected State Transition Testing test cases passed successfully. The results demonstrate that the authentication service correctly transitions between logged-in and logged-out states and maintains the appropriate authentication information following valid and invalid operations.

State Transition Testing complements individual unit tests by evaluating sequences of operations and verifying that previous operations do not negatively affect subsequent authentication attempts.

The complete AuthenticationServiceTest.java test suite was executed using Maven and JUnit 5, with all 26 tests passing and no failures, errors, or skipped tests.

The coverage results apply specifically to the defined authentication state transition model. Although complete state and transition coverage was achieved, every possible sequence of transitions was not evaluated. Concurrent authentication, extended session management, and production-level security testing are outside the scope of this analysis.

## 7. Use Case Testing 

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


## 8. Path Testing 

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

Initial node: N₀ = {1}

Final node: Nf = {10}

Node set: N = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}

Edge set: E = {(1,2), (2,3), (2,4), (3,10), (4,5), (4,6), (5,10), (6,7), (7,8), (7,9), (8,10), (9,10)}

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

## 9. Data Flow Testing 

### 9.1 Function Under Test

- Class: `TransactionValidator.java`
- Function: `validateWithdrawal(BankAccount account, BigDecimal amount)`
- Test suite: `TransactionValidatorTest.java`
- Coverage criteria:
  - All-Defs Coverage (ADC)
  - All-Uses Coverage (AUC)
  - All-DU-Paths Coverage (ADUPC)

Data Flow Testing is a structure-based testing technique that examines how variable values flow from their definitions to their uses within a software artifact.

The objective is to ensure that values defined at one location in the program correctly reach their subsequent uses.

The same function and Control Flow Graph established in Section 8 are used for this analysis.

### 9.2 Definitions and Uses

A definition (def) is a location where a variable is assigned a value.

A use is a location where the value of a variable is accessed.

For this analysis:

- Computational uses (c-uses) are associated with nodes.
- Predicate uses (p-uses) are associated with outgoing conditional edges.
- Formal method parameters are considered implicitly defined at method entry.

The variables under consideration are:

V = {account, amount, balance}

#### Definitions

| Variable | Definition location | Description |
|---|---|---|
| account | Node 1 | Formal method parameter |
| amount | Node 1 | Formal method parameter |
| balance | Node 6 | Assigned using `account.getBalance()` |

#### Computational uses

| Variable | Use location | Description |
|---|---|---|
| account | Node 6 | Used to retrieve the account balance |

#### Predicate uses

| Variable | Use location | Description |
|---|---|---|
| account | Edge (2,3) | Account is null |
| account | Edge (2,4) | Account is not null |
| amount | Edge (4,5) | Amount is invalid |
| amount | Edge (4,6) | Amount is valid |
| amount | Edge (7,8) | Amount exceeds balance |
| amount | Edge (7,9) | Amount does not exceed balance |
| balance | Edge (7,8) | Amount exceeds balance |
| balance | Edge (7,9) | Amount does not exceed balance |

The use of `amount` in `isValidAmount(amount)` is represented by the two predicate edges associated with node 4. Similarly, `amount` and `balance` are represented as predicate uses on the outgoing edges of node 7.

The analysis does not expand the internal data flow of called methods.

### 9.3 Annotated Control Flow Graph

```mermaid
flowchart TD
    N1["1: def(account, amount)"] --> N2["2: account == null"]
    N2 -->|"T: use(account)"| N3["3: INVALID_ACCOUNT"]
    N2 -->|"F: use(account)"| N4["4: !isValidAmount(amount)"]
    N4 -->|"T: use(amount)"| N5["5: INVALID_AMOUNT"]
    N4 -->|"F: use(amount)"| N6["6: def(balance), use(account)"]
    N6 --> N7["7: amount > balance"]
    N7 -->|"T: use(amount, balance)"| N8["8: INSUFFICIENT_FUNDS"]
    N7 -->|"F: use(amount, balance)"| N9["9: SUCCESS"]
    N3 --> N10["10: Exit"]
    N5 --> N10
    N8 --> N10
    N9 --> N10
```

#### Definition and use sets

Definitions:

- def(1) = {account, amount}
- def(6) = {balance}

Node uses:

- use(6) = {account}

Edge uses:

- use(2,3) = {account}
- use(2,4) = {account}
- use(4,5) = {amount}
- use(4,6) = {amount}
- use(7,8) = {amount, balance}
- use(7,9) = {amount, balance}

All remaining definition and use sets are empty for the variables under consideration.

### 9.4 Definition-Use Pairs and DU-Paths

A definition-use pair (DU-pair) consists of a definition location and a use location for the same variable, where the definition can reach the use through a definition-clear path.

A definition-clear path is a path along which the variable is not assigned another value between its definition and use.

A DU-path is a simple, definition-clear path connecting a variable's definition to one of its uses.

None of the three variables is reassigned within the selected function. Therefore, every listed path between a definition and its corresponding use is definition-clear.

| ID | Variable | Definition | Use | DU-path |
|---|---|---|---|---|
| DU1 | account | 1 | (2,3) | [1,2,3] |
| DU2 | account | 1 | (2,4) | [1,2,4] |
| DU3 | account | 1 | 6 | [1,2,4,6] |
| DU4 | amount | 1 | (4,5) | [1,2,4,5] |
| DU5 | amount | 1 | (4,6) | [1,2,4,6] |
| DU6 | amount | 1 | (7,8) | [1,2,4,6,7,8] |
| DU7 | amount | 1 | (7,9) | [1,2,4,6,7,9] |
| DU8 | balance | 6 | (7,8) | [6,7,8] |
| DU9 | balance | 6 | (7,9) | [6,7,9] |

Total DU-pairs: 9.

Total variable-specific DU-paths: 9.

There are eight distinct node sequences because DU3 and DU5 share the same node sequence but represent different variables and uses.

### 9.5 Def-Path Sets

A def-path set, du(n,v), contains all DU-paths for variable v that originate from definition node n.

The def-path sets are:

**Variable: account**

du(1,account) = {[1,2,3], [1,2,4], [1,2,4,6]}

**Variable: amount**

du(1,amount) = {[1,2,4,5], [1,2,4,6], [1,2,4,6,7,8], [1,2,4,6,7,9]}

**Variable: balance**

du(6,balance) = {[6,7,8], [6,7,9]}

### 9.6 Def-Pair Sets

A def-pair set contains all DU-paths between a particular definition and a particular use of a variable.

Predicate uses are represented using their corresponding edges.

| Def-pair set | DU-paths |
|---|---|
| du(1,(2,3),account) | {[1,2,3]} |
| du(1,(2,4),account) | {[1,2,4]} |
| du(1,6,account) | {[1,2,4,6]} |
| du(1,(4,5),amount) | {[1,2,4,5]} |
| du(1,(4,6),amount) | {[1,2,4,6]} |
| du(1,(7,8),amount) | {[1,2,4,6,7,8]} |
| du(1,(7,9),amount) | {[1,2,4,6,7,9]} |
| du(6,(7,8),balance) | {[6,7,8]} |
| du(6,(7,9),balance) | {[6,7,9]} |

Each def-pair set contains exactly one DU-path because the control flow graph has no loops or alternative routes between the identified definition and use locations.

### 9.7 Data Flow Coverage Criteria

#### All-Defs Coverage (ADC)

All-Defs Coverage requires that every definition reaches at least one use through a definition-clear path.

For each def-path set du(n,v), the test requirements must contain at least one DU-path.

The selected requirements are:

| Variable | Selected DU-path | Requirement |
|---|---|---|
| account | [1,2,4,6] | DU3 |
| amount | [1,2,4,6,7,9] | DU7 |
| balance | [6,7,9] | DU9 |

All three selected requirements can be satisfied using the following complete test path:

TP4 = [1,2,4,6,7,9,10]

This ensures that every definition reaches at least one use.

Minimum selected test paths for ADC: 1.

#### All-Uses Coverage (AUC)

All-Uses Coverage requires each definition to reach every reachable use through at least one definition-clear path.

The test requirements must include at least one DU-path from each def-pair set.

Since each def-pair set contains exactly one DU-path, the requirements are DU1 through DU9.

The following complete test paths are required:

- TP1 = [1,2,3,10]
- TP2 = [1,2,4,5,10]
- TP3 = [1,2,4,6,7,8,10]
- TP4 = [1,2,4,6,7,9,10]

These paths collectively satisfy every identified definition-use pair.

Minimum selected test paths for AUC: 4.

#### All-DU-Paths Coverage (ADUPC)

All-DU-Paths Coverage requires every definition-clear DU-path between each definition and its reachable uses to be toured.

Because each def-pair set contains only one DU-path, the requirements for ADUPC are identical to the requirements for AUC in this particular control flow graph.

Therefore, the same four complete test paths satisfy All-DU-Paths Coverage.

Minimum selected test paths for ADUPC: 4.

### 9.8 Test Paths and DU-Path Mapping

| Test path | Complete execution path | DU-paths toured |
|---|---|---|
| TP1 | [1,2,3,10] | DU1 |
| TP2 | [1,2,4,5,10] | DU2, DU4 |
| TP3 | [1,2,4,6,7,8,10] | DU2, DU3, DU5, DU6, DU8 |
| TP4 | [1,2,4,6,7,9,10] | DU2, DU3, DU5, DU7, DU9 |

Each DU-path is toured continuously within its corresponding complete test path without redefining the variable.

### 9.9 Test Cases and Results

The same automated test cases from Path Testing are reused to satisfy the data flow coverage requirements.

All non-null accounts have an initial balance of $500.00.

| Test ID | Account | Amount | Test path | Expected result | Actual result | Status |
|---|---|---:|---|---|---|---|
| DFT-01 | `null` | $100.00 | TP1 | INVALID_ACCOUNT | INVALID_ACCOUNT | PASS |
| DFT-02 | 0001 | $0.00 | TP2 | INVALID_AMOUNT | INVALID_AMOUNT | PASS |
| DFT-03 | 0001 | $500.01 | TP3 | INSUFFICIENT_FUNDS | INSUFFICIENT_FUNDS | PASS |
| DFT-04 | 0001 | $100.00 | TP4 | SUCCESS | SUCCESS | PASS |

#### JUnit test mapping

| Test ID | JUnit test method |
|---|---|
| DFT-01 | `testWithdrawalFromNullAccount()` |
| DFT-02 | `testWithdrawalBelowMinimum()` |
| DFT-03 | `testWithdrawalAboveMaximum()` |
| DFT-04 | `testValidWithdrawal()` |

Execution command:

`mvn test -Dtest=TransactionValidatorTest`

### 9.10 Coverage Results

Coverage is calculated as:

Coverage = (Satisfied test requirements / Total test requirements) × 100%

| Coverage criterion | Test requirements | Satisfied | Coverage |
|---|---:|---:|---:|
| All-Defs Coverage (ADC) | 3 | 3 | 100% |
| All-Uses Coverage (AUC) | 9 | 9 | 100% |
| All-DU-Paths Coverage (ADUPC) | 9 | 9 | 100% |

All four selected test cases passed successfully. Manual data flow analysis shows that every identified definition reaches at least one use, every definition reaches all its reachable uses, and every identified definition-clear DU-path is toured.

The coverage results apply only to the selected function and its intraprocedural control flow graph. Interprocedural data flow within called methods and data flow across the entire application are outside the scope of this analysis.

## 10. Integration Testing 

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

## 12. Test Summary 

### 12.1 Overview

Multiple software testing techniques were employed to evaluate the functionality, reliability, and correctness of the Bank Account Simulator. Each testing technique was selected based on the characteristics of the functionality under consideration.

Automated testing was performed using Maven and JUnit 5, while manual testing was performed through the command-line interface of the application.

### 12.2 Automated Test Results

The complete automated test suite was executed using the following command:

`mvn clean test`

| Test suite | Total tests | Passed | Failed |
|---|---:|---:|---:|
| AccountServiceTest.java | 26 | 26 | 0 |
| AppTest.java | 1 | 1 | 0 |
| AuthenticationServiceTest.java | 26 | 26 | 0 |
| BankAccountTest.java | 26 | 26 | 0 |
| TransactionServiceTest.java | 31 | 31 | 0 |
| TransactionTest.java | 3 | 3 | 0 |
| TransactionValidatorTest.java | 33 | 33 | 0 |
| **Total** | **146** | **146** | **0** |

#### Overall Automated Test Results

| Metric | Result |
|---|---:|
| Total automated test suites | 7 |
| Total automated tests | 146 |
| Tests passed | 146 |
| Test failures | 0 |
| Test errors | 0 |
| Tests skipped | 0 |
| Overall pass rate | 100% |

Pass rate = (Passed tests / Executed non-skipped tests) × 100%

Pass rate = (146 / 146) × 100% = 100%

All 146 automated test cases passed successfully, with no reported failures, errors, or skipped tests.

### 12.3 Testing Technique Results

| Testing technique | Test cases | Passed | Failed |
|---|---:|---:|---:|
| Boundary Value Analysis | 7 | 7 | 0 |
| Equivalence Class Testing | 7 | 7 | 0 |
| Decision Table Testing | 6 | 6 | 0 |
| State Transition Testing | 10 | 10 | 0 |
| Use Case Testing (Manual) | 14 | 14 | 0 |
| Path Testing | 4 | 4 | 0 |
| Data Flow Testing | 4 | 4 | 0 |
| Integration Testing (Manual) | 5 | 5 | 0 |

Several automated test cases were reused across multiple testing techniques to satisfy different test requirements. Therefore, the test case counts in this table should not be added together to determine the total number of unique tests.

Manual Use Case Testing and Integration Testing results are documented separately from the automated Maven test results.

### 12.4 Coverage Summary

| Coverage criterion | Requirements | Satisfied | Coverage |
|---|---:|---:|---:|
| Boundary Value Coverage | 7 | 7 | 100% |
| Equivalence Class Coverage | 8 | 8 | 100% |
| Decision Rule Coverage | 4 | 4 | 100% |
| All-States Coverage | 2 | 2 | 100% |
| All-Transitions Coverage | 5 | 5 | 100% |
| Node Coverage | 10 | 10 | 100% |
| Edge Coverage | 12 | 12 | 100% |
| Edge-Pair Coverage (Maximal Requirements) | 11 | 11 | 100% |
| Prime Path Coverage | 4 | 4 | 100% |
| All-Defs Coverage | 3 | 3 | 100% |
| All-Uses Coverage | 9 | 9 | 100% |
| All-DU-Paths Coverage | 9 | 9 | 100% |

Coverage = (Satisfied test requirements / Total test requirements) × 100%

All identified coverage requirements were satisfied for the selected testing models and functions. These percentages do not represent complete structural or functional coverage of the entire application.

### 12.5 Known Testing Limitations

Despite the variety of testing techniques employed, several limitations remain within the testing process:

- Exhaustive testing was not performed due to the large number of possible input values and combinations.
- Boundary Value Analysis and Equivalence Class Testing focused on selected input domains rather than every function within the application.
- Decision Table Testing was limited to three selected transfer conditions and four reduced decision rules.
- State Transition Testing achieved complete state and transition coverage of the defined authentication model but did not evaluate every possible sequence of transitions.
- Path Testing and Data Flow Testing were limited to the selected withdrawal validation function rather than the entire application.
- Manual testing may be subject to human error and is less easily reproduced than automated testing.
- Concurrent transactions and simultaneous user interactions were not evaluated.
- Performance, scalability, and production-level security testing were outside the scope of the project.
- Successful execution of all test cases does not guarantee that the application is free of software faults.

### 12.6 Conclusion

The selected testing techniques provided complementary approaches to evaluating the Bank Account Simulator. Specification-based testing evaluated input values and combinations of conditions, model-based testing evaluated system behaviour and state transitions, and structure-based testing evaluated internal execution paths and data flow.

All 146 automated tests passed successfully, in addition to the successful manual test cases documented through Use Case Testing and Integration Testing.

The results provide evidence that the Bank Account Simulator satisfies the evaluated functional and structural requirements while appropriately handling invalid inputs and operations. The developed automated test suites also provide a foundation for future regression testing following modifications to the application.
