package _05_StringManipulation;

import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        /*
            TASK :
         * Kullanıcıdan aldığınız  Adı, Soyadı ve kredi kartı numaralarını aşağıdaki gibi özel forma dönüştürün
         * Kredi kartı numarasını kontrol edin, yoksa 16 haneden küçük olursa   "Geçersiz kredi kartı numarası" yazdırın.
         * input : John White 1234234534561478
           output: Ad : J*** Soyad :W**** kartNo:***********1478 (Adın baş harfleri ve soyadı büyük olmalıdır)
         */

		 /* Regular Expression(regex) : Belli turdeki characterleri secebilmemize yarar.
		 1) \\d    ==> tum rakamlar         0->9
		  	 \\D    ==> tum rakam disi character ler  0->9    _ disindaki hersey
		 2) \\w   ==> A->Z		a->z
		 	 \\W  ==> A->Z		a->z		tum harf disi character ler
		 3) \\s   ==> space
		 	 \\S   ==> space disindaki hersey
	 */
        Scanner scan=new Scanner(System.in);
        System.out.println("ad, soyad ve kredi kart numarası giriniz");

        String kelime = scan.nextLine();
        int bosluk= kelime.indexOf(" ");
        int ikinciBosluk=kelime.indexOf(" ",bosluk+1);



        String ad=kelime.substring(0,bosluk);
        String soyad=kelime.substring(bosluk+1,ikinciBosluk);
        String kKNo=kelime.substring(ikinciBosluk+1);

        System.out.println("Ad: "+ad.toUpperCase().substring(0,1)+ad.substring(1,ad.length()-1).replaceAll("\\w","*"));
        System.out.println("Soyad: "+soyad.toUpperCase().substring(0,1)+soyad.substring(1,soyad.length()-1).replaceAll("\\w","*"));
        System.out.println("KKno: "+ kKNo.substring(0,kKNo.length()-4).replaceAll("\\d","*")+ kKNo.substring(kKNo.length()-4));

    }
}
