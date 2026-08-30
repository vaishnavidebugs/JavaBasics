package ConstructorClass;

public class Class2 extends Class1{

    public void addition(String num) {
        super.add(num);
        System.out.println(super.num);
        System.out.println(num);
    }

    static void main(String[] args) {
        Class2 c = new Class2();
        c.addition("Testers");
    }
}
