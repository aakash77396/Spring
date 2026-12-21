package generic;

import java.util.Scanner;

public class demo01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Array Size : ");
		int n= sc.nextInt();
		DataStore<Student> store = new DataStore(new Student[n]);
		
		for(int i=0;i<n;i++)
		{
			System.out.println("Enter id and name of Student");
			int id = sc.nextInt();
			sc.nextLine();
			String name = sc.nextLine();
			store.add(i, new Student(id,name));
		}
		
		System.out.println("Enter number of students to replace: ");
		int m = sc.nextInt();
		for(int i=0;i<=m-1;i++)
		{
			System.out.println("Enter id,name,index of Student");
			int id = sc.nextInt();
			sc.nextLine();
			String name = sc.nextLine();
			int index = sc.nextInt();
			store.add(index, new Student(id, name));
		}
		
		System.out.println("Enter index to display student : ");
		int index = sc.nextInt();
		System.out.println(store.get(index));
		System.out.println();
		System.out.println("Student details: ");
		store.display();
		

		
	}
}

record Student(int id, String name) {};

class DataStore<T>
{
	public T[] arr;
	public DataStore(T[] arr) 
	{
		this.arr =arr;
	}
	
	public void add(int index, T e)
	{
		if(index>=arr.length)
		{
			System.out.println("Array index out of bounds..!!");
		}else arr[index] = e;
	}
	
	public T get(int index)
	{
		if(index>=arr.length)
		{
			System.out.println("Array index out of bounds..!!");
			return null;
		}else return arr[index];
		
	}
	
	public void display() 
	{
		for(T e: arr)
		{
			System.out.println(e);
		}
	}
}