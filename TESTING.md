# HydraTrack – Testing Documentation

## 1. Testing Objective

The purpose of testing is to ensure that HydraTrack calculates water intake correctly, displays accurate progress, saves records and handles invalid inputs without crashing.

## 2. Test Cases

### A. Normal Test Cases

| Test ID | Input / Condition | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| TC01 | Target: 2000 ml, Cup: 250 ml, Cups: 2, Previous intake: 0 ml | Total: 500 ml, Remaining: 1500 ml, Progress: 25%, Low Progress | To be tested | Pending |
| TC02 | Target: 2000 ml, Cup: 250 ml, Cups: 3, Previous intake: 500 ml | Total: 1250 ml, Remaining: 750 ml, Progress: 62.5%, In Progress | To be tested | Pending |
| TC03 | Target: 2000 ml, Cup: 200 ml, Cups: 3, Previous intake: 1200 ml | Total: 1800 ml, Remaining: 200 ml, Progress: 90%, In Progress | To be tested | Pending |
| TC04 | Target: 2000 ml, Cup: 250 ml, Cups: 6, Previous intake: 500 ml | Total: 2000 ml, Remaining: 0 ml, Progress: 100%, Target Achieved | To be tested | Pending |

### B. Boundary Test Cases

| Test ID | Input / Condition | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| TC05 | Target: 10000 ml, Cup: 150 ml, Cups: 1 | Input accepted; Total: 150 ml, Remaining: 9850 ml | To be tested | Pending |
| TC06 | Target: 10000 ml, Cup: 500 ml, Cups: 50 | Input accepted; Total: 25000 ml, Remaining: 0 ml, Target Achieved | To be tested | Pending |

### C. Invalid Test Cases

| Test ID | Input / Condition | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| TC07 | Daily target: 0 ml | Input rejected with an error message | To be tested | Pending |
| TC08 | Number of cups: 51 | Input rejected with an error message | To be tested | Pending |

## 3. Testing Conclusion

The test cases are designed to verify the calculation process, progress status, input boundaries and invalid-input handling of HydraTrack.

The application should only be considered to have passed a test when the actual result matches the expected result.
