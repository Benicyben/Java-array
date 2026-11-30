import java.util.Arrays;
public class functionReverseArray{
public static int [] reverseArray(int[]array){
    int []reverseArray = new int [array.length];
    
		int arrayReversed = 0;
		for(int indexOfArray = array.length-1; indexOfArray >= 0; indexOfArray--){
		  reverseArray[arrayReversed] = array[indexOfArray];
				arrayReversed++;
		}
		return reverseArray;

  }
public static void main(String [] args){
int[]array = {1,2,3,4,5,6,7,8,9};
    int [] result = reverseArray(array);
System.out.println(Arrays.toString(result));


  }
}


