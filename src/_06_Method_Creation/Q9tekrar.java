package _06_Method_Creation;

import java.util.Scanner;

public class Q9tekrar {
    public static void main(String[] args) {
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
Scanner scan = new Scanner(System.in);
        System.out.println("bir sayi giriniz");
        int sayi1=scan.nextInt();
addDigits(sayi1);
        System.out.println("Girdiginiz sayinin tek haneli rakamlar toplami= "+addDigits(sayi1));

}
    private static int addDigits(int sayi1) {
        while (sayi1>=10) {
            sayi1=rakakmTopla(sayi1);
        }
    return sayi1;
    }

    private static int rakakmTopla(int sayi1) {//girilen sayinin rakam toplamı38=3+8
        int rakam=0;
        int toplam=0;
        while (sayi1>0){
            rakam=sayi1%10;//sayinin birler basamagini alir
            toplam+=rakam;
            sayi1/=10;//sayinin birler basamağını sayidan ayirip
                      // kalan basamaklar elde edilir.
        }
    return toplam;
    }
}
