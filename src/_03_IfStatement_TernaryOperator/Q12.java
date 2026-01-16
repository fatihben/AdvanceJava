package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Q12 {

    public static void main(String[] args) {
      Scanner scan=new Scanner(System.in);
        System.out.println("Vize ve final notlarınızı giriniz");
      double vize= scan.nextDouble();
      double fin=scan.nextDouble();
        System.out.println("Vize ve final oranlarını giriniz");
        double vizeYuzde=scan.nextDouble();
        double finYuzde=scan.nextDouble();
        double gecmenotu=vize*vizeYuzde/100+fin*finYuzde/100;
if (vize<0 || vize >100) {
    System.out.println("Gecerli bir not giriniz");
}

        if (fin<0 || fin>100) {
            System.out.println("Gecerli bir not giriniz");
        }
        if (gecmenotu > 50) {
            System.out.println("Tebrikler dersi başarı ile geçtiniz"+ gecmenotu);
        } else System.out.println("Malesef dersten kaldiniz"+gecmenotu);



      /*
        TASK :
        Kullanıcıdan vize ve final notlarını alınız.
        Kullanıcın istediği oranlarda vize ve final yüzdeleri not ile not ortalamasını hesaplayıp
        not ortalamasını yazdırıp 50 ve büyük ise "Tebrikler dersi başarı ile geçtiniz..." küçük ise
        "Malesef dersten kaldınız..." yazdırınız
         */



    }
}
