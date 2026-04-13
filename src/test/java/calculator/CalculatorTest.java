package calculator;

import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class CalculatorTest {

    private static Calculator calculator;

    @BeforeClass
    public static void init() {
        calculator = new Calculator();
    }

    @Test
    public void testRectCirc() {
        Assert.assertEquals(8, calculator.CalculateRectCirc(2,2));
    }

    @Test
    public void testFahrenheitToCelsius() {
        Assert.assertEquals(0.0, calculator.convertFarenheitToCelsius(32), 0.0001);
        Assert.assertEquals(100.0, calculator.convertFarenheitToCelsius(212), 0.0001);
    }

    @Test
    public void testFactorial() {
        Assert.assertEquals(1, calculator.factorial(0));
        Assert.assertEquals(1, calculator.factorial(1));
        Assert.assertEquals(120, calculator.factorial(5));
    }

    @Test
    public void testFibonacci() {
        Assert.assertEquals(0, calculator.fibbonacci(0));
        Assert.assertEquals(1, calculator.fibbonacci(1));
        Assert.assertEquals(2, calculator.fibbonacci(3));
    }

    @Test
    public void testPrime() {
        Assert.assertTrue(calculator.isPrime(2));
        Assert.assertTrue(calculator.isPrime(3));
        Assert.assertFalse(calculator.isPrime(4));
        Assert.assertFalse(calculator.isPrime(9));
    }

    @Test
    public void testGCD() {
        Assert.assertEquals(6, calculator.findGCD(12,18));
    }

    @Test
    public void testLCM() {
        Assert.assertEquals(36, calculator.findLCM(12,18));
    }

    @Test
    public void testPrimeEdgeCases() {
    Assert.assertFalse(calculator.isPrime(1));  // boundary
    Assert.assertFalse(calculator.isPrime(0));  // boundary
    Assert.assertFalse(calculator.isPrime(-5)); // safety case
}
}