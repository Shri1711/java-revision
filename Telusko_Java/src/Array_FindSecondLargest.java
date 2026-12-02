
public class Array_FindSecondLargest {
	public static void main(String[] args) {
		int[] numbers= {121,7,19,3,15,17,2100,30,29,14,67,700};
		int larggest=Integer.MIN_VALUE;
		int secondLargest=Integer.MIN_VALUE;
		for(int i=0;i<numbers.length;i++)
		{
			if(numbers[i]>larggest)
			{
				larggest=numbers[i];
				
			}
		}
		for(int i=0;i<numbers.length;i++)
		{
			if(numbers[i]>secondLargest && numbers[i]<larggest)
			{
				secondLargest=numbers[i];
			}
		}
		System.out.println(secondLargest);
		

	}

}
