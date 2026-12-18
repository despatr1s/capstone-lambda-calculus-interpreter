# PROMPT-047: P3-3 and P3-4 review, README rows
- Date: 2026-12-18
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai web app) / Sonnet 5.5
- Starting commit: 33ec3fb
- Setup in effect: none
- Requirements addressed: P3-3, P3-4, L3-3, L3-4, R-3

## Prompt (verbatim)
```text
private val genWs0: Gen[String] =
Gen.listOf(Gen.oneOf(" ", "\t", "\r", "\n")).map(_.mkString)
private val genWs1: Gen[String] =
for
c <- Gen.oneOf(" ", "\t", "\n")
rest <- genWs0
yield c + rest
private val genLam: Gen[String] = Gen.oneOf("λ", "\\")
// необов'язкові зайві дужки (0, 1 або 2 пари) із пробілами всередині
private def extraParens(g: Gen[String]): Gen[String] =
for
k <- Gen.choose(0, 2)
s <- g
l <- genWs0
r <- genWs0
yield (1 to k).foldLeft(s)((acc, _) => "(" + l + acc + r + ")")
private def parenthesized(s: String): String = "(" + s + ")"
private def wrapFunc(t: Term, s: String): String = t match
case Abstraction(_, _) => parenthesized(s)
case _ => s
private def wrapArg(t: Term, s: String): String = t match
case Abstraction(_, _) | Application(_, _) => parenthesized(s)
case _ => s
private def decorate(t: Term): Gen[String] =
extraParens(t match
case Variable(n) => Gen.const(n)
case Abstraction(x, b) =>
for
lam <- genLam
w1 <- genWs0
w2 <- genWs0
w3 <- genWs0
bs <- decorate(b)
yield lam + w1 + x + w2 + "." + w3 + bs
case Application(f, a) =>
for
fs <- decorate(f)
ws <- genWs1
as <- decorate(a)
yield wrapFunc(f, fs) + ws + wrapArg(a, as)
)
property("P3-3 extra parentheses, whitespace and backslash do not change the tree") {
val genPair =
for
t <- genTerm
s <- decorate(t)
l <- genWs0
r <- genWs0
yield (t, l + s + r)
forAll(genPair) { (t, s) =>
TermParser.parse(s) == Right(t)
}
}
property("P3-4 sugar: λx1 … xn.t equals λx1.….λxn.t") {
val genParams = Gen.nonEmptyListOf(genName)
forAll(genParams, genTerm) { (params, body) =>
val sugared = "λ" + params.mkString(" ") + "." + printTerm(body)
val expanded = params.map(p => s"λ$p.").mkString + printTerm(body)
val r = TermParser.parse(sugared)
r.isRight && r == TermParser.parse(expanded)
}
}
```

## Result
A review; a stronger last line for P3-4 (compare with a tree built by the test); a sample test for L3-3 and a description of the L3-4 test; ten README traceability rows and a design-decisions paragraph for the parser.

## Manual changes afterwards
Applied the stronger P3-4 assertion, wrote the L3-4 test myself, added the README rows; sbt test passed (61).
