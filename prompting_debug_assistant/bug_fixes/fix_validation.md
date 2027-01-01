## Bug 1 – bug1_fixed.py
**Test Command**: `python3 bug1_fixed.py`  
**Input**: `a = 5, b = 4`  
**Expected Output**: `31`  
**Actual Output**: `31` ✅  
**Validation Notes**: Ran the script without errors; `sum(c, d)` now receives both required arguments and prints the correct total (`9 + 22 = 31`).

## Bug 2 – bug2_fixed.js
**Test Command**: `node bug2_fixed.js`  
**Input**: `age = 15`  
**Expected Output**: `This is you age 15 let's see can you buy an alcohol or not` / `Now you will go through a check` / `I guess you are under 18, so u can't buy it yet. It is not allowed`  
**Actual Output**: `This is you age 15 let's see can you buy an alcohol or not` / `Now you will go through a check` / `I guess you are under 18, so u can't buy it yet. It is not allowed` ✅  
**Validation Notes**: Condition fixed to `age >= 21`. Verified logic sets `allowed = false` for `age = 15`.

## Bug 3 – bug3_fixed.py
**Test Command**: `python3 bug3_fixed.py`  
**Input**: `a = 5, b = 4`  
**Expected Output**: `31`  
**Actual Output**: `31` ✅  
**Validation Notes**: Added the missing closing parenthesis on `print(e)`. Script now parses and executes cleanly.

## Bug 4 – bug4_fixed.java
**Test Command**: `javac bug4_fixed.java && java bug4_fixed`  
**Input**: `scores = {80, 90, 75, 100, 85}`  
**Expected Output**: `Average score: 86.0`  
**Actual Output**: `Average score: 86.0` ✅  
**Validation Notes**: Loop condition fixed to `i < scores.length` to prevent `ArrayIndexOutOfBoundsException`. Class renamed from `bug4` to `bug4_fixed` to match the filename and allow compilation.