package org.example.kyu8.Cockroach;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CockroachTest {
  @Test
  public void shouldConvertCockroachSpeed () {
    assertEquals(30, Cockroach.cockroachSpeed(1.08));
  }
}
