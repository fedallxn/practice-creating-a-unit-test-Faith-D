package org.example;

public class DiscountCalculator {
    public double halfOff(double total) {
        return total * 0.5;
    }
    public double thirdOff(double total) {
        return total * (2.0/3.0);
    }
    public double quarterOff(double total) {
        return total * 0.75;
    }
    public double free(double total) {
        return total * 0;
    }
}
