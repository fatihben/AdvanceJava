package _09_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Q01cozum {
    public static void main(String[] args) {
        /* TASK :
	 kullanicin girdigi sayi kadar int array olusturan ve array elemanlarini kullanicidan alan
	 ve girilen array elemanlarinin en buyuk ile en kucuk elemaninin arasinki farki gosteren
	 java code create ediniz.
	 */

    Scanner scan = new Scanner(System.in);
        System.out.println("array boyutunu giriniz");
        int arrBoyutu=scan.nextInt();
int arr[]=new int [arrBoyutu];

        for (int i = 0; i < arrBoyutu; i++) {

            System.out.println("arrayin "+(i+1)+". elemanini giriniz");

            arr[i] =scan.nextInt();

        }
       Arrays.sort(arr);
        int fark=arr[arr.length-1]-arr[0];
        System.out.println(fark);

        System.out.println(Arrays.toString(arr));
    }
}
