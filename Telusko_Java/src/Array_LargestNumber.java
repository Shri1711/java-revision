
public class Array_LargestNumber {
	public static void main(String[] args) {
		int[] numbers= {121,7,19,3,15,17,2100,30,29,14,67,700};
		int largest=Integer.MIN_VALUE;
		for(int i=0;i<numbers.length;i++)
		{
			if(numbers[i]>largest)
			{
				largest=numbers[i];
			}
			
		}
		System.out.println(largest);	
	}

}
