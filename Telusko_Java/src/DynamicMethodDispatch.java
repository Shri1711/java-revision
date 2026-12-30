class X1
{
	void show()
	{
		System.out.println("X1");
	}
}
class Y1 extends X1
{
	void show()
	{
		System.out.println("Y1");
	}
}
class Z1 extends X1
{
	void show()
	{
		System.out.println("Z1");
	}
}
public class DynamicMethodDispatch {
	public static void main(String[] args) 
	{
		X1 obj=new Y1(); //Runtime Polymorphism
		obj.show();
		
		obj=new Z1();
		obj.show(); //dynamic method dispatch
	}

}
