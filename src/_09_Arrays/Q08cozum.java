package _09_Arrays;

import java.lang.reflect.Array;

public class Q08cozum {
    public static void main(String[] args) {
        /*
		 TASK :
		 $ ve  £  isareti olanlarin toplamlarini ayri ayri bulup yazdıran java code create ediniz.

        String str = "$1 $23 $134 $2 $7 $24 £32 £40 £2 £65 £4 ";
        */
        String str = "$1 $23 $134 $2 $7 $24 £32 £40 £2 £65 £4 ";

        String arr1[]=str.split(" ");
        int toplamDolar=0;
        int toplamPound=0;


        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i].contains("$")) {
                toplamDolar += Integer.parseInt(arr1[i].substring(1));
            }
        }
        for (int i = 0; i < arr1.length; i++) {
                if(arr1[i].contains("£")) {
                    toplamPound+=Integer.parseInt(arr1[i].substring(1));
                }
        }
        System.out.println("dolarlar toplami= "+toplamDolar+ " poundlar toplami= "+toplamPound);
    }
}
