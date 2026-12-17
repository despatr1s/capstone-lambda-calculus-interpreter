# PROMPT-018: pretty printer
- Date: 2026-12-16
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: 2bbb55e
- Setup in effect: none
- Requirements addressed: L1-8

## Prompt (verbatim)
```text
package lambda

import scala.annotation.tailrec

enum NormResult:
  case Normal(term: Term, steps: Int)
  case LimitReached(term: Term, maxSteps: Int)

enum NormError:
  case InvalidLimit(limit: Int)

def normalize(t: Term, maxSteps: Int): Either[NormError, NormResult] =
  @tailrec
  def loop(current: Term, k: Int): NormResult =
    step(current) match
      case None =>
        NormResult.Normal(current, k)
      case Some(next) =>
        if k == maxSteps then NormResult.LimitReached(current, maxSteps)
        else loop(next, k + 1)

  if maxSteps < 0 then Left(NormError.InvalidLimit(maxSteps))
  else Right(loop(t, 0))
```

## Result
Skeleton of printTerm with an explicit stack (Printer.scala, commit 25d88fb).

## Manual changes afterwards
The author wrote asFunction, asArgument and loop.
