# PROMPT-010: free variables nesting depth
- Date: 2026-12-14
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: e8a780d
- Setup in effect: none
- Requirements addressed: L1-2, F-10

## Prompt (verbatim)
```text
package lambda
import scala.annotation.tailrec
import Term.*
def freeVars(t: Term): Set[String] =
@tailrec
def loop(stack: List[(Term, Set[String])], acc: Set[String]): Set[String] =
stack match
case Nil => acc
case (term, bound) :: rest =>
term match
case Variable(name) =>
if bound.contains(name) then loop(rest, acc)
else loop(rest, acc + name)
case Abstraction(p, b) =>
loop((b, bound + p) :: rest, acc)
case Application(f, a) =>
loop((f, bound) :: (a, bound) :: rest, acc)
loop(List((t, Set.empty)), Set.empty)
```

## Result
Guidance on reducing match/if depth.

## Manual changes afterwards
The author restructured the function.
