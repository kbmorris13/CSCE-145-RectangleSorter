/*
 * Kameron Morris
 */

import java.util.Scanner;

public class RectangleSorter 
{
	public static void print(String s)
	{
		System.out.println(s);
	}

	public static void main(String[] args) 
	{
		Scanner k = new Scanner(System.in);
		boolean loopWhole = true;

		do
		{
			print("Welcome to the Rectangle Sorter!");
			print("How many Rectangles are we creating?");

			int numberOfRectangles = 0;
			boolean validInput = false;

			if(k.hasNextInt())	//these if and else statements prevent the program from crashing due to an invalid input for numberOfRectangles
			{
				numberOfRectangles = k.nextInt();
				validInput = true;
			}
			else
			{
				print("Invalid Input");
				k.next();
			}
			double[] rectangleLength = new double[numberOfRectangles];
			double[] rectangleWidth = new double[numberOfRectangles];
			double[] rectangleArea = new double[numberOfRectangles];

			if(validInput)
			{
				if(numberOfRectangles > 0)
				{
					for(int i = 0; i < rectangleLength.length; i++)	//Assigns the length and width for each rectangle, then calculates the area.
					{
						int j = i;
						print("Enter the length for rectangle " + i);
						rectangleLength[i] = k.nextDouble();
						print("Enter the width for rectangle " + j);
						rectangleWidth[j] = k.nextDouble();
						rectangleArea[i] = rectangleLength[i] * rectangleWidth[j];
					}

					boolean loopOptions = true;

					while(loopOptions)	//After an option has been made, loops back to the start of the inside of this do while statement
					{
						print("Choose from the following:");
						print("1. Sort Rectangles by Smallest to Largest");
						print("2. Sort Rectangles by Largest to Smallest");
						print("3. Get Maximum Area");
						print("4. Get Minimum Area");
						print("5. Get Average Area");
						print("9. Reenter Rectangle Data");
						print("0. To Quit");

						int userChoice = k.nextInt();

						if(userChoice == 1)
						{
							boolean hasSwapped = true;

							do
							{
								hasSwapped = false;

								for(int i = 0; i < rectangleArea.length - 1; i++)	//Sorting for smallest to largest area
								{
									if(rectangleArea[i] > rectangleArea[i+1])
									{
										double temp = rectangleArea[i];
										rectangleArea[i] = rectangleArea[i+1];
										rectangleArea[i+1] = temp;
										hasSwapped = true;
									}
								}
							}while(hasSwapped);

							print("Smallest to Largest");
							for(int i = 0; i < rectangleArea.length; i++)
							{
								print("" + rectangleArea[i]);
							}
						}
						else if(userChoice == 2)
						{
							boolean hasSwapped = true;

							do
							{
								hasSwapped = false;

								for(int i = 0; i < rectangleArea.length - 1; i++)	//Sorting for largest to smallest area
								{
									if(rectangleArea[i] < rectangleArea[i+1])
									{
										double temp = rectangleArea[i];
										rectangleArea[i] = rectangleArea[i+1];
										rectangleArea[i+1] = temp;
										hasSwapped = true;
									}
								}
							}while(hasSwapped);

							print("Largest to Smallest");
							for(int i = 0; i < rectangleArea.length; i++)
							{
								print("" + rectangleArea[i]);
							}
						}
						else if(userChoice == 3)
						{
							double max = rectangleArea[0];
							for(int i = 0; i < rectangleArea.length; i++)	//Determines the maximum area by checking if each index is larger than the previous, and if so, sets the max to the new index
							{
								if(max < rectangleArea[i])
								{
									max = rectangleArea[i];
								}
							}

							print("The Maximum Area is " + max);
						}
						else if(userChoice == 4)
						{
							double min = rectangleArea[0];
							for(int i = 0; i < rectangleArea.length; i++)	//Determines the minimum area by checking if each index is smaller than the previous, and if so, sets the min to the next index
							{
								if(min > rectangleArea[i])
								{
									min = rectangleArea[i];
								}
							}

							print("The Minimum Area is " + min);
						}
						else if(userChoice == 5)
						{
							double average;
							double sum = 0; 
							for(int i = 0; i < rectangleArea.length; i++)	//Calculation for the sum of all rectangles
							{
								sum += rectangleArea[i];
							}

							average = sum / rectangleArea.length;	//Calculates average by taking the sum and dividing by the number of rectangles

							print("The Average Area is " + average);
						}
						else if(userChoice == 9)
						{
							loopOptions = false;	//prevents current while loop from looping
							loopWhole = true;		//allows the first do while loop to loop
						}
						else if(userChoice == 0)
						{
							loopOptions = false;	//prevents current while loop from looping
							loopWhole = false;		//prevents the first do while loop from looping
							print("Goodbye");
						}
						else	//if the user inputs an integer that does not correspond to a presented choice, informs of an invalid input and allows for a loop
						{
							print("Invalid choice.");
						}
					}
				}
				else	//if the user inputs a number of 0 or less for number of rectangles, informs the user and loops from the start of the first do while loop
				{
					print("Invalid amount.");
				}
			}
		}while(loopWhole);
	}
}

