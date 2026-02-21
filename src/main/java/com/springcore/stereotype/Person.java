package com.springcore.stereotype;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.List;
// Stereotype annotations are used to mark classes as Spring-managed components and
// define their role in the application architecture.
@Component
@Scope("prototype") // Makes the By default singleton(only one object) scope to prototype(everytime new object)
public class Person {

    @Value("Ketan")
    private String name;

    @Value("20")
    private int age;

    @Value("#{numbers}") // spEl
    private List<String> phones;

    @Value("#{T(java.util.Math).sqrt(25)}")
    private int root;
    @Value("#{T(java.util.Math).E}")
    private double e;
    @Value("#{8 > 2}")
    private boolean isActive;

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", phones=" + phones +
                ", root=" + root +
                ", e=" + e +
                '}';
    }


}
