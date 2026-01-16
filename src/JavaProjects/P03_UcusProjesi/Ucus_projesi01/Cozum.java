package JavaProjects.P03_UcusProjesi.Ucus_projesi01;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Cozum {
    static String sehir;
    static double toplam;
    static Scanner scan;

    public static void main(String[] args) {
         /*
    A şehrinden uçmak isteyen bir yolcu B şehrine 500km C şehrine  700km  D şehrine  900 km mesafededir.
    Bilet tarifesi:
    km birim fiyati : 0.10$
    yolcu 12 yasindan kucukse toplam fiyat %50 indirim,
    12 ve 24 yas arasindaysa 10% indirim,
    65 yasindan buyukse 30% indirim,
    bilet gidis donus alinirrsa 20% indirim uygulayan bi app create ediniz

 */
        Scanner scan=new Scanner(System.in);


        System.out.println("Java Havayollarına Hoş Geldiniz");
        System.out.println("Yolcumuzun doğum tarihini gün, ay, yıl olarak giriniz");
        int gun=scan.nextInt();
        int ay=scan.nextInt();
        int yil=scan.nextInt();
        LocalDate dogumGunu=LocalDate.of(yil,ay,gun);
        LocalDate bugun= LocalDate.now();
       int yas= Period.between(dogumGunu,bugun).getYears();
        uzaklikFiyatHesapla();
        double yeniToplam=0;

        if (yas<12){
            yeniToplam=toplam*.5;
        }else if (yas>12 && yas<24){
            yeniToplam=toplam*.9;
        }else if (yas>65){
            yeniToplam=toplam*.7;
        }else yeniToplam=toplam;

        System.out.println(yas+"yaşındaki yolcumuz için toplam tutar= "+yeniToplam);
}

    private static double uzaklikFiyatHesapla() {
        System.out.println("Hangi şehre gitmek istiyorsunuz");
        Scanner scan=new Scanner(System.in);

        String sehir = scan.nextLine();

        if (sehir.equalsIgnoreCase("B")) {
            toplam = 500 * 0.1;
        }
        if (sehir.equalsIgnoreCase("C")) {
            toplam = 700 * 0.1;
        }
        if (sehir.equalsIgnoreCase("D")) {
            toplam = 900 * 0.1;
        }
        System.out.println("Gidiş dönüş bileti alacaksınız E tuşuna basınız");
        String gidisDonus = scan.nextLine();
        if (gidisDonus.equalsIgnoreCase("E")) {
            toplam = toplam * 2 * .8;
        }
    return toplam;
    }}