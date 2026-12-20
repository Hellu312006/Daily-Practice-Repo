package Day_40;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class practical_316 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter your name: ");
        String name = br.readLine();

        System.out.print("Enter your age: ");
        int age = Integer.parseInt(br.readLine());

        System.out.println("Name: " + name + ", Age: " + age);
    }
}
