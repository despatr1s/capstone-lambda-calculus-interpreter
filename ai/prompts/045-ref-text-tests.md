# PROMPT-045: REF1-REF13 text tests
- Date: 2026-12-18
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai web app) / Sonnet 5.5
- Starting commit: 4fb2660
- Setup in effect: none
- Requirements addressed: T-6, P3-1, P3-2

## Prompt (verbatim)
```text
test("REF1 L3 basic beta-step text") {
assertEquals(TermParser.parse("(λx.x) y"), Right(RefTerms.ref1))
}
test("REF2 L3 ASCII lambda text") {
assertEquals(TermParser.parse("""(\x.x) y"""), Right(RefTerms.ref2))
}
test("REF3 L3 capture avoidance text") {
assertEquals(TermParser.parse("(λx.λy.x) y"), Right(RefTerms.ref3))
}
test("REF4 L3 capture avoidance sugar text") {
assertEquals(TermParser.parse("(λx y.y x) y"), Right(RefTerms.ref4))
}
test("REF5 L3 variable shadowing text") {
assertEquals(TermParser.parse("(λx.λx.x) y"), Right(RefTerms.ref5))
}
test("REF6 L3 reduction under abstraction text") {
assertEquals(TermParser.parse("λx.(λy.y) x"), Right(RefTerms.ref6))
}
test("REF7 L3 reduction in argument text") {
assertEquals(TermParser.parse("x ((λy.y) z)"), Right(RefTerms.ref7))
}
test("REF8 L3 step limit text") {
assertEquals(TermParser.parse("(λx.x x) (λx.x x)"), Right(RefTerms.ref8))
}
test("REF9 L3 normal order discards diverging argument text") {
assertEquals(TermParser.parse("(λx.y) ((λx.x x) (λx.x x))"), Right(RefTerms.ref9))
}
test("REF10 L3 S K K = I text") {
assertEquals(TermParser.parse("(λx y z.x z (y z)) (λx y.x) (λx y.x)"), Right(RefTerms.ref10))
}
test("REF11 L3 Church 2 + 2 text") {
assertEquals(TermParser.parse("(λm n f x.m f (n f x)) (λf x.f (f x)) (λf x.f (f x))"), Right(RefTerms.ref11))
}
test("REF12 L3 trailing lambda text") {
assertEquals(TermParser.parse("(λf.f λx.x) λy.y"), Right(RefTerms.ref12))
}
test("REF13 L3 factorial of 3 text") {
val input = "((λf.(λx.f (x x)) (λx.f (x x))) (λr n.(λn.n (λx.(λt f.f)) (λt f.t)) n (λf x.f x) ((λm n f.m (n f)) n (r ((λn f x.n (λg h.h (g f)) (λu.x) (λu.u)) n))))) (λf x.f (f (f x)))"
assertEquals(TermParser.parse(input), Right(RefTerms.ref13))
}
```

## Result
A review (an extra REF12 assertion with full parentheses) and a skeleton for P3-1 (given) and P3-2 (two blanks) with the Level3Suite imports.

## Manual changes afterwards
Wrote the two blanks of P3-2 myself; ran sbt test.
