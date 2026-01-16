package _10_List;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class Q03digercozum {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<String> list = new ArrayList<>();
        System.out.println("karesini amak istediginiz sayiari giriniz bitirmek için q'ya basınız");
     String islem="";
     int toplam=0;
     while(!islem.equalsIgnoreCase("q")) {
        islem=scan.next();
         list.add(islem);
     }

       list.remove(list.size()-1);
        for (String each:list
             ) {
            int a=Integer.parseInt(each);
            toplam +=a*a;
        }
        System.out.println(toplam);
    }
}
