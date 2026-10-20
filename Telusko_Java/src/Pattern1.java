/*
****
****
****
****
 */
public class Pattern1 {
	public static void main(String[] args) {
//		A
//		AB
//		ABC
//		ABCD
//		for(int i=1;i<=6;i++)
//		{
//			char c ='A';
//			
//			for(int j=1;j<=i;j++)
//			{
//				System.out.print(c +" ");
//				c++;
//			}
//			System.out.println();
//		
//		}
		
//		$$$$$$
//		$    $
//		$    $
//		$    $
//		$    $
//		$$$$$$
		
		for(int i=1;i<=6;i++)
			{
				for(int j=1;j<=6;j++)
				{
					if(i==1 || i == 6 || j == 1 || j== 6) 
					{
					System.out.print("$");
					}
					else
					{
					System.out.print(" ");
					}
				}
				System.out.println();
			}
	}

}
