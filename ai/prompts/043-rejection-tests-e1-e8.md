# PROMPT-043: rejection tests E1-E8 and reference terms
- Date: 2026-12-17
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai web app) / Sonnet 5.5
- Starting commit: 0f34976
- Setup in effect: none
- Requirements addressed: L3-4, T-6

## Prompt (verbatim)
```text
test("E1 L3 empty string") {
assert(TermParser.parse("").isLeft)
}
test("E2 L3 missing body") {
assert(TermParser.parse("λx.").isLeft)
}
test("E3 L3 missing parameter") {
assert(TermParser.parse("λ.x").isLeft)
}
test("E4 L3 missing dot") {
assert(TermParser.parse("λx y").isLeft)
}
test("E5 L3 unbalanced parenthesis") {
assert(TermParser.parse("(x").isLeft)
}
test("E6 L3 stray closing parenthesis") {
assert(TermParser.parse("x )").isLeft)
}
test("E7 L3 uppercase identifier") {
assert(TermParser.parse("X").isLeft)
}
test("E8 L3 digit is not an identifier") {
assert(TermParser.parse("1").isLeft)
}
```

## Result
A shared RefTerms.scala skeleton (with ref12 given) and a table of the REF1-REF13 input texts; the sample REF tests were also given.

## Manual changes afterwards
The author wrote E2-E8 (E1 was the given sample) and later all the REF tests; ran sbt test.
