package lambda

import scala.annotation.tailrec
import Term.*

private type Item = Either[String, Term]

private def asFunction(t: Term): List[Item] = t match
  case Abstraction(_, _) => List(Left("("), Right(t), Left(")"))
  case _                 => List(Right(t))

private def asArgument(t: Term): List[Item] = t match
  case Abstraction(_, _) | Application(_, _) => List(Left("("), Right(t), Left(")"))
  case _                                     => List(Right(t))

def printTerm(t: Term): String =
  @tailrec
  def loop(stack: List[Item], out: List[String]): String =
    stack match
      case Nil                => out.reverse.mkString
      case Left(text) :: rest => loop(rest, text :: out)
      case Right(term) :: rest =>
        term match
          case Variable(n)       => loop(rest, n :: out)
          case Abstraction(x, b) => loop(Left("λ" + x + ".") :: Right(b) :: rest, out)
          case Application(f, a) => loop(asFunction(f) ++ (Left(" ") :: asArgument(a)) ++ rest, out)

  loop(List(Right(t)), Nil)
