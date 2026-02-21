package com.springcore.withOutXML;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
    public static void main(String[] args) {
//        ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
//        Person p = (Person) context.getBean(Person.class);
//        System.out.println(p);

        ApplicationContext con = new AnnotationConfigApplicationContext(Config.class);
        Food obj = con.getBean("getFood", Food.class);
        obj.showFood();


    }
}
