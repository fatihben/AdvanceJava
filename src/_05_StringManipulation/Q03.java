package _05_StringManipulation;

import java.util.Scanner;

public class Q03 {
    public static void main(String[] args) {
       /*  TASK :
        Kullanıcıdan alacağınız, 3 kelimedne oluşan ismi
         Örn. Ahmet Emin Yılmaz -> A.E.Y.  formatıyla yazdırınız.
        */
        Scanner scan=new Scanner(System.in);
        System.out.println("3 kelimeli ad soyadınızı giriniz");

        String kelime = scan.nextLine();
        int bosluk= kelime.indexOf(" ");
        int ikinciBosluk=kelime.indexOf(" ",bosluk+1);



        String ad=kelime.substring(0,bosluk);
        String ikinciAd=kelime.substring(bosluk+1,ikinciBosluk);
        String soyad=kelime.substring(ikinciBosluk+1,kelime.length());


        System.out.println("Isim= " +ad);
        System.out.println("ikinici isim= " +ikinciAd);
        System.out.println("Soyisim= " +soyad);
        System.out.println(ad.substring(0,1)+". "+ikinciAd.toUpperCase().substring(0,1)+". "+soyad.toUpperCase().substring(0,1)+". ");
    }
}
