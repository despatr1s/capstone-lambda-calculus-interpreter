# PROMPT-044: RefTerms.scala review and REF tests
- Date: 2026-12-18
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai web app) / Sonnet 5.5
- Starting commit: 4fb2660
- Setup in effect: none
- Requirements addressed: T-6, L3-2

## Prompt (verbatim)
```text
package lambda

import TestHelpers.*

object RefTerms:
  private val omega: Term = lam(List("x"), app(v("x"), v("x")))

  private val sComb: Term = lam(List("x", "y", "z"), app(v("x"), v("z"), app(v("y"), v("z"))))
  private val kComb: Term = lam(List("x", "y"), v("x"))

  private val plus: Term = lam(List("m", "n", "f", "x"), app(v("m"), v("f"), app(v("n"), v("f"), v("x"))))
  private val two: Term  = lam(List("f", "x"), app(v("f"), app(v("f"), v("x"))))

  private val w: Term      = lam(List("x"), app(v("f"), app(v("x"), v("x"))))
  private val yComb: Term  = lam(List("f"), app(w, w))
  private val isZero: Term = lam(List("n"), app(v("n"), lam(List("x", "t", "f"), v("f")), lam(List("t", "f"), v("t"))))
  private val one: Term    = lam(List("f", "x"), app(v("f"), v("x")))
  private val mul: Term    = lam(List("m", "n", "f"), app(v("m"), app(v("n"), v("f"))))
  private val pred: Term   = lam(List("n", "f", "x"), app(v("n"), lam(List("g", "h"), app(v("h"), app(v("g"), v("f")))), lam(List("u"), v("x")), lam(List("u"), v("u"))))
  private val stepFn: Term = lam(List("r", "n"), app(isZero, v("n"), one, app(mul, v("n"), app(v("r"), app(pred, v("n"))))))
  private val three: Term  = lam(List("f", "x"), app(v("f"), app(v("f"), app(v("f"), v("x")))))

  val ref1: Term  = app(lam(List("x"), v("x")), v("y"))
  val ref2: Term  = ref1
  val ref3: Term  = app(lam(List("x", "y"), v("x")), v("y"))
  val ref4: Term  = app(lam(List("x", "y"), app(v("y"), v("x"))), v("y"))
  val ref5: Term  = app(lam(List("x", "x"), v("x")), v("y"))
  val ref6: Term  = lam(List("x"), app(lam(List("y"), v("y")), v("x")))
  val ref7: Term  = app(v("x"), app(lam(List("y"), v("y")), v("z")))
  val ref8: Term  = app(omega, omega)
  val ref9: Term  = app(lam(List("x"), v("y")), app(omega, omega))
  val ref10: Term = app(sComb, kComb, kComb)
  val ref11: Term = app(plus, two, two)
  val ref12: Term = app(lam(List("f"), app(v("f"), lam(List("x"), v("x")))), lam(List("y"), v("y")))
  val ref13: Term = app(yComb, stepFn, three)
далі що треба?
```

## Result
A check of the reference terms against the assignment, a parsesTo helper, three REF tests (REF1, REF2, REF13) and an extra check for REF12; a plan for P3-1..P3-4 and README.

## Manual changes afterwards
Wrote the remaining REF tests myself.
