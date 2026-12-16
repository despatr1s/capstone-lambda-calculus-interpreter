package lambda

import org.scalacheck.Gen
import Term.*

object Generators:
  val genName: Gen[String] = Gen.oneOf("x", "y", "z", "u", "v")

  def genTermOfSize(size: Int): Gen[Term] =
    if size <= 0 then
      genName.map(Variable(_))
    else
      val genVar = genName.map(Variable(_))
      val genAbsSized =
        for
          x <- genName
          b <- genTermOfSize(size - 1)
        yield Abstraction(x, b)
      val genApp =
        for
          l <- Gen.choose(0, size - 1)
          f <- genTermOfSize(l)
          a <- genTermOfSize(size - 1 - l)
        yield Application(f, a)

      Gen.frequency(
        (1, genVar),
        (3, genAbsSized),
        (3, genApp)
      )

  val genTerm: Gen[Term] =
    Gen.choose(0, 12).flatMap(genTermOfSize)

  val genAbs: Gen[Term] =
    for
      x <- genName
      b <- genTerm
    yield Abstraction(x, b)

  def genVariant(t: Term): Gen[Term] = t match
    case Variable(_) => Gen.const(t)
    case Application(f, a) =>
      for
        f1 <- genVariant(f)
        a1 <- genVariant(a)
      yield Application(f1, a1)
    case Abstraction(x, b) =>
      for
        b1 <- genVariant(b)
        z  <- genName
      yield alphaRename(Abstraction(x, b1), z).getOrElse(Abstraction(x, b1))
