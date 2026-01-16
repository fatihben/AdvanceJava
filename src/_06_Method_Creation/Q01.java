package _06_Method_Creation;

import java.util.Scanner;

public class Q01 {

    public static void main(String[] args) {

		/* TASK :
           String girildiginde ilk iki karakteri haric string return eden java method yaziniz
           Ancak ilk karakter 'g' ve ikinci karakteri 'h' ise bu karakterler de return edilsin
          ORNEK:
           INPUT      :  goat
                         photo
                         ghost
                         kalem
           OUTPUT :      gat
                         hoto
                         ghost
                         lem
		 */

        Scanner scan = new Scanner(System.in);
        System.out.println("bir kelime giriniz");
        String kelime = scan.nextLine();

        method(kelime);


    }

    private static void method(String kelime) {
        if (kelime.substring(0,1).equals("g") && kelime.substring(1,2).equals("h")) {
            System.out.println("gh"+kelime.substring(2));
        } else if (kelime.substring(0,1).equals("g")) {
            System.out.println("g" + kelime.substring(2));
        }else if (kelime.substring(1,2).equals("h")) {
            System.out.println("h"+kelime.substring(2));
        }else System.out.println(kelime.substring(2));

    }

}