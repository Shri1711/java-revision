
public class Array_SearchNumber {
	public static void main(String[] args) {
		int[] numbers= {12,7,19,3,15,30,29,14,67,};
		int sNo=5;
		boolean flag=false;
		for(int i=0;i<numbers.length;i++)
		{
			if(sNo==numbers[i])
			{
				flag=true;
				break;
			}
		}
		if(flag==true)
			System.out.println("Number Found");
		else
			System.out.println("Not Found");

	}

}
