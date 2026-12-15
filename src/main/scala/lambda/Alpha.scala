package lambda

import Term.*

def alphaRename(t: Term, z: String): Option[Term] = t match
  case Abstraction(x, b) if !freeVars(t).contains(z) => Some(Abstraction(z, substitute(b, x, Variable(z))))
  case _                                             => None