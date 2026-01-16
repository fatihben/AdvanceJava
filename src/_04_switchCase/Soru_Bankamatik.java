package _04_switchCase;

import java.util.Scanner;

public class Soru_Bankamatik {
  /*
  Bakıye (başlangıç bakıyesi 1000 tl) öğrenme, para yatırma ve cekme, çıkış işlemlerinin yapıldıgı bie ATM app. code create ediniz
   */
    public static void main(String[] args) {
Scanner scan=new Scanner(System.in);
      System.out.println("Bankamiza Hosgeldiniz");
      System.out.println("Yapmak istediğiniz işlemi seçiniz \n Bakiye Sorma " +
              "1 \n Para Cekme 2\n Para Yatirma 3\n Cikis 4");

      int islem= scan.nextInt();
      int bakiye=1000;
      switch (islem) {
        case 1:
          System.out.println("Bakiyeniz ="+bakiye);
         break;
        case 2:
          System.out.println("Cekmek istediginiz miktari giriniz");
          int cekilenPara=scan.nextInt();
          if (cekilenPara>bakiye) {
            System.out.println("Bakiyeniz yetersizdir");
          } else {bakiye=bakiye-cekilenPara;}

          System.out.println("Bakiye= "+bakiye);
          break;
        case 3:
          System.out.println("Yatırmak istediğiz miktarı giriniz");
          int yatan=scan.nextInt();
          bakiye=bakiye+yatan;
          System.out.println("Bakiye="+ bakiye);
          break;

        case 4:
          System.out.println("Kartinizi almayi unutmayin");
      }

    }
}

