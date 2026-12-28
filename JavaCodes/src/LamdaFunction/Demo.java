package LamdaFunction;

import java.util.function.Predicate;

public class Demo {
	public static void main(String[] args) {
//		MathFn obj = (a,b)-> a+b;
//		System.out.println(obj.add(10,20));
		
		int [] a = {2,4,5,6,7};
		
		Predicate<Integer> p = (e)->
		{
			int count =0;
			for(int i=1;i<=e;i++)
			{
				if(e%i==0) count++;
			}
			return count ==2;
		};
		
		for(int e : a)
		{
			if(p.test(e)) System.out.println(e);
		}
	}
}

interface MathFn
{
	int add(int a,int b);
}