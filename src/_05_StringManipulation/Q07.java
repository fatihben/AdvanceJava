package _05_StringManipulation;

import java.util.Scanner;

public class Q07 {
    public static void main(String[] args) {

        /* TASK :
         * Kullanicidan bir isim isteyiniz ve isim sadece 3 harfli olmalidir ternary
         * kullanarak harflerin unique(farkli) olup olmadigina bakiniz e.g: ala => 3
         * Test data: ali eme all
         */
        Scanner scan=new Scanner(System.in);
        System.out.println("3 harfli bir isim giriniz");
        String kelime = scan.next();

        System.out.println((kelime.substring(0,1).equals(kelime.substring(1,2))) ? "unique " : ((kelime.substring(0,1).equals(kelime.substring(2,3))) ? "unique " : "unique degil"));
    }
}