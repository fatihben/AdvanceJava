package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
      Scanner scan=new Scanner(System.in);
       /* System.out.print("Ehliyet varsa 1 yoksa 0 giriniz");
        int ehliyet=scan.nextInt();
        System.out.println("Hizinizi giriniz");
        int hiz= scan.nextInt();

        if (ehliyet==1) {if (hiz<0) {System.out.println("negatif hız olmaz");}
            else if (hiz>=55 & hiz<75){
            System.out.println("Ceza="+ 100 + "USD");
         }
            else if (hiz>=75 & hiz>85){
            System.out.println("Ceza="+ 150+ "USD");
         }
         else if (hiz>=85 & hiz<95){
            System.out.println("Ceza="+ 320+ "USD");
            }
            else if (hiz>=95){
            System.out.println("Ceza="+ 500+ "USD");
            }

        else if(ehliyet==0){
            System.out.println("ehliyet var mı yok mu");
        }
            if (ehliyet==1) {if (hiz<0) {System.out.println("negatif hız olmaz");}
            else if (hiz>=55 & hiz<75){
            System.out.println("Ceza="+ 300 + "USD");
            }
             else if (hiz>=75 & hiz>85){
             System.out.println("Ceza="+ 350+ "USD");
             }
             else if (hiz>=85 & hiz<95){
            System.out.println("Ceza="+ 520+ "USD");
             }
             else if (hiz>=95){
            System.out.println("Ceza="+ 700+ "USD");
             }

        else if(ehliyet==0){
            System.out.println("ehliyet var mı yok mu");
        }}
        /*
            TASK :
            Kulanıcıdan aracının hızını alınız
            Trafik cezasının değerini hesaplayın.
            45 hız sınırıdır.
            Eğer hızınız 55-74 arasında ise:
            Ceza 100 $'dır.

            Eğer hızınız 75 - 84 arasında ise:
            Ceza 150 $'dır.

            Eğer hızınız 85 -94 arasında ise:
            Ceza 320 $'dır.

            Eğer hızınız 94'den daha fazla ise:
            Ceza 500 $'dır.

            ve ayrıca,
            Eğer sürücünün ehliyeti yoksa cezaya 200 $ eklenir.

            Örn: Hızınız 77 iken cezanız 150$'dır ama ehliyetiniz yoksa ceza 350 $ olur.

-----------------------------------------

            Örn;

            currentSpeed(Hızınız) 87
            ve isDriverLicenceAvailable(Ehliyeti var mı?) = true;

            sonuç 320 olmalıdır.

            currentSpeed(Hızınız) 65
            ve isDriverLicenceAvailable(Ehliyeti var mı?) = false;

            sonuç 300 olmalıdır.
     */



    }
}
