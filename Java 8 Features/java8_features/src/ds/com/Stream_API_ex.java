package ds.com;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Stream_API_ex {

	public static void main(String[] args) {

		List<Integer> nums = Arrays.asList(4, 5, 6, 1, 2, 3, 5, 7, 0, 7, 15);

		
		Optional<String> name=Optional.of("ds");
		name.ifPresent(n->System.out.println("hello"+n));
		
		
		
		
		
		nums.parallelStream().forEach(n -> {
			System.out.println(n + "---" + Thread.currentThread().getName());
		});
	

		int finalResult = nums.stream().distinct().filter(n -> n % 2 == 1).sorted().map(n -> n * 4).reduce(0,
				(x, y) -> x + y);
		System.out.println(finalResult);

		
	}

}
