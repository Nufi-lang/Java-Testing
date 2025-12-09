package org.example;

public class Calculator {
    public int add(int a, int b) { return a + b; }
    public int subtract(int a, int b) { return a - b; }
    public int multiply(int a, int b) { return a * b; }
    public int divide(int a, int b) { if(b == 0) throw new ArithmeticException("Cannot divide by zero"); return a / b;  }

    public boolean isPalindrome(String str){
        str = str.replaceAll("\\s+","").toLowerCase();
        int left = 0;
        int right = str.length()-1;
        while(left<right){
            if(str.charAt(left) != str.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}
