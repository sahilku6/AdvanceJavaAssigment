package org.example.service;

public class CalculationService {
    public static int add(int a, int b) {
        return a + b;
    }
    public static int subtraction(int a, int b) {
        return a - b;
    }
    public static int multiplication(int a, int b) {
        return a * b;
    }
    public static int division(int a, int b) {
        return a / b;
    }

    public static int anyNumberOfNumbers(int...numbers){
        int b=0;
        for(int a:numbers){
            b+=a;
        }
        return b;
    }
}
