package com.springcore.contructorInjection;

public class child {
    private int id;
    private String name;
    private Certi certi;

    @Override
    public String toString() {
        return "child{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", certi=" + certi +
                '}';
    }

    public child(String name, int id, Certi certi) {
        this.name = name;
        this.id = id;
        this.certi = certi;
    }


}
