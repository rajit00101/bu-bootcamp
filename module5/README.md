# Module 5 JUnit tests

I wrote JUnit tests for [GradeAnalyzer](../module2/GradeAnalyzerTest.java) and [Contact](../module3/ContactTest.java). The suite has six tests per class, including two cases I added for repeated scores and contacts with the same name.

## Running the tests

From the repository root, download JUnit 6.1.3 into a local `lib` folder.

```sh
mkdir -p lib
curl -fL -o lib/junit-platform-console-standalone-6.1.3.jar \
  https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/6.1.3/junit-platform-console-standalone-6.1.3.jar
```

Compile the classes and run both test files together.

```sh
junit=lib/junit-platform-console-standalone-6.1.3.jar
classes="$(mktemp -d)"
javac -cp "$junit" -d "$classes" \
  module2/GradeAnalyzer.java module2/GradeAnalyzerTest.java \
  module3/Contact.java module3/ContactTest.java
java -jar "$junit" execute --class-path "$classes" \
  --select-class GradeAnalyzerTest --select-class ContactTest
```
