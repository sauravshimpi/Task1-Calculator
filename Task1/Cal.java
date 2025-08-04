package Task1;

import java.util.Scanner;

public class Cal {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		while(true)
		{
			System.out.println("----Simple Calculator----");
			System.out.println("1 . Add");
			System.out.println("2 . Substrat");
			System.out.println("3 . Multiply");
			System.out.println("4 . Divide");
			System.out.println("5 . Exit");
			
			System.out.println("Enter your Choice:--");
			int choice = s.nextInt();
			
			if(choice == 5 )
			{
				System.out.println("Calculator is OFF");
				break;
				
			}
			
			System.out.println("Enter the num1 value:-");
			double num1 = s.nextDouble();
			
			
			System.out.println("Enter the num2 value:-");
			double num2 = s.nextDouble();
			
			double result= 0;
			
			if(choice == 1)
			{
				result = num1 + num2;
				
			}
			else if(choice == 2)
			{
				result = num1 - num2;
				
			}
			else if(choice == 3)
			{
				result = num1 * num2;
				
			}
		  else if (choice == 4) {
             if (num2 != 0) {
                 result = num1 / num2;
             } else {
                 System.out.println("Error: Cannot divide by zero.");
                 continue;
             }
         } else {
             System.out.println("Invalid choice! Try again.");
             continue;
         }
         
         System.out.println("Result: " + result);
     }
}
}
