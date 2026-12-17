# AI review of PR #2 (multiply, divide)

Reviewer: AI assistant (first-pass filter), prompt: review the diff with the 6 areas of review-checklist.md.

| # | Area | Finding | Decision |
|---|------|---------|----------|
| 1 | Correctness | divide(Integer.MIN_VALUE, -1) overflows and silently returns Integer.MIN_VALUE; no test documents this. | Accept: add a test that documents the behavior. |
| 2 | Readability | Class Javadoc still says multiply/divide "will be added in PR #1", which is now outdated. | Accept: update the Javadoc. |
| 3 | Tests | divideByZeroThrows checks only the exception type, not the message. | Reject: the type is the contract; the Mongolian message text is not part of the API and would make the test brittle. |
| 4 | Design | IllegalArgumentException instead of ArithmeticException for division by zero. | Reject: the starter TODO explicitly requires IllegalArgumentException. |
| 5 | Security | No input validation on a and b. | Reject (false alarm): ints are validated by the type; the only invalid value (b == 0) is already handled. |
| 6 | Process | PR is small (about 80 changed lines of Java) and description has what/why/how. | No action: passes. |

False-alarm rate: 3 of 5 actionable findings (#3, #4, #5) rejected, i.e. well above the ~25% mentioned in Lecture 15.
