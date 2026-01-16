package JavaProjects.P01_FilmTahmin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class cozum {
    static List<String> filmler = new ArrayList<>(Arrays.asList("JOKER", "INCEPTION", "PIYANIST", "GREENMILE", "LEON", "GODFATHER", "JURASSICPARK", "TITANIC"));

    /*
     TASK :
      yukarıdaki film listinde bulunan filmlerden herhangi birisini kullanıcının film ismini  görmeden
      filmin index nosuna göre sectiriniz
      seçilen filmin  ismini filmin harf saysının 2 katı kadar hak tanıyarak tahmin etmesini
      sağlayan method create ediniz...
      Ahanda TRICK...
      kullanıcının sectiği filmin harf sayısını  console yazdırınız.
      kullanıcının sectiği film için tahmin hakkını  console yazdırınız.
      kullanıcının her tahmininde kalan hak sayısını console yazdırınız.
      kullanıcının her tahmininde doğru ve yanlış tahmin  sayısını console yazdırınız.
      kullanıcının kaybedip veya kazandığını ve tahmin etmesi gereken filmin ismini  console yazdırınız.

     */
    public static void main(String[] args) {


        Scanner scan = new Scanner(System.in);
        System.out.println("Birden 8'e kadar bir rakam giriniz");
        int sayi= scan.nextInt();

        String filmAdi =filmler.get(sayi-1);
        System.out.println(filmAdi);
        List<String> film=new ArrayList<>(){};
        film.add(filmAdi);
        int hak=2* film.size();
        String arr[]=filmAdi.split("");

        System.out.println("Toplam "+hak+"harf hakkınız var");
        while (hak<=0){
            System.out.println("harf giriniz");
            String tahmin=scan.next();
            for (int i = 0; i < film.size(); i++) {
                if(arr[i]== tahmin){


                }

            }
            hak--;
        }

    }
}