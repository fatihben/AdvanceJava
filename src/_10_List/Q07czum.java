package _10_List;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q07czum {
    public static void main(String[] args) {
        /* TASK :
		ayna check sorusu:
		 input : int arr1[] = { 1, 2, 3, 4, 4, 3, 2, 1 };
		 output : verilen array simetriktir
		 */
        int arr1[] = {1, 2, 3, 4, 4, 3, 2, 1};
        boolean simetrik=false;
        for (int i = 0; i < arr1.length/2; i++) {
          if(arr1[i]==arr1[arr1.length-1]-i){
              simetrik = true;

                } else
                    simetrik = false;
          break;
            }
        System.out.println(simetrik);
        }
    }
