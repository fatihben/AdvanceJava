package _12_Varargs;

import java.util.Scanner;

public class Q01 {
    public static void main(String[] args) {
        //  verilen Stringleri birlestiren concat isimli bir method olusturunuz
        // input : "m", "e", "r", "v", "e";
        // output : merve
        Scanner scan = new Scanner(System.in);
        varargsTopla();
    }
    private static String varargsTopla(String... i) {
        Scanner scan = new Scanner(System.in);

        String toplam = "";

            System.out.println("harfleri giriniz");
            String a=scan.next();
            toplam += a;


        return toplam;
    }


}

