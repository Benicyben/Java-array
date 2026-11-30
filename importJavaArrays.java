import java.util.Arrays;
public class isPalindrome {
	public static boolean isPalindrome(String number){
		char [] array = new char [number.length()];
		boolean isTrue = false;
		for (int counter = 0; counter<array.length; counter++){
			array[counter] = number.charAt(counter);
		}
		char [] reverseArray = new char[array.length];
		int counter = 0;
		for (int indexOfArray = array.length-1; indexOfArray >= 0; indexOfArray--){
				reverseArray[counter] = array[indexOfArray];
				counter++;
		}
		
		if (Arrays.equals(array, reverseArray)){
			isTrue = true;
		}
		System.out.println(Arrays.toString(array));
		System.out.println(Arrays.toString(reverseArray));
		return isTrue;
	}
	
	public static void main (String [] args){
		System.out.println(isPalindrome("Information"));
	
	}
}
