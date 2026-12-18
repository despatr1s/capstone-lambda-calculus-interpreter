# PROMPT-042: review of the lambda parser and tests
- Date: 2026-12-17
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai web app) / Sonnet 5.5
- Starting commit: dd9c7a3
- Setup in effect: none
- Requirements addressed: L3-2, L3-3, L3-4

## Prompt (verbatim)
```text
test("L3 sugar: lambda with several parameters") { assertEquals(TermParser.parse("λx y.x"), TermParser.parse("λx.λy.x")) assertEquals( TermParser.parse("λx y.x"), Right(Abstraction("x", Abstraction("y", Variable("x")))) ) } test("L3 backslash and unicode lambda produce identical AST") { assertEquals(TermParser.parse("""\x.x"""), TermParser.parse("λx.x")) assertEquals(TermParser.parse("""\x.x"""), Right(Abstraction("x", Variable("x")))) } test("L3 multi-character identifier without space binds single variable") { assertEquals( TermParser.parse("λxy.x"), Right(Abstraction("xy", Variable("x"))) ) } test("L3 lambda body extends as far right as possible") { assertEquals(TermParser.parse("λx.x y"), TermParser.parse("λx.(x y)")) assertEquals( TermParser.parse("λx.x y"), Right(Abstraction("x", Application(Variable("x"), Variable("y")))) ) } test("L3 trailing lambda and primed identifier application") { assertEquals(TermParser.parse("f λx.x"), TermParser.parse("f (λx.x)")) assertEquals( TermParser.parse("f λx.x"), Right(Application(Variable("f"), Abstraction("x", Variable("x")))) ) assertEquals( TermParser.parse("x'y"), Right(Application(Variable("x'"), Variable("y"))) ) }

package lambda
import cats.parse.{Parser, Parser0}
import Term.*
final case class ParseError(offset: Int, message: String)
object TermParser:
private val ws0: Parser0[Unit] = Parser.charIn(' ', '\t', '\r', '\n').rep0.void
private val lower: Parser[Char] = Parser.charIn('a' to 'z')
private val idChar: Parser[Char] = Parser.charIn(('a' to 'z') ++ ('A' to 'Z') ++ ('0' to '9') ++ List('_'))
private val prime: Parser[Unit] = Parser.char('\'')
// ident ::= lower { letter | digit | "_" } { "'" }
private val ident: Parser[String] = (lower ~ idChar.rep0 ~ prime.rep0).string
private val lparen: Parser[Unit] = Parser.char('(') <* ws0
private val rparen: Parser[Unit] = Parser.char(')') <* ws0
private val variable: Parser[Term] = ident.map(Variable(_)) <* ws0
private val lambdaSym: Parser[Unit] = (Parser.char('λ') | Parser.char('\\')).void <* ws0
private val dot: Parser[Unit] = Parser.char('.') <* ws0
private val param: Parser[String] = ident <* ws0
private val term: Parser[Term] = Parser.recursive[Term] { rec =>
val atom: Parser[Term] = variable | (lparen *> rec <* rparen)
val lambda: Parser[Term] =
((lambdaSym *> param.rep <* dot) ~ rec).map { (params, body) =>
params.toList.foldRight(body)((p, acc) => Abstraction(p, acc))
}
val app: Parser[Term] =
(atom.rep ~ lambda.?).map { (atoms, trailing) =>
val f = atoms.reduceLeft(Application(_, _))
trailing.fold(f)(l => Application(f, l))
}
lambda | app
}
def parse(input: String): Either[ParseError, Term] =
(ws0 *> term).parseAll(input).left.map { e =>
ParseError(e.failedAtOffset, s"unexpected input at offset ${e.failedAtOffset}")
}
```

## Result
A review of the parser and tests, and a task to write the eight rejection tests E1-E8 (one sample given, a table with the rest).

## Manual changes afterwards
Ran sbt test (34 passed) and committed.
