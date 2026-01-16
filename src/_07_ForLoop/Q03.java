package _07_ForLoop;

import java.util.Scanner;

public class Q03 {
    public static void main(String[] args) {

        /* TASK :
        Girilen bir stringdeki a harfi sayısını bulunuz.
        ama  c harfine  gelirse döngüden çıkılsın

        Bugün hava oldukca güzel.-> 2
         str.CharAt(0)

         */
        Scanner scanner = new Scanner(System.in);

        System.out.println("bir metin giriniz");

        String str = scanner.nextLine();
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'c') {
                break;

            } else if (str.charAt(i) == 'a') {
                count++;

            }

        }
        if (count != 0) {
            System.out.println(count);
        }
    }
}