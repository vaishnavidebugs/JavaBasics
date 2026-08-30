package Interface;

public class IndianRules implements India,Singapore{
    public static void main(String[] args) {
        India i = new IndianRules();
        Singapore s = new IndianRules();
        IndianRules ind = new IndianRules();
        i.centralRule();
        i.stateRule();
        i.countryRule();
        s.corpRule();
        ind.rules();
    }

    @Override
    public void stateRule() {
        System.out.println("State Rule");

    }

    @Override
    public void countryRule() {
        System.out.println("Country Rule");

    }

    @Override
    public void centralRule() {
        System.out.println("Central Rule");

    }

    @Override
    public void corpRule() {
        System.out.println("Corp Rule");
    }
    public void rules(){
        System.out.println("Rules");
    }
}
