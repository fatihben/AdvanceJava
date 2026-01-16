package _09_Arrays;

import java.lang.reflect.Array;
import java.util.Scanner;

public class Q13cozum {
    public static void main(String[] args) {
           /* TASK :
         Kullanicidan aldigimiz 8 elemanli arrayin icinde
        3 e bolunebilen sayi adedini yazdıran java code create ediniz (negatif sayilar da dahil olsun)

         */
        int arr[]=new int [8];//8elemanlı bos int type arry create edilmiştir.
        Scanner scan = new Scanner(System.in);
        System.out.println("array elemanlarini sirayla giriniz");
int count=0;

        for (int i = 0; i < 8; i++) {
             arr[i]=scan.nextInt();
             if (arr[i]%3==0) {
                 count++;
             }
        }
        System.out.println(count);
    }
}
