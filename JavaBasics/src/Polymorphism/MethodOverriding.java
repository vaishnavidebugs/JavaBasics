package Polymorphism;

public class MethodOverriding extends ChildClass{
    public void add(){
        System.out.println("Add changed in child class");
    }

    static void main(String[] args) {
        MethodOverriding mm = new MethodOverriding();
        mm.add();
    }
}
