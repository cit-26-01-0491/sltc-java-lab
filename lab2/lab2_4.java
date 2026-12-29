import java.util.Scanner;
public class lab2_4 {

	public static void main (String[] args){
	Scanner sc =new Scanner(System.in);

	int member;
	System.out.println("Enter value of added new members (1, 3, 5,7, 8): ");
	member = sc.nextInt();

	
	
	if (member == 1){
	System.out.println(" You won a pen");
	}else if (member == 3){
	System.out.println(" You won a Umbrella");
	}else if (member == 5){
	System.out.println(" You won a Bag");
	}else if (member == 7){
	System.out.println(" You won a Travaelling chair");
	}else if (member == 8){
	System.out.println(" You won a Headphone");
	}else {
	System.out.println(" Pleace enter a valid number");
	}

	

	
	sc.close();





	

	}














}