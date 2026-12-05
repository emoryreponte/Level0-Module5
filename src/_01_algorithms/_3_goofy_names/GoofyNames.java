package _01_algorithms._3_goofy_names;
/*
 *    Copyright (c) The League of Amazing Programmers 2013-2017
 *    Level 0
 */

import javax.swing.JOptionPane;

public class GoofyNames {
	public static void main(String[] args) {
		String sillyName = "";
		String goofyName = JOptionPane.showInputDialog(null, "Please type your name! :)");
		System.out.println(goofyName.toUpperCase() + " HELLO THERE");
		
		for (int i = 0; i < goofyName.length(); i++) {
			Character goofyNameCharacter = goofyName.charAt(i);
			if (i % 2 == 0) {
				System.out.print(Character.toUpperCase(goofyNameCharacter));
				sillyName += Character.toUpperCase(goofyNameCharacter);
				
			} else {
				System.out.print(Character.toLowerCase(goofyNameCharacter));
				sillyName += Character.toLowerCase(goofyNameCharacter);
			}
		}
		
		JOptionPane.showMessageDialog(null, "your silly name is " + sillyName);

		// 1. Ask the user to enter their name
		
		// 2. Print upper case name to the console using .toUpperCase()
		//    Run your program to see that this works.

		// 3. Loop through each character of the name (steps 4 - 7).
		//    HINT: Use .length() to determine the number of characters in the String.

				// 4. Create a char variable to store the next character of the name
				//    use .charAt()
	
				
				// 5. Use MODULO operator (%) to identify if it is an EVEN or ODD character.
			
			
				// 6. Even characters should be made uppercase and odd characters made lowercase
				//    HINT: use Character.toUpperCase() or Character.toLowerCase()
	
			
				// 7. ADD the char to the end of the goofyName String

		
		// 8. Use pop-up to show user their Goofy name

	}
}

