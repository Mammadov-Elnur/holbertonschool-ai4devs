## Bug 1 – bug1.py
**Intended Behavior**: Define a helper function `sum(m, n)` to add two numbers, calculate `c = a + b` and `d = (a * 2) + (b * 3)`, add `c` and `d` together into `e`, and print the final result.  
**Issue Type**: Runtime exception.  
**Notes**: Line 10 calls `sum(c)` with only one argument instead of `sum(c, d)`, causing a `TypeError` because the second required argument `n` is missing.

## Bug 2 – bug2.js
**Intended Behavior**: Check whether a user's `age` is 21 or older, print a message saying whether they are allowed to buy alcohol, and set `allowed` to `true` or `false` accordingly.  
**Issue Type**: Logical error.  
**Notes**: Line 5 uses `age <= 21` instead of `age >= 21`, so the condition is reversed and allows underage users (`age = 15`) to buy alcohol.

## Bug 3 – bug3.py
**Intended Behavior**: Define a helper function `sum(m, n)` to add two numbers, compute `c`, `d`, and `e = sum(c, d)`, and print the value of `e`.  
**Issue Type**: Syntax error.  
**Notes**: Line 11 is missing the closing parenthesis in `print(e`, so the script fails to parse and cannot run.

## Bug 4 – bug4.java
**Intended Behavior**: Loop through all elements of the `scores` array, sum them into `total`, calculate the average, and print `"Average score: <average>"`.  
**Issue Type**: Off-by-one / loop logic error.  
**Notes**: The `for` loop uses `i <= scores.length` instead of `i < scores.length`, causing an `ArrayIndexOutOfBoundsException` on the last iteration.