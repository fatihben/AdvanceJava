package _03_IfStatement_TernaryOperator;

import java.util.Locale;
import java.util.Scanner;

public class Q04 {

	public static void main(String[] args) {
		/*  TASK :
		 *  Kullanicidan IT alanini bilgisini alarak console'a
		 *  meslegi = qa ==> Quality Analyst
		             dev ==> Developer
					  ba ==> Busines Analyst
				 	  pm ==> Project Manager
		bilgilileri yazdiriniz
		 */
Scanner scan=new Scanner(System.in);
		System.out.println("Mesleginizi kisaltmasini'qa,dev,ba,pm'olarak giriniz");
		String kisaltma=scan.next().toLowerCase();

		if(kisaltma.equals("qa")){
			System.out.println("Quality Analyst");
		}
		else if(kisaltma.equals("dev")){
			System.out.println("Developer");
		}else if(kisaltma.equals("ba")){
			System.out.println("Business Analyst");
		}
		else if(kisaltma.equals("pm")){
			System.out.println("Project Manager");
		}else {
			System.out.println("Lutfen gecerli bir kisaltma giriniz");
		}
	}

}
