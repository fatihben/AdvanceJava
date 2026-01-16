package _06_Method_Creation;

import java.util.Scanner;

public class Q03 {
    public static void main(String[] args) {

/*      TASK :
        Saati saniyeye, mil'i kilometreye, kilogrami gram'a
        ceviren bir method yaziniz.

 */

        Scanner scan = new Scanner(System.in);
        System.out.println("bir saat giriniz");
       int saat=scan.nextInt();

       saatcevir(saat);
        System.out.println("bir mil giriniz");
        double mil=scan.nextInt();
   milcevir(mil);

   System.out.println("bir kg giriniz");
        int kg=scan.nextInt();
   kgcevir(kg);
    }

    private static void kgcevir(int kg) {
       int gram=kg*1000;
        System.out.println(gram+" gr");

    }

    private static void milcevir(double mil) {

        double km=mil*0.62;
        System.out.println(km+" km");
    }

    private static void saatcevir(int saat) {
        int sn=saat*3600;
        System.out.println(sn+" sn");
    }
}

