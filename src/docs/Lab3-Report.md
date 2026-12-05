# LAB 3 – White-Box Testing

## Student Information
- Name:NURNATASYA BINTI MOHD SOFIAN
- Matric Number:21001355
- Course: Information Technology
- Subject: Software Testing and Quality Assurance

## 1. Objective

To design and execute test cases for the
getTicketPrice() method using white-box testing.

## 2. Decision Analysis

The getTicketPrice() method contains four decision statements.
Each decision has two possible outcomes: True and False.

### Decision 1 (D1)
Condition: age < 0

- TRUE: Return "Invalid age".
- FALSE: Continue to Decision 2.

### Decision 2 (D2)
Condition: age < 5

- TRUE: Return "Free".
- FALSE: Continue to Decision 3.

### Decision 3 (D3)
Condition: isStudent

- TRUE: Return "$8 (student)".
- FALSE: Continue to Decision 4.

### Decision 4 (D4)
Condition: age >= 60

- TRUE: Return "$6 (senior)".
- FALSE: Return "$12 (regular)".

### Decision Summary

| Decision | Condition | True Outcome | False Outcome |
|---|---|---|---|
| D1 | age < 0 | Invalid age | Continue |
| D2 | age < 5 | Free | Continue |
| D3 | isStudent | Student price | Continue |
| D4 | age >= 60 | Senior price | Regular price |

There are four decisions with eight possible
decision outcomes in total. The test cases will
be designed to exercise all eight outcomes.

## 3. Test Case Design

Five test cases were designed to achieve 100%
statement coverage and 100% decision coverage
for the getTicketPrice() method.

### Test Case Table

| Test Case ID | Age | isStudent | Decision Path | Expected Result |
|---|---:|---|---|---|
| TC01 | -1 | false | D1 = True | Invalid age |
| TC02 | 3 | false | D1 = False, D2 = True | Free |
| TC03 | 20 | true | D1 = False, D2 = False, D3 = True | $8 (student) |
| TC04 | 30 | false | D1 = False, D2 = False, D3 = False, D4 = False | $12 (regular) |
| TC05 | 60 | false | D1 = False, D2 = False, D3 = False, D4 = True | $6 (senior) |

### Explanation of Test Cases

TC01: Tests the invalid age condition using age -1.

TC02: Tests the free ticket condition using age 3.

TC03: Tests the student ticket condition using age 20
and isStudent = true.

TC04: Tests the regular ticket condition using age 30
and isStudent = false.

TC05: Tests the senior ticket condition using age 60
and isStudent = false.

### Decision Coverage Analysis

| Decision | True Outcome | False Outcome |
|---|---|---|
| D1 (age < 0) | TC01 | TC02, TC03, TC04, TC05 |
| D2 (age < 5) | TC02 | TC03, TC04, TC05 |
| D3 (isStudent) | TC03 | TC04, TC05 |
| D4 (age >= 60) | TC05 | TC04 |

All four decisions have been tested with
both True and False outcomes.

The five test cases are sufficient to achieve
100% statement coverage and 100% decision coverage.


## 4. Test Execution Results

Each test case was executed using the
getTicketPrice() Java method. The inputs were
traced through the program and the actual
outputs were compared with the expected results.

### TC01 - Invalid Age

Input: age = -1, isStudent = false

- D1: age < 0 = TRUE
- Expected Result: Invalid age
- Actual Result: Invalid age
- Status: PASS

### TC02 - Free Ticket

Input: age = 3, isStudent = false

- D1: age < 0 = FALSE
- D2: age < 5 = TRUE
- Expected Result: Free
- Actual Result: Free
- Status: PASS

### TC03 - Student Ticket

Input: age = 20, isStudent = true

- D1: age < 0 = FALSE
- D2: age < 5 = FALSE
- D3: isStudent = TRUE
- Expected Result: $8 (student)
- Actual Result: $8 (student)
- Status: PASS

### TC04 - Regular Ticket

Input: age = 30, isStudent = false

- D1: age < 0 = FALSE
- D2: age < 5 = FALSE
- D3: isStudent = FALSE
- D4: age >= 60 = FALSE
- Expected Result: $12 (regular)
- Actual Result: $12 (regular)
- Status: PASS

### TC05 - Senior Ticket

Input: age = 60, isStudent = false

- D1: age < 0 = FALSE
- D2: age < 5 = FALSE
- D3: isStudent = FALSE
- D4: age >= 60 = TRUE
- Expected Result: $6 (senior)
- Actual Result: $6 (senior)
- Status: PASS

### Execution Results Summary

| Test Case ID | Expected Result | Actual Result | Status |
|---|---|---|---|
| TC01 | Invalid age | Invalid age | PASS |
| TC02 | Free | Free | PASS |
| TC03 | $8 (student) | $8 (student) | PASS |
| TC04 | $12 (regular) | $12 (regular) | PASS |
| TC05 | $6 (senior) | $6 (senior) | PASS |

Total Test Cases: 5
Passed: 5
Failed: 0

All five test cases produced the expected
results during testing.

## 5. Coverage Analysis

### 5.1 Statement Coverage

Statement coverage measures whether all
executable statements in the method have
been executed during testing.

The five return statements were covered as follows:

| Return Statement | Test Case | Result |
|---|---|---|
| Invalid age | TC01 | Executed |
| Free | TC02 | Executed |
| Student price | TC03 | Executed |
| Regular price | TC04 | Executed |
| Senior price | TC05 | Executed |

Statement Coverage = (5 / 5) x 100

Statement Coverage = 100%

### 5.2 Decision Coverage

Decision coverage checks whether every
decision has been tested with both True
and False outcomes.

| Decision | True Outcome | False Outcome |
|---|---|---|
| D1 (age < 0) | TC01 | TC02 |
| D2 (age < 5) | TC02 | TC03 |
| D3 (isStudent) | TC03 | TC04 |
| D4 (age >= 60) | TC05 | TC04 |

Total Decision Outcomes = 8
Executed Decision Outcomes = 8

Decision Coverage = (8 / 8) x 100

Decision Coverage = 100%

### 5.3 Overall Coverage Summary

| Coverage Type | Achieved |
|---|---|
| Statement Coverage | 100% |
| Decision Coverage | 100% |
| Total Test Cases | 5 |
| Passed | 5 |
| Failed | 0 |

The test suite achieved 100% statement
coverage and 100% decision coverage.


## 6. Test Summary and Conclusion

### Test Summary Report

Item Tested: getTicketPrice(int age, boolean isStudent)

Testing Approach: White-Box Testing using
Statement Coverage and Decision Coverage.

Total Test Cases: 5

Passed: 5

Failed: 0

Statement Coverage: 100%

Decision Coverage: 100%

Defects Found: None during the tests performed.

### Conclusion

The getTicketPrice() method was tested using
five test cases. All five test cases produced
the expected results.

The testing achieved 100% statement coverage
and 100% decision coverage. All five return
statements and all eight decision outcomes
were covered.

Based on the test execution, no failures were
observed. Therefore, the method passed the
designed test cases and is ready for integration
subject to further testing where necessary.


