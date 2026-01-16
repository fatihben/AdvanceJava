package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Q11 {

    public static void main(String[] args) {
Scanner scan= new Scanner(System.in);
        System.out.println("Lutfen gunu giriniz");
        int gun=scan.nextInt();

        System.out.println("Lutfen ayi giriniz");
        int ay=scan.nextInt();
        System.out.println("Lutfen yili giriniz");
        int yil=scan.nextInt();
        if ((gun<0 || gun>31) || (ay<0 || ay>12) || (yil<0 || yil>2400)) {System.out.println("Lutfen gecerli bir tarih giriniz");}

        System.out.println("Gün ay yil= "+gun+"."+ay+"."+yil);
        System.out.println("Ay gün yil= "+ay+"."+gun+"."+yil);
        System.out.println("Yil ay gün= "+yil+"."+ay+"."+gun);
        /* TASK :
        Kullanıcıdan bir tarihi gün, ay ve yıl şeklinde alıp bu tarihi
        ay, gün, yıl ve yıl, ay, gün sıralarına çevirerek yazan bir kod yazınız.



        Örnek Ekran Çıktısı
        Lütfen günü giriniz: 10
        Lütfen ayı giriniz: 02
        Lütfen yılı giriniz: 2009
        Gün ay yıl: 10.02.2009
        Ay gün yıl: 02.10.2009
        Yıl ay gün: 2009.02.10
        */


    }
}
