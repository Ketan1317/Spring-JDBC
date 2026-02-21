package com.springcore.ref;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("ref.xml");
        A a = (A)context.getBean("refA");
        B b = (B)context.getBean("refB");
        System.out.println(a);
        System.out.println(b);
    }
}
