package _09_Arrays;

public class Q16cozum {
    public static void main(String[] args) {
          /*  TASK :
        Write a method which accepts  string as parameter and prints the sum of digits
        present in thr given string
        input :"ade1r4d3"
        output : 8
        trick : Use --> Character.isDigit()
                    --> Integer.valueOf()
         */
        String str = "ade1r4d3";
        int toplam = 0;
        String arr[] = str.split("");

        for (int i = 0; i < arr.length; i++) {

            if (Character.isDigit(arr[i].charAt(0))){
                toplam += Integer.parseInt(arr[i]);

            }


        }
        System.out.println(toplam);
    }
}