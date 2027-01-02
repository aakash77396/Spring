package com.nit.lambda;



public class Main1
{
    public static void main(String[] args) 
    {
    	Calculator cal = (a,b)-> a+b;
    	System.out.println("Sum = " + cal.sum(10, 20));
    }
}
interface Calculator{
	int sum(int a,int b);
}