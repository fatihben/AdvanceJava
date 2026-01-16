package _04_switchCase;

import java.util.Scanner;

public class Q04 {
    public static void main(String[] args) {

        // Bugüne göre 100 gün sonra hangi gün olduğunuz yazdırınız.
        // pazartesi,,

        Scanner scan=new Scanner(System.in);
        System.out.println("yaşadığınız günü giriniz \n Pazartesi 1\n Salı 2\n Carsamba 3\n" +
                "Persembe 4\n Cuma 5\n Cumartesi 6\n Pazar 7\n ");


            int kacincigun=scan.nextInt();
        if (kacincigun>0 &&kacincigun<=7) {
        System.out.println("Kac gun sonrasini ogrenemk istiyorsunuz");
        int kacGunSonrasi=scan.nextInt();
        int bulunanGun=(kacGunSonrasi%7+kacincigun)%7;

    switch (bulunanGun) {

        case 1:
            System.out.println("Pazartesi");
            break;
        case 2:
            System.out.println("Salı");
            break;

        case 3:
            System.out.println("Çarşamba");
            break;

        case 4:
            System.out.println("Perşembe");
            break;

        case 5:
            System.out.println("Cuma");
            break;

        case 6:
            System.out.println("Cumartesi");
            break;

        case 0:
            System.out.println("Pazar");
            break;
        default:
            System.out.println("");
    }
}else System.out.println("hatali veri girdiniz");

    }
}

