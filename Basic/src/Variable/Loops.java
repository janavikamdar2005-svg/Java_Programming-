package Variable;

public class Loops {
	// for loop
public void for_loop() {
	for( int a=1;a<=5;a++) {
		System.out.println(a);
		
	}
}
//reversse
public void for_reverse() {
	for(int a=5;a>=1;a--) {
		System.out.println(a);
	}
	
}

//while loop
public void while_loop() {
	int i=1;
	while(i<=5) {
		System.out.println(i);
		i++;
	}
}
//reverse while 
public void while_reverse() {
	int i=5;
	while(i>=1) {
		System.out.println(i);
		i--;
	}
}
// enhance for loop
public void enhance() {
	String num[]= {"Janavi","Java","IT","6Months"};
	for(String name:num) {
		System.out.println(name);
	}
}

public static void main(String []args) {
	Loops var=new Loops();
	var.for_loop();	
	var.for_reverse();
	var.while_loop();
	var.while_reverse();
	var.enhance();
}
}
