package _06_Method_Creation;

public class Q07 {
    /*      TASK:
        reverseString isminde bir method create ediniz.
        Bu method bir String'i parametre olarak alsın.
        Ve bu method, girilen String'i tersten print etsin.


        Örn: String = "Java'yı Seviyorum."
        Print: .muroyiveS ıy'avaJ
         */
    public static void main(String[] args) {
        String str= "Java'yi seviyorum";//17
        reverseString(str);

    }

    private static void reverseString(String str) {
        String terstenInput="";

        for (int i = 0; i < str.length(); i++) {
           terstenInput=str.substring((str.length()-i-1),(str.length()-(i)));
            System.out.print(terstenInput);
        }
    }
}
