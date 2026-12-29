package Variable;

public class Conditional {
	//if statement
public void age_valid() {
	int age=20;
	if(age>18) {
		System.out.println("Eligible to vote");
	}
	else {
		System.out.println("Not eleigible to vote");
	}
}

//if else statement even odd
public void even_odd() {
	int num=24;
	if(num%2==0) {
		System.out.println("Even Number");
	}
	else {
		System.out.println("Odd Number");
	}
}

//else if
public void else_if() {
	int marks=99;
	if(marks>=95) {
		System.out.println("A+ Grade");
	}
	else if(marks>=70) {
		System.out.println("A Grade");
	}
	else if(marks>=50) {
		System.out.println("B+ Grade");
	}
	else {
		System.out.println("You are fail");
	}
}

//nested if
public void nested_if() {
	int age=10;
	boolean lincence=false;
	if(age>18) {
		if(lincence) {
			System.out.println("Issue Lincence");
		}
		else if(lincence==false) {
			System.out.println("Check Condition");
		}
		
	}
	else {
		System.out.println("Not valid");
	}
}

//switch case
public void switch_case() {
	int day=7;
	switch (day) {
	case 1:
		System.out.println("Monday");
		break;
	case 2:
		System.out.println("Tuesday");
		break;
	case 3:
		System.out.println("Wednesday");
		break;
	case 4:
		System.out.println("Thursday");
		break;
	case 5:
		System.out.println("Friday");
		break;
	case 6:
		System.out.println("Saturday");
		break;
	case 7:
		System.out.println("Sunday");
		break;
	}
}

public static void main(String[]args) {
	Conditional con=new Conditional();
	con.age_valid();
	con.even_odd();
	con.else_if();
	con.nested_if();
	con.switch_case();
}
}
