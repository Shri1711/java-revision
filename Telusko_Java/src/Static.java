class Emp
{
	int eid;
	int salary;
	static String ceo;//sinngle copy will be created and  will be shared amongst all objects
	public void show() {
		System.out.println(eid+" "+salary+" "+ ceo);
	}
	public Emp() // executes when u create object
	{
		eid=3;
		salary=175000;
		System.out.println("In Constructor");
	}
	static //executes only once when class is  loaded and will be executed first
	{
		System.out.println("In static block");
	}
	
}
public class Static {
	int i=0;
	public static void main(String[] args) {
	//	System.out.println(i);// cant access non static field in static method
		Emp navin = new Emp();
		Emp rahul = new Emp();
		navin.eid=1;
		rahul.eid=2;
		navin.salary=150000;
		rahul.salary=200000;
		navin.ceo="Shri";
		rahul.ceo="Shri";
		navin.show();
		rahul.show();
		
	}

}
