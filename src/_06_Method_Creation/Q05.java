package _06_Method_Creation;

import java.util.Scanner;

public class Q05 {

    public static void main(String[] args) {
         /*
        TASK :
        Bir String içinde kaç kelime olduğunu yazdıran bir method create ediniz.
       Test Data:
       Input the string: The quick brown fox jumps over the lazy dog.
 	   Expected Output: Number of words in the string: 9
         */
        Scanner scan = new Scanner(System.in);
        System.out.println("bir yazi giriniz");
        String yazi=scan.nextLine();
         kacKelime(yazi);




    }

    private static void kacKelime(String yazi) {

       int bosluk= yazi.indexOf(" ");
       int counter=0;
        for (int i = 0; i < yazi.length(); i++) {
            if (yazi.charAt(i) == ' ') {
                counter++;
            }
        }
        System.out.println(counter+=1);
    }
}
