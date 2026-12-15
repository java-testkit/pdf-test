![Build Status](https://github.com/java-testkit/pdf-test/actions/workflows/test.yml/badge.svg)
[![Maven Central](https://img.shields.io/maven-central/v/com.codeborne/pdf-test.svg)](https://central.sonatype.com/search?q=pdf-test&namespace=com.codeborne)
[![MIT License](http://img.shields.io/badge/license-MIT-green.svg)](https://github.com/selenide/selenide/blob/main/LICENSE)
![Free](https://img.shields.io/badge/free-open--source-green.svg)

# PDF Test
PDF testing library

Be sure that your code generates correct PDF!

## How to use (Hamcrest)

```java
import com.codeborne.pdftest.PDF;
import static com.codeborne.pdftest.PDF.*;
import static org.hamcrest.MatcherAssert.assertThat;

public class PDFContainsTextTest {
  @Test
  public void canAssertThatPdfContainsText() {
    PDF pdf = new PDF(new File("src/test/resources/50quickideas.pdf"));
    assertThat(pdf, containsText("50 Quick Ideas to Improve your User Stories"));
  }
}
```

## How to use (AssertJ)

```java
import com.codeborne.pdftest.PDF;
import static com.codeborne.pdftest.assertj.Assertions.assertThat;

public class PDFContainsTextTest {
  @Test
  public void canAssertThatPdfContainsText() {
    PDF pdf = new PDF(new File("src/test/resources/50quickideas.pdf"));
    assertThat(pdf).containsExactText("50 Quick Ideas to Improve your User Stories");
  }

  @Test
  public void canUseSoftAssertions() {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("minimal.pdf"));

    PdfSoftAssertions softly = new PdfSoftAssertions();
    softly.assertThat(pdf).containsExactText("one");
    softly.assertThat(pdf).containsExactText("two");
    softly.assertThat(pdf).containsExactText("three");
    softly.assertAll();
  }
}
```

## How to use (TestNG)

pdf-test doesn't depend on any test framework, so it works with TestNG (as well as JUnit etc.).
TestNG has no matchers of its own - use Hamcrest or AssertJ assertions shown above:

```java
import com.codeborne.pdftest.PDF;
import org.testng.annotations.Test;
import static com.codeborne.pdftest.PDF.containsText;
import static org.hamcrest.MatcherAssert.assertThat;

public class PDFContainsTextTest {
  @Test
  public void canAssertThatPdfContainsText() throws IOException {
    PDF pdf = new PDF(new File("src/test/resources/50quickideas.pdf"));
    assertThat(pdf, containsText("50 Quick Ideas to Improve your User Stories"));
  }
}
```

Hamcrest and AssertJ are not transitive compile dependencies: add the one you use
(`org.hamcrest:hamcrest` or `org.assertj:assertj-core`) to your test dependencies.
See [tests/testng](tests/testng) for a verified example.

## How to start

If you use **Maven**, add the following dependency to pom.xml:

```xml
  <dependency>
    <groupId>com.codeborne</groupId>
    <artifactId>pdf-test</artifactId>
    <version>2.1.1</version>
    <scope>test</scope>
  </dependency>
```

If you use **Gradle**, add the following dependency to build.gradle:

```groovy
  testImplementation 'com.codeborne:pdf-test:2.1.1'
```

## How to contribute

You are welcome to suggest your features and fixes!

Just fork the [pdf-test](https://github.com/java-testkit/pdf-test) and create pull request. 
Any contribution is important!

** Become part of open-source community! **

# Thanks

Many thanks to these incredible tools that help us to create open-source software:

![Intellij IDEA](https://cloud.google.com/tools/images/icon_IntelliJIDEA.png)

![YourKit Java profiler](https://selenide.org/images/yourkit.png)

# License
pdf-test is open-source project and distributed under [MIT](http://choosealicense.com/licenses/mit/) license
