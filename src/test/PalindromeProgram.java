package test;

public class PalindromeProgram {
	
 public static void main(String[] args) {
	
	 String s = "LIRIL";
	 String rev = "";
	 
	 for(int i = s.length()-1; i>=0; i--) {
		 rev += s.charAt(i);
	 }
	 System.out.println(rev);
	 
	 if (rev.equals(s) ) {
	 System.out.println("The given string is palindrom");
	 
}
	 else
	 {
		 System.out.println("the given string is not palindrom");
		 }

}}


