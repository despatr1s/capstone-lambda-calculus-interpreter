# PROMPT-032: script to fill dates and hashes in the prompt log
- Date: 2026-12-17
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai web app) / Sonnet 5.5
- Starting commit: b1f1bd0
- Setup in effect: none
- Requirements addressed: A-4, A-5

## Prompt (verbatim)
```text
despatr1s_0@MacBook-Air-Ilya capstone-lambda-calculus-interpreter % git log --format='%h %ad %s' --date=short --reverse
72ca65d 2026-12-13 Initial project skeleton
e8a780d 2026-12-14 L1-1: Term ADT
11a840b 2026-12-14 L1-2: stack-safe freeVars
b78fd82 2026-12-14 F-7: freshName
bee2811 2026-12-15 L1-5: capture-avoiding substitution
9254316 2026-12-15 L1-3: alphaRename
36064b6 2026-12-15 L1-4: alphaEq
2bbb55e 2026-12-15 L1-6: one beta-step in normal order
910197b 2026-12-16 L1-7: normalize with step limit
25d88fb 2026-12-16 L1-8: printer
c26e857 2026-12-16 P1-1..P1-3 property tests
e31c310 2026-12-16 REF1 and test builders
56e0bdd 2026-12-16 REF3-REF9 reference tests
9676b14 2026-12-16 REF10, REF11 reference tests
f38d5d6 2026-12-16 REF tests pass
f69df66 2026-12-16 P1-7: invariance under alpha-equivalence
ba8c5a8 2026-12-17 F-8, F-9 stack-safety tests
b1f1bd0 2026-12-17 README: traceability with exact test names; L1-8 printer test
```

## Result
fill_prompts.py, a script that put dates and starting commits into ai/prompts/001-030.

## Manual changes afterwards
Ran the script and checked the result.
