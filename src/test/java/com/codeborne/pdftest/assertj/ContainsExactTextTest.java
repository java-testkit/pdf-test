package com.codeborne.pdftest.assertj;

import com.codeborne.pdftest.PDF;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static com.codeborne.pdftest.assertj.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ContainsExactTextTest {
  @Test
  public void canAssertThatPdfContainsText() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("50quickideas.pdf"));
    assertThat(pdf).containsExactText("50 Quick Ideas to Improve your User Stories");
  }

  @Test
  public void shouldBeCaseSensitive() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("50quickideas.pdf"));
    assertThat(pdf).doesNotContainExactText("50 quick ideas");
    assertThat(pdf).doesNotContainExactText("50 quick ideas", "to break tests");
  }

  @Test
  public void shouldNotIgnoreWhitespaces() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("50quickideas.pdf"));
    assertThat(pdf).containsExactText("Gojko Adzic");
    assertThat(pdf).doesNotContainExactText("Gojko       Adzic");
    assertThat(pdf).doesNotContainExactText("\tGojko \t Adzic\n");
    assertThat(pdf).doesNotContainExactText("Gojko \u00a0 Adzic\r\n");
  }

  @Test
  public void doesNotContainExactText_errorMessage() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("50quickideas.pdf"));
    assertThatThrownBy(() ->
      assertThat(pdf).doesNotContainExactText("50 quick", "and dirty", "ideas", "to improve your User", "Stories"))
      .isInstanceOf(AssertionError.class)
      .hasMessageContaining("50 Quick Ideas to Improve")
      .hasMessageContaining("not to contain:")
      .hasMessageContaining("[\"50 quick\", \"and dirty\", \"ideas\", \"to improve your User\", \"Stories\"]")
      .hasMessageContaining("but found:")
      .hasMessageContaining("[\"ideas\", \"Stories\"]");
  }

  @Test
  public void errorDescription() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("minimal.pdf"));

    assertThatThrownBy(() -> assertThat(pdf).containsExactText("Goodbye World"))
      .isInstanceOf(AssertionError.class)
      .hasMessage(String.format("%nExpecting actual:%n  \"Hello World%n\"%nto contain:%n  \"Goodbye World\" "));

    assertThatThrownBy(() -> assertThat(pdf).containsExactText("Hello World", "Goodbye World", "Yippee-ki-yay"))
      .isInstanceOf(AssertionError.class)
      .hasMessageContaining("Expecting actual:")
      .hasMessageContaining("Hello World")
      .hasMessageContaining("to contain:")
      .hasMessageContaining("[\"Hello World\", \"Goodbye World\", \"Yippee-ki-yay\"]")
      .hasMessageContaining("but could not find:")
      .hasMessageContaining("[\"Goodbye World\", \"Yippee-ki-yay\"]");
  }

  @Test
  public void errorDescription_as() throws IOException {
    PDF pdf = new PDF(getClass().getClassLoader().getResource("minimal.pdf"));

    assertThatThrownBy(() -> assertThat(pdf).as("The World has changed").containsExactText("Goodbye World"))
      .isInstanceOf(AssertionError.class)
      .hasMessage(String.format("[The World has changed] %nExpecting actual:%n  \"Hello World%n\"%nto contain:%n  \"Goodbye World\" "));
  }
}
