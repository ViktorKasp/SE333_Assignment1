Name: Viktor Kasprzycki  
Course: SE333  
Assignment: A1 - Specification Testing

---

## Part 1 — Boundary Analysis

### Q1 (Multiple Choice)
Condition: `numberOfPoints <= 570`

- On-point: 570
- Off-point: 571

**Answer:** A (On = 570, Off = 571)

**Justification:**  
570 is the largest value that still satisfies the condition. 571 is the nearest value that violates it.

---

### Q2 (Short Answer)
Condition: `x == 10`

- On-point: 10
- Off-points: 9 and 11

**Explanation:**  
Equality has exactly one value that makes it true (10). The closest false values are one step below and above.

---

### Q3 (Short Answer: Additional Boundary / Corner Cases)

Additional cases a tester should consider based on reasonable assumptions about the program:

- Letter string wrong length: `""`, `"C"`, `"CCC"`
- Whitespace in letters: `" C"`, `"M "`, `"C\t"`
- Null letters input
- Lowercase letters: `"cm"`, `"Cm"`
- Non-letter characters: `"C1"`, `"M!"`
- Mixed validity combinations (valid number + invalid letters, invalid number + valid letters)
- Extreme integer values: `Integer.MIN_VALUE`, `Integer.MAX_VALUE`
- Boundary-adjacent letters: `"BB"` (below `C`), `"NN"` (above `M`)

These cases help exercise assumptions about input validation, formatting, and robustness.

---

## Part 2 — Specification-Based Testing (JUnit 5)

### Files
- `src/main/java/org/example/NumberUtils.java`  
  (Provided by the instructor and not modified)

- `src/test/java/org/example/NumberUtilsTest.java`  
  (JUnit 5 test class written for this assignment)

### Testing Approach
Specification-based testing was applied using input partitioning and boundary analysis.  
All tests follow the AAA (Arrange–Act–Assert) structure.

### Test Coverage Includes
- Null inputs return `null`
- Empty input lists treated as representing zero
- Valid digit boundaries (0 and 9)
- Invalid digits throw `IllegalArgumentException`
- Different length inputs
- Carry behavior
- Removal of leading zeros in the result

---

## Part 3 — Bug Check

### Bug: Zero Output Representation Ambiguity

**Failing Test:** `add_bothEmpty_returnsZeroList`

**Input:**  
`left = []`, `right = []`

**Expected (based on specification-based assumption):**  
Since an empty list represents the number 0, the result of adding two empty lists should represent zero as a digit list: `[0]`.

**Actual (observed behavior):**  
The method returns an empty list `[]`.

**Why this is a problem:**  
The specification states that empty input lists mean 0, but it does not clearly define how the output should represent 0.  
Many digit-list representations expect a canonical non-empty representation (`[0]`).  
This ambiguity may cause errors in client code that assumes the result always contains at least one digit.

**Conclusion:**  
The observed behavior reveals either a defect or a missing clarification in the specification regarding how zero should be represented in the output.

---

## Collaboration Policy

Collaborators consulted: None