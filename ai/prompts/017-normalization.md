# PROMPT-017: normalization with step limit
- Date: 2026-12-15
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: 36064b6
- Setup in effect: none
- Requirements addressed: L1-7

## Prompt (verbatim)
```text
package lambda

import scala.util.control.TailCalls.*
import Term.*

private def stepT(t: Term): TailRec[Option[Term]] = t match
  case Variable(_) =>
    done(None)
  case Abstraction(x, b) =>
    tailcall(stepT(b)).map(_.map(b1 => Abstraction(x, b1)))
  case Application(Abstraction(x, b), a) =>
    done(Some(substitute(b, x, a)))
  case Application(f, a) =>
    tailcall(stepT(f)).flatMap(rf => rf match
        case Some(f1) => done(Some(Application(f1, a)))
        case None     => tailcall(stepT(a)).map(_.map(a1 => Application(f, a1))))

def step(t: Term): Option[Term] =
  stepT(t).result
```

## Result
Skeleton of normalize with NormResult and NormError.

## Manual changes afterwards
The author wrote loop.
