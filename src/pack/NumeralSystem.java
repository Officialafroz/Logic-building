package pack;

import java.util.HashMap;
import java.util.Stack;

public class NumeralSystem {
    public static void main(String[] args) {
        //  WE'LL MAKE IT FOR INDIAN NUMERAL SYSTEM

        System.out.println(numeralFormat(newAlgorithm(904600L)));
    }

    public static Stack<String> newAlgorithm(long n) {
        HashMap<Integer, String> numerals = initializeMap();
        //USE STACK TO STORE NUMERALS, LATER POP EACH ONE AND APPEND IT TO THE STRING-BUILDER
        Stack<String> lifoNumerals = new Stack<>();

        // 674782L, 15842771067009L, 35800000067009L, 100067009L, 904600L (test - cases)
        int counter = 0;
        int val = 10;
        int previousNumber = 0;

        //USE SPECIAL VALUE IN CASE THE VALUE IS GREATER THAN CRORE
//        int specialVal = 100;

        while (n != 0) {
            //CASTING LONG TO INT GENERATES SOME GARBAGE VALUES
            int lastDigit = Math.toIntExact(n % 10);

            //SHORTENING NUMBER BY SINGLE DIGIT
            n /= 10;

            if (counter > 1) val *= 10;

            System.out.printf("Digit place(%d), last digit(%d), ", counter, lastDigit);

            //SPECIAL CASE FOR SINGLE DIGIT
            if (counter == 0 && n == 0) {
                lifoNumerals.push(numerals.get(lastDigit));
                System.out.printf("%nOriginal value : %d%n", n);
                break;
            }

            if (counter == 0 ||
                    ((counter > 2 && counter < 9) && counter % 2 != 0) ||
                    ((counter > 9 && counter < 14) && counter % 2 == 0)
            ) {
                previousNumber = lastDigit;
                System.out.printf("previous no(%d)", previousNumber);
            }

            if (counter == 1 ||
                    ((counter > 3 && counter < 9) && counter % 2 == 0) ||
                    ((counter > 9 && counter < 14) && counter % 2 != 0)
            ) {
                int sumVal = lastDigit * 10 + previousNumber;

                //FIRST PROBLEM - IT'S NOT FOR COUNTER ZERO
                if (previousNumber != 0) {
                    if (counter > 3) lifoNumerals.push(numerals.get(val/10));

                    if (sumVal <= 20) {
                        System.out.printf("sumVal(%d) ", sumVal);
                        lifoNumerals.push(numerals.get(sumVal));
                    } else {
                        lifoNumerals.push(numerals.get(previousNumber));
                        lifoNumerals.push(numerals.get(lastDigit * 10));
                    }
                }

                if (counter == 8) val = 10;
            }

            if (counter == 2 || counter == 9) {
                if (lastDigit != 0) {
                    //SECOND PROBLEM (SOLVED) - GETTING LD * VAL WHICH IS NOT POSSIBLE
                    lifoNumerals.push(numerals.get(val));
                    lifoNumerals.push(numerals.get(lastDigit));
                }
            }

            //FOURTH PROBLEM - NO SOLUTION FOR COUNTER NINE
            if (((counter >= 3 && counter < 9) && counter % 2 != 0) ||
                    counter == 9 ||
                    ((counter > 9 && counter < 14) && counter % 2 == 0)
            ) {
                if (n == 0) {
                    System.out.print(" val : " + val);
                    lifoNumerals.push(numerals.get(val));
                    lifoNumerals.push(numerals.get(lastDigit));
                }

//                if (lastDigit == 0 && n != 0) {}
            }
            counter++;
            System.out.printf("%nOriginal value(%d)%n%n", n);
        }

        return lifoNumerals;
    }

    public static StringBuilder numeralFormat(Stack<String> stack) {
        StringBuilder numeralFormat = new StringBuilder();

        while (!stack.isEmpty()) {
            numeralFormat.append(stack.pop()).append(" ");
        }

        return numeralFormat;
    }

    public static HashMap<Integer, String> initializeMap() {
        HashMap<Integer, String> numeralDecoding = new HashMap<>();
        //Initializing numeralDecoding
//        numeralDecoding.put(0, "zero");
        numeralDecoding.put(1, "one");numeralDecoding.put(2, "two");
        numeralDecoding.put(3, "three");numeralDecoding.put(4, "four");numeralDecoding.put(5, "five");
        numeralDecoding.put(6, "six");numeralDecoding.put(7, "seven");numeralDecoding.put(8, "eight");
        numeralDecoding.put(9, "nine");numeralDecoding.put(10, "ten");numeralDecoding.put(11, "eleven");
        numeralDecoding.put(12, "twelve");numeralDecoding.put(13, "thirteen");numeralDecoding.put(14, "fourteen");
        numeralDecoding.put(15, "fifteen");numeralDecoding.put(16, "sixteen");numeralDecoding.put(17, "seventeen");
        numeralDecoding.put(18, "eighteen");numeralDecoding.put(19, "nineteen");numeralDecoding.put(20, "twenty");
        numeralDecoding.put(30, "thirty");numeralDecoding.put(40, "forty");numeralDecoding.put(50, "fifty");
        numeralDecoding.put(60, "sixty");numeralDecoding.put(70, "seventy");numeralDecoding.put(80, "eighty");
        numeralDecoding.put(90, "ninety");numeralDecoding.put(100, "hundred");numeralDecoding.put(1000, "thousand");
        numeralDecoding.put(100000, "lakh");numeralDecoding.put(10000000, "crore");

        return numeralDecoding;
    }
}
