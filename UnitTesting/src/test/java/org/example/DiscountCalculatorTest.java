package org.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DiscountCalculatorTest {
 @Test
    public void testHalfOff() {
        DiscountCalculator calculator = new DiscountCalculator();
        double newTotal = calculator.halfOff(19.98);
        //apparently when it comes to using assertEquals on doubles, you have ot include a delta or a tolerance!
        assertEquals(9.99, newTotal, 0.001);
    }
    //edge case for if the total is 0
    @Test
    public void testHalfOffZero() {
        DiscountCalculator calculator = new DiscountCalculator();
        double newTotal = calculator.halfOff(0.00);
        assertEquals(0.00, newTotal, 0.001);
    }
    @Test
    public void testQuarterOff() {
        DiscountCalculator calculator = new DiscountCalculator();
        double newTotal = calculator.quarterOff(100.00);
        assertEquals(75.00, newTotal, 0.001);
    }
    //edge case for if the total is a large number
    @Test
    public void testQuarterOffLargeTotal() {
        DiscountCalculator calculator = new DiscountCalculator();
        double newTotal = calculator.quarterOff(500000000);
        assertEquals(375000000, newTotal, 0.001);
    }
    @Test
    public void testThirdOff() {
        DiscountCalculator calculator = new DiscountCalculator();
        double newTotal = calculator.thirdOff(99.99);
        assertEquals(66.66, newTotal, 0.001);
    }
    @Test
    public void testFree() {
        DiscountCalculator calculator = new DiscountCalculator();
        double newTotal = calculator.free(1000000000.00);
        assertEquals(0.0, newTotal, 0.001);
    }
}
