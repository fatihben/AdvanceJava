package _07_ForLoop;

import java.util.Scanner;

public class Q13 {
	
	
	public static void main(String[] args) {
		
		/* TASK :
         * Kullanicidan bir cumle ve bir harf alin,
         * Cumlede harfin kac kere
         * kullanildigini bulup, yazdirin
         *
         * ORNEK:
         *
         * INPUT : Cumle: Java ogrenmek cok guzel. Harf :e
         *
         * OUTPUT : Girdiginiz cumlede "e" harfi 3 kere kullanilmis.
         */
		Scanner scanner = new Scanner(System.in);

		System.out.println("bir metin giriniz");

		String str = scanner.nextLine();
		System.out.println("bir harf giriniz");

		String a = scanner.next();
		char cha=a.charAt(0);

		int count = 0;
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == cha) {

				count++;

			}

		}
		if (count != 0) {
			System.out.println(count);
		}
		
		
		
	}

}
