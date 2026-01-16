package _10_List;

import java.util.ArrayList;
import java.util.Scanner;

public class Q04czum {
    public static void main(String[] args) {
         /* TASK :
         Bir öğretmenden girmek istediği kadar notu alınız, ve
         ortalamayı geçen öğrenci sayısını bulan code create ediniz.
*/
        ArrayList<String> notlar= new ArrayList<>();

        Scanner scan = new Scanner(System.in);
        System.out.println("notlari giriniz bitirmek için w'ye basın");
String giris="";
       while (!giris.equalsIgnoreCase("w")){
           giris=scan.next();
           notlar.add(giris);
       }
        notlar.remove(notlar.size()-1);
       int toplam=0;

        ArrayList<Integer> ortGecenler= new ArrayList<>();
        for (String each:notlar
             ) {
            int a=Integer.parseInt(each);
            toplam+=a;
            int ort=toplam/notlar.size();
            if(a>=ort) {
                ortGecenler.add(a);
            }

        }

        System.out.println(ortGecenler);

    }
}
