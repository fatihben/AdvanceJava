package _05_StringManipulation;

public class Q11 {
    public static void main(String[] args) {
	/*  TASK :
		Asagidaki String degiskenini kullanarak  konsolda A L i yazdiriniz.
		String  pickName = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		 */
String str= "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
String str1= str.substring(0,1)+str.substring(11,12)+str.substring(8,9);
        System.out.println(str1);
int a=str.indexOf("A");
       int  b=str.indexOf("L");
        int c=str.indexOf("I");




char aa=str.charAt(str.indexOf("A"));
char l=str.charAt(str.indexOf("L"));
char i=str.charAt(str.indexOf("I"));

        System.out.println(""+aa+l+i);






    }

}
