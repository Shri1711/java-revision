//Constructor and this
public class ConstructorAndThis {
	public static void main(String[] args) {
		Calc obj = new Calc(7,14); // Constructor (Even if we dont mention it by default Java will  give it as it allocates memory)
	System.out.println(obj.d);
	}
	

}


class Calc
{
	int a=10;
	int b=11,c=12,d=13;
	public Calc()
	{
		a=5; b=5; c=10;
		d = a+b+c;
	}
	public Calc(int a, int b)
	{
//		this.a =a;
//		this.b=b;
		System.out.println(this.a+" "+this.b);
		d = a+b;
		System.out.println(a +" " +b);
	}

	
}