package _07_ForLoop;

import java.util.Scanner;

public class Q10 {
    /*
    Kullanıcıdan bir harf girmesini isteyiniz. Girilen harf sesli ise Sesli harf olduğunu,
    değilse sessiz harf olduğunu ekrana yazdırsın. Girdiği değer harf değilse yada
            1 karakterden fazla ise hata mesajı göstersin. (Test girilen harfi büyük yada küçüklüğüne duyarlıdır.)

    Sesli harfler: a,e,i,o,u

    Test Data:
    a

    Beklenen Çıktı:
    a harfi sesli harfdir.

    Test Data:
    d

    Beklenen Çıktı:
    d harfi sesiz harftir.

    Test Data:
    we  yada %

    Beklenen Çıktı:
    Yanlis karakter girdiniz!

     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("bir harf giriniz");
        String harf = scan.next();
        char harfi = harf.toLowerCase().charAt(0);
        if (harfi >= 'a' && harfi <= 'z') {
            if (harf.toLowerCase().equals("a")) {
                System.out.println(" a harfi sesli haftir");
            } else if (harf.toLowerCase().equals("e")) {
                System.out.println(" e harfi sesli haftir");
            } else if (harf.toLowerCase().equals("i")) {
                System.out.println(" i harfi sesli haftir");
            } else if (harf.toLowerCase().equals("o")) {
                System.out.println(" o harfi sesli haftir");
            } else if (harf.toLowerCase().equals("u")) {
                System.out.println(" u harfi sesli haftir");
            } else System.out.println(harf + " harfi sessiz harftir");

        } else System.out.println("sadece harf giriniz");

    }
}

