package _06_Method_Creation;

import java.util.Scanner;

public class Q09 {
/*
    TASK :
    addDigits isminde bir method create ediniz.
    Parametresi int
    Return tipi de int
    Pozitif int değerler ver ve en son sonuç tek basamaklı çıkana kadar basamakları birbiriyle topla.
    Tek basamaklı çıktığında, return etsin

    Örnek1:
    Girdi 38
    Çıktı: 2
    Açıklama: İşlemler şöyle olacak: 3 + 8 = 11, 1 + 1 = 2.
                 2 , tek basamaklı olduğundan, bunu döndürün.
    */
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Bir sayi giriniz");
    int sayi= scanner.nextInt();

    addDigits(sayi);

}

    private static void addDigits(int sayi) {
        String sSayi = String.valueOf(sayi);
        String arry[] = sSayi.split("");
        int toplam = 0;

        if (sayi > 10) {
            for (int i = 0; i < arry.length; i++) {
                toplam += Integer.valueOf(arry[i]);

            }
        } else {
            System.out.println(sayi);
        }
        if (toplam > 10) {
            int toplamson = 0;

            String arr2 = String.valueOf(toplam);
            String arr3[] = arr2.split("");
            for (int i = 0; i < arr3.length; i++) {
                toplamson += Integer.valueOf(arr3[i]);
            }
            if (toplamson != 0) {
                System.out.println(toplamson);

            } else {
                System.out.println(toplam);
            }


        }
    }}