package com.codeborne.pdftest.matchers;

import com.codeborne.pdftest.PDF;
import org.hamcrest.Description;

import java.util.Arrays;

public class ContainsExactText extends PDFMatcher {
  private final String text;
  private final String[] texts;

  public ContainsExactText(String text, String... texts) {
    this.text = text;
    this.texts = texts;
  }

  @Override
  protected boolean matchesSafely(PDF item) {
    return item.text.contains(text) &&
            Arrays.stream(texts).allMatch(item.text::contains);
  }

  @Override
  protected void describeMismatchSafely(PDF item, Description mismatchDescription) {
    mismatchDescription.appendText("was \"").appendText(item.text).appendText("\"");
  }

  @Override
  public void describeTo(Description description) {
    description.appendText("a PDF containing ");
    buildExactErrorMessage(description, text, texts);
  }
}
