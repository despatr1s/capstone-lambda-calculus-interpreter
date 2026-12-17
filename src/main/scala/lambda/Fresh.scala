package lambda

import scala.annotation.tailrec

def freshName(base: String, avoid: Set[String]): String =
  val stem   = base.reverse.dropWhile(_ == '\'').reverse
  val primes = base.drop(stem.length)

  @tailrec
  def loop(n: Int): String =
    val candidate = stem + n + primes
    if avoid.contains(candidate) then loop(n + 1)
    else candidate

  loop(1)
