package _10_List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q05cozum {
    public static void main(String[] args) {
        /* TASK :
        Kullanıcıdan alacağınız 6 elemanlı bir dizinin
        sadece tek elemanlarını ayrı diziye bir metodda atayarak
         yazdırınız.

        */
        Scanner scan = new Scanner(System.in);
        List<Integer> liste = new ArrayList<>();
        System.out.println("6 elemanlı bir dizi giriniz");
        for (int i = 0; i < 6; i++) {

            int giris =scan.nextInt();
            if (giris%2==1) liste.add(giris);

        }

        System.out.println(liste);
            }
        }


