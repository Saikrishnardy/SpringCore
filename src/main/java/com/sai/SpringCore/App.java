package com.sai.SpringCore;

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
        System.out.println( "Hello World!" );
        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring.xml");
        Alien alien = context.getBean("alien", Alien.class);
        alien.age=23;
        Alien alien2=context.getBean("alien",Alien.class);
        alien.run();
        alien2.run();
    }
}
