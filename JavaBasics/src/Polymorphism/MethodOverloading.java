package Polymorphism;

public class MethodOverloading {
    public void getData(int i){
        System.out.println(i);
    }
    public void getData(String i){
        System.out.println(i);
    }
    public void getData(int a, String i){
        System.out.println(a);
        System.out.println(i);
    }

    static void main(String[] args) {
        MethodOverloading m = new MethodOverloading();
        m.getData("Hello");
        m.getData(10);
        m.getData(10,"Hiii");
    }
}
