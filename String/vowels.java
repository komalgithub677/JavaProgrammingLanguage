package String;

import java.util.Scanner;

public class vowels {
    public static void main(String[] args) {
        String str = new String("komal");

        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        System.out.println("Count of vowels is:" + count);

    }

}
