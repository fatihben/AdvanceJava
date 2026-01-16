package _07_ForLoop;

import java.util.Scanner;

public class Q14 {

    /*  TASK :
        Girilen bir sayı kadar satır ve sütünu olan ve
        sağ kenara dayalı üçgeni basan kodu yazınız.

        Ekran Çıktısı
        Bir sayi giriniz: 5
            *
           **
          ***
         ****
        *****

        */

     /*
                    *
                    * *
                    * * *
                    * * * *
                    * * * * *
                    şeklini yazdırınız
             */

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("bir sayi giriniz");
        int sayi = scanner.nextInt();
        for (int i = 0; i <= sayi; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.printf("% - *");
            }
            System.out.println("");
        }







    }
}
