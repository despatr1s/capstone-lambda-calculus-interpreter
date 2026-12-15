package lambda

import scala.util.control.TailCalls.*
import Term.*

private def substT(t: Term, x: String, s: Term): TailRec[Term] = t match
  case Variable(n)       => 
    if n == x then done(s) else done(t)

  case Application(f, a) =>
    tailcall(substT(f, x, s)).flatMap(nf => tailcall(substT(a, x, s)).map(na => Application(nf, na)))

  case Abstraction(y, _) if y == x =>
    done(t)
  case Abstraction(y, m) if !freeVars(s).contains(y) =>
    tailcall(substT(m, x, s)).map(nm => Abstraction(y, nm))
  case Abstraction(y, m) =>
    val avoid = freeVars(s) ++ freeVars(m) + x
    val z = freshName(y, avoid)
    tailcall(substT(m, y, Variable(z))).flatMap(renamedM =>
      tailcall(substT(renamedM, x, s)).map(finalM => Abstraction(z, finalM)))

def substitute(t: Term, x: String, s: Term): Term =
  substT(t, x, s).result