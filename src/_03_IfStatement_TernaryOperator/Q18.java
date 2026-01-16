package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Q18 {
    public static void main(String[] args) {

Scanner scanner = new Scanner(System.in);
        System.out.println("Vize degerini giriniz");
        double vize= scanner.nextDouble();
        System.out.println("Vize sınav yuzdesi giriniz");
        double vizeYuzde=scanner.nextDouble();
        System.out.println("Final sinav sonucunu giriniz");
        double finalSonuc= scanner.nextDouble();
        System.out.println("Final sinav yuzdesini giriniz");
        double finYuzde=scanner.nextDouble();
        if (vizeYuzde<0 || vizeYuzde>1 ||finYuzde<0 || finYuzde>1) {
            System.out.println("Vize ve final yüzdeleri 0 ile 1 arasında girilmelidir");
        }
        if (vize<0 || vize>100 ||finalSonuc<0 || finalSonuc>100) {
            System.out.println("Vize ve final sonucları 0 ile 100 arasında girilmelidir");
        }
         double dersOrt=vize*vizeYuzde+finalSonuc*finYuzde;
        if (dersOrt>=90) {
            System.out.println("Notunuz AA");
        }else if (dersOrt<90 & dersOrt>=80) {
            System.out.println("Notunuz BA");
        }else if (dersOrt<80 & dersOrt>=70) {
            System.out.println("Notunuz BB");
        }else if (dersOrt<70 & dersOrt>=60) {
            System.out.println("Notunuz BC");
        }else if (dersOrt<60 & dersOrt>=50) {
            System.out.println("Notunuz CC");
        }else if (dersOrt<50 & dersOrt>=40) {
            System.out.println("Notunuz DC");
        }else if (dersOrt<40 & dersOrt>=30) {
            System.out.println("Notunuz DD");
        }else  {
            System.out.println("Notunuz FF");}
        System.out.println("Dersin not ortalamasi="+dersOrt);

        /* TASK :
        1.Kullanıcıya    "Vize sınav sonucunuzu giriniz :"
        2.vize notu double değerinde girilecek.

        3. Kullanıcıya  "Vize sınavı yüzdesini giriniz". ->> double olmalı ->> 0,40 etkiliyor   !!Yüzde kaç etkilediğini Sisteme siz giriyorsunuz.!!

        4.Kullanıcıya    "Final sınav sonucunuzu giriniz.

        5. final notu double değerinde olmalı. (örn: 65,5)

        6.Kullanıcıya    "Final sınavı yüzdesini giriniz"-->> double olmalı ->> 0,60 etkiliyor.

        7. Vize final ortalamasını bulmak için, vize nin yüzde40 ı, finalin yüzde60 ı alınmalı ve çıkan sonuçlar toplanmalıdır.

        8. Çıkan sonucu (dersin not ortalamasını)   double toplam  ' a eşitleyebilirsiniz.



                                        eğer ortalaması 90(90 dahil) 'dan büyük ise, harf notu olarak AA,
                                                                        80(80dahil)   ile 90 arasında ise  BA,
                                                                        70(70 dahil)   ile 80 arasında ise BB,
                                                                        60(60dahil) ile 70 arasında ise CB,
                                                                        50(50 dahil) ile 60 arasında ise CC,
                                                                     40(40 dahil) ile 50 arasında ise DC,
                                                                     30(30 dahil) ile 40 arasında ise DD,
                                                                     30 'dan düşük ise FF            gelmeli.
         */

    }
}
