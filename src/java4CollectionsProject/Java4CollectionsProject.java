package java4CollectionsProject;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;


public class Java4CollectionsProject { 

	//Coding Steps
//1. Create an array of int called ages that contains the following values: 3, 9, 23, 64, 2, 8, 28, 93.
	public static void main(String[]  args) { 
		
		//Explanation:ArrayList was used as it us a resizable array and I will be able to add and remove elements if needed.

		List<Integer> ages = new ArrayList<>();
						
						ages.add(3); //I used .add to save the value of ages
						ages.add(9);
						ages.add(23);
						ages.add(64);
						ages.add(2);
						ages.add(8);
						ages.add(28);
						ages.add(93);	
						
	
//a. Programmatically subtract the value of the first element in the array from the value
// in the last element of the array (i.e. do not use ages[7] in your code). Print the result to the console. 
						 //Explanation: I used .get so then whatever the Value of the first and last Index will not matter. 
						//And since we cannot use the number 7, I used .get(ages.size) -1) to get the last value of the index.
						//and finally I used difference to get the answer when we take away the first and the last index. 
						int firstAge = ages.get(0); 
						int lastAge = ages.get(ages.size()-1);
						int difference = lastAge - firstAge;
						
						System.out.println("1.a.)  The difference between the first and the last index is," + difference);

										
								
//b. Create a new array of int called ages2 with 9 elements (ages2 will be longer than the ages array, and have more elements).  
	
	List<Integer> ages2 = new ArrayList<>();
	ages2.add(3);
	ages2.add(16);
	ages2.add(25);
	ages2.add(1);
	ages2.add(36);
	ages2.add(18);
	ages2.add(48);
	ages2.add(67);
	ages2.add(13);
	
//ii. Repeat the subtraction from Step 1.a. (Programmatically subtract the value of the first element in
	// the new array ages2 from the last element of ages2). 
	 	int firstAge2 = ages2.get(0);
	    int lastAges2 = ages2.get(ages2.size()-1);
		
//iii. Show that using the index values for the elements is dynamic (works for arrays of different lengths).
	    int difference2 = lastAges2 - firstAge2;//this one is a copy paste for the code above	
	    System.out.println("1.iii.)  The difference at Ages2\t"+ difference2);
//c. Use a loop to iterate through the array and calculate the average age. Print the result to the console.
	    int sumOfAges2 = 0; //keeping the total of all ages here
	    double averageAges2 = 0;//keeping the average age here
	    
	    for(int age : ages) { //this is where we iterate through the array using a for loop
	    	sumOfAges2 += age;
	}
	if (ages2.size() > 0) {//and here is how we calculate the average
		averageAges2 = (double) sumOfAges2 / ages2.size();
	}
	    	System.out.println("1.c)The average age for Ages2 is," + averageAges2 + ".");
//2. Create an array of String called names that contains the following values:
// “Sam”, “Tommy”, “Tim”, “Sally”, “Buck”, “Bob”.
		 	String[] names = {"Sam", "Tommy", "Tim", "Sally", "Buck", "Bob"};	
//a. Use a loop to iterate through the array and calculate the average number of letters per name. 
		 //Print the result to the console.
		 	int averageNumber = 0;//using this to store the sum
		 	
		 	for (String name : names) {
		 		averageNumber += name.length();
		 	}
		 	double result1 = (double) averageNumber / names.length;
		 	

	 		System.out.println("2.a) The average number of letters per  is," + result1);
		 	
		 	
		 	
		 	
//b. Use a loop to iterate through the array again and concatenate all the names together, 
		 //separated by spaces, and print the result to the console.
		 	StringBuilder allNamesBuilder = new StringBuilder();//I used string builder since I will
		 	for (String name : names) {						//have to concatenate all the names, and this 
		 		allNamesBuilder.append(name);				//is I think an efficient way to do it
		 		 allNamesBuilder.append(" ");				//Append is used here so I can add the space between the names
	        }
		 	String result3 = allNamesBuilder.toString().trim();
		 	System.out.println("2.b)Concatenated names: " + result3);
		 	
		 	
//3. How do you access the last element of any array? 
		 System.out.println("3.)How do you access the last element of any array? By using the method get().");

//4. How do you access the first element of any array?
		 	System.out.println("4.)By using .get(0). We can use .get in accessing any index.");

//5. Create a new array of int called nameLengths. Write a loop to iterate over the previously created names 
     //array and add the length of each name to the nameLengths array.	
		 	int[] nameLengths = new int[names.length];	//by using the .length I was able to print the number size of the letter, and 
		 	for (int i = 0; i < names.length; i++) {	//by using the for loop, I am able to print them out the console all at once
		 		nameLengths[i] = names[i].length();		//There might be a way to print the name length, right next to the name,
		 												// but I am not able to figure it out
	        }
		 	System.out.println("5.) Original Names: " + java.util.Arrays.toString(names));
		 	System.out.println("Name Lengths: " + java.util.Arrays.toString(nameLengths));
		 	
		 		
	
			
//6. Write a loop to iterate over the nameLengths array and calculate the sum of all the elements in the array. Print the result to the console.
		 	int sumNameLenghts = 0; //this will hold the sum
		 	for (int i = 0; i < nameLengths.length; i++) {
		 		sumNameLenghts += nameLengths[i];
		 	}
		 	System.out.println("6.) The sum of all the elements in the array is:" + sumNameLenghts); 	  
	
	
	String quadruplet = multiplyString("word", 4);// 7.)I have learned that in order for us to
	System.out.println("7.)" + quadruplet);//print out the following method, I have to put in inside the main method.
						//Here I used multiply util for java to mutiply a string on how many time we want.
	 
	String firstName = "Willy";
		String lastName = "Wonka";
	System.out.println("8.)" + firstName + " " +  lastName );
	int[] numbers = new int []{10,17,14,12,3,4};//this are made random numbers I 
													//have to place the variable here or it will not recognize the variables under the method
    System.out.println("9.)Is Numbers of Array Greater than 100?" + greaterThan100(numbers));	
    
    double [] numero = new double [] {3.99,5.87,59.87,18.32};
    System.out.println("10.)The average of all the element is" + " " + averageAll(numero));
    
    double[] flip1 = {5.20,6.15,3.12,8.99,6.87};
    double[] flip2 = {18.22,6.32,1.99,6.18,4.12}; 
    System.out.println("11.)the first array is greater than the average of the elements in the second array," + " "+  (flip1.length > flip2.length)) ;
  
    boolean isHotOutside = true;
	double moneyInPocket = 20.87;
    System.out.println("12.)Will I buy a drink?" + willBuyDrink(isHotOutside, moneyInPocket));
	
    int result = Credentials();
    System.out.println("13.)The total amount of those who has Travel credential is, " + " " + result);
    
    int result2 = StandardCredentials();
	System.out.println("13.a)The total amount of those who has Standard crendential is, " + " " + result2);	
	
}//end of main method
	
//7. Write a method that takes a String, word, and an int, n, as arguments and returns the word 
	//concatenated to itself n number of times. (i.e. if I pass in “Hello” and 3, I expect the method to return “HelloHelloHello”).
	public static String multiplyString(String str, int num) {//In order to create a new method with a return I will have to 
		String result = "";										//declare the object I am using 
		for (int i = 0; i < num; i++) {
			result += str; //I used the for loop, to tell java I wanted to pass the string 4x
		}
		return result;//and I also wanted to get the result, which I got confused with the sysout,for some reason,
		} //end of method, to let java know          //so here is the return, to send a value back to the code variable result.
		// we are ending this code here 
//8. Write a method that takes two Strings, firstName and lastName, and returns a full name (the full name should be the first and the last name as a String separated by a space).
       public static String getFullName(String firstName, String lastName) {
    	  
    		
       String fullName = firstName + lastName;//Here I used the easiest possible way to create a method, straight forward
        return fullName;					//I created a variable for both first and last name and concatenate,
        										//using "space" to space it out.            	

       }

//9. Write a method that takes an array of int and returns true if the sum of all the ints in the array is greater than 100.
        public static boolean greaterThan100(int[] numbers) {
        	int sum = 0;
        	
        	for (int number : numbers) {
        		sum += number;
        	}
        	return sum > 100;
        }
        
//10. Write a method that takes an array of double and returns the average of all the elements in the array.
        public static double averageAll(double[] numero) {
            return Arrays.stream(numero).average().orElse(0.0);// here I used the stream where it has 
            				//all the value of variable numero and . average to calculate the average value of what we in variable numero.
        }


//11. Write a method that takes two arrays of double and returns true if the average of the elements in the first array is greater than the average of the elements in the second array.
        public static boolean twoArrays(Boolean[] args) {
        	double[] flip1 = {5.20,6.15,3.12,8.99,6.87};
            double[] flip2 = {18.22,6.32,1.99,6.18,4.12};
        	if(flip1 == null || flip2 == null || flip1.length == 0 || flip2.length == 0) {
        		
   	
        	}
        	
        	double sum1 = 0;
            for (double element : flip1) {
                sum1 += element;
            }
           double average1 = sum1 / flip1.length;
            
           
            double sum2 = 0;
            for (double element : flip2) {
                sum2 += element;
            }
            double average2 = sum2 / flip2.length;

            
      
        return average1 > average2;
        	

        }//end of method       	
    
//12. Write a method called willBuyDrink that takes a boolean isHotOutside, and a double moneyInPocket, and returns true if it is hot outside and if moneyInPocket is greater than 10.50.
        public static boolean willBuyDrink(Boolean isHotOutside,Double moneyInPocket) {
        	
	if (isHotOutside && moneyInPocket > 10.50) {
		return true;
		
	}else {
	return false;
	}
}//end method
     
 

//13. Create a method of your own that solves a problem. In comments, write what the method does and why you created it.
	
