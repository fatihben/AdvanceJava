package _06_Method_Creation;

import java.util.Scanner;

public class Q06 {

 /*
        TASK  :
        Bir String içindeki tüm karakterleri en fazla bir kez yazdıran parametreli bir method create ediniz.
        Test Data:
        input: "aabbcccccddddaaa"
        output: abcd
     */
 public static void main(String[] args) {
     Scanner scan = new Scanner(System.in);
     System.out.println("Bir yazi giriniz");
     String yazi=scan.nextLine();

     karakterKontrol(yazi);


 }

    private static void karakterKontrol(String yazi) {
        for (int i = 0; i < yazi.length(); i++) {
           // if (yazi.charAt(i)==
        }

    }


}
