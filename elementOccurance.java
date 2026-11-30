public class containsElement {
	public static String elementOccursInArray (int number) {
		int [] array = {54,82,10,92,12,32,5};

		for (int index = 0; index<array.length; index++){
			if (array[index] == number){
			
				return "Correct the number dey array";
			}
		}
		return "The number no dey array";
	}
	public static void main (String [] args){
		System.out.println(elementOccursInArray(54));
	}
}
