package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Q01 {

	public static void main(String[] args) {
		/* TASK :
		 * Kullanicidan alacaginiz iki sayiyi yine kullaniciya sectireceginiz
		 *  dort islemden biri ile isleme koyup sonucun yazdiriniz
		 */
	Scanner scan=new Scanner(System.in);//kullanıcıdan input veri almak icin
		//scanner obj create ettik
		System.out.println(" Toplama icin 1\n Cikarma icin 2\n Bolme icin 3\n Carpma icin 4 giriniz");

		System.out.println("Lutfen iki sayi giriniz");//kullanıcıya bildirimde bulunuldu
		int islem=scan.nextInt();
		double sayi1=scan.nextDouble();//1.sayi assign edildi
		double sayi2=scan.nextDouble();//2.sayi assign edildi

		if (islem==1){
			System.out.println("Toplama islemi sonucu:"+sayi1+"+"+sayi2+"="+(sayi1+sayi2));
		}

		else if (islem==2){
			System.out.println("Cıkarma islemi sonucu:"+sayi1+"-"+sayi2+"="+(sayi1-sayi2));
		}
		else if (islem==3){
			System.out.println("Bolme islemi sonucu:"+sayi1+"/"+sayi2+"="+(sayi1/sayi2));
		}
		else if(islem==4){
			System.out.println("Carpma islemi sonucu:"+sayi1+"x"+"sayi2"+"="+(sayi1*sayi2));
		}
else System.out.println("Hatalisecim yaptiniz tekrar deneyiniz");
		
	}

}
