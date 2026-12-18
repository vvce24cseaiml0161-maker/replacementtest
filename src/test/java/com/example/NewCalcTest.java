
package com.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class NewCalcTest {

    NewCalc c = new NewCalc();

    @Test
    public void testAddition() {
        Assert.assertEquals(c.add(10, 5), 15);
    }

    @Test
    public void testSubtraction() {
        Assert.assertEquals(c.subtract(10, 5), 5);
    }

    @Test
    public void testMultiplication() {
        Assert.assertEquals(c.multiply(10, 5), 50);
    }

    @Test
    public void testDivision() {
        Assert.assertEquals(c.divide(10, 5), 2.0);
    }

    @Test
    public void testDivisionByZero() {
        Assert.expectThrows(ArithmeticException.class,
                () -> c.divide(10, 0));
    }
}
