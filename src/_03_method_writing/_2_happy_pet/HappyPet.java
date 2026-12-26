package _03_method_writing._2_happy_pet;
import javax.swing.JOptionPane;

public class HappyPet {
	
	// 1. Add the following variable to the next line: static int happinessLevel = 0;
	// this will be used to store the happiness of your pet
	
	static int happinessLevel = 0;
	
	public static void petEnjoys(int petOwned)
	{
		if (petOwned == 1)
		{
			JOptionPane.showMessageDialog(null, "Your dog barks :) good job");
			happinessLevel += 1;
		} else if (petOwned == 2)
		{
			JOptionPane.showMessageDialog(null, "Your cat meows :) good job");
			happinessLevel += 1;
		} else if (petOwned == 3)
		{
			JOptionPane.showMessageDialog(null, "Your bird [Happy bird sound] :) good job");
			happinessLevel += 1;
		}
	}
	
	public static void petUnEnjoys(int petOwned)
	{
		if (petOwned == 1)
		{
			JOptionPane.showMessageDialog(null, "Your dog angry barks :) You failed");
			happinessLevel -= 10;
		} else if (petOwned == 2)
		{
			JOptionPane.showMessageDialog(null, "Your cat angry meows :) You failed");
			happinessLevel -= 10;
		} else if (petOwned == 3)
		{
			JOptionPane.showMessageDialog(null, "Your bird [Unhappy bird sound] :) you failed");
			happinessLevel -= 10;
		}
	}
	
	public static void petFREAKINGDIED(int petOwned)
	{
		if (petOwned == 1)
		{
			JOptionPane.showMessageDialog(null, "Your dog Died :) You failed");
			happinessLevel -= 100;
			break;
		} else if (petOwned == 2)
		{
			JOptionPane.showMessageDialog(null, "Your cat Died :) You failed");
			happinessLevel -= 100;
			break;
		} else if (petOwned == 3)
		{
			JOptionPane.showMessageDialog(null, "Your bird Died :) you failed");
			happinessLevel -= 100;
			break;
		}
	}
	
	public static void main(String[] args) {
		
		// 2. Ask the user what kind of pet they want to buy, and store their answer in a variable
		String petWanted = JOptionPane.showInputDialog(null, "would you like | 1 - Dog | 2 - cat | 3 - Bird |");
		int petWantedInt = Integer.parseInt(petWanted);
		// 3. REPEAT steps 4 - 7 enough times to make your pet happy!
			for (int i = happinessLevel; i <= 5; i+=0)
			{
				int task = JOptionPane.showOptionDialog(null, "What will you do?", "Title", 0, JOptionPane.INFORMATION_MESSAGE, null,
					new String[] { "Pick up poop", "Go on a walk", "Feed", "Give water", "cuddle" }, null);
				if (task == 1)
				{
					if (petWantedInt == 1 || petWantedInt == 2)
					{
						petEnjoys(petWantedInt);
					} else
					{
						petFREAKINGDIED(petWantedInt);
					}
				}else if (task == 2)
				{
					petEnjoys(petWantedInt);
				}else if (task == 3)
				{
					petEnjoys(petWantedInt);
				}else if (task == 4)
				{
					if (petWantedInt == 1 || petWantedInt == 3)
					{
						petEnjoys(petWantedInt);
					} else
					{
						petUnEnjoys(petWantedInt);
					}
				}
			}
			// 4. Use showOptionDialog to ask the user what they want to do to make their pet happy
			//    (eg: cuddle, food, water, take a walk, groom, clean up poop).
			//    Make sure to customize the title and question too.
			

			// 6. Use user input to call the appropriate method created in step 5 below.

			// 7. If you determine the happiness level is large enough, tell the
			//    user that he loves his pet and use break; to exit for loop.

	}

	// 5. Create methods to handle each of your user selections.
	//    Each method should create a pop-up with the pet's response (eg. cat might purr when pet), 
	//    and INCREMENT the pet's happiness Level.
}