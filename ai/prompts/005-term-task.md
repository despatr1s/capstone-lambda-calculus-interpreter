# PROMPT-005: Term ADT task
- Date: 2026-12-13
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: 72ca65d
- Setup in effect: none
- Requirements addressed: L1-1

## Prompt (verbatim)
```text
despatr1s_0@MacBook-Air-Ilya capstone-lambda-calculus-interpreter % git status
On branch main
No commits yet
Changes to be committed:
(use "git rm --cached <file>..." to unstage)
new file: .gitignore
new file: AI_USAGE.md
new file: README.md
new file: build.sbt
new file: project/build.properties
despatr1s_0@MacBook-Air-Ilya capstone-lambda-calculus-interpreter % git commit -m "Initial project skeleton"
[main (root-commit) 72ca65d] Initial project skeleton
5 files changed, 61 insertions(+)
create mode 100644 .gitignore
create mode 100644 AI_USAGE.md
create mode 100644 README.md
create mode 100644 build.sbt
create mode 100644 project/build.properties
despatr1s_0@MacBook-Air-Ilya capstone-lambda-calculus-interpreter % git push -u origin main
Enumerating objects: 8, done.
Counting objects: 100% (8/8), done.
Delta compression using up to 8 threads
Compressing objects: 100% (6/6), done.
Writing objects: 100% (8/8), 1.31 KiB | 1.31 MiB/s, done.
Total 8 (delta 0), reused 0 (delta 0), pack-reused 0
To https://github.com/despatr1s/capstone-lambda-calculus-interpreter.git
* [new branch] main -> main
branch 'main' set up to track 'origin/main'.
despatr1s_0@MacBook-Air-Ilya capstone-lambda-calculus-interpreter %
```

## Result
Task description and an enum example on another topic. Led to src/main/scala/lambda/Term.scala.

## Manual changes afterwards
The author wrote the enum.
