package org.pack;

public class Excep {
    static void main(String[] args) {
        try{
            int a=0;
            int c = a/0;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception");
        }
        catch (Exception e) {
            System.out.println("Exception");
        }
        finally {
            System.out.println("Delete cookies");
        }
    }
}
