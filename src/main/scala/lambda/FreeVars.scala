package lambda

import scala.annotation.tailrec
import Term.*

def freeVars(t: Term): Set[String] =
  @tailrec
  def loop(stack: List[(Term, Set[String])], acc: Set[String]): Set[String] =
    stack match
      case Nil => acc
      case (term, bound) :: rest =>
        term match
          case Variable(name) =>
            loop(rest, acc ++ (Set(name) -- bound))
          case Abstraction(p, b) =>
            loop((b, bound + p) :: rest, acc)
          case Application(f, a) =>
            loop((f, bound) :: (a, bound) :: rest, acc)

  loop(List((t, Set.empty)), Set.empty)
