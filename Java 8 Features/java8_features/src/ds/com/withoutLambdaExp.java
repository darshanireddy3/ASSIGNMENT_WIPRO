package ds.com;

interface greetings
{
	void greet();
	
	default void takeBreak()
	{
		System.out.println("you can take Break!");
	}

}	

class sayHello  implements greetings
{

	@Override
	public void greet() {
		System.out.println("good Mrng");
		
	}
	
}
public class withoutLambdaExp {

	public static void main(String[] args) {

		sayHello s1=new sayHello();
		s1.greet();
		
	}

}

