package Day_40;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class practical_315 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter a number: ");
        int num = Integer.parseInt(br.readLine()); // String read karke int mein convert

        System.out.println("You entered: " + num);
    }
}