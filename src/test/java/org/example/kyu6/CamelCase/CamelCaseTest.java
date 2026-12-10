package org.example.kyu6.CamelCase;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CamelCaseTest {
  @Test
  public void shouldReturnCapitalizedCamelCaseString () {
    String input = "Random_String";
    assertEquals("RandomString", Solution.toCamelCase(input));
  }

  @Test
  public void shouldReturnCamelCaseString() {
    String input ="another-random_string";
    assertEquals("anotherRandomString", Solution.toCamelCase(input));
  }
}
