package lambda

import cats.parse.{Parser, Parser0}
import Term.*

final case class ParseError(offset: Int, message: String)

object TermParser:
  private val ws0: Parser0[Unit] = Parser.charIn(' ', '\t', '\r', '\n').rep0.void

  private val lower: Parser[Char]  = Parser.charIn('a' to 'z')
  private val idChar: Parser[Char] = Parser.charIn(('a' to 'z') ++ ('A' to 'Z') ++ ('0' to '9') ++ List('_'))
  private val prime: Parser[Unit]  = Parser.char('\'')

  // ident ::= lower { letter | digit | "_" } { "'" }
  private val ident: Parser[String] = (lower ~ idChar.rep0 ~ prime.rep0).string

  private val lparen: Parser[Unit] = Parser.char('(') <* ws0
  private val rparen: Parser[Unit] = Parser.char(')') <* ws0

  private val variable: Parser[Term] = ident.map(Variable(_)) <* ws0

  private val term: Parser[Term] = Parser.recursive[Term] { rec =>
    val atom: Parser[Term] = variable | (lparen *> rec <* rparen)
    atom.rep.map(atoms => atoms.reduceLeft(Application(_, _)))
  }

  def parse(input: String): Either[ParseError, Term] =
    (ws0 *> term).parseAll(input).left.map { e =>
      ParseError(e.failedAtOffset, s"unexpected input at offset ${e.failedAtOffset}")
    }
