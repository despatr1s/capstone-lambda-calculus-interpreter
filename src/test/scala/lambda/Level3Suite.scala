package lambda

import munit.FunSuite
import Term.*

class Level3Suite extends FunSuite:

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
