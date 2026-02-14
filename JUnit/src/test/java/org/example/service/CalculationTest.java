package org.example.service;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class CalculationTest {

    @BeforeClass
    public static void Check(){
        System.out.println("checking validation");
    }

    @Test(timeout = 8000)
    public void addTest() throws InterruptedException {

        Thread.sleep(3000);
        System.out.println("We are running Addition the test case");
        int result=CalculationService.add(25,12);
        int expected=37;

        Assert.assertEquals(expected,result);
    }

    @Test(timeout = 8000)
    public void subtractTest() throws InterruptedException {
        Thread.sleep(3000);
        System.out.println("We are running Subtract the test case");
        int result=CalculationService.subtraction(25,12);
        int expected=13;
        Assert.assertEquals(expected,result);
    }

    @Test(timeout = 8000)
    public void multiplyTest() throws InterruptedException {
        Thread.sleep(3000);
        System.out.println("We are running Multiply the test case");
        int result=CalculationService.multiplication(25,12);
        int expected=300;
        Assert.assertEquals(expected,result);
    }

    @Test(timeout = 8000)
    public void divideTest() throws InterruptedException {
        Thread.sleep(3000);
        System.out.println("We are running Divide the test case");
        int result=CalculationService.division(25,12);
        int expected=2;
        Assert.assertEquals(expected,result);
    }

    @Test(timeout = 8000)
    public void testAnyNumberOfNumbers() throws InterruptedException {
        Thread.sleep(3000);
        System.out.println("We are running testAnyNumberOfNumbers Method the test case");

        Assert.assertEquals(6, CalculationService.anyNumberOfNumbers(1, 2, 3));
        Assert.assertEquals(30, CalculationService.anyNumberOfNumbers(10, 20));
    }


    @AfterClass
    public static void clear(){
        System.out.println("garbage collecting");
    }
}
