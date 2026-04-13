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
    public void testPower() {
        Assert.assertEquals(8.0, calculator.powerTwoNumbers(2, 3), 0.0001);
    }

    @Test
    public void testSqrt() {
        Assert.assertEquals(4.0, calculator.sqrt(16), 0.0001);
    }

    @Test
    public void testSquareArea() {
        Assert.assertEquals(25.0, calculator.CalculateSquareArea(5), 0.0001);
    }

    @Test
    public void testRectArea() {
        Assert.assertEquals(20.0, calculator.CalculateRectArea(4, 5), 0.0001);
    }

    @Test
    public void testSquareCirc() {
        Assert.assertEquals(20, calculator.CalculateSquareCirc(5));
    }

    @Test
    public void testRectCirc() {
        Assert.assertEquals(8, calculator.CalculateRectCirc(2, 2)); // Twój test
        Assert.assertEquals(18, calculator.CalculateRectCirc(4, 5)); // branch coverage
    }

    @Test
    public void testTriangleArea() {
        Assert.assertEquals(10.0, calculator.CalculateTriangleArea(4, 5), 0.0001);
    }

    @Test
    public void testTriangleCirc() {
        Assert.assertEquals(12.0, calculator.CalculateTriangleCirc(3, 4, 5), 0.0001);
    }

    @Test
    public void testCelsiusToFahrenheit() {
        Assert.assertEquals(50.0, calculator.convertCelsiusToFarenheit(10), 0.0001);
    }

    @Test
    public void testFahrenheitToCelsius() {
        Assert.assertEquals(0.0, calculator.convertFarenheitToCelsius(32), 0.0001);
    }

    @Test
    public void testMphToKph() {
        Assert.assertEquals(16.1, calculator.convertFromMphToKph(10), 0.0001);
    }

    @Test
    public void testFactorial() {
        Assert.assertEquals(120, calculator.factorial(5));
        Assert.assertEquals(1, calculator.factorial(0)); // branch (i < 1)
    }

    @Test
    public void testFibonacci() {
        Assert.assertEquals(0, calculator.fibbonacci(0));
        Assert.assertEquals(1, calculator.fibbonacci(1));
        Assert.assertEquals(5, calculator.fibbonacci(5));
    }

    @Test
    public void testGCD() {
        Assert.assertEquals(6, calculator.findGCD(12, 18));
    }

    @Test
    public void testLCM() {
        Assert.assertEquals(36, calculator.findLCM(12, 18));
    }

    @Test
    public void testPrime() {
        Assert.assertFalse(calculator.isPrime(1));
        Assert.assertTrue(calculator.isPrime(7));
        Assert.assertFalse(calculator.isPrime(8));
    }
}