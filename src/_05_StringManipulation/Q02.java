package _05_StringManipulation;

import java.util.Scanner;

public class Q02 {
    public static void main(String[] args) {
      /* TASK :
       Kullanıcıdan tek seferde alacağınız 2 kelimelik ad soyadı 2 ayrı kelimeye ayırınız,
       ad ayrı soyad ayrı sekilde ekrana yazdırınız.
       */
        Scanner scan=new Scanner(System.in);
        System.out.println("2 kelimeli ad soyadınızı giriniz");

        String kelime = scan.nextLine();
        int bosluk= kelime.indexOf(" ");

        String ad=kelime.substring(0,bosluk);
        String soyad=kelime.substring(bosluk+1,kelime.length());

        System.out.println("Isim= " +ad);
        System.out.println("Soyisim= " +soyad);


    }
}
