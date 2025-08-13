package test;

import java.util.Scanner;

class Test{
	private String emailid = "jerald@gmail.com";
	
	public String get() {
		return emailid;
		
	}
	
	public  void set(String emailid) {
		this.emailid = emailid;
	}
}

public class Encapsulation {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your email ids:");
		String emailid = scanner.next();
		Test t = new Test();
		t.set(emailid);
		System.out.println("Your email id is: " + t.get());
		scanner.close();
	}

}
