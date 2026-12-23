package Variable;

public class Var {
	int a=10;
	
	public void addition() {//method creation
		int b=80;
		System.out.println(a+b);
	}
	public void substraction() {
		int c=30;
		System.out.println(a-c);
	}
	public void divide() {
		int d=30;
		System.out.println(a/d);
	}
	public void multiply() {
		int e=30;
		System.out.println(a*e);
	}
	
	public static void main (String[]args) {
		Var v=new Var();
		v.addition();
		v.substraction();
		v.divide();
		v.multiply();
		
		
		
		}
	}


