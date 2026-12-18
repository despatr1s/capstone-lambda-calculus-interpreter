package lambda

import munit.ScalaCheckSuite
import org.scalacheck.{Arbitrary, Gen}
import org.scalacheck.Prop.forAll
import Generators.*
import Term.*

class Level3Suite extends ScalaCheckSuite:

  test("L3 parses a single variable") {
    assertEquals(TermParser.parse("x"), Right(Variable("x")))
    assertEquals(TermParser.parse("  xy_1' "), Right(Variable("xy_1'")))
  }

  test("L3 rejects things that are not a variable") {
    assert(TermParser.parse("").isLeft)
    assert(TermParser.parse("X").isLeft)
    assert(TermParser.parse("1").isLeft)
    assert(TermParser.parse("x'1").isLeft)
  }

  test("L3 application is left-associative") {
    val expected = Application(Application(Variable("a"), Variable("b")), Variable("c"))
    assertEquals(TermParser.parse("a b c"), Right(expected))
  }

  test("L3 parentheses leave no trace") {
    assertEquals(TermParser.parse("(x)"), Right(Variable("x")))
    assertEquals(TermParser.parse("((x))"), Right(Variable("x")))
    assertEquals(
      TermParser.parse("a (b c)"),
      Right(Application(Variable("a"), Application(Variable("b"), Variable("c"))))
    )
  }

  test("L3 unbalanced or empty parentheses are rejected") {
    assert(TermParser.parse("(x").isLeft)
    assert(TermParser.parse("x )").isLeft)
    assert(TermParser.parse("()").isLeft)
  }

  test("L3 sugar: lambda with several parameters") {
    assertEquals(TermParser.parse("λx y.x"), TermParser.parse("λx.λy.x"))
    assertEquals(
      TermParser.parse("λx y.x"),
      Right(Abstraction("x", Abstraction("y", Variable("x"))))
    )
  }

  test("L3 backslash and unicode lambda produce identical AST") {
    assertEquals(TermParser.parse("""\x.x"""), TermParser.parse("λx.x"))
    assertEquals(TermParser.parse("""\x.x"""), Right(Abstraction("x", Variable("x"))))
  }

  test("L3 multi-character identifier without space binds single variable") {
    assertEquals(
      TermParser.parse("λxy.x"),
      Right(Abstraction("xy", Variable("x")))
    )
  }

  test("L3 lambda body extends as far right as possible") {
    assertEquals(TermParser.parse("λx.x y"), TermParser.parse("λx.(x y)"))
    assertEquals(
      TermParser.parse("λx.x y"),
      Right(Abstraction("x", Application(Variable("x"), Variable("y"))))
    )
  }

  test("L3 trailing lambda and primed identifier application") {
    assertEquals(TermParser.parse("f λx.x"), TermParser.parse("f (λx.x)"))
    assertEquals(
      TermParser.parse("f λx.x"),
      Right(Application(Variable("f"), Abstraction("x", Variable("x"))))
    )
    assertEquals(
      TermParser.parse("x'y"),
      Right(Application(Variable("x'"), Variable("y")))
    )
  }

  test("E1 L3 empty string") {
    assert(TermParser.parse("").isLeft)
  }

  test("E2 L3 missing body") {
    assert(TermParser.parse("λx.").isLeft)
  }

  test("E3 L3 missing parameter") {
    assert(TermParser.parse("λ.x").isLeft)
  }

  test("E4 L3 missing dot") {
    assert(TermParser.parse("λx y").isLeft)
  }

  test("E5 L3 unbalanced parenthesis") {
    assert(TermParser.parse("(x").isLeft)
  }

  test("E6 L3 stray closing parenthesis") {
    assert(TermParser.parse("x )").isLeft)
  }

  test("E7 L3 uppercase identifier") {
    assert(TermParser.parse("X").isLeft)
  }

  test("E8 L3 digit is not an identifier") {
    assert(TermParser.parse("1").isLeft)
  }

  test("REF1 L3 basic beta-step text") {
    assertEquals(TermParser.parse("(λx.x) y"), Right(RefTerms.ref1))
  }

  test("REF2 L3 ASCII lambda text") {
    assertEquals(TermParser.parse("""(\x.x) y"""), Right(RefTerms.ref2))
  }

  test("REF3 L3 capture avoidance text") {
    assertEquals(TermParser.parse("(λx.λy.x) y"), Right(RefTerms.ref3))
  }

  test("REF4 L3 capture avoidance sugar text") {
    assertEquals(TermParser.parse("(λx y.y x) y"), Right(RefTerms.ref4))
  }

  test("REF5 L3 variable shadowing text") {
    assertEquals(TermParser.parse("(λx.λx.x) y"), Right(RefTerms.ref5))
  }

  test("REF6 L3 reduction under abstraction text") {
    assertEquals(TermParser.parse("λx.(λy.y) x"), Right(RefTerms.ref6))
  }

  test("REF7 L3 reduction in argument text") {
    assertEquals(TermParser.parse("x ((λy.y) z)"), Right(RefTerms.ref7))
  }

  test("REF8 L3 step limit text") {
    assertEquals(TermParser.parse("(λx.x x) (λx.x x)"), Right(RefTerms.ref8))
  }

  test("REF9 L3 normal order discards diverging argument text") {
    assertEquals(TermParser.parse("(λx.y) ((λx.x x) (λx.x x))"), Right(RefTerms.ref9))
  }

  test("REF10 L3 S K K = I text") {
    assertEquals(TermParser.parse("(λx y z.x z (y z)) (λx y.x) (λx y.x)"), Right(RefTerms.ref10))
  }

  test("REF11 L3 Church 2 + 2 text") {
    assertEquals(TermParser.parse("(λm n f x.m f (n f x)) (λf x.f (f x)) (λf x.f (f x))"), Right(RefTerms.ref11))
  }

  test("REF12 L3 trailing lambda text") {
    assertEquals(TermParser.parse("(λf.f λx.x) λy.y"), Right(RefTerms.ref12))
    assertEquals(TermParser.parse("(λf.(f (λx.x))) (λy.y)"), Right(RefTerms.ref12))
  }

  test("REF13 L3 factorial of 3 text") {
    val input = "((λf.(λx.f (x x)) (λx.f (x x))) (λr n.(λn.n (λx.(λt f.f)) (λt f.t)) n (λf x.f x) ((λm n f.m (n f)) n (r ((λn f x.n (λg h.h (g f)) (λu.x) (λu.u)) n))))) (λf x.f (f (f x)))"
    assertEquals(TermParser.parse(input), Right(RefTerms.ref13))
  }

  property("P3-1 round trip: parse(print(t)) == Right(t)") {
    forAll(genTerm) { t =>
      TermParser.parse(printTerm(t)) == Right(t)
    }
  }

  private val genOddString: Gen[String] =
    Gen.listOf(Gen.oneOf("λ", "\\", ".", "(", ")", " ", "\t", "x", "y", "X", "1", "'", "_")).map(_.mkString)

  property("P3-2 parse is total and its result is consistent") {
    forAll(Gen.oneOf(Arbitrary.arbitrary[String], genOddString)) { s =>
      TermParser.parse(s) match
        case Right(t) => TermParser.parse(printTerm(t)) == Right(t)
        case Left(err) => err.offset >= 0 && err.offset <= s.length
    }
  }
