package dataTypes;

public class NewClass {
    public void test(){
        System.out.println("First Class");

    }
    static void main(String[] args) {
        NewClass n = new NewClass();
        SecClass sc = new SecClass();
        sc.setData();
        n.test();

    }
}
