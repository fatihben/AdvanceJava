package _09_Arrays;

public class Q05cozum {
    public static void main(String[] args) {
        /*  TASK :
         * write a java program that calculates the average value of array elements
         * Print elements that are greater than avarage
         * (dizi elemanlarinin ortalama degerini hesaplayan ve
         * ortalamadan büyük olan elemanlari yazdıran bir java programi yazin)
         * input[]= {1,2,3,4,5,6,7}
         * Output : 4
         */
        int toplam=0;
        int average=0;
   int arr[]={1,2,3,4,5,6,7};
        for (int i = 0; i < arr.length; i++) {
           toplam+= arr[i];
            average=toplam/arr.length;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>average) System.out.println(arr[i]);
        }
        System.out.println("ortalama= "+average);
    }
}
