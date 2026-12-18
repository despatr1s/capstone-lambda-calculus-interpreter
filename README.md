# Untyped Lambda Calculus Interpreter (Scala 3)

## Team

Solo project.

| Name | GitHub | Git author name / email | Directions covered |
|---|---|---|---|
| Illia Andriievskyi | despatr1s | Illia Andriievskyi / i.andriievskyi1@gmail.com |  Lambda calculus and Scala 3 |

## Claimed levels

- Level 1
- Level 3

## Traceability table

| Requirement | Implementation (file → symbol) | Tests (file → test name) | Owner |
|---|---|---|---|
| L1-1 | src/main/scala/lambda/Term.scala → Term | Level1Suite.scala → "REF1 L1 basic beta-step" | @despatr1s |
| L1-2 | src/main/scala/lambda/FreeVars.scala → freeVars | Level1Suite.scala → "P1-3 free variables of a substitution" | @despatr1s |
| L1-3 | src/main/scala/lambda/Alpha.scala → alphaRename | Level1Suite.scala → "P1-1 alpha-renaming yields an alpha-equivalent term" | @despatr1s |
| L1-4 | src/main/scala/lambda/AlphaEq.scala → alphaEq | Level1Suite.scala → "P1-1 alpha-equivalence is reflexive" | @despatr1s |
| L1-5 | src/main/scala/lambda/Substitution.scala → substitute | Level1Suite.scala → "P1-2 substitution into a term without free x changes nothing", "P1-3 free variables of a substitution" | @despatr1s |
| L1-6 | src/main/scala/lambda/Reduce.scala → step | Level1Suite.scala → "P1-4 a beta-step never introduces free variables", "P1-5 step returns None exactly when there is no redex" | @despatr1s |
| L1-7 | src/main/scala/lambda/Normalize.scala → normalize | Level1Suite.scala → "P1-6 normalization respects the limit", "REF8 L1 step limit" | @despatr1s |
| L1-8 | src/main/scala/lambda/Printer.scala → printTerm | Level1Suite.scala → "L1 printer parenthesization (L1-8)" | @despatr1s |
| P1-1 | n/a | Level1Suite.scala → "P1-1 alpha-equivalence is reflexive", "P1-1 alpha-renaming yields an alpha-equivalent term" | @despatr1s |
| P1-2 | n/a | Level1Suite.scala → "P1-2 substitution into a term without free x changes nothing" | @despatr1s |
| P1-3 | n/a | Level1Suite.scala → "P1-3 free variables of a substitution" | @despatr1s |
| P1-4 | n/a | Level1Suite.scala → "P1-4 a beta-step never introduces free variables" | @despatr1s |
| P1-5 | n/a | Level1Suite.scala → "P1-5 step returns None exactly when there is no redex", "P1-5 normalizing a term without a redex returns it unchanged with k = 0" | @despatr1s |
| P1-6 | n/a | Level1Suite.scala → "P1-6 normalization respects the limit" | @despatr1s |
| P1-7 | n/a | Level1Suite.scala → "P1-7 evaluation is invariant under alpha-equivalence" | @despatr1s |
| L3-1 | src/main/scala/lambda/TermParser.scala → TermParser | Level3Suite.scala → "REF1 L3 basic beta-step text" | @despatr1s |
| L3-2 | src/main/scala/lambda/TermParser.scala → parse | Level3Suite.scala → "P3-3 extra parentheses, whitespace and backslash do not change the tree", "REF12 L3 trailing lambda text" | @despatr1s |
| L3-3 | src/main/scala/lambda/TermParser.scala → parse | Level3Suite.scala → "L3 sugar and parentheses leave no trace (L3-3)", "P3-4 sugar: λx1 … xn.t equals λx1.….λxn.t" | @despatr1s |
| L3-4 | src/main/scala/lambda/TermParser.scala → ParseError, parse | Level3Suite.scala → "L3 error carries offset and message (L3-4)", "E6 L3 stray closing parenthesis" | @despatr1s |
| L3-5 | src/main/scala/lambda/TermParser.scala → parse | Level3Suite.scala → "P3-2 parse is total and its result is consistent" | @despatr1s |
| L3-6 | src/main/scala/lambda/Printer.scala → printTerm | Level3Suite.scala → "P3-1 round trip: parse(print(t)) == Right(t)" | @despatr1s |
| P3-1 | n/a | Level3Suite.scala → "P3-1 round trip: parse(print(t)) == Right(t)" | @despatr1s |
| P3-2 | n/a | Level3Suite.scala → "P3-2 parse is total and its result is consistent" | @despatr1s |
| P3-3 | n/a | Level3Suite.scala → "P3-3 extra parentheses, whitespace and backslash do not change the tree" | @despatr1s |
| P3-4 | n/a | Level3Suite.scala → "P3-4 sugar: λx1 … xn.t equals λx1.….λxn.t" | @despatr1s |

## Design decisions

- **Fresh names (F-7).** `freshName(base, avoid)` is a pure function: it splits `base` into a stem and its trailing primes, tries `stem + 1 + primes`, `stem + 2 + primes`, ... and returns the first candidate that is not in `avoid`, so `x'` becomes `x1'`, which is still a valid identifier. Substitution computes `avoid` as ...- **Negative step limit (L1-7).** `normalize` returns `Left(NormError.InvalidLimit(limit))` for a negative limit; no exception is thrown.
- **Stack safety (F-8, F-9).** `freeVars`, `alphaEq` and `printTerm` traverse the term with an explicit immutable stack and a `@tailrec` loop. `substitute` and `step` use `scala.util.control.TailCalls`. The normalization loop is `@tailrec`. Tests with a term of depth 100 000 and a limit of 100 000 steps check this.
- **Parser (L3).** Built from `cats-parse` combinators in `TermParser`. `lambda` is tried before `app`; `app` is `atom+` followed by an optional trailing `lambda`, folded left. Whitespace is consumed after every token and before the first one. `parse` uses `parseAll`, so trailing input is an error; `ParseError` carries the failure offset and a message.


## Build and test

```
sbt compile
sbt test
```
