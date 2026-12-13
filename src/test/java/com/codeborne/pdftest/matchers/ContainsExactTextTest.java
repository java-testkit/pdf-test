package com.codeborne.pdftest.matchers;

import com.codeborne.pdftest.PDF;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static com.codeborne.pdftest.PDF.containsExactText;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.fail;

public class ContainsExactTextTest {
  @Test
  public void canAssertThatPdfContainsText() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("50quickideas.pdf"));
    assertThat(pdf, containsExactText("50 Quick Ideas to Improve your User Stories"));
  }

  @Test
  public void shouldBeCaseSensitive() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("50quickideas.pdf"));
    assertThat(pdf, not(containsExactText("50 quick ideas")));
  }

  @Test
  public void shouldNotIgnoreWhitespaces() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("50quickideas.pdf"));
    assertThat(pdf, containsExactText("Gojko Adzic"));
    assertThat(pdf, not(containsExactText("Gojko       Adzic")));
    assertThat(pdf, not(containsExactText("\tGojko \t Adzic\n")));
    assertThat(pdf, not(containsExactText("Gojko \u00a0 Adzic\r\n")));
  }

  @Test
  public void errorDescription() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("minimal.pdf"));
    try {
      assertThat(pdf, containsExactText("Goodbye word"));
      fail("expected AssertionError");
    }
    catch (AssertionError expected) {
      assertThat(expected.getMessage(),
          is("\nExpected: a PDF containing \"Goodbye word\"\n     but: was \"Hello World\n\""));
    }
  }

  @Test
  public void canAssertThatPdfContainsMultipleTexts() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("50quickideas.pdf"));
    assertThat(pdf, containsExactText("50 Quick", "Ideas", "Gojko Adzic"));
    assertThat(pdf, not(containsExactText("50 Quick", "IDEAS")));
    assertThat(pdf, not(containsExactText("50 Quick", "Gojko    Adzic")));
  }

  @Test
  public void errorDescriptionForMultipleTexts() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("minimal.pdf"));
    try {
      assertThat(pdf, containsExactText("Hello", "Goodbye"));
      fail("expected AssertionError");
    }
    catch (AssertionError expected) {
      assertThat(expected.getMessage(),
          is("\nExpected: a PDF containing \"Hello\", \"Goodbye\"\n     but: was \"Hello World\n\""));
    }
  }
}
