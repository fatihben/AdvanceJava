package _08_While_DoWhile;

import java.util.Scanner;

public class haftaninsorusu {
    public static void main(String[] args) {
        /* HAFTANIN TASK'iiii :-)
    Bir top belirli yükseklikten atılmaktadır.
    Atıldıktan sonra, atıldığı yüksekliğin 3/4 u kadar yerden yukarı doğru zıplamaktadır
    Top zıplama  yüksekliği 1 metrenin altına indiğinde durmaktadır.
    Bu ana kadar aldigi toplam yolu ve yere vurma sayısını bulan do while code blogu create ediniz.
*/
        Scanner scan = new Scanner(System.in);
        System.out.println("bir sayi giriniz");
        double yukseklik=scan.nextInt();

        double count=0;
double toplamYukseklik=0;
      do {toplamYukseklik+=yukseklik;
          yukseklik=yukseklik*3/4;
          count++;
          toplamYukseklik+=yukseklik;
      }
      while (yukseklik >=1);

              System.out.println("toplam ="+toplamYukseklik);
              System.out.println("Zıplama adedi ="+count);

          }
      }



