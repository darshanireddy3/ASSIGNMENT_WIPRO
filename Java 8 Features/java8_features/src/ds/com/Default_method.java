package ds.com;

interface greeting
{
	void greet();
	
	default void takeBreak()
	{
		System.out.println("tmrw is holiday");
	}
}

public class Default_method {

	public static void main(String[] args) {


	}

}
