public class getEvenPositions {
	public static void evenPositionsInArray () {
		
		int [] array = {10,20,34,56,79,96,50,31,34};
		
		for (int index = 0; index<array.length; index+=2){
				System.out.println(array[index]);
		}
	}
	public static void main (String [] args){
		evenPositionsInArray();
	}
}
