package _10_List;

import java.util.ArrayList;
import java.util.Arrays;

public class Q06czum {
    public static void main(String[] args) {
        /* TASK :
         * Verilen arraydeki tekrar eden sayilari, ilki haric silip, tekrarsiz
         * sayilardan olusan bir array haline getiren bir code create ediniz.
         *
         * INPUT : {1,2,2,3,1,4,2,5,6,8,7,5,9,1}
         * OUTPUT : [1,2,3,4,5,6,7,8,9]
         */
        ArrayList<Integer> listRakam = new ArrayList<>(Arrays.asList(1,2,2,3,1,4,2,5,6,8,7,5,9,1));
        ArrayList<Integer> listNew = new ArrayList<>();

        for (Integer each:listRakam
             ) {
           if( !listNew.contains(each)) {
               listNew.add(each);
           }
        }
int tekrarsizArray[]= new int[listNew.size()];
        for (int i = 0; i < listNew.size(); i++) {
            tekrarsizArray[i] = listNew.get(i);
        }
        System.out.println(Arrays.toString(tekrarsizArray));

    }
}
