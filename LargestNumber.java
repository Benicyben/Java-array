
public class largestNumber{
public static String largest(int[]numbers){

		int largest = 0;
		for(int index = 0; index < numbers.length; index++){
			if(numbers[index] > largest)
				largest = numbers[index];
		}
		return "The Largest number= " + largest;

  }
public static void main(String...args){
int[]array = {1,2,3,4,5,6,7,8,9};
System.out.println(largest(array));


  }
}

