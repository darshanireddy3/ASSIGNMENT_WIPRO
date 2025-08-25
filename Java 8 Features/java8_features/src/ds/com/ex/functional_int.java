package ds.com.ex;

@FunctionalInterface
interface Greeting
{
	void greet();
	//void run();
	
}

public class functional_int {

	public static void main(String[] args) {
     
		
		Greeting g= ()->System.out.println("good Mrng");
		g.greet();
	}

}
