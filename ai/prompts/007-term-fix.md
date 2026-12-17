# PROMPT-007: Term application case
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
  case Variable(name: String)
  case Abstraction(variable_name: String, body: Term)
  case Using(function: String, arguement: Term)
```

## Result
Review: function must be a Term; naming fixes.

## Manual changes afterwards
The author applied the fixes.
