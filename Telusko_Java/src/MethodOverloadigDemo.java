class Casio
{
	public void add(int i, int j)
	{
		System.out.println(i+j);
	}
	public void add(int i, int j, int k)
	{
		System.out.println(i+j+k);
	}
}
public class MethodOverloadigDemo {
	public static void main(String[] args) {
		Casio c = new Casio();
		c.add(1, 1);
		c.add(1, 1,1);
		
	}

}
