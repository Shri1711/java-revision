
public class Array_CountEvenOdd {
	public static void main(String[] args) {
		int[] numbers= {1,7,19,3,15,17,21,30,29,14,670,700};
		int evenCount=0,oddCount=0;
		
		for(int i=0;i<numbers.length;i++)
		{
			if(numbers[i]%2 == 0)
			{
				evenCount+=1;
			}
			else
			{
				oddCount+=1;
			}
		}
		System.out.println("Even Count: "+ evenCount +" Odd Count: "+ oddCount);

	}

}
