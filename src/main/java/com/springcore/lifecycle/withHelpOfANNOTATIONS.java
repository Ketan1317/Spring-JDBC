//package com.springcore.lifecycle;
//
//import javax.annotation.PostConstruct;
//import javax.annotation.PreDestroy;
//
//public class withHelpOfANNOTATIONS {
//    int x;
//
//    public int getX() {
//        return x;
//    }
//
//    public void setX(int x) {
//        this.x = x;
//    }
//
//    @Override
//    public String toString() {
//        return "withHelpOfANNOTATIONS{" +
//                "x=" + x +
//                '}';
//    }
//
//    @PostConstruct
//    public void start(){
//        System.out.println("Starting the Object");
//    }
//
//    @PreDestroy
//    public void end(){
//        System.out.println("Ending the Object");
//    }
//}
