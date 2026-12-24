package Variable;

public class Calculation {
	double a;//declaration
	double b;
	public void Addition() {
		double result=a+b;
		System.out.println("Addition is :"+result);	
	}
	public void Substraction() {
		double result=a-b;
		System.out.println("Substraction is:"+result);
	}
	public void Divide() {
		double result=a/b;
		System.out.println("Divison is :" +result);
	}
	public void Multiplication() {
		double result=a*b;
		System.out.println("Multiplivation is:"+result);
	}
public static void main(String[]args) {       
	Calculation cal=new Calculation();
	cal.a=40;
	cal.b=20;
	cal.Addition();
	cal.Substraction();
	cal.Divide();
	cal.Multiplication();

}
}
