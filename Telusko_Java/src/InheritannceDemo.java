class Calcu //super
{
	int add(int a, int b)
	{
		return a+b;
	}
}
class AdvCalc extends Calcu //child1
{
	int subtract(int a, int b)
	{
		return a-b;
	}
}
class VeryAdvCalc extends AdvCalc
{
	
	static double division(int a, int b)
	{
		return a/b;
	}
}


public class InheritannceDemo 
{
	
	public static void main(String[] args) 
	{
		VeryAdvCalc c1= new VeryAdvCalc();
		System.out.println(c1.add(10,10));
		System.out.println(c1.subtract(10, 10));
		System.out.println(VeryAdvCalc.division(10,2));
	}
}
