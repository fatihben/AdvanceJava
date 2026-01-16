package _05_StringManipulation;

import java.util.Scanner;

public class Q06 {
    public static void main(String[] args) {
       /*
        TASK :
        kullanıcıdan bir e-posta adresi girmesini isteyin, ardından "hotmail" içeriyorsa, "gmail" ile değiştirin,
        örneğin: johnbrown@hotmail.com ==> johnbrown@gmail.com
        */
        Scanner scan=new Scanner(System.in);
        System.out.println("e posta adresi giriniz");
        String kelime = scan.next();
int etYeri=kelime.indexOf("@");
        System.out.println(kelime.substring(0,etYeri+1)+"gmail.com");

    }
}
