# Student Grade Calculator – Testing

## Test Case 1: Valid Marks

**Input:**
- Tamil: 90
- English: 85
- Mathematics: 95
- Science: 88
- Social Science: 92

**Expected Result:**
- Total: 450/500
- Average: 90.00
- Grade: A

**Status:** Passed

## Test Case 2: Invalid Marks

**Input:**
- Mathematics: 105

**Expected Result:**

```text
Invalid marks! Enter marks between 0 and 100.
```

**Status:** Passed

## Test Case 3: Zero Marks

**Input:**
- All five subjects: 0

**Expected Result:**
- Total: 0/500
- Average: 0.00
- Grade: F

**Status:** Passed

## Testing Summary

The program was tested using valid marks, invalid marks, and zero marks. The observed results matched the expected results.
