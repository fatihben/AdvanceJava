package _05_StringManipulation;

import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {
		/* TASK :
        Kullanicidan email girmesini isteyin
       @ isareti icermiyorsa "gecerli bir email girin" yazdirin
       @ isaretinden sonra sadece "gmail.com" yaziyorsa "email onaylandi" yazdirin
       @ isaretinden sonra "gmail.com" disinda birsey yaziyorsa "Lutfen gmail hesabinizi girin" yazdirin
       ORNEK:
       INPUT : techproed.com OUTPUT : "gecerli bir email girin "
       INPUT : techproed@gmail.com OUTPUT :  "email onaylandi "
       INPUT : techproed@hotmail.com OUTPUT : "Lutfen gmail hesabinizi girin"
       */
        Scanner scan=new Scanner(System.in);
        System.out.println("e-mail adresi giriniz");
        String email = scan.next();
        int yer=email.indexOf("@");

        if (email.contains("@")) {

            if (email.substring(yer+1).contains("gmail.com")) {
                System.out.println("e mail onaylandı");

            }else System.out.println("Lutfen gmail hesabi giriniz");

        } else System.out.println("gecerli e mail adresi giriniz");
    }

}
