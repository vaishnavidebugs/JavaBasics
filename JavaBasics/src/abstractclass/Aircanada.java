package abstractclass;

public class Aircanada extends Aircraft{
    @Override
    public void color() {
        System.out.println("Color is Red..");
    }

    static void main(String[] args) {
        Aircanada a = new Aircanada();
        a.safetyRules();
        a.color();
    }
}
