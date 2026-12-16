package lambda

import munit.ScalaCheckSuite
import org.scalacheck.Prop.*
import Generators.*
import Term.*

class Level1Suite extends ScalaCheckSuite:

  property("P1-1 alpha-equivalence is reflexive") {
    forAll(genTerm) { t =>
      alphaEq(t, t)
    }
  }

  property("P1-1 alpha-renaming yields an alpha-equivalent term") {
    forAll(genAbs, genName) { (t, z) =>
      alphaRename(t, z) match
        case Some(u @ Abstraction(param, _)) =>
          param == z && alphaEq(t, u)
        case Some(_) =>
          false
        case None =>
          freeVars(t).contains(z)
    }
  }

  property("P1-2 substitution into a term without free x changes nothing") {
    forAll(genTerm, genName, genTerm) { (t, x, s) =>
      !freeVars(t).contains(x) ==> alphaEq(substitute(t, x, s), t)
    }
  }

  property("P1-3 free variables of a substitution") {
    forAll(genTerm, genName, genTerm) { (t, x, s) =>
      val result = freeVars(substitute(t, x, s))
      if freeVars(t).contains(x) then
        result == (freeVars(t) - x) ++ freeVars(s)
      else
        result == freeVars(t)
    }
  }
