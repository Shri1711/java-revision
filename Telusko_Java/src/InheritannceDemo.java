class Calcu
{
	int add(int a, int b)
	{
		return a+b;
	}
}
class AdvCalc extends Calcu
{
	double modulus(int a, int b)
	{
		return a%b;
	}
}


public class InheritannceDemo 
{
	public static void main(String[] args) 
	{
		AdvCalc c1= new AdvCalc();
		System.out.println(c1.add(10,10));
		System.out.println(c1.modulus(10, 10));
	}
}
