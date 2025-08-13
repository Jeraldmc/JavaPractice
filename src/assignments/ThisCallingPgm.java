package assignments;

public class ThisCallingPgm {
	
	ThisCallingPgm(int a) {
	//	this(); // Recursvive constructor invocation
		System.out.println("Constructor 1");
	}
	
	ThisCallingPgm(double a){
		this(80);
		System.out.println("Constructor 2");
	}
	
	ThisCallingPgm (char a){
		this(65.25);
		System.out.println("Constructor 3");
	}
	
	ThisCallingPgm(){
		this('a');
		System.out.println("Constructor 4");
		
	}
	public static void main(String[] args) {
		ThisCallingPgm tcp = new ThisCallingPgm();
		
	}
}
