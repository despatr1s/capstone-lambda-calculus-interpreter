# PROMPT-013: substitution abstraction cases
- Date: 2026-12-15
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: b78fd82
- Setup in effect: none
- Requirements addressed: L1-5

## Prompt (verbatim)
```text
я правильно роблю?
case Abstraction(y, _) if y == x =>
  done(t)
case Abstraction(y, m) if !freeVars(s).contains(y) =>
  tailcall(substT(m, x, s)).map(nm => Abstraction(y, nm))
```

## Result
Review of the abstraction cases written as separate match cases.

## Manual changes afterwards
The author completed the remaining case.
