# PROMPT-036: level tags in test names
- Date: 2026-12-17
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai web app) / Sonnet 5.5
- Starting commit: b58f0f1
- Setup in effect: none
- Requirements addressed: T-7

## Prompt (verbatim)
```text
[screenshot: the repository opened in a private browser window]
despatr1s_0@MacBook-Air-Ilya capstone-lambda-calculus-interpreter % git status
On branch main
Your branch is up to date with 'origin/main'.

nothing to commit, working tree clean
```

## Result
sed commands that rename three tests in Level1Suite.scala and the matching name in README.md (commit "T-7: level tags in test names").

## Manual changes afterwards
Ran the commands and the grep checks, ran sbt test (24 passed).
