package com.nit;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("application-context.xml");
        Student student =context.getBean("student", Student.class);
        
        System.out.println("Total Marks = " + student.findTotal());
        System.out.println("Average = " + student.findAverage());
        System.out.println("Grade = " + student.findGrade());
        student.printDetail();
        
    }
}
