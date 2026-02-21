package com.springcore.contructorInjection;

public class Certi {
    private String title;

    public Certi(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Certi{" +
                "title='" + title + '\'' +
                '}';
    }
}
