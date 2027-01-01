package Day_41;

import java.util.Scanner;

public class practical_321 {
    static class Complex {
        int real;
        int image;

        Complex(int real, int image) {
            this.real = real;
            this.image = image;
        }

        void show() {
            if (image >= 0) {
                System.out.println(real + " + " + image + "i");
            } else {
                System.out.println(real + " - " + (-image) + "i");
            }
        }

        static Complex add(Complex n1, Complex n2) {
            return new Complex(n1.real + n2.real, n1.image + n2.image);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter real part of first complex number: ");
        int r1 = sc.nextInt();
        System.out.print("Enter imaginary part of first complex number: ");
        int i1 = sc.nextInt();

        System.out.print("Enter real part of second complex number: ");
        int r2 = sc.nextInt();
        System.out.print("Enter imaginary part of second complex number: ");
        int i2 = sc.nextInt();

        Complex c1 = new Complex(r1, i1);
        Complex c2 = new Complex(r2, i2);

        System.out.print("First Complex Number: ");
        c1.show();
        System.out.print("Second Complex Number: ");
        c2.show();

        Complex result = Complex.add(c1, c2);
        System.out.print("Addition is: ");
        result.show();

        sc.close();
    }
}
