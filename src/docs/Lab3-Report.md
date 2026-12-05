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

To be completed.

## 4. Test Execution Results

To be completed.

## 5. Coverage Analysis

To be completed.

## 6. Conclusion

To be completed.
