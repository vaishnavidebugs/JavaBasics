package org.pack;

import dataTypes.SecClass;

public class Test {
    public void method1(){
        for (int i = 0; i <= 10; i=i+2) {
        if(i==8){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
        }
    }
    static void main(String[] args) {
       Test t = new Test();
       t.method1();
    }}
