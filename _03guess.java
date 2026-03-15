/* 
Q3: Keep a secret number between 20 and 30 in your program. Ask the user to
predict a number between 20 and 30. Use a do-while loop until the user predicts
your secret number and displays the count of attempts.
 */
import java.io.*;
import java.util.*;
class _03guess{
	public static void main(String args[])
	{
		int a,b=27,count=0;
		Scanner s=new Scanner(System.in);
		do{
			System.out.print("Guess the secret number : ");
			a=s.nextInt();
			count++;
			if(a==b)	
				System.out.println("Congrats, u guessed the number correctly!!");
			else if(a<20 || a>30)
				System.out.println("Please enter a number b/w 20 and 30");
			else
				System.out.println("Guessed the wrong number");
		}while(a!=b);
		System.out.println("No. of attempts : "+count);
	}
}