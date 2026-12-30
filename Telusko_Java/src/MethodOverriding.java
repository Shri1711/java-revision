class  AAA
{
	public void show(String in1)
	{
		System.out.println("in AAA show  "+in1);
	}
}
class BBB  extends AAA
{
	@Override
	public void show(String in)
	{
		super.show("HI");
		System.out.println("in BBB show "+in);
	}
}
class CCC  extends AAA
{
	@Override
	public void show(String in)
	{
		super.show("HI");
		System.out.println("in BBB show "+in);
	}
}

public class MethodOverriding 
{
	public static void main(String[] args) 
	{
		AAA obj = new BBB();
		obj.show("HI1");
	}

}
