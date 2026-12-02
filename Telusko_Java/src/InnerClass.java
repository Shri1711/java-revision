class Outer
{
	public void show()
	{
		System.out.println("In show");
	}
	static class Inner //Outer$Inner.class
	{
		public void display()
		{
			System.out.println("In display");
		}
	}
}
public class InnerClass {
	public static void main(String[] args) {
		
		Outer obj= new Outer();
		obj.show();
		
		//Outer.Inner obj1= obj.new Inner();  ///when no static
		Outer.Inner obj1= new Outer.Inner();//when static inner class
		obj1.display();
		}

}
