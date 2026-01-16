package _10_List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class QManavCozumSORUVAR {
    static double toplam = 0;

    public static void main(String[] args) {
        /* TASK :
         * Basit bir 5 ürünlü manav alisveris programi yaziniz.
         *
         * 1. Adim : urun listesinden urun sectir ve kac kilo oldugunu sor.
         * 2. Adim : Baska bir urun almak isteyip istemedigini sor.
         * 			 istemiyorsa toplam miktari goster, istiyorsa tekrar urun sectir.
         * 			 Bu islemi alisverisi bitirmek isteyene kadar tekrarla.
         * 3. Adim : Musteri her urun sectiginde, aldigi urunun fiyatini toplam fiyata ekle.
         * 4. Adim : Alisveris bitince toplam odemesi gereken tutari goster.
         *
         * */
        List<String> manav = new ArrayList<>(Arrays.asList("Domates, urun kodu 1", "Biber, urun kodu 2", "Patlican, urun kodu 3", "Sogan, urun kodu 4", "Patates, urun kodu 5"));
        Scanner scan = new Scanner(System.in);


        satis();

        baska();


    }

    private static void satis() {
        Scanner scan = new Scanner(System.in);

        System.out.println("İstediginiz urun kodunu giriniz/n Domates, urun kodu 1\", \"Biber, urun kodu 2\", \"Patlican, urun kodu 3\", \"Sogan, urun kodu 4\", \"Patates, urun kodu 5");
        int urun = scan.nextInt();
        System.out.println("kac kilo istiyorsunuz");
        int kilo = scan.nextInt();
        if (urun == 1) {
            toplam += kilo * 5;
        }
        if (urun == 2) {
            toplam += kilo * 3;
        }
        if (urun == 3) {
            toplam += kilo * 7;
        }
        if (urun == 4) {
            toplam += kilo * 8;
        }
        if (urun == 5) {
            toplam += kilo * 6;
        }
        System.out.println("Toplam tutar =" + toplam);
        baska();
    }


    private static void baska() {
        Scanner scan = new Scanner(System.in);

        System.out.println("baska bir sey almak istermisiniz, evet ise E, hayır ise H basınız");
        String cevap = scan.nextLine();
        if (cevap.equalsIgnoreCase("e")) {
            satis();
        } else if (cevap.equalsIgnoreCase("H")) {
           kasa();

             } else System.out.println("yanlıs giris yaptiniz");
        }

    private static void kasa() {
        System.out.println("toplam odeme= "+toplam);
    }
}

    //loop'u sonlandıramadım
