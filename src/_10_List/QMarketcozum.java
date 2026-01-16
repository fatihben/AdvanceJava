package _10_List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;


public class QMarketcozum {
    /* TASK :
 * Bir bakkalın 7 günlük tüm kazançlarını günlük olarak gösteren bir program yazınız.
 * Ayrıca bakkalın bu hafta ortalama kazandığı miktarı gösteren bir method yazınız.
 * Ayrıca bakkalın hangi günler ortalamanın üstüne kazandığını gösteren bir method yazınız.
 * Ayrıca bakkalın hangi günler ortalamanın altında kazandığını gösteren bir method yazınız.
 *
 * 1. Adım : Günleri içeren bir tane ArrayList oluşturun. (gunler)
 * 2. Adım : Günlük kazançları ekleyeceğimiz bir tane ArrayList oluşturun. (gunlukKazanclar)
 * 3. Adım : While döngüsü ile kullanıcıdan 7 günlük kazançları tekek teker alıp gunlukKazanclar ArrayList'e ekle.
 * 4. Adım : getOrtalamaKazanc() adlı method ile ortalama kazancı alın.
 * 5. Adım : getOrtalamaninUstundeKazancGünleri() adlı method oluşturun.
 * 			 for döngüsü ile tüm günleri ortalama kazanç ile karşılaştır
 * 			 ortalama kazançtan yüksekse o günleri return yap.
 * 6. Adım : getOrtalamaninAltindaKazancGünleri() adlı method oluşturun.
 * 			 for döngüsü ile tüm günleri ortalama kazanç ile karşılaştır
 * 			 ortalama kazançtan aşağıysa o günleri return yap.
 * */
    static List<String> gunler = new ArrayList<>(Arrays.asList("pazartesi","sali","carsamba","persembe","cuma","cumartesi","pazar"));
    static List<Double> gunlukKazanclar = new ArrayList<>();// gunluk kazançların atanacagi bos list
   static double ort=0;
    static double toplam=0;

    public static void main(String[] args) {
        for (int i = 0; i < 7; i++) {
            Scanner scan = new Scanner(System.in);
            System.out.println("gunluk kazanclari giriniz");
            double gunlukKazanc= scan.nextDouble();
            gunlukKazanclar.add(gunlukKazanc);

        }
    getOrtalamaKazanc();
        getOrtalamaninUstundeKazancGünleri();
        getOrtalamaninAltindaKazancGünleri();
    }

    private static void getOrtalamaninAltindaKazancGünleri() {
        for (int i = 0; i < gunlukKazanclar.size(); i++) {


            if (gunlukKazanclar.get(i) < getOrtalamaKazanc()) {
                System.out.println("ortalamanın altındaki gunler: "+gunler.get(i));
            }
        }
    }
    private static void getOrtalamaninUstundeKazancGünleri() {
        for (int i = 0; i < gunlukKazanclar.size(); i++) {


        if(gunlukKazanclar.get(i)>getOrtalamaKazanc()){
            System.out.println("ortalamanın üstündeki gunler: "+gunler.get(i));
        }
    }
    }

    private static double getOrtalamaKazanc() {
        double ort=0;
        double toplam=0;
        for (int i = 0; i < 7; i++) {
            toplam+= gunlukKazanclar.get(i);
        }
        ort=toplam/gunlukKazanclar.size();

    return ort;
    }

}
