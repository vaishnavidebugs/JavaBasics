package org.pack;

public class Var {
    String name;
    String place;
    static int i=0;
    static String Country ;
    static{
        i =0;
        Country = "India";
    }
    public Var(String name, String place){
        this.name= name;
        this.place = place;
    }
    public void getAddress(){
        System.out.println(name+" "+place);
        i++;
        System.out.println(i);
    }
    public static void getCountry(){
        System.out.println(Country);
    }



    static void main(String[] args) {
        Var v = new Var("Anu","Chennai");
        Var v1 = new Var("Abi","Australia");
        v.getAddress();
        v1.getAddress();
        Var.getCountry();
        Var.Country = "Spain";
        Var.getCountry();
    }
}
