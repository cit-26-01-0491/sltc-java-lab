
import java.util.Scanner;

public class lab2_1 {
	public static void main(String [] args){
	
	Scanner sc = new Scanner (System.in);

	int number;							// a) to c) questions
	
	System.out.println("Input your number:");
	number  = sc.nextInt();

	if (number < 100){
	System.out.println(" Your number : "  + number + " is less than 100");} 
	else {System.out.println(" Your number is not less than 100 ");}

	if ((number % 2) == 0) {
	System.out.println("Your number " + number + " is even number");}
	else {
	System.out.println("Your number: " + number + " is  odd number");}


	System.out.println(" ");


	int number2;					// d) question
	int number3;
	
	System.out.println("Enter your first number :");
	number2 = sc.nextInt();

	System.out.println("Enter your first number :");
	number3 = sc.nextInt();

	if (number3 != 0 && number2 % number3 == 0) {
            System.out.println(number2 + " is a multiple of " + number3);
        } else {
            System.out.println(number2 + " is NOT a multiple of " + number3);
        }

	System.out.println(" ") ; 

	int number4;									//e) question

	System.out.println("Enter your  Marks :");
	number4 = sc.nextInt();


	if ((number4 >= 0) && ( number4 <= 100)){
	System.out.println("Your marks : "  + number4 + " is valid");}
	else{
	System.out.println("Pleace enter a valid number ");}


	System.out.println(" ");

	int number5;									//f) question

	System.out.println("Enter status (1, 0, or -1):");
	number5 = sc.nextInt();

	if (number5 == 1 ||  number5 == 0 ||  number5 == -1) {
    	System.out.println("Valid status: " + number5);
	} else {
    	System.out.println("Invalid status");
	}

	


	

	
	




	

	



	sc.close();
	}
}	
