package _06_Method_Creation;

import java.util.Scanner;

public class Q11_Ariza {
    static int bakiye = 1000;
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

         /*
  Bakıye (başlangıç bakıyesi 1000 tl) öğrenme, para yatırma
  ve cekme, çıkış işlemlerinin yapıldıgı bir
   ATM app. method create ediniz
   */
Scanner scan = new Scanner(System.in);

System.out.println("Bakiye öğrenme icin B\n Para Yatirmak icin Y\n Para Cekmek icin P\n Cikis icin C basiniz");
      String giris=scan.nextLine();
        double bakiye=1000;

soruEkrani();


    }

    private static void soruEkrani() {
        System.out.println("Bakiye öğrenme icin B\n Para Yatirmak icin Y\n Para Cekmek icin P\n Cikis icin C basiniz");
        String giris=scan.nextLine();
        if (giris.toUpperCase().equals("B") ) {
            bakiyeOgren();
        }
        if (giris.toUpperCase().equals("Y")) {
            paraYatir();
        }
        if (giris.toUpperCase().equals("P")){
            paraCek();
        }
        if (giris.toUpperCase().equals("C")) {

            cıkıs();
        }


    }

    private static void cıkıs() {
        System.out.println("Yine bekleriz");
    }

    private static void paraCek() {
        System.out.println("Ne kadar cekmek istiyorsunuz");
        int paraCekme=scan.nextInt();
        if (paraCekme>bakiye) {
            System.out.println("Yetersiz bakiye");
        } else bakiye-=paraCekme;
        System.out.println("Yeni bakiyeniz "+bakiye +" olmustur");
soruEkrani();
    }

    private static void paraYatir() {

        System.out.println("Ne kadar yatirmak istiyorsunuz");
        int para=scan.nextInt();
        bakiye+=para;

        System.out.println("Yeni bakiyeniz "+bakiye +" olmustur");

soruEkrani();
    }

    private static void bakiyeOgren( ) {

        System.out.println("Bakiyeniz= "+bakiye);

         soruEkrani();

    }


}



