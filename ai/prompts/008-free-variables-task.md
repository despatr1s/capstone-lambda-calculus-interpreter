# PROMPT-008: free variables task
- Date: 2026-12-14
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: 72ca65d
- Setup in effect: none
- Requirements addressed: L1-2

## Prompt (verbatim)
```text
package lambda

enum Term:
  case Variable(name: String)
  case Abstraction(param: String, body: Term)
  case Application(function: Term, arguement: Term)
```

## Result
Term accepted; freeVars task and data structure guidance.

## Manual changes afterwards
The author wrote the first freeVars.
