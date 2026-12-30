package Operators;

public class Strings_Functions {

	public static void main(String[] args) {
		String name="Namrata";
		String city= new String ("Pune"); 
		System.out.println("Name is: "+name );
		System.out.println("City is: "+city);
		System.out.println("Name length is: "+name.length());
		System.out.println("City length is:"+city.length());
		System.out.println("UpperCase Value Is:"+name.toUpperCase());
		System.out.println("LowerCase Value Is:"+name.toLowerCase());
		System.out.println("UpperCase Value Is:"+city.toUpperCase());
		System.out.println("Lowercase Value is:"+city.toLowerCase());
		System.out.println("Character at the specific index 0 is:"+name.charAt(0));
		System.out.println("Character at the specific index 6 is:"+name.charAt(6));
		System.out.println("Character at index 1 is:"+city.charAt(1));
		System.out.println("Character at index 3 is:"+city.charAt(3));
		System.out.println("To compare to values:"+name==city);
		System.out.println(name.equals(city));
		System.out.println("substring is:"+name.substring(0,6));
		System.out.println("Substring of City:"+city.substring(1,3));
		System.out.println("To concate:"+name.concat(" "+city));
		
//		String course="Java Developer";
//		System.out.println("To replace:"+course.replace("Java","Python"));
		
		//to iterate name in upper case
		for(int i=0;i<name.length();i++) {
			System.out.println("Uppercase iteration is:"+name.toUpperCase().charAt(i));
		}
		
		//city
		for (int i=0;i<city.length();i++) {
			System.out.println("Uppercase city is:"+city.toUpperCase().charAt(i));
		}
		
		//reverse in lower case
		for(int i=name.length()-1;i>=0;i--) {
			System.out.println("Lowercase name is:"+name.toLowerCase().charAt(i));
		}
		//city
		for(int i=city.length()-1;i>=0;i--) {
			System.out.println("Uppercase city is:"+city.toLowerCase().charAt(i));
			
		}
		
		
		
		
		
	}

	
}
