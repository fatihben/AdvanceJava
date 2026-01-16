package _06_Method_Creation;

import java.util.Arrays;

public class Q08 {
  /*
    TASK :
    Kullanıcıdan aldığınız bir String'deki kelimeleri sondan başa doğru yerleştiren
    String parametreli return type li reverseWord isminde bir method create ediniz

     Test Data :
    İnput : Allah Javacı arkadaşlara  zihin açıklığı versin
    Output : versin açıklığı zihin arkadaşlara Javacı Allah
     */
  public static void main(String[] args) {
      String tersKElime="Allah Javacı arkadaşlara zihin açıklığı versin";

      reverseWord(tersKElime);
  }

    private static void reverseWord(String tersKElime) {
      String arry[]=tersKElime.split(" ");
        String tersArry[]=new String[arry.length];

        System.out.println(Arrays.toString(arry));
        for (int i = 0; i < arry.length; i++) {
            tersArry[i] = arry[arry.length - i-1];
            System.out.print(tersArry[i]+" ");


        }

        System.out.println(" ");
        System.out.println(Arrays.toString(tersArry));

    }

}
