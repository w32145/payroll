package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
  // You can put your JUnit tests here
  // Feel free to create other files, as needed, to organize your tests

  Calculator calc = new Calculator(30, 4, 16.78);

  @Test
  void grossTest() {
    assertEquals(503.40, Math.round(calc.getGross() * 100) / 100.0);
  }

  @Test
  void deductionsTest() {
    assertEquals(170.85, Math.round(calc.getDeductions() * 100) / 100.0);
  }

  Calculator calc2 = new Calculator(2, 4, 16.78);

   @Test
  void grossTestTwo() {
    assertEquals(33.56, Math.round(calc2.getGross() * 100) / 100.0);
  }

  @Test
  void deductionsTestTwo() {
    assertEquals(8.39, Math.round(calc2.getDeductions() * 100) / 100.0);
  }
}
