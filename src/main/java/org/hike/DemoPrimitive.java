package org.hike;
import org.hike.*;
public class DemoPrimitive{

    public static void main(String[] args){
        int a = 10;
        int b = a;
        b = 20;
        System.out.println("a = " + a + ", b = " + b); // a still 10

        Person p1 = new Person("Armaan", 25);
        Person p2 = p1;
        p2.Birthday();
        System.out.println("p1 = " + p1); // age increased to 26

        p2 = new Person("New", 1);
        System.out.println("p1 after reassign p2 = " + p1 +" . "+ p2);

    }

    
}
