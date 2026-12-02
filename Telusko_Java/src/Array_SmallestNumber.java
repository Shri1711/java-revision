
public class Array_SmallestNumber {

public static void main(String[] args) {
		int[] numbers= {10,12,7,19,3,15,21,30,29,14,67,7,1};
		int smallest=Integer.MAX_VALUE;
		for(int i=0;i<numbers.length;i++)
		{
			if(numbers[i]<smallest)
			{
				smallest=numbers[i];
			}
		}
		System.out.println(smallest);	
	}


}
