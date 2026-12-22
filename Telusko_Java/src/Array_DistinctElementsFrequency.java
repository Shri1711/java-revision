
public class Array_DistinctElementsFrequency {
	public static void main(String[] args) {
		int [] arr= {2,5,2,7,5,2,9,7};
		for(int i=0;i<arr.length;i++)
		{
			int count=1;
			boolean flag=false;
			
			for(int k=0;k<i;k++)
			{
				
				if(arr[i]==arr[k]) 
				{
					flag=true;
				}
			}
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
					{
					count++;
					}	
			}
			if(flag==false)
			System.out.println(arr[i]+"->"+count);
		}
			
}
		
}

