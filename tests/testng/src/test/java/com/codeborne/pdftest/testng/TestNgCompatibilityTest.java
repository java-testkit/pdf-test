package com.codeborne.pdftest.testng;

import com.codeborne.pdftest.PDF;
import com.codeborne.pdftest.assertj.PdfSoftAssertions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;

import static com.codeborne.pdftest.PDF.containsText;
import static com.codeborne.pdftest.PDF.doesNotContainText;
import static com.codeborne.pdftest.assertj.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.hamcrest.MatcherAssert.assertThat;

public class TestNgCompatibilityTest {
  private PDF pdf;

  @BeforeClass
  public void readPdf() throws IOException {
    pdf = new PDF(getClass().getClassLoader().getResource("minimal.pdf"));
  }

  @Test
  public void hamcrestMatchers() {
    assertThat(pdf, containsText("Hello World"));
    assertThat(pdf, doesNotContainText("unknown text"));
  }

  @Test
  public void hamcrestMatcherFailure() {
    assertThatThrownBy(() -> assertThat(pdf, containsText("unknown text")))
      .isInstanceOf(AssertionError.class);
  }

  @Test
  public void assertjAssertions() {
    assertThat(pdf).containsExactText("Hello World");
    assertThat(pdf).containsText("Hello   World");
  }

  @Test
  public void assertjSoftAssertions() {
    PdfSoftAssertions softly = new PdfSoftAssertions();
    softly.assertThat(pdf).containsExactText("Hello World");
    softly.assertThat(pdf).containsText("Hello");
    softly.assertAll();
  }

  @Test
  public void assertjSoftAssertionsFailure() {
    PdfSoftAssertions softly = new PdfSoftAssertions();
    softly.assertThat(pdf).containsExactText("unknown text");
    assertThatThrownBy(softly::assertAll).isInstanceOf(AssertionError.class);
  }
}
