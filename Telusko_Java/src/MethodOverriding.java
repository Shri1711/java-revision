class  AAA
{
	public void show()
	{
		System.out.println("in AAA show");
	}
}
class BBB  extends AAA
{
	@Override
	public void show()
	{
		super.show();
		System.out.println("in BBB show");
	}
}
public class MethodOverriding 
{
	public static void main(String[] args) 
	{
		AAA obj = new BBB();
		obj.show();
	}

}
