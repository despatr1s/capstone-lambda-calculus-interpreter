# PROMPT-019: term generator and first property
- Date: 2026-12-16
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: 910197b
- Setup in effect: none
- Requirements addressed: T-1, T-2, P1-1

## Prompt (verbatim)
```text
package lambda
import scala.annotation.tailrec
import Term.*
private type Item = Either[String, Term]
private def asFunction(t: Term): List[Item] = t match
case Abstraction(_, _) => List(Left("("), Right(t), Left(")"))
case _ => List(Right(t))
private def asArgument(t: Term): List[Item] = t match
case Abstraction(_, _) | Application(_, _) => List(Left("("), Right(t), Left(")"))
case _ => List(Right(t))
def printTerm(t: Term): String =
@tailrec
def loop(stack: List[Item], out: List[String]): String =
stack match
case Nil => out.reverse.mkString
case Left(text) :: rest => loop(rest, text :: out)
case Right(term) :: rest =>
term match
case Variable(n) => loop(rest, n :: out)
case Abstraction(x, b) => loop(Left("λ" + x + ".") :: Right(b) :: rest, out)
case Application(f, a) => loop(asFunction(f) ++ (Left(" ") :: asArgument(a)) ++ rest, out)
loop(List(Right(t)), Nil)
```

## Result
Skeletons of Generators.scala and Level1Suite.scala.

## Manual changes afterwards
The author wrote genTermOfSize.
