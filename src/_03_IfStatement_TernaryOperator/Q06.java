package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Q06 {
    public static void main(String[] args) {
        //TASK :  Kullanıcıdan aldığınız koordinat noktasının hangi bölgede olduğunu yazdıran bir kod yazınız.

Scanner scan=new Scanner(System.in);
        System.out.println("X ve Y degerlerini giriniz");
        int x= scan.nextInt();
        int y= scan.nextInt();
        if (x>0 && y>0){
            System.out.println("1.BOLGE");
        }
        else if (x<0 && y>0){
            System.out.println("2.BOLGE");
        }
    else if (x<0 && y<0) {
            System.out.println("3.BOLGE");
        }
else if (x>0 && y<0){
            System.out.println("4.BOLGE");
        } else if(x!=0 && y==0) {System.out.println("X ekseninde nokta girdiniz");
    }
     else if(x==0 && y!=0) {System.out.println("Y ekseninde nokta girdiniz");
    } else System.out.println("orjin noktası");
    }

}
