
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
//imports all needed to read and write from a file 
// this will be used later
import java.util.Scanner;
// import scanner for testing without using a file

/*
 * Name: [George Bull]
 * Class: CS1050
 * Description: Animal Rescue Center Analysis - Iteration 02
 */

public class AnimalRescueProjectIteration2
{

	// start of main 
	public static void main(String[] args) throws  FileNotFoundException

	{

	// create a nmew resuce called second chance with a max animal count of 3
	displayProgramInformation();
	// calls the method to display the program information
	//USER STORY 1

		// ===== TEST 1 =====
		String fileName = "rescue1.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Happy Tails Rescue", 5);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\nEnding Analysis for: " + rescue.getRescueName());
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		displayProgramInformation();

		// ===== TEST 2 =====
		fileName = "rescue2.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Second Chance Rescue", 3);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		System.out.println("\nEnd of program");
	}

	// ================= ANALYSIS =================
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{
		rescue.displayAnimalResults();

		System.out.println("\n========== " + rescue.getRescueName() + " Food Analysis ==========");
		System.out.println("Total number of animals: " + rescue.getAnimalCount());
		System.out.printf("Total weekly food required: %.2f cups%n", rescue.calculateTotalWeeklyFood());

		double average = rescue.calculateAverageDailyFood();
		System.out.printf("Average daily food amount: %.2f cups%n", average);
		rescue.displayAnimalsAtOrAboveAverageDailyFood(average);
		System.out.println("========================================");

		String outputFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outputFileName);
	}
	//run anyalsis uses other methods to display adn write them to a file 
	// uses other methods I worte as helpers to help write this to a file
	// above is all copied from the instructor provided start code

	//BELOW WAS USED TO TEST BEFORE FILE READING WAS IMPLEMENTED
	// its juest rescure2.txt bbut hardcoded 
	// so I could test the methods

	/*
	Animal[] allAnimals = new Animal[4];
     create the animal array to store hard coded animals 
	its called all animal stores animals data type with a lenght of 4 

    allAnimals[0] = new Animal("Luna", "Dog", 20.0, 1.50);
	 stores luna in animal array position 0 with the name, species, weight and daily food amount
	allAnimals[1] = new Animal("Pip", "Bird", 0.8, 0.10);
    allAnimals[2] = new Animal("Rex", "Dog", 100.0, 3.00);
    allAnimals[3] = new Animal("Bella", "Cat", 8.0, 0.60);

	rescue1.addAnimal(allAnimals[0]);
	adds luna to the array within the rescue object 
	using the add animal method it check we have rooom then adds it to the array in the rescue
	that is hardcoded above
	rescue1.addAnimal(allAnimals[1]);
	adds pip to the array within the rescue object
	rescue1.addAnimal(allAnimals[2]);
	adds rex to the array within the rescue object
	rescue1.addAnimal(allAnimals[3]);
	adds bela to the array wihtin the rescue object 
	theses are all fo testing purposes and will be replaced with the read file method later
	this says within rescue 1 add and animal using that method form all animals array position 0,1,2,3
    
	adds all these animals into the array

	create and hardcode 4 animlas to test the class and the program
	 */
	
	// end of main code before starting the methods
	
	public static void displayProgramInformation()
	{
		System.out.println("**********************************************");
		System.out.println("Animal Rescue Center Analysis - Iteration 02");
		System.out.println("**********************************************");
		System.out.println("Reads Animal information from a file");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("writes rescue infromation and anylsis to a file");
		
	}
	// end of the display program information method 

	//starts the get rescue infromation from a file method
	
	public static void rescueSetUp (String fileName, RescueCenter rescue) throws FileNotFoundException
	// create a method too get rescue info from a file called rescue set up
	// it needs a string called file name and a rescue object called rescue

	{

	File inputFile = new File(fileName);
	// creates a new file object called input file that is the file we will read from to
	// get the animal information and rescue information

	Scanner  fileScanner = new Scanner(inputFile);
	// creates a new scanner object called input file 
	//that is the file we will read from to get the aninmal information and rescue information

	while (fileScanner.hasNext()){
	// Process each line of the input file
		String name = fileScanner.next();
		// gets the name from the file and stores it in a string called name
		String species = fileScanner.next();
		// gets the species from the file and stores it in a string called species
		double weight = fileScanner.nextDouble();
		// gets the weight from the file and stores it in a double called weight
		double dailyFoodAmount = fileScanner.nextDouble();
		// gets the daily food amount from the file and stores it in a double called dailyFoodAmount

		Animal newAnimal = new Animal(name, species, weight, dailyFoodAmount);
		// creates a new animal object called newAnimal with the name, species, weight anddaily food amount
		// this is jujst to temporaily store an animal object 
		//then we will sue the .addanimal method to add it to the array within the rescue object

		rescue.addAnimal(newAnimal);
		// adds the new animal to the rescue object using the addAnimal method
		// that adds it to the array in within the rescue object and updates the animal count
	}

		fileScanner.close();
		// closes the scanner to save the file to the computer
		// outisde the loop so it only closes after all the animals have been added to the rescue object

}

	
}

	
	

