package calculator;

import java.util.Scanner;

public class Calculator 
{
	public static void main(String[] args) 
	{
		@SuppressWarnings("resource")
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the First Number you want ");
		double num1=sc.nextDouble();
		System.out.println("Enter the Second Number you want ");
		double num2=sc.nextDouble();
		double ans=0.0;
		System.out.println("choice a : Addition \n choice b : Substraction \n choice c : Multiplication \n choice d : Division \n choice e : Modulus \n");
		System.out.println("Enter your choice");
		char choice =sc.next().charAt(0);
		switch (choice) 
		{
		case 'a': 
		{
			System.out.println("Addition of Two Numbers");
			ans=num1+num2;
			System.out.println(ans);
			break;
		}
		case 'b': 
		{
			System.out.println("Substarction of Two Numbers");
			ans=num1-num2;
			System.out.println(ans);
			break;
		}
		case 'c': 
		{
			System.out.println("Multiplication of Two Numbers");
			ans=num1*num2;
			System.out.println(ans);
			break;
		}
		case 'd': 
		{
			System.out.println("Division of Two Numbers");
			ans=num1/num2;
			System.out.println(ans);
			break;
		}
		case 'e': 
		{
			System.out.println("Modulus of Two Numbers");
			ans=num1%num2;
			System.out.println(ans);
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + choice);
		}
	}
}