        // The state Governor of Arizona wanted to know how many residents have gotten the federal complaint travel ID or travel driver License,
       //versus those whom decided to keep their non federal credential. 
        //pretend that I have this Array list of credentials which is the total is unknown, so I can run the method.
        //I used. equal and for loops to make sure I go thru each index, and did it twice for Travel and standard.
 
        public static Integer Credentials() {
        String[] credentials = {"Standard","Travel","Travel","Standard","Travel","Travel","Standard","Travel","Travel","Standard","Travel","Travel","Standard","Travel","Travel"};
        	String keyword = "Travel";
        	int totalCount = 0;
        	
        	
        	 for (String word : credentials) {
        		 if(word.equals(keyword)) {
        			 totalCount++;
        			 
        }
     			
        		
        	 }
        	 return totalCount;
        }//end method		
					

		public static Integer StandardCredentials() {
			String[] StandardCredentials = {"Standard","Travel","Travel","Standard","Travel","Travel","Standard","Travel","Travel","Standard","Travel","Travel","Standard","Travel","Travel"};
        	String keyword = "Standard";
        	int totalCount = 0;
        	
        	
        	 for (String word : StandardCredentials) {
        		 if(word.equals(keyword)) {
        			 totalCount++;
        			 
        }
     			
        		
        	 }
        	 return totalCount;
        }		
					
		
						
						
						
						
						
						
						
						
						
						
						
						
						

}//end of class					