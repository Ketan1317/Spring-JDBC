//package com.springcore.lifecycle;
//
//import org.springframework.context.support.AbstractApplicationContext;
//import org.springframework.context.support.ClassPathXmlApplicationContext;
//
//public class Test {
//    public static void main(String[] args) {
//        // Only AbstractApplicationContext supports:registerShutdownHook();
//        // Without this : destroy() will NOT be called
//        // This is with help of XML
//        AbstractApplicationContext context = new ClassPathXmlApplicationContext("lifecycle.xml");
//        withHelpOfXML obj = (withHelpOfXML) context.getBean("helpOfXML");
//        System.out.println(obj);
//        context.registerShutdownHook(); // for destroying objcts
//
////        +++++++++++++++++++++++++++++++++++++
//        // This is with help of Interfaces
//        withHelpOfInterfaces obj1 = (withHelpOfInterfaces) context.getBean("interfaces");
//        System.out.println(obj1);
//
//        // This is with help of Annotations
//        withHelpOfANNOTATIONS obj2 = (withHelpOfANNOTATIONS) context.getBean("annotations");
//        System.out.println(obj2);
//
//
//
//    }
//}
