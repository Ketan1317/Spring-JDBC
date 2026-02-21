package com.springcore.contructorInjection;


public class UnderstandingAmbiguity {
    // Multiple constructors leads to ambiguity because of which spring can't decide which one to call,
    // as beans take string parameters by default so spring also biases for string constructors, otherwise it words on basis of the order of the constructors
    // we can resolve this issue using "type"


    int x;
    int y;

    public UnderstandingAmbiguity(int x,int y){
        this.x = x;
        this.y = y;
        System.out.println("x : "+ x);
        System.out.println("y : "+y);
        System.out.println("Constructor called (int,int)");
    }
    public UnderstandingAmbiguity(double x,double y){
        this.x = (int)x;
        this.y = (int) y;
        System.out.println("Constructor called (double,double)");
    }
    public UnderstandingAmbiguity(String x,String y){
        this.x = Integer.parseInt(x);
        this.y = Integer.parseInt(y);
        System.out.println("Constructor called (String,String)");
    }

    @Override
    public String toString() {
        return "UnderstandingAmbiguity{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
