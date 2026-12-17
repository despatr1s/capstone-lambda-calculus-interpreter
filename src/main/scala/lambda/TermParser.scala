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

  private val lambdaSym: Parser[Unit] = (Parser.char('λ') | Parser.char('\\')).void <* ws0
  private val dot: Parser[Unit]       = Parser.char('.') <* ws0
  private val param: Parser[String]   = ident <* ws0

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
