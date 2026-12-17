# PROMPT-024: remaining reference tests
- Date: 2026-12-16
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: c26e857
- Setup in effect: none
- Requirements addressed: T-6

## Prompt (verbatim)
```text
despatr1s_0@MacBook-Air-Ilya capstone-lambda-calculus-interpreter % sbt test
[info] welcome to sbt 1.12.14 (Eclipse Adoptium Java 21.0.13.1)
[info] loading global plugins from /Users/despatr1s_0/.sbt/1.0/plugins
[info] loading project definition from /Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/project
[info] loading settings for project root from build.sbt...
[info] set current project to lambda-interpreter (in build file:/Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/)
[info] compiling 9 Scala sources to /Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/target/scala-3.3.9/classes ...
[info] compiling 3 Scala sources to /Users/despatr1s_0/projects/capstone-lambda-calculus-interpreter/target/scala-3.3.9/test-classes ...
Test run lambda.Level1Suite started
lambda.Level1Suite: finished 0.175s
Test run lambda.Level1Suite finished: 0 failed, 0 ignored, 9 total 0.186s
[info] Passed: Total 9, Failed 0, Errors 0, Passed 9
[success] Total time: 4 s, completed 16 дек. 2026 г., 23:14:59
def v(n: String): Term = Variable(n)

def lam(params: List[String], body: Term): Term =
  params.foldRight(body)((p, acc) => Abstraction(p, acc))

def app(f: Term, args: Term*): Term =
  args.foldLeft(f)((acc, arg) => Application(acc, arg))
```

## Result
Terms and structure for REF3…REF13 (commit f38d5d6).

## Manual changes afterwards
The author translated the terms into code.
