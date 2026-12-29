package Operators;

public class Type_Casting {

	public static void main(String[] args) {
		//1 Implicit type casting also known as widening type casting.It converts smaller data types into larger data type
// Convert int into double
		int a=10;
		double b=a;
		System.out.println("Interger Value is:"+a);
		System.out.println("Double value is:"+b);
		
		//convert float into double
		float c=38.88f;
		double e=c;
		System.out.println("Float value is:"+c);
		System.out.println("Double value is:"+e);
		
		//2-Explicit Type casting is also known as narrowing type casting.It converts larger data type inti smaller data type.
		//convert double into int
		double d=23.0;
		int f=(int) d;
		System.out.println("Double value is:"+d);
		System.out.println("Integer value is:"+f);
		
		//Examples
		//1-Convert int into float
		int g=12;
		float h=g;
		System.out.println("Interger value is:"+g);
		System.out.println("Float value is:"+h);
		
		//2-convert int into char (Explicit Type Casting)
		int i=67;
		char j=(char)i;
		System.out.println("Integer value is:"+i);
		System.out.println("Char value is:"+j);
		
		//3-Convert double into long(Explicit Type Casting)
		double k=2727;
		long l=(long)k;
		System.out.println("Double Value is:"+k);
		System.out.println("Long value is:"+l);
		
	}

}
