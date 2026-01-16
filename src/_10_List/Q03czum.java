package _10_List;

import java.util.ArrayList;
import java.util.Arrays;

public class Q03czum {
    public static void main(String[] args) {
/* TASK :
   Bir integer list oluşturunuz ve bu list’deki tum sayıların karesinin
   toplamını bulan code create ediniz.
    */
int toplam = 0;
        ArrayList<Integer> sayi= new ArrayList<>(Arrays.asList(1,4,3,59,9,0,5));
        ArrayList<Integer> sayikare= new ArrayList<>();
        for (Integer each:sayi
             ) {
            sayikare.add(each*each);
            toplam+=each*each;

        }
        System.out.println(sayikare);
        System.out.println(toplam);

    }
}
