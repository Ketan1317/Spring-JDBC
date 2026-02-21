package com.springcore;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello and welcome!");
        //“Spring, read this configuration file, create all beans, and manage them.”
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        Student std1 = (Student) context.getBean("Student1");
        Student std2 = (Student) context.getBean("Student2");
        Student std3 = (Student) context.getBean("Student3");


        System.out.println(std1);
        System.out.println(std2);
        System.out.println(std3);

    }
}