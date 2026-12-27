class A
{
	public A()
	{
		super();
		System.out.println("in A");
	}
	public A(int i)
	{
		System.out.println("in A int");
	}
}
class B extends A
{
	public B()
	{
		super();//The first line in constructor must be this/super even if u dont mention it super is always there
		System.out.println("in B");
	}
	public B(int i)
	{
		super(5); // it will call its super class's parameterized constructor 
		System.out.println("in B int");
	}

}
public class SuperDemo 
{
	public static void main(String[] args) {
		A obj = new A();
		B obj1 = new B();
	}

}
 