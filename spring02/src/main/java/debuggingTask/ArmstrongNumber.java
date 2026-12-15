package debuggingTask;

public class ArmstrongNumber {

	public void checkArmstrong(int n) {
		
		int temp = n;
		int count =0;
		
		while(n!=0)
		{
			count++;
			n = n/10;
		}
		n = temp;
		
		int sum =0;
		while(n!=0)
		{
			int r= n%10;
			int p =1;
			for(int i=1;i<=count;i++)
			{
				p *=r;
			}
			sum +=p;
			n = n/10;
		}
		n = temp;
		
		if(sum == n)
		{
			System.out.println(n + " is an Armstrong Number");
		}else {
			System.out.println(n + " is not an Armstrong Number");
		}
		
	}
}
