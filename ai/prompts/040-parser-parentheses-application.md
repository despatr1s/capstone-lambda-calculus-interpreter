# PROMPT-040: parentheses and application
- Date: 2026-12-17
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai web app) / Sonnet 5.5
- Starting commit: 9d4e09c
- Setup in effect: none
- Requirements addressed: L3-2, L3-3

## Prompt (verbatim)
```text
// ident ::= lower { letter | digit | "_" } { "'" }
private val ident: Parser[String] = (lower ~ idChar.rep0 ~ prime.rep0).string
despatr1s_0@MacBook-Air-Ilya capstone-lambda-calculus-interpreter % sbt test
[info] welcome to sbt 1.12.14 (Eclipse Adoptium Java 21.0.13.1)
[info] loading global plugins from /Users/despatr1s_0/.sbt/1.0/plugins
[info] loading project definition from /Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/project
[info] loading settings for project root from build.sbt...
[info] set current project to lambda-interpreter (in build file:/Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/)
[info] compiling 10 Scala sources to /Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/target/scala-3.3.9/classes ...
[info] compiling 4 Scala sources to /Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/target/scala-3.3.9/test-classes ...
Test run lambda.Level3Suite started
lambda.Level3Suite: finished 0.239s
Test run lambda.Level3Suite finished: 0 failed, 0 ignored, 2 total 0.282s
Test run lambda.Level1Suite started
lambda.Level1Suite: finished 0.585s
Test run lambda.Level1Suite finished: 0 failed, 0 ignored, 24 total 0.624s
[info] Passed: Total 26, Failed 0, Errors 0, Passed 26
[success] Total time: 5 s, completed 17 дек. 2026 г., 23:18:48
```

## Result
A review of ident, a TermParser.scala change for parentheses and left-associative application with one blank (reduceLeft), and three tests.

## Manual changes afterwards
Wrote the reduceLeft line myself; the three tests were added as given; sbt test passed (29).
