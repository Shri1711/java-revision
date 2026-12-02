class Calc1
{
	int num1,num2,resullt;
	public void perform()
	{
		resullt=num1+num2;
	}
	
}
public class ObjectAndClass_Calc {
	public static void main(String[] args) 
	{
		Calc1 obj; //reference
		obj = new Calc1(); //constructor
		obj.num1=3;
		obj.num2=5;
		obj.perform();
		
		System.out.println(obj.resullt);
		
		
	}

}
