package com.springcore.withOutXML;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Person {
    @Value("#{2 + 2}")
    int x;

    @Override
    public String toString() {
        return "Person{" +
                "x=" + x +
                '}';
    }
}
