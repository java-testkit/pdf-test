package com.codeborne.pdftest.matchers;

import com.codeborne.pdftest.PDF;
import org.hamcrest.Description;

import java.util.Arrays;

public class DoesNotContainExactText extends PDFMatcher {
  private final String text;
  private final String[] texts;

  public DoesNotContainExactText(String text, String... texts) {
    this.text = text;
    this.texts = texts;
  }

  @Override
  protected boolean matchesSafely(PDF item) {
    return !item.text.contains(text) &&
            Arrays.stream(texts).noneMatch(item.text::contains);
  }

  @Override
  protected void describeMismatchSafely(PDF item, Description mismatchDescription) {
    mismatchDescription.appendText("was \"").appendText(item.text).appendText("\"");
  }

  @Override
  public void describeTo(Description description) {
    description.appendText("a PDF not containing exactly ");
    buildExactErrorMessage(description, text, texts);
  }
}
