package com.codeborne.pdftest.matchers;

import com.codeborne.pdftest.PDF;
import org.hamcrest.Description;

import java.util.Arrays;

public class ContainsTextCaseInsensitive extends PDFMatcher {
  private final String text;
  private final String[] texts;

  public ContainsTextCaseInsensitive(String text, String... texts) {
    this.text = text;
    this.texts = texts;
  }

  @Override
  protected boolean matchesSafely(PDF item) {
    String pdfText = reduceSpaces(item.text).toLowerCase();
    return pdfText.contains(reduceSpaces(text).toLowerCase()) &&
            Arrays.stream(texts).allMatch(str -> pdfText.contains(reduceSpaces(str).toLowerCase()));
  }

  @Override
  protected void describeMismatchSafely(PDF item, Description mismatchDescription) {
    mismatchDescription.appendText("was \"").appendText(reduceSpaces(item.text)).appendText("\"");
  }

  @Override
  public void describeTo(Description description) {
    description.appendText("a PDF containing ");
    buildErrorMessage(description, text, texts);
  }
}
