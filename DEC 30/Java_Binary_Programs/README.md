# Java Binary Programs

Eight beginner-friendly Java programs for binary and hexadecimal operations.

## Files
1. `01_BinaryAddition.java` — Adds two binary strings bit by bit with carry.
2. `02_BinarySubtractionTwoComplement.java` — Subtracts using 2's complement.
3. `03_DecimalToBinaryEvenOddOnes.java` — Converts decimal to binary and checks whether the number of 1s is even or odd.
4. `04_BinaryAdditionOverflow.java` — Adds two values at a fixed bit size and checks unsigned overflow.
5. `05_BinaryToDecimalManual.java` — Converts binary to decimal manually, without `Integer.parseInt()`.
6. `06_HexadecimalEvenOdd.java` — Checks parity using only the last hexadecimal digit.
7. `07_DecimalToBinaryConsecutiveOnes.java` — Converts decimal to binary and finds the maximum consecutive run of 1s.
8. `08_TwosComplementVerify.java` — Finds 2's complement and verifies the sum using the same bit size.

## How to run
Install a JDK, open a terminal in this folder, then compile and run one file at a time.

Example:
```bash
javac 01_BinaryAddition.java
java BinaryAddition
```

Use the matching filename/class name for each program. Inputs are expected to be binary digits (`0` and `1`) for binary questions, and hexadecimal digits (`0-9`, `A-F`) for the hexadecimal question.

## Notes
- These examples are designed for beginner-level positive/non-negative inputs.
- Program 4 checks **unsigned carry overflow** for the fixed bit size. Signed two's-complement overflow is a different check.
- Program 2 shows a fixed-width 2's-complement result; for signed interpretation, the result is negative when its leading bit is `1`, assuming the usual signed two's-complement range.
- Java `int` is used in the decimal conversion examples, so very large values are outside their intended range.
