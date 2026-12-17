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
    forAll(genTerm, Gen.oneOf(Gen.choose(0, 2), Gen.choose(0, 30)).flatMap(identity)) { (t, n) =>
      normalize(t, n) match
        case Right(Normal(r, k))       => k <= n && !hasRedex(r)
        case Right(LimitReached(r, m)) => m == n && hasRedex(r)
        case Left(_)                   => false
    }
  }

  property("P1-7 evaluation is invariant under alpha-equivalence") {
    val genPair = genTerm.flatMap(t => genVariant(t).map(u => (t, u)))
    forAll(genPair, Gen.choose(0, 30)) { (pair, n) =>
      val (t, u) = pair
      (normalize(t, n), normalize(u, n)) match
        case (Right(Normal(r1, k1)), Right(Normal(r2, k2))) => k1 == k2 && alphaEq(r1, r2)
        case (Right(LimitReached(r1, m1)), Right(LimitReached(r2, m2))) => m1 == m2 && alphaEq(r1, r2)
        case _ => false
    }
  }

  private def deepAbs(n: Int): Term =
    (1 to n).foldLeft(v("x"))((acc, _) => Abstraction("y", acc))

  test("L1 F-9 deep term does not overflow the stack") {
    val t = deepAbs(100000)
    assertEquals(freeVars(t), Set("x"))
    assert(alphaEq(t, t))
    assert(printTerm(t).length > 100000)
    assertEquals(freeVars(substitute(t, "x", v("w"))), Set("w"))
  }

  test("L1 F-8 a hundred thousand steps do not overflow the stack") {
    val omega = lam(List("x"), app(v("x"), v("x")))
    normalize(app(omega, omega), 100000) match
      case Right(LimitReached(_, m)) => assertEquals(m, 100000)
      case other => fail(s"unexpected: $other")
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

  test("REF3 L1 capture avoidance") {
    val t = app(lam(List("x", "y"), v("x")), v("y"))
    checkNormal(t, 1, lam(List("z"), v("y")))
  }

  test("REF4 L1 capture avoidance, sugar") {
    val t = app(lam(List("x", "y"), app(v("y"), v("x"))), v("y"))
    checkNormal(t, 1, lam(List("z"), app(v("z"), v("y"))))
  }

  test("REF5 L1 variable shadowing") {
    val t = app(lam(List("x", "x"), v("x")), v("y"))
    checkNormal(t, 1, lam(List("x"), v("x")))
  }

  test("REF6 L1 reduction under abstraction") {
    val t = lam(List("x"), app(lam(List("y"), v("y")), v("x")))
    checkNormal(t, 1, lam(List("x"), v("x")))
  }

  test("REF7 L1 reduction in argument") {
    val t = app(v("x"), app(lam(List("y"), v("y")), v("z")))
    checkNormal(t, 1, app(v("x"), v("z")))
  }

  test("REF8 L1 step limit") {
    val omega = lam(List("x"), app(v("x"), v("x")))
    val t = app(omega, omega)
    normalize(t, 10000) match
      case Right(LimitReached(r, m)) =>
        assertEquals(m, 10000)
        assert(alphaEq(r, t), s"got ${printTerm(r)}")
      case other => fail(s"unexpected: $other")
  }

  test("REF9 L1 normal order discards diverging argument") {
    val omega = lam(List("x"), app(v("x"), v("x")))
    val t = app(lam(List("x"), v("y")), app(omega, omega))
    checkNormal(t, 1, v("y"))
  }

  test("REF10 L1 S K K = I") {
    val s = lam(List("x", "y", "z"), app(v("x"), v("z"), app(v("y"), v("z"))))
    val k = lam(List("x", "y"), v("x"))
    val t = app(s, k, k)
    checkNormal(t, 4, lam(List("z"), v("z")))
  }

  test("REF11 L1 Church 2 + 2") {
    val plus = lam(List("m", "n", "f", "x"), app(v("m"), v("f"), app(v("n"), v("f"), v("x"))))
    val two = lam(List("f", "x"), app(v("f"), app(v("f"), v("x"))))
    val four = lam(List("f", "x"), app(v("f"), app(v("f"), app(v("f"), app(v("f"), v("x"))))))
    val t = app(plus, two, two)
    checkNormal(t, 6, four)
  }

  test("REF13 L1 factorial of 3") {
    val w = lam(List("x"), app(v("f"), app(v("x"), v("x"))))
    val y = lam(List("f"), app(w, w))
    val isZero = lam(List("n"), app(v("n"), lam(List("x", "t", "f"), v("f")), lam(List("t", "f"), v("t"))))
    val one = lam(List("f", "x"), app(v("f"), v("x")))
    val mul = lam(List("m", "n", "f"), app(v("m"), app(v("n"), v("f"))))
    val pred = lam(List("n", "f", "x"), app(v("n"), lam(List("g", "h"), app(v("h"), app(v("g"), v("f")))), lam(List("u"), v("x")), lam(List("u"), v("u"))))
    val step = lam(List("r", "n"), app(isZero, v("n"), one, app(mul, v("n"), app(v("r"), app(pred, v("n"))))))
    val three = lam(List("f", "x"), app(v("f"), app(v("f"), app(v("f"), v("x")))))
    val six = lam(List("f", "x"), app(v("f"), app(v("f"), app(v("f"), app(v("f"), app(v("f"), app(v("f"), v("x"))))))))
    val t = app(y, step, three)
    checkNormal(t, 646, six)
  }

  test("L1 freshName keeps primes at the end") {
    assertEquals(freshName("x'", Set.empty), "x1'")
    assertEquals(freshName("x'", Set("x1'")), "x2'")
    assertEquals(freshName("x", Set("x1")), "x2")
  }

  test("L1 printer parenthesization (L1-8)") {
    assertEquals(printTerm(lam(List("x", "y"), v("x"))), "λx.λy.x")
    assertEquals(printTerm(app(v("f"), v("g"), v("h"))), "f g h")
    assertEquals(printTerm(app(v("f"), app(v("g"), v("h")))), "f (g h)")
    assertEquals(printTerm(app(lam(List("x"), v("x")), v("y"))), "(λx.x) y")
  }
