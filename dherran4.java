//Daniel de la Herran
/*
 * csc321
 * lab #4
 */

import java.util.Scanner;

public class dherran4
{
	public static void main(String[]args) 
	{
		int x = 0;

		System.out.println("Choose a random quote from 1-4");

		System.out.println("Option 1");
		System.out.println("Option 2");
		System.out.println("Option 3");
		System.out.println("Option 4");
		

		Scanner userinput = new Scanner(System.in);
		x = userinput.nextInt();

		if (x == 1) 
		{
			System.out.println("Quote 1: I know that I know nothing. - Socrates");

		}

		else if(x == 2) 
		{
			System.out.println("The only true wisdom is in knowing you know nothing. - Socrates");

		}

		else if (x ==3)
		{
			System.out.println("You know what they call a Quarter Pounder with cheese in France?... A Royale with cheese. - Jules Winnfield");
		}
		else if (x ==4) 
		{
			System.out.println("No one knows what the future holds. That's why its potential is infinite. - Okabe");
		}
		else 
		{
			System.out.println("This choice is not valid. Choose a number from 1 through 4.");
		}
	}
}
