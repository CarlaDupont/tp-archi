package org.example.solid.l.refactor;

public class Sparrow implements Bird, Flyer {

    @Override
    public void fly() {
        System.out.println("Sparrow is flying");
    }

    @Override
    public void eat() {
        System.out.println("Sparrow is eating seeds");
    }
}