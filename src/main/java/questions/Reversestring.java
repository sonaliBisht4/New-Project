package questions;

public class Reversestring {
public static void main (String [] args) {
String str = "my name is sonali bisht";
 String rev = "";
 for (int i = str.length()-1;i>=0; i--) {
	 rev = rev +str.charAt(i);
 }
 System.out.println("orignal string" + str);
 System.out.println(" reverse string " + rev);
}
}
