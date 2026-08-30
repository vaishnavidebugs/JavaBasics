package InheritanceClass;

public class ChildClass extends ParentClass {
    public void addition(){
        System.out.println(num);
    }
    static void main(String[] args) {
        ChildClass c = new ChildClass();
        c.addition();
    }
}