// START THE READ FILE METHOD WILL BE IMPLMENTED LATER 

// START THE WRITE FILE METHOD WILL BE IMPLMENTED LATER


// end of main 
	

// start of animal class 
//================= ANIMAL CLASS =================
//After independently implementing and testing the Animal class,
//add your completed Animal class below.


class Animal

// create the animal class which make an animal data type 
	{
	
		private String name;
		
		private String species;
		
		private double weight;

		private double dailyFoodAmount;
		
		//create all the attributes of a an animal, they have a name a species a weight and a daily food amount
		
		public  Animal(String name, String species, double weight, double dailyFoodAmount)
		
		{
		
			this.name = name;
			
			this.species = species;
			
			this.weight = weight;
			
			this.dailyFoodAmount = dailyFoodAmount;
			
			/*
			 * This constructor creates a new Animal object and sets its starting values.
			 * Each parameter is equal to the  field of the object.
			 * "this." means "this specific instance assign this name to this specific animals"
			 * this.Name = Name;   // Georges Name becomes "Georges"
			 * Example:
			 *   Animal tom = new Animal("George", "Lion", 200.0, 8.0);
			 * This makes an Animal named tom, a tiger that weighs 197.5
			 * and eats 7.0 units of food per day.
			 */
		}
		
		public String getName(){
			
			return this.name;
		}
		// end of the get name method 
		
		public double getWeight(){
			
			return this.weight;
		}
		// end of the get Weight method 
		
		public String getSpecies(){
			
			return this.species;
		}
		// end of the get Species method 
		
		public double getDailyFoodAmount(){
			
			return this.dailyFoodAmount;
		}
		// end of the get name method 

		//START CALUALTE WEWEEKLY FOOD AMOUNT METHOD
		public double calculateWeeklyFood()
		{
			double weeklyFoodAmount = this.dailyFoodAmount * 7;

			return weeklyFoodAmount;
			
		}
		//END CALCULATE WEEKLY FOOD AMOUNT METHOD

		public String determineWeightCategory()
		{
			String weightcategory = "";
			//creates the string weight catergory and sets it to an empty string this is needed so it has place ot bbe stored 
			if (this.weight < 10)
			{
				weightcategory = "Small";
			}
			else if (this.weight >= 10 && this.weight < 50)
			{
				weightcategory = "Medium";
			}
			else if (this.weight >= 50 && this.weight < 100)
			{
				weightcategory = "Large";
			}
			else 
			{
				weightcategory = "Extra Large";
			}

			return weightcategory;
		}

		public void displayAnimalAnalysis()
		
		{
			System.out.println("Animal Name: " + this.name);
			// displays the name of the animal
			System.out.println("Species: " + this.species);
			// displays the species of the animal
			System.out.println("Weight: " + this.weight);
			// displays the weight of the animal
			System.out.println("Daily Food Amount: " + this.dailyFoodAmount);
			// displays the daily food amount of the animal
			System.out.println("Weekly Food Amount: " + this.calculateWeeklyFood());
			// displays the weekly food amount of the animal
			System.out.println("Weight Category: " + this.determineWeightCategory());
			// displays the weight category of the animal
		}
	
	
	}
	
	// end of the animal class 
	
	//start of the rescue class
	//================= RESCUE CENTER CLASS =================
	//After independently implementing and testing each RescueCenter
	//method, add your completed RescueCenter class below.
	class RescueCenter
	
	{
	
		private String rescueName;
		// create the attribute oof a rescue which is the name of the rescue
		private int animalCount;
		// create the attribute of a rescue which is the current amount of animals in the rescue
		private Animal[] animals;
		// create the attribute of a rescue which is an array of animals in the rescue

		/*
		 * Create a new class called rescue thats a data type called Rescue
		 * the attributes of this class are the name of the rescue 
		 * the current amount of animals that will be used for the size of the array 
		 * an array that hold animals using the animal data type and the length of the array is based on the current animals 
		 * the maximum number of animals that can be in the rescue
		 */
		
		public RescueCenter(String RescueName, int MaxAnimals)

		// we dont need to pass through the animal count because it will be set to 0 in the constructor
		// we dont need to pass through the animal array because it will be created in the constructor with a length of MaxAnimals
		// this happens when they are constructed and the rescue object is created
		// these both dont need to be passed through because they are set in the constructor and will be updated when animals are added to the rescue
		// these are set to animal ocount to zero 
		//and the animal array is created with a length of max animals
		//when we mak ea new rescure 
		// creates a constructor for the recuse need to have max animals to set the array length 

		{
		
			this.rescueName = RescueName;
			
			this.animalCount = 0;
			// starts the animal count at 0 because there are no animals in the rescue yet
			this.animals = new Animal[MaxAnimals];
			// creates an array that stores animals wiht the lenght set to the animal amount

		}
		//end of the constructor for the rescue class
		//this will create a new rescue object and set the starting values for the rescue name, animal count and the array of animals in the rescue

		public String getRescueName(){
			
			return this.rescueName;
		}
		// create get rescue name method to return the name of the rescue

		public int getAnimalCount(){
			
			return this.animalCount;
		}
		// create get animal count method to return the current amount of animals in the rescue

		public void addAnimal(Animal animal)

		{

    	if (animalCount < animals.length)

   	 	{
		
		animals [animalCount] = animal;
		// adds the animal to the array at the current animal count position
		// we get the data and then fromat it to an animal and then add it to the array 
		// the count continues ot go up after erach animal soo othe slots will never be like overwritten
		// if not updated spots would become null and data would be overwritten
		// learned in M05 L12
		// this is how we add an animal to the array at the current animal count position
		// so for example if we do .addanimal(luna) and the animal count is 0 then it will add luna to the array at position 0
		//  it will check first if there is spacee then add them 
		animalCount++;
		// add one to the animal count because we are adding an animal to the rescue
        System.out.println("Success! Animal added to the rescue");
        System.out.println("Updated animal count: " + animalCount);
    	}

   		 else

    	{

        System.out.println("Error the rescue is full! YOU CANNOT ADD NEW ANIMALS");
		System.out.println("this animal will not be added to the rescue");
    	
		}

		}
		// we dont return anything becasue the add animal method is in the rescue class
		// and it will update the animal count and the array of animals in the rescue
		// without returning anything because it is a void method
		// end of the add animal method, this verifys that theere is room within the array or shelter

		/** 
		 * displays the recues infromation 
		 **/

		public void displayAnimalResults()
		{

			System.out.println("**********************************************");
			System.out.println("Animal Rescue Center Analysis "+ this.rescueName);
			System.out.println("**********************************************");

			System.out.println("Rescue Name: " + this.rescueName);
			// displays the name of the rescue
			System.out.println("total number of animals: " + this.animalCount);
			// displays the current amount of animals in the rescue

			System.out.println("the maximum number of animals that can be in the rescue is: " + this.animals.length);
			// displays the maximum number of animals that can be in the rescue
			System.out.println("Average Daily Food Amount: " + this.calculateAverageDailyFood());
			// displays the average daily food amount for all animals in the rescue
			//usingthe calculate average daily food method to get the average food amount
			// we us .this be we call the food method wihtin the class
			// and .this means this specific instance of the class and we are calling the method within the class
			System.out.println("Total Weekly Food Amount: " + this.calculateTotalWeeklyFood());
			// displays the total weekly food amount for all animals in the rescue
			System.out.println("Animals at or above average daily food amount:");
			// displays the animals at or above average daily food amount
			this.displayAnimalsAtOrAboveAverageDailyFood(this.calculateAverageDailyFood());
			// lists th animals at or above the average daily food amount 
			// to get this we need the cal avg food method to be passed through to figure out the average to then comapre the average  

			System.out.println("---------------------------------------------");

			for (int i = 0; i < animalCount; i++)
			{
			
			animals[i].displayAnimalAnalysis();
			// uses a for loop to iterate through the array of animals in the rescue and display
			// this goes through the array with a length of current animal count 
			// when porinting of the rewcue name and title is first  then loops through this  
			//for each individual animal 
			// so after that we list each animal 

			System.out.println("---------------------------------------------");

			}

		}
		//end of the daily rescue method 
		//start the calculate total weekly food method
		public double calculateTotalWeeklyFood()
		{
			double totalWeeklyFood = 0.0;
			// creates a variable to hold the total weekly food amount for all animals in the rescue
			for (int i = 0; i < animalCount; i++)
			{
				totalWeeklyFood = totalWeeklyFood + animals[i].calculateWeeklyFood();
			}
			// use a for loop to iterate through the array of animals in the rescue and add the weekly food amount for each animal to the total weekly food amount
			// use the array of animasl and the .calculateWeeklyFood() method to get the weekly food amount for each animal in the array
			return totalWeeklyFood;
			//return the total weekly food amount for all animals in the rescue
		}

		public double calculateAverageDailyFood()
		{
			double totalDailyFood = 0.0;
			// creates a variable to hold the total daily food amount for all animals in the rescue
			for (int i = 0; i < animalCount; i++)
			{
				totalDailyFood = totalDailyFood + animals[i].getDailyFoodAmount();
			}
			// use a for loop to iterate through the array of animals in the rescue and add the daily food amount for each animal to the total daily food amount
			// get daily food amoutn is a method in the animal class that retrun tehr daily food amount for each animal in the array
			double averageDailyFood = totalDailyFood / animalCount;
			// calculate the average daily food amount for all animals in the rescue by dividing the total daily food amount by the current amount of animals in the rescue
			return averageDailyFood;
			//return the average daily food amount for all animals in the rescue
		}

		public void displayAnimalsAtOrAboveAverageDailyFood(double averageDailyFood)
		{
			// get the average daily food amount for all animals in the rescue
			for (int i = 0; i < animalCount; i++)
			{
				if (animals[i].getDailyFoodAmount() >= averageDailyFood)
				{
					System.out.println(animals[i].getName() + " " + animals[i].getDailyFoodAmount() + ": is at or above the daily food amount");
				}
				// uses a for loop and then goes to the postion in the array and then uses a .get name to get the name of the animals
			}
			// use a for loop to iterate through the array of animals in the rescue and display the name and daily food amount for each animal that is at or above the average daily food amount
		}

	public void writeAnimalsToFile(String fileName) throws FileNotFoundException
	// creates method to write to a file 
	//  called write animals to file 
	// to work it needs a string called file name 
	// that is the file we write too 

	{

	File outputFile = new File(fileName);

	// constructs a reference to a file called rescue_output.txt
	// call output file and set it to a new file called rescue_output.txt
	// creates a new file called rescue_analysis.txt to write the analysis to

	String absolutePath = outputFile.getAbsolutePath();
	// gets us the absolute pathh of where the file is located
	//on the coimputer and stores it in a string so we can reference it 
	//and print it out to the console to tell the user where there file is located on the computer

	PrintWriter writer = new PrintWriter(outputFile);

	// creates a new print writer object called fileWriter that will write to the outputFile



	writer.println("**********************************************");
	writer.println("Animal Rescue Center Analysis "+ this.rescueName);
	writer.println("**********************************************");

	writer.println("Rescue Name: " + this.rescueName);
	// displays the name of the rescue
	writer.println("total number of animals: " + this.animalCount);
	// displays the current amount of animals in the rescue

	writer.println("the maximum number of animals that can be in the rescue is: " + this.animals.length);
	// displays the maximum number of animals that can be in the rescue
	writer.println("Average Daily Food Amount: " + this.calculateAverageDailyFood());
	// displays the average daily food amount for all animals in the rescue
	//usingthe calculate average daily food method to get the average food amount
	// we us .this be we call the food method wihtin the class
	// and .this means this specific instance of the class and we are calling the method within the class
	writer.println("Total Weekly Food Amount: " + this.calculateTotalWeeklyFood());
	// displays the total weekly food amount for all animals in the rescue
	writer.println("Animals at or above average daily food amount:");
	writer.println("---------------------------------------------------------------");
	// displays the animals at or above average daily food amount
	//start the for loop 
	for (int i = 0; i < animalCount; i++)
	{
		if (animals[i].getDailyFoodAmount() >= this.calculateAverageDailyFood())
		{
			writer.println(animals[i].getName() + " is at or above the daily food amount");
		}
		//write ot the file animals in array postion using the .get name method to get the name of the animal and then write it to the file
		//writer.println(animals[i].getName() this writes a line to the file 
		//that says animal in postion i that start at 1 and increases
		//this.calculateAverageDailyFood() this gets the average daily food amount for all animals in the rescueu using the method we used
		// we can use this becasue its in the same class
		//get there name and then writes it to the file
		// we need this becauce we looop thoruhg to compare and then decide
	}

	//uses a fo rloop to write a at or abov eavg 
	writer.println("---------------------------------------------------------------");

	//start the for loop to write the animal information to the file

	 for (int i = 0; i < animalCount; i++)
	{
		
		writer.println("Animal Name: " + animals[i].getName());
		// takes the animal name from the array and writes it to the file
		//using the array position and the .get name method to get the name of the animal
		// I = 0 and then gets added when looped to change position in the array 
		writer.println("Species: " + animals[i].getSpecies());
		// prints the specices 
		writer.println("Weight: " + animals[i].getWeight());
		// prrints the weight
		writer.println("Daily Food Amount: " + animals[i].getDailyFoodAmount());
		// prints the daily food amount
		writer.println("Weekly Food Amount: " + animals[i].calculateWeeklyFood());
		// prints the weekly food amount
		writer.println("Weight Category: " + animals[i].determineWeightCategory());
		// prints the weight category
		writer.println("---------------------------------------------");
	}

	// end of the foor loop to write all the animals ot the file 

	System.out.println("results have successfully been written to the file");
	

	System.out.println("Results written to HERE: " + absolutePath);

	//diplsays the path of where the file will be located on the computer so the user can find it

	writer.close();
	// close the file writer to save the file to the computer  
	// this is important to ensure that the file is properly saved and no errors occur

	}

		
	}
	// end of the rescue class 


	


// end of the file 
