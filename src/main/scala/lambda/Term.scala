package lambda

enum Term:
  case Variable(name: String)
  case Abstraction(param: String, body: Term)
  case Application(function: Term, argument: Term)