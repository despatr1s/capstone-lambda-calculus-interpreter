# PROMPT-026: stack safety tests
- Date: 2026-12-16
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: f38d5d6
- Setup in effect: none
- Requirements addressed: F-8, F-9

## Prompt (verbatim)
```text
я ось це ще забув.
def genVariant(t: Term): Gen[Term] = t match
  case Variable(_) => Gen.const(t)
  case Application(f, a) =>
    for
      f1 <- genVariant(f)
      a1 <- genVariant(a)
    yield Application(f1, a1)
  case Abstraction(x, b) =>
    for
      b1 <- genVariant(b)
      z  <- genName
    yield alphaRename(Abstraction(x, b1), z).getOrElse(Abstraction(x, b1))
```

## Result
Skeleton of the stack safety tests.

## Manual changes afterwards
The author filled in the blanks.
