package lambda

import scala.annotation.tailrec
import Term.*

object TestHelpers:
  def hasRedex(t: Term): Boolean =
    @tailrec
    def loop(stack: List[Term]): Boolean =
      stack match
        case Nil => false
        case term :: rest =>
          term match
            case Application(Abstraction(_, _), _) => true
            case Application(f, a)                 => loop(f :: a :: rest)
            case Abstraction(_, b)                 => loop(b :: rest)
            case Variable(_)                       => loop(rest)

    loop(List(t))

  def v(n: String): Term = Variable(n)

  def lam(params: List[String], body: Term): Term =
    params.foldRight(body)((p, acc) => Abstraction(p, acc))

  def app(f: Term, args: Term*): Term =
    args.foldLeft(f)((acc, arg) => Application(acc, arg))
