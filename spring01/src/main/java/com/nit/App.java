package com.nit;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Main executed!!\n" );
        
        ApplicationContext context = new ClassPathXmlApplicationContext("application-context.xml");
        Student s1 = context.getBean("student",Student.class);
        System.out.println(s1);
    }
}
