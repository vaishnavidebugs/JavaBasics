package ConstructorClass;

public class Constructors extends Helpers{
    public Constructors(){
        super();
        System.out.println("Child class");
    }

    static void main(String[] args) {
        Constructors c = new Constructors();
    }
}
