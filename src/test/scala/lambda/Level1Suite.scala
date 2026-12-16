package lambda

import munit.ScalaCheckSuite
import org.scalacheck.Gen
import org.scalacheck.Prop.*
import Generators.*
import TestHelpers.*
import NormResult.*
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

  property("P1-4 a beta-step never introduces free variables") {
    forAll(genTerm) { t =>
      step(t) match
        case Some(t1) => freeVars(t1).subsetOf(freeVars(t))
        case None     => true
    }
  }

  property("P1-5 step returns None exactly when there is no redex") {
    forAll(genTerm) { t =>
      step(t).isEmpty == !hasRedex(t)
    }
  }

  property("P1-5 normalizing a term without a redex returns it unchanged with k = 0") {
    forAll(genTerm, Gen.choose(0, 20)) { (t, n) =>
      !hasRedex(t) ==> (normalize(t, n) == Right(Normal(t, 0)))
    }
  }

  property("P1-6 normalization respects the limit") {
    forAll(genTerm, Gen.choose(0, 30)) { (t, n) =>
      normalize(t, n) match
        case Right(Normal(r, k))       => k <= n && !hasRedex(r)
        case Right(LimitReached(r, m)) => m == n && hasRedex(r)
        case Left(_)                   => false
    }
  }

  private def checkNormal(t: Term, steps: Int, expected: Term): Unit =
    normalize(t, 10000) match
      case Right(Normal(r, k)) =>
        assertEquals(k, steps)
        assert(alphaEq(r, expected), s"got ${printTerm(r)}")
      case other => fail(s"unexpected: $other")

  test("REF1 L1 basic beta-step") {
    val t = app(lam(List("x"), v("x")), v("y"))
    checkNormal(t, 1, v("y"))
  }
