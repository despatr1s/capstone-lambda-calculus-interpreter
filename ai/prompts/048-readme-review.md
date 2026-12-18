# PROMPT-048: README review and fresh-name paragraph
- Date: 2026-12-18
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai web app) / Sonnet 5.5
- Starting commit: ffacffb
- Setup in effect: none
- Requirements addressed: R-3, R-4

## Prompt (verbatim)
```text
despatr1s_0@MacBook-Air-Ilya capstone-lambda-calculus-interpreter % git --no-pager diff README.md
diff --git a/README.md b/README.md
index 8d6313b..48b2365 100644
--- a/README.md
+++ b/README.md
@@ -11,6 +11,7 @@ Solo project.
 ## Claimed levels
 
 - Level 1
+- Level 3
 
 ## Traceability table
 
@@ -31,12 +32,23 @@ Solo project.
 | P1-5 | n/a | Level1Suite.scala → "P1-5 step returns None exactly when there is no redex", "P1-5 normalizing a term without a redex returns it unchanged with k = 0" | @despatr1s |
 | P1-6 | n/a | Level1Suite.scala → "P1-6 normalization respects the limit" | @despatr1s |
 | P1-7 | n/a | Level1Suite.scala → "P1-7 evaluation is invariant under alpha-equivalence" | @despatr1s |
+| L3-1 | src/main/scala/lambda/TermParser.scala → TermParser | Level3Suite.scala → "REF1 L3 basic beta-step text" | @despatr1s |
+| L3-2 | src/main/scala/lambda/TermParser.scala → parse | Level3Suite.scala → "P3-3 extra parentheses, whitespace and backslash do not change the tree", "REF12 L3 trailing lambda text" | @despatr1s |
+| L3-3 | src/main/scala/lambda/TermParser.scala → parse | Level3Suite.scala → "L3 sugar and parentheses leave no trace (L3-3)", "P3-4 sugar: λx1 … xn.t equals λx1.….λxn.t" | @despatr1s |
+| L3-4 | src/main/scala/lambda/TermParser.scala → ParseError, parse | Level3Suite.scala → "L3 error carries offset and message (L3-4)", "E6 L3 stray closing parenthesis" | @despatr1s |
+| L3-5 | src/main/scala/lambda/TermParser.scala → parse | Level3Suite.scala → "P3-2 parse is total and its result is consistent" | @despatr1s |
+| L3-6 | src/main/scala/lambda/Printer.scala → printTerm | Level3Suite.scala → "P3-1 round trip: parse(print(t)) == Right(t)" | @despatr1s |
+| P3-1 | n/a | Level3Suite.scala → "P3-1 round trip: parse(print(t)) == Right(t)" | @despatr1s |
+| P3-2 | n/a | Level3Suite.scala → "P3-2 parse is total and its result is consistent" | @despatr1s |
+| P3-3 | n/a | Level3Suite.scala → "P3-3 extra parentheses, whitespace and backslash do not change the tree" | @despatr1s |
+| P3-4 | n/a | Level3Suite.scala → "P3-4 sugar: λx1 … xn.t equals λx1.….λxn.t" | @despatr1s |
 
 ## Design decisions
 
 - **Fresh names (F-7).** `freshName(base, avoid)` is a pure function: it tries `base + 1`, `base + 2`, ... and returns the first candidate that is not in `avoid`. Substitution computes `avoid` as `FV(s) ∪ FV(body) ∪ {x}`, so the new name cannot capture a free variable and cannot be hit by the second substitution.
 - **Negative step limit (L1-7).** `normalize` returns `Left(NormError.InvalidLimit(limit))` for a negative limit; no exception is thrown.
 - **Stack safety (F-8, F-9).** `freeVars`, `alphaEq` and `printTerm` traverse the term with an explicit immutable stack and a `@tailrec` loop. `substitute` and `step` use `scala.util.control.TailCalls`. The normalization loop is `@tailrec`. Tests with a term of depth 100 000 and a limit of 100 000 steps check this.
+- **Parser (L3).** Built from `cats-parse` combinators in `TermParser`. `lambda` is tried before `app`; `app` is `atom+` followed by an optional trailing `lambda`, folded left. Whitespace is consumed after every token and before the first one. `parse` uses `parseAll`, so trailing input is an error; `ParseError` carries the failure offset and a message.
 
 
 ## Build and test
```

## Result
A corrected Fresh names paragraph for the README (x' becomes x1'), a shell check that every quoted test name in README.md exists in the tests, and the commit commands.

## Manual changes afterwards
Applied the README change and ran the check.
