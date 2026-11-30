no 4
	public class printOddPositions {
	public static void oddElementInArray () {
		
		int [] array = {5,98,12,6,7,3,34};
		
		for (int index = 1; index<array.length; index+=2){
				System.out.println(array[index]);
		}
	}
	
	public static void main (String [] args){
		oddElementInArray();
	
	
	}
}
