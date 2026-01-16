package _07_ForLoop;

import java.util.Scanner;

public class alistirma {
   static int bolen=0;

   static boolean isAsal=true;
    public static void main(String[] args) {
        //bir tamsayinin wn buyuk asal bolennini bulunuz

       Scanner scan= new Scanner(System.in);
       int sayi=scan.nextInt();

asalcarpan(sayi);





        }


    private static void asalcarpan(int sayi) {
        int asalBolen=0;

        for (int i = 2; i <sayi ; i++) {
            if (sayi%i==0){
        bolen=i;
           asalMi(bolen);//bolen sayinin asal olup olmadigini kontrol ediyor

            }if (isAsal) {
                asalBolen=bolen;
            }
        }
        System.out.println("Girdiginiz sayinin en buyuk asal boleni: "+ asalBolen);
    }

    private static boolean asalMi(int bolen) {
        for (int i = 2; i < bolen; i++) {
            if (bolen%2!=0){
               isAsal=false;//bolen sayisini bolen sayisina kadar tum
               //tamsayilar boldugunda kalan 0 degilse bu sayi asaldır
          break;

            }

        }
        return isAsal;
    }
}
