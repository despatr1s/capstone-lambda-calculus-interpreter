# PROMPT-009: stack-safe free variables
- Date: 2026-12-14
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: e8a780d
- Setup in effect: none
- Requirements addressed: L1-2, F-9

## Prompt (verbatim)
```text
package lambda

import Term.*

def freeVars(t: Term): Set[String] = t match

  // FV(x) = {x}
  case Variable(name) => Set(name)

  // FV(λx.M) = FV(M) \ {x}
  case Abstraction(param, body) => freeVars(body) - param

  // FV(M N) = FV(M) ∪ FV(N)
  case Application(function, argument) => freeVars(function) ++ freeVars(argument)
```

## Result
Skeleton of a tail-recursive freeVars with an explicit stack (FreeVars.scala).

## Manual changes afterwards
The author filled in the blanks.
