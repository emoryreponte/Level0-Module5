package _01_algorithms_1_prime_or_not;

import javax.swing.JOptionPane;

public class _01_algorithms_1_prime_or_not_class {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub TODO TODO TODO-LO
		String numString = JOptionPane.showInputDialog(null, "Hi please type a number!!!:):)");
		int Num = Integer.parseInt(numString);
		Boolean isPrime = true;
		
		for (int i = 1; i < Num; i++) {
			System.out.println("hi there");
			if (Num % i == 0 && i != Num && i != 1) {
				isPrime = false;
			}
		}
		
		if (isPrime) {
			JOptionPane.showMessageDialog(null, "That number is prime! congrats!");
		} else {
			JOptionPane.showMessageDialog(null, "That number is not prime! stupid try again!");
		}
	}

}
