package ds.com;

interface addnumber2
{
	static int add(int a,int b)
	{
		return a+b;
	}
	int add1(int x,int y);
	
}

public class ststic_method {

	public static void main(String[] args) {
		addnumber2.add(1, 7);
		
		addnumber2 a=(x,y)->x+y;
		System.out.println(a.add1(3, 7));

	}

}
