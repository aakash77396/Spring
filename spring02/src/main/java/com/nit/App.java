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
        ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/application-context.xml");
        Student bean = context.getBean("student",Student.class);
        
        bean.displayStudentDetails();
    }
}
