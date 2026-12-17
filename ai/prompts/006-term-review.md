# PROMPT-006: Term ADT review
- Date: 2026-12-14
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: 72ca65d
- Setup in effect: none
- Requirements addressed: L1-1

## Prompt (verbatim)
```text
package lambda

enum Term:
  case Variable
  case Abstraction
  case Using
```

## Result
Review of the first version of Term.scala.

## Manual changes afterwards
The author changed the field types.
