package org.hike;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void Birthday(){
        this.age++;
    }

    public String toString(){
        return name + "(" + age + ")";
    }
}

