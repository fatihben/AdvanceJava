package _10_List;

import java.util.Scanner;

public class Q09czum {
    public static void main(String[] args) {
          /*  Write a Java program to get a String from user as input and find the maximumCounts occurring character in that string.
         (Ignore case sensitivity)

         Kullanicidan aldiginiz bir string icinde en cok tekrar eden karakteri yazdiran code create ediniz.
       input : Learning java is easy
       output: maximumCounts occurring character is : a
        */
        Scanner scan = new Scanner(System.in);
        System.out.println("bir metin giriniz");
        String metin = scan.nextLine();
        String arr[] = metin.split("");
        String enCokTekrarEden="";
        int count = 0;
        int maxcount = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {


                if (arr[i].equalsIgnoreCase(arr[j])) {
                    count++;
                }
                    if (count > maxcount) {
                        maxcount = count;
                        enCokTekrarEden = arr[i];
                    } else if (count == maxcount) {
                        enCokTekrarEden += ", " + arr[i];
                    }
                    count = 0;}


        }
        System.out.println(" agam metinde encok aha bu harf var : "+enCokTekrarEden);

    }

    }
