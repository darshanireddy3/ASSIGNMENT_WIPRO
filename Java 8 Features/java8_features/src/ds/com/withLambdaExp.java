package ds.com;

import java.util.ArrayList;

interface Greeting
{
	void greet();
}
public class withLambdaExp {

	public static void main(String[] args) {

		
		Greeting  g=()->System.out.println("Hello Good MRng");
		g.greet();
		
		ArrayList<String>	arrayList=new ArrayList<>();
		
		arrayList.add("ds");
		arrayList.add("ds1");
		arrayList.add("ds2");
		
		for(String n:arrayList)
		{
			System.out.println(n);
		}
		
		
	
		arrayList.forEach(n->System.out.println(n));
		
	}

}
