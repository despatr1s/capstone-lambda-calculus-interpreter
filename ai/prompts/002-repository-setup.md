# PROMPT-002: repository clone and project layout
- Date: 2026-12-13
- Author: Illia Andriievskyi
- Tool / model: Claude (claude.ai chat) / Sonnet 5.5 Medium
- Starting commit: none (empty repository)
- Setup in effect: none
- Requirements addressed: R-1

## Prompt (verbatim)
```text
далі веди мене маленькими кроками за ручку. точно так же, як і у практичних. я не знаю що треба робити.
despatr1s_0@MacBook-Air-Ilya ~ % /usr/libexec/java_home -V
Matching Java Virtual Machines (3):
25.0.2 (arm64) "Oracle Corporation" - "OpenJDK 25.0.2" /Users/despatr1s_0/Library/Java/JavaVirtualMachines/openjdk-25.0.2/Contents/Home
21.0.13.1 (arm64) "Eclipse Adoptium" - "OpenJDK 21.0.13.1" /Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home
1.8.481.10 (arm64) "Oracle Corporation" - "Java" /Library/Internet Plug-Ins/JavaAppletPlugin.plugin/Contents/Home
/Users/despatr1s_0/Library/Java/JavaVirtualMachines/openjdk-25.0.2/Contents/Home
despatr1s_0@MacBook-Air-Ilya ~ % export JAVA_HOME=$(/usr/libexec/java_home -v 21)
java -version
openjdk version "21.0.13.1" 2026-11-17 LTS
OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS, mixed mode, sharing)
despatr1s_0@MacBook-Air-Ilya ~ %
```

## Result
Shell commands for cloning, directory layout and .gitignore.

## Manual changes afterwards
Commands run by the author.
