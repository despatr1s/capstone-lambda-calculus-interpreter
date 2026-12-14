package lambda

import scala.annotation.tailrec

def freshName(base: String, avoid: Set[String]): String =
  @tailrec
  def loop(n: Int): String =
    val candidate = base + n
    if avoid.contains(candidate) then loop(n + 1)
    else candidate

  loop(1)
