## Bug Report – bug1.py
- **File Name**: `bug1.py` (fixed as `bug1_fixed.py`)
- **Summary**: Runtime `TypeError` caused by calling a function with a missing argument.
- **Root Cause**: Line 10 calls `sum(c)` with only one argument, while `sum(m, n)` requires two arguments (`m` and `n`).
- **Resolution**:
  - *AI Suggestion*: Change `e = sum(c)` to `e = sum(c, d)` so both required arguments are passed.
  - *Manual Edits*: None required.
- **Lesson Learned**: Always verify that function calls match the number of required parameters in the function definition, and avoid naming custom functions after Python built-ins like `sum()`.

## Bug Report – bug2.js
- **File Name**: `bug2.js` (fixed as `bug2_fixed.js`)
- **Summary**: Logical error in the age-check conditional allowing underage users.
- **Root Cause**: Line 5 used `if (age <= 21)` instead of `if (age >= 21)`, reversing the intended condition so `age = 15` evaluated to `true`.
- **Resolution**:
  - *AI Suggestion*: Change the comparison operator from `<=` to `>=`.
  - *Manual Edits*: Corrected an initial typo (`=>` arrow syntax) to `>=` and re-tested with `node bug2_fixed.js`.
- **Lesson Learned**: Double-check comparison operators (`>=` vs `<=` and never `=>`) and test conditional branches with both passing and failing inputs.

## Bug Report – bug3.py
- **File Name**: `bug3.py` (fixed as `bug3_fixed.py`)
- **Summary**: Syntax error preventing the script from running.
- **Root Cause**: Line 11 is missing the closing parenthesis in `print(e`.
- **Resolution**:
  - *AI Suggestion*: Add the missing closing parenthesis to make it `print(e)`.
  - *Manual Edits*: None required.
- **Lesson Learned**: Running code early and reading the exact line number in a `SyntaxError` traceback makes missing delimiters quick to spot and fix.

## Bug Report – bug4.java
- **File Name**: `bug4.java` (fixed as `bug4_fixed.java`)
- **Summary**: Off-by-one loop error causing an `ArrayIndexOutOfBoundsException`.
- **Root Cause**: The `for` loop used `i <= scores.length` instead of `i < scores.length`, attempting to access an index past the end of the 0-indexed array.
- **Resolution**:
  - *AI Suggestion*: Change the loop condition from `i <= scores.length` to `i < scores.length`.
  - *Manual Edits*: Renamed the public class from `bug4` to `bug4_fixed` so it matches the filename and compiles in Java.
- **Lesson Learned**: In 0-indexed languages like Java, loop bounds over arrays should use `< array.length` (not `<=`), and public class names must match their filenames.