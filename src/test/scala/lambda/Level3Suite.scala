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