# PROMPT-012: capture-avoiding substitution
- Date: 2026-12-14
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: 11a840b
- Setup in effect: none
- Requirements addressed: L1-5

## Prompt (verbatim)
```text
package lambda

import scala.annotation.tailrec

def freshName(base: String, avoid: Set[String]): String =
  @tailrec
  def loop(n: Int): String =
    val candidate = base + n
    if avoid.contains(candidate) then loop(n + 1)
    else candidate

  loop(1)
```

## Result
Explanation and a TailCalls skeleton with blanks (Substitution.scala).

## Manual changes afterwards
The author filled in the branches.
