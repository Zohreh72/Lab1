import java.util.*;
/*
 * IT-2660 - Lab 1
 * Student Name: Zohreh Khoshpour
 */

public class App {
    public static void main(String[] args) {
        System.out.println("hello, world!");

        Lab1 lab = new Lab1();
        System.out.println(lab.increment(1));

        int[] numbers = { 5, 9, 3, 12, 7, 3, 11, 5 }; // an array with values {5, 9, 3, 12, 7, 3, 11, 5}

        // Output the array in order using a while loop
        int i = 0;
        while (i < numbers.length) {
            System.out.print(numbers[i] + " ");
            i++;
        }
        System.out.println();

        // Output the array in reverse using a for loop
        for (int j = numbers.length - 1; j >= 0; j--) {
            System.out.print(numbers[j] + " ");
        }
        System.out.println();

        // Output the first and last values of the array
        System.out.println("First value: " + numbers[0]);
        System.out.println("Last value: " + numbers[numbers.length - 1]);

        System.out.println("Increment 1: " + lab.increment(1));
        System.out.println("Max (5, 9): " + lab.max(5, 9));
        System.out.println("Min (5, 9): " + lab.min(5, 9));
        System.out.println("Sum: " + lab.sum(numbers));
        System.out.println("Average: " + lab.average(numbers));
        System.out.println("Max in array: " + lab.max(numbers));
        System.out.println("Min in array: " + lab.min(numbers));

    }
}

// Add all of the methods here
class Lab1 {
    public int increment(int num) {
        return ++num;
    }

    // max(int a, int b)
    public int max(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    // min(int a, int b)
    public int min(int a, int b) {
        if (a < b) {
            return a;
        }
        return b;
    }

    // sum(int[] nums)
    public int sum(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        return total;
    }

    // average(int[] nums)
    public double average(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        return (double) total / nums.length;
    }

    // max(int[] nums)
    public int max(int[] nums) {
        int maxValue = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > maxValue) {
                maxValue = nums[i];
            }
        }
        return maxValue;
    }

    // min(int[] nums)
    public int min(int[] nums) {
        int minValue = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < minValue) {
                minValue = nums[i];
            }
        }
        return minValue;
    }
}