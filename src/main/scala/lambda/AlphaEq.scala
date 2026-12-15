package lambda

import scala.annotation.tailrec
import Term.*

private def sameVar(a: String, b: String, envL: List[String], envR: List[String]): Boolean =
  val idxL = envL.indexOf(a)
  val idxR = envR.indexOf(b)
  (idxL >= 0 && idxL == idxR) || (idxL == -1 && idxR == -1 && a == b)

def alphaEq(t: Term, u: Term): Boolean =
  @tailrec
  def loop(stack: List[(Term, Term, List[String], List[String])]): Boolean =
    stack match
      case Nil => true
      case (l, r, envL, envR) :: rest =>
        (l, r) match
          case (Variable(a), Variable(b)) if sameVar(a, b, envL, envR) =>
            loop(rest)
          case (Abstraction(x, b), Abstraction(y, c)) =>
            loop((b, c, x :: envL, y :: envR) :: rest)
          case (Application(f, a), Application(g, h)) =>
            loop((f, g, envL, envR) :: (a, h, envL, envR) :: rest)
          case _ => false

  loop(List((t, u, Nil, Nil)))
