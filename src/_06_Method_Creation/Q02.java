package _06_Method_Creation;

import java.util.Scanner;

public class Q02 {
    public static void main(String[] args) {
		/*
		name1 ve name2 degiskenlerini olusturun.
		name1 degiskeninin karakter sayisi cift ise kelimenin ortasina name2 yi yerlestirin.
		name1 degiskeninin karakter sayisi tek ise "name1 cift sayili olmadigi icin ortasina yerlestiremedik" yazdirinan bir method oluşturun
		          e.g:
		         name1= mehmet
		         name2= ahmet
		         Print ==> mehahmetmet
		*/

        Scanner scan = new Scanner(System.in);
        System.out.println("bir kelime giriniz");
        String name = scan.nextLine();
        String name2="ahmet";



yerlestirme(name,name2);

    }

    private static void yerlestirme(String name, String name2) {

        if (name.length()%2==0) {
            System.out.println(name.substring(0,name.length()/2)+name2+name.substring(name.length()/2));
        }else System.out.println("girdiginiz kelime cift sayili olmadigi icin ortasina yerlestiremedik");

    }


}
