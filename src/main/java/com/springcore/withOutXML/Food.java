package com.springcore.withOutXML;

import org.springframework.beans.factory.annotation.Value;

public class Food {

    @Value("#{5}")
    private int x;

    @Value("#{10}")
    private int y;

    private Samosa samosa;

    // constructor injection
    public Food(Samosa samosa) {
        this.samosa = samosa;
    }

    public void showFood() {
        samosa.display();
        System.out.println("x = " + x + ", y = " + y);
    }
}
