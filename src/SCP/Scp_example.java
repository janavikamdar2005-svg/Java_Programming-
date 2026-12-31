package SCP;

public class Scp_example {
	public static void main(String[]args) {
		String s="Janavi";
		String s1="Janavi";
		String s2=new String("Janavi");
		String s3=s2.intern();
		System.out.println(s==s1);
		System.out.println(s==s3);
		System.out.println(s.equals(s2));  

	}

}
