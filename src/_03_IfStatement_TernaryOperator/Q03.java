package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Q03 {

	public static void main(String[] args) {
		/* TASK :
		 *  Kullanicinin boyunu  CM  ve kilosunu kg alarak  BMI (VKE) hesaplayiniz

	    INFO :
		BMI = kilo(kg) /(boy*boy)(cm)
		BMI <=20 oldukca zayifsiniz
		20<BMI<=25 Normal sinirlardasiniz 
		25<BMI<=30 Sisman kategorisindesiniz
		30<BMI ==> Obez grubundasiniz.
		
		 */

Scanner scanner = new Scanner(System.in);
        System.out.println("Once boyunuzu cm olarak sonra kilonuzu kg olarak giriniz");
double kilo=scanner.nextDouble();
double boy= scanner.nextDouble();
 double BMI=(kilo*1000)/(boy*boy);
if (kilo<0) System.out.println("Lutfen eksi deger girmeyiniz");
if (boy<0) System.out.println("Lutfen eksi deger girmeyiniz");

 if (BMI<= 20){
     System.out.println("BMI="+BMI+" Oldukca zayifsiniz");
 } else if (BMI>20 && BMI<= 25){
            System.out.println("BMI="+BMI+" Normal sinirlardasiniz");
        } else if (BMI> 25 && BMI<=30){
            System.out.println("BMI="+BMI+" sisman kataegorisindesiniz");
        }else
            System.out.println("BMI="+BMI+" Obezsiniz");




    }

}
