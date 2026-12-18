
package day11;

public class twonumberandtheirsum {

    static void sum(int a, int b) {
        System.out.println("The sum of two Numbers: " + (a + b));
    }

    static void evenorodd(int c) {
        if (c % 2 == 0) {
            System.out.println("Even: " + c);
        } else {
            System.out.println("Odd: " + c);
        }
    }

    static void largenum(int a, int b, int c) {
        if (a > b) {
            if (a > c) {
                System.out.println("A is largest: " + a);
            } else {
                System.out.println("C is largest: " + c);
            }
        } else {
            if (b > c) {
                System.out.println("B is largest: " + b);
            } else {
                System.out.println("C is largest: " + c);
            }
        }
    }

    static void total(String name, int mark1, int mark2, int mark3) {
        System.out.println("Name: " + name);
        System.out.println("1st Sub marks: " + mark1);
        System.out.println("2nd Sub marks: " + mark2);
        System.out.println("3rd Sub marks: " + mark3);
        System.out.println("Total marks: " + (mark1 + mark2 + mark3));
    }

    static void leapyear(int n) {
        if (n % 400 == 0 || (n % 4 == 0 && n % 100 != 0)) {
            System.out.println("Leap year");
        } else {
            System.out.println("Not a Leap Year");
        }
    }

    static void palindrome(int a) {
        int rev = 0;
        int original = a;

        for (int i = a; i > 0; i /= 10) {
            rev = rev * 10 + i % 10;
        }

        System.out.println("Reverse: " + rev); 

        if (rev == original) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }

    public static void main(String[] args) {

        sum(5, 10);
        evenorodd(77);
        largenum(45, 55, 78);
        total("Saran", 56, 67, 78);
        leapyear(2001);
        palindrome(156);
    }
}
