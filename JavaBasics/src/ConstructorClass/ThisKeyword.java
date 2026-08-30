package ConstructorClass;

public class ThisKeyword {
    int h = 78;
    public void add(){
        int h = 77;
        System.out.println(this.h);
    }

    static void main(String[] args) {
        ThisKeyword tk = new ThisKeyword();
        tk.add();
    }
}
