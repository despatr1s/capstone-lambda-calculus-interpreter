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