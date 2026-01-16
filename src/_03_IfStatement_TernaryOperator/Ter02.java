package _03_IfStatement_TernaryOperator;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class Ter02 {

    public static void main(String[] args) {
      Scanner scan=new Scanner(System.in);
        System.out.println("bir karekter giriniz");

        char kar=scan.next().charAt(0);
/*
       if(kar>='a' && kar<='z') {
           System.out.println("Kucuk harf");
       }
        else if(kar>='A' && kar<='Z') {
            System.out.println("Buyuk harf");
        } else {
           System.out.println("Harf degil");
       }

        TASK :
         Kullanicidan bir character girmesini isteyiniz
         Character harf ise kucuk harf olup olmadigini kontrol ediniz
         Kucuk harf ise ekrana "Kucuk Harf" yazdiriniz
         Buyuk harf ise ekrana "Buyuk Harf" yazdiriniz
         Harf degilse ekrana "Harf degil" yazdiriniz
        97:a  122:z ascii değeri
         */
        System.out.println(kar>='a' && kar<='z' ? "kucuk harf" : kar>='A' && kar<='Z'? "buyuk harf" : "harf degil");

    }
}
