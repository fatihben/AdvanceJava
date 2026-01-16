package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Q07 {

	public static void main(String[] args) {
		/* TASK :
		 * Kullanicidan 1 harf (karakter) aliniz ve bunun buyuk harf, kucuk harf yada 
		   hatali giris seklinde code create ediniz
		 */
		 
	Scanner scan=new Scanner(System.in);
		System.out.println("bir karakter giriniz");
char karekter=scan.next().charAt(0);
		char karakter = '#';
		if (Character.isLowerCase(karekter))
			System.out.print("Kucuk Harf");
		else if (Character.isUpperCase(karekter))
			System.out.print("Buyuk harf");
		else
			System.out.print("Hatali Giris Yaptiniz");


	}


}
