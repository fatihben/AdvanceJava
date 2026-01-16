package _10_List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q10cozum {
    public static void main(String[] args) {
        /* TASK :
         * If the array is { 3, 5, 1, 2, 7, 9, 2, 3, 5, 7 }
         * type a program to create a new array whose elements are like {3, 5+1, 2+7+9, 2+3+5+7}
         * ardışık array elemanların toplamını hesaplayan bir method create ediniz.
         */

        int arr[] = {3, 5, 1, 2, 7, 9, 2, 3, 5, 7};
        int count = 0;
        int toplananSayiAdedi = 1;
        List<Integer> toplananSayilarList = new ArrayList<>();
        while (arr.length - toplananSayiAdedi >= count) {
            int toplam = 0;

            for (int i = 0; i <= count; i++) {
                toplam += arr[toplananSayiAdedi - 1 + i];

            }
            count++;
            toplananSayiAdedi +=count;
            toplananSayilarList.add(toplam);
        }
        System.out.println(toplananSayilarList);
    }
}