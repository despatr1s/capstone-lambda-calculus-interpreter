ThisBuild / scalaVersion := "3.3.9"

lazy val root = (project in file("."))
  .settings(
    name := "lambda-interpreter",
    scalacOptions ++= Seq("-deprecation", "-feature"),
    libraryDependencies ++= Seq(
      "org.typelevel" %% "cats-parse"       % "1.1.0",
      "org.scalameta" %% "munit"            % "1.3.4" % Test,
      "org.scalameta" %% "munit-scalacheck" % "1.3.0" % Test
    )
  )
