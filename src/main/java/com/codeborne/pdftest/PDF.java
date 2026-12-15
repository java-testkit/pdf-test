package com.codeborne.pdftest;

import com.codeborne.pdftest.matchers.ContainsExactText;
import com.codeborne.pdftest.matchers.ContainsText;
import com.codeborne.pdftest.matchers.ContainsTextCaseInsensitive;
import com.codeborne.pdftest.matchers.DoesNotContainExactText;
import com.codeborne.pdftest.matchers.DoesNotContainText;
import com.codeborne.pdftest.matchers.MatchesText;

import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URLConnection;

import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdfparser.PDFParser;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.text.PDFTextStripper;
import org.hamcrest.Matcher;

import java.io.*;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.regex.Pattern;

import static java.nio.file.Files.readAllBytes;

public class PDF {
  public final byte[] content;
  public final String text;
  public final int numberOfPages;
  public final String author;
  public final Calendar creationDate;
  public final String creator;
  public final String keywords;
  public final String producer;
  public final String subject;
  public final String title;
  public final boolean encrypted;
  public final boolean signed;
  public final String signerName;
  public final Calendar signatureTime;
  private static final int URL_CONNECT_TIMEOUT = 10_000;
  private static final int URL_READ_TIMEOUT = 10_000;

  private PDF(String name, byte[] content) {
    this(name, content, 1, Integer.MAX_VALUE);
  }

  private PDF(String name, byte[] content, int startPage, int endPage) {
    this.content = content;

    try (RandomAccessRead buffer = new RandomAccessReadBuffer(content)) {
      try (PDDocument pdf = new PDFParser(buffer).parse()) {
        PDFTextStripper pdfTextStripper = new PDFTextStripper();
        pdfTextStripper.setStartPage(startPage);
        pdfTextStripper.setEndPage(endPage);
        this.text = pdfTextStripper.getText(pdf);
        this.numberOfPages = pdf.getNumberOfPages();
        this.author = pdf.getDocumentInformation().getAuthor();
        this.creationDate = pdf.getDocumentInformation().getCreationDate();
        this.creator = pdf.getDocumentInformation().getCreator();
        this.keywords = pdf.getDocumentInformation().getKeywords();
        this.producer = pdf.getDocumentInformation().getProducer();
        this.subject = pdf.getDocumentInformation().getSubject();
        this.title = pdf.getDocumentInformation().getTitle();
        this.encrypted = pdf.isEncrypted();

        PDSignature signature = pdf.getLastSignatureDictionary();
        this.signed = signature != null;
        this.signerName = signature == null ? null : signature.getName();
        this.signatureTime = signature == null ? null : signature.getSignDate();
      }
    }
    catch (Exception e) {
      throw new IllegalArgumentException("Invalid PDF file: " + name, e);
    }
  }

  public PDF(File pdfFile) {
    this(pdfFile.getAbsolutePath(), readBytes(pdfFile));
  }

  public PDF(URL url) {
    this(url.toString(), readBytes(url));
  }

  public PDF(URI uri) {
    this(toUrl(uri));
  }

  public PDF(byte[] content) {
    this("", content);
  }

  public PDF(InputStream inputStream) {
    this(readBytes(inputStream));
  }

  public PDF(File pdfFile, int startPage, int endPage) {
    this(pdfFile.getAbsolutePath(), readBytes(pdfFile), startPage, endPage);
  }

  public PDF(URL url, int startPage, int endPage) {
    this(url.toString(), readBytes(url), startPage, endPage);
  }

  public PDF(URI uri, int startPage, int endPage) {
    this(toUrl(uri), startPage, endPage);
  }

  public PDF(byte[] content, int startPage, int endPage) {
    this("", content, startPage, endPage);
  }

  public PDF(InputStream inputStream, int startPage, int endPage) {
    this(readBytes(inputStream), startPage, endPage);
  }

  private static URL toUrl(URI uri) {
    try {
      return uri.toURL();
    }
    catch (MalformedURLException e) {
      throw new UncheckedIOException(e.getMessage(), e);
    }
  }

  private static byte[] readBytes(File file) {
    try {
      return readAllBytes(file.getAbsoluteFile().toPath());
    }
    catch (IOException e) {
      throw new UncheckedIOException(e.getMessage(), e);
    }
  }

  private static byte[] readBytes(URL url) {
    try {
      return readBytesFromUrl(url);
    }
    catch (IOException e) {
      throw new UncheckedIOException(e.getMessage(), e);
    }
  }

  private static byte[] readBytes(InputStream inputStream) {
    try {
      return readBytesFromStream(inputStream);
    }
    catch (IOException e) {
      throw new UncheckedIOException(e.getMessage(), e);
    }
  }

  private static byte[] readBytesFromUrl(URL url) throws IOException {
    URLConnection connection = url.openConnection();
    connection.setConnectTimeout(URL_CONNECT_TIMEOUT);
    connection.setReadTimeout(URL_READ_TIMEOUT);

    try (InputStream inputStream = connection.getInputStream()) {
      return readBytesFromStream(inputStream);
    }
    catch (SocketTimeoutException e) {
      throw new IOException("Timeout while connecting to or reading from the URL: " + url, e);
    }
  }

  private static byte[] readBytesFromStream(InputStream inputStream) throws IOException {
    ByteArrayOutputStream result = new ByteArrayOutputStream(2048);
    byte[] buffer = new byte[2048];

    int nRead;
    while ((nRead = inputStream.read(buffer, 0, buffer.length)) != -1) {
      result.write(buffer, 0, nRead);
    }

    return result.toByteArray();
  }

  public static Matcher<PDF> containsText(String text, String... texts) {
    return new ContainsText(text, texts);
  }

  public static Matcher<PDF> doesNotContainText(String text, String... texts) {
    return new DoesNotContainText(text, texts);
  }

  public static Matcher<PDF> containsExactText(String text, String... texts) {
    return new ContainsExactText(text, texts);
  }

  public static Matcher<PDF> doesNotContainExactText(String text, String... texts) {
    return new DoesNotContainExactText(text, texts);
  }

  public static Matcher<PDF> containsTextCaseInsensitive(String text, String... texts) {
    return new ContainsTextCaseInsensitive(text, texts);
  }

  public static Matcher<PDF> matchesText(String regex) {
    return matchesText(Pattern.compile(regex));
  }

  public static Matcher<PDF> matchesText(Pattern regex) {
    return new MatchesText(regex);
  }
}
