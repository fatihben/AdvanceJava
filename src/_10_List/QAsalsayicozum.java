package _10_List;

import java.util.ArrayList;
import java.util.List;

public class QAsalsayicozum {
    public static void main(String[] args) {
         /* TASK :
    100 den kucuk asal sayilari yazdiran bir code create ediniz.
     */
//2,3,5,7,11,13,17,19
        List<Integer> asalSayilar = new ArrayList<>();
        int sayi = 2;
        int sayac = 0;
        while (sayi < 100) {

            for (int i = 2; i <= sayi; i++) {

                if (sayi % i == 0) {
                    sayac++;
                }
            }

            if (sayac == 1) {
                asalSayilar.add(sayi);
            }

            sayi++;
            sayac = 0;
        }
        System.out.println(asalSayilar);
        System.out.println("100'e kadar olan asal sayilar ");
        }
    }
