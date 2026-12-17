# PROMPT-015: alpha-equivalence
- Date: 2026-12-15
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: bee2811
- Setup in effect: none
- Requirements addressed: L1-4

## Prompt (verbatim)
```text
package lambda

import Term.*

def alphaRename(t: Term, z: String): Option[Term] = t match
  case Abstraction(x, b) if !freeVars(t).contains(z) => Some(Abstraction(z, substitute(b, x, Variable(z))))
  case _                                             => None
```

## Result
Guidance and skeleton for alphaEq (AlphaEq.scala).

## Manual changes afterwards
The author wrote sameVar and the loop.
