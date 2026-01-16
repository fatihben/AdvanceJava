package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Ter03 {

    public static void main(String[] args) {
       Scanner scan=new Scanner(System.in);
        System.out.print("Pozitif bir tam sayı giriniz");
        int sayi= scan.nextInt();
if (sayi<0){
    System.out.println("pozitif sayi girin lütfen");}
else {

String sonuc= (sayi>99 && sayi<1000) ? "3 basamakli sayi" : (sayi%2==0 ? "3 basamaklı olmayan çift sayi" : "3 basanmakli olmayan tek sayi");
        System.out.print(sonuc);
/*
        System.out.println((sayi>=100 && sayi<1000) ? "3 basamakli sayi":(sayi%2==0 ? "3 basamakli olmayan çift sayi": "3 basamaklı olmayan tek sayi")  );
        if (sayi>=100 && sayi<1000){
            System.out.println("3 basamakli sayi");
        } else if (sayi%2==0){
            System.out.println("3 basamakli olmayan cift sayi");
        }else {
            System.out.println("3 basamaklı olmayan tek sayi");
        }

        TASK :
         Kullanıcıdan bir pozitif tamsayı girmesini isteyin, o pozitif tamsayı 3 basamaklı ise ekrana “3 Basamaklı” yazdırın.
         3 basamaklı degilse çift olup olmadigini kontrol edin. Çift ise “3 basamaklı olmayan çift sayı” yazdırın.
         Çift sayı degilse “3 basamaklı olmayan tek sayı yazdırın.”

        System.out.println((sayi>99 && sayi<1000) ? "3 basamakli sayi" : sayi%2==0 ? "uc basamakli olamayan cift sayi": "uc basamakli olmayan tek sayi");
    */
    }
}}