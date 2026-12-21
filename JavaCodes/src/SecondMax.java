import java.util.ArrayList;
import java.util.List;

public class SecondMax {
	static int  max = Integer.MIN_VALUE;
	static int secondMax = Integer.MIN_VALUE;
	
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		
		list.add(20);
		list.add(40);
		list.add(60);
		list.add(10);
		
		
		
		list.forEach((e)->{
			if(e>max) {
				secondMax = max;
				max = e;	
			}
		});
		
		System.out.println("Max: "+ max);
		System.out.println("SecondMax: "+ secondMax);
	}
}
