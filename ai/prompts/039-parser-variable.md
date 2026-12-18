# PROMPT-039: parser for a single variable
- Date: 2026-12-17
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai web app) / Sonnet 5.5
- Starting commit: 9d4e09c
- Setup in effect: none
- Requirements addressed: L3-1, L3-5

## Prompt (verbatim)
```text
despatr1s_0@MacBook-Air-Ilya capstone-lambda-calculus-interpreter % sbt compile
[info] welcome to sbt 1.12.14 (Eclipse Adoptium Java 21.0.13.1)
[info] loading global plugins from /Users/despatr1s_0/.sbt/1.0/plugins
[info] loading project definition from /Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/project
[info] loading settings for project root from build.sbt...
[info] set current project to lambda-interpreter (in build file:/Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/)
[info] Executing in batch mode. For better performance use sbt's shell
[info] Updating lambda-interpreter_3
https://repo1.maven.org/maven2/org/typelevel/cats-parse_3/1.1.0/cats-parse_3-1.1.0.pom
  100,0% [##########] 3,1 KiB (8,2 KiB / s)
https://repo1.maven.org/maven2/org/typelevel/cats-core_3/2.12.0/cats-core_3-2.12.0.pom
  100,0% [##########] 6,4 KiB (151,9 KiB / s)
https://repo1.maven.org/maven2/org/typelevel/cats-kernel_3/2.12.0/cats-kernel_3-2.12.0.pom
  100,0% [##########] 6,0 KiB (158,2 KiB / s)
[info] Resolved lambda-interpreter_3 dependencies
[info] Fetching artifacts of lambda-interpreter_3
https://repo1.maven.org/maven2/org/typelevel/cats-parse_3/1.1.0/cats-parse_3-1.1.0.jar
  100,0% [##########] 542,0 KiB (5,5 MiB / s)
https://repo1.maven.org/maven2/org/typelevel/cats-kernel_3/2.12.0/cats-kernel_3-2.12.0.jar
  100,0% [##########] 1,5 MiB (4,0 MiB / s)
[info] Fetched artifacts of lambda-interpreter_3
[info] compiling 9 Scala sources to /Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/target/scala-3.3.9/classes ...
[success] Total time: 5 s, completed 17 дек. 2026 г., 23:11:04
```

## Result
A TermParser.scala skeleton for a variable with one blank (ident) and two tests in Level3Suite.scala.

## Manual changes afterwards
Wrote the ident parser myself, ran sbt test (26 passed).
