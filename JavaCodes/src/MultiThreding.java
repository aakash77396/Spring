
public class MultiThreding {
	public static void main(String[] args) throws InterruptedException {
		Count c1 = new Count();
		
		Thread t1 = new Thread(new Runnable() {
			
			
			public void run() {
				for(int i=0;i<2000;i++) 
				{
					c1.count();
				}
				
			}
		});
		
		Thread t2 = new Thread(new Runnable() {
			
			
			public void run() {
				for(int i=0;i<2000;i++) 
				{
					c1.count();
				}
				
			}
		});
		
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println(c1.x);
		
	}
}

class Count{
	
	public static int x;
	public synchronized void count()
	{
		 x++;
	}
	
}