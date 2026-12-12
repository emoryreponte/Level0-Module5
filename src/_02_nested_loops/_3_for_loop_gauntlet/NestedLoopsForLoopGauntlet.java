package _02_nested_loops._3_for_loop_gauntlet;

public class NestedLoopsForLoopGauntlet {
	
	public static void problem1(int times)
	{
		int var1 = 0;
		int var2 = 0;
		
		for (int i = 0; i <= times; i++)
		{
			
			var1 += 1;
			
			System.out.println(var1 + " " + var2);
			
			if (var1 % 3 == 0)
			{
				var2 += 1;
				var1 = 0;
			}
			
		}
		
		
	}
	
	public static void squareNumberChart(int rowLength, int highestNum)
	{
		
		System.out.println("");
		
		int numberAmount = 0;
		int rows = (highestNum+1)/rowLength;
		
		System.out.println("There will be " + rows + " rows");
		
		for (int i = 0; i <= highestNum; i++)
		{
			
			if (i % rowLength == 0)
			{
				System.out.println("");
			}
			
			numberAmount += 1;
			System.out.print(numberAmount + " ");
			
		}
		
		System.out.println("");
		
	}
	
	public static void problem4(int maxNum)
	{
		
		System.out.println("");
		
		int currentNum = 0;
		
		int k = 1;
		
		for (int i = 0; i <= maxNum; i++)
		{
			for (int j = 0; j <= i; j++)
			{

				currentNum += 1;
				System.out.print(currentNum + " ");
				
				if (currentNum % k == 0)
				{
					System.out.println("");
					k += 1;
					currentNum = 0;
				}
				
			}
			
		}
		
	}
	
	public static void main(String[] args) {
		
		problem1(8);
		
		squareNumberChart(3,8);
		
		squareNumberChart(10,99);
		
		problem4(5);
			
	}
	
}
