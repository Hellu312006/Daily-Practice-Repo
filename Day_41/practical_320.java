package Day_41;

import java.util.Scanner;

public class practical_320 {
    public static String addBinary(String x, String y) {
        int i = x.length() - 1;
        int j = y.length() - 1;
        int carry = 0;
        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;

            if (i >= 0) {
                sum += x.charAt(i) - '0';
                i--;
            }

            if (j >= 0) {
                sum += y.charAt(j) - '0';
                j--;
            }

            result.append(sum % 2);
            carry = sum / 2;
        }

        return result.reverse().toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary string: ");
        String x = sc.next();

        System.out.print("Enter second binary string: ");
        String y = sc.next();

        String sum = addBinary(x, y);

        System.out.println("Sum of binary strings: " + sum);

        sc.close();
    }
}
