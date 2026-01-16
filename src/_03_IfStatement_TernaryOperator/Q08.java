package _03_IfStatement_TernaryOperator;

import java.util.Scanner;

public class Q08 {
	/*
	 * TASK :

	 * Kullanicidan aldigi urunun adedini ve liste fiyatini alin, kullaniciya
	 * musteri karti olup olmadigini sorun
	 * Musteri karti varsa ve 10 urunden fazla alirsa %20, yoksa %15 indirim yapin 
	 * Musteri karti yoksa ve 10 urunden fazla alirsa %15, 10 urunden az
	 * alirsa %10 indirim yapan code create ediniz.
	 */
	public static void main(String[] args) {
Scanner scan=new Scanner(System.in);
		System.out.println("Musteri kartınız varsa 1 yoksa 2 yazınız");
		int kart=scan.nextInt();
		System.out.println("Kaç adet ürün aldınız");
		int adet=scan.nextInt();
		System.out.println("Urun fiyatini giriniz");
		double fiyat=scan.nextDouble();

		if (kart==1) {if (adet>10) {
			System.out.println("Toplam ucret=" + fiyat * adet * .8);
		}else System.out.println("Toplam ucret="+fiyat*adet*.85);
		}
		if (kart==2){if (adet>10) {
			System.out.println("Toplam ucret=" + adet * fiyat * .85);
		}else {
				System.out.println("Toplam Ucret="+adet*fiyat*90);
			}

		}

	}

}
