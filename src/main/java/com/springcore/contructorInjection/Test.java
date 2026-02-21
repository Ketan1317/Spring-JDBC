package com.springcore.contructorInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
//        ApplicationContext context = new ClassPathXmlApplicationContext("ci.xml");
//        child c = (child) context.getBean("childBean");
//        System.out.println(c);
        ApplicationContext context = new ClassPathXmlApplicationContext("ci.xml");
        UnderstandingAmbiguity obj = (UnderstandingAmbiguity) context.getBean("ambiguity");
        System.out.println(obj);
    }
}
