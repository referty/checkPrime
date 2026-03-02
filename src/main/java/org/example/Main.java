package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner number1 = new Scanner(System.in);
        int n1 = number1.nextInt();
        int n2 = number1.nextInt();
        if (n1 > n2) {
            return;
        }
        int counter = 0;
        for (int i = n1; i <= n2; ++i) {
            if (isPrime(i)) {
                counter++;
            }
        }
        System.out.println(counter);
    }

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); ++i) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
