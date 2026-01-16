package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Q13 {

    public static void main(String[] args) {
Scanner scan=new Scanner(System.in);
        System.out.println("Ücgenin kenarlarini giriniz");
        double a=scan.nextDouble();
        double b=scan.nextDouble();
        double c=scan.nextDouble();
if (a<=0 || b<=0 || c<=0){
    System.out.println("Kenar uzunluklari negatif sayi olamaz");
}
        if (a*a+b*b==c*c) {
            System.out.println("Bu bir dik üçgendir");


        }else if (a*a==b*b+c*c) { System.out.println("Bu bir dik üçgendir");
        }else if (b*b==a*a+c*c) {
            System.out.println("Bu bir dik üçgendir");
        } else System.out.println("Bu bir dik üçgen değildir.");

    /*  TASK bl:
        Kullanıcıdan üç adet sayı alarak bu sayıların
        bir dik üçgenin kenar uzunlukları olup olmadığını hesaplatan bir kod yazınız
        (Yardım: Bir üçgenin dik olduğunu anlamak için a2+b2=c2 pisagor
        bağlantısından yararlanabilirsiniz)

        Örnek Ekran Çıktısı
        birinci kenarı giriniz: 2
        ikinci kenarı giriniz 15
        üçüncü kenarı giriniz: 7
        Bu bir dik üçgen değildir.

        Bu bir dik üçgendir
     */


    }
}
