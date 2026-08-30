package org.string;

public class Test {
    static void main(String[] args) {
        StringBuffer stringBuffer = new StringBuffer("Hello");
        stringBuffer.append("World");
        System.out.println(stringBuffer);
        stringBuffer.insert(3,"Type");
        System.out.println(stringBuffer);
        stringBuffer.replace(3,4,"UU");
        System.out.println(stringBuffer);
        stringBuffer.delete(2,3);
        System.out.println(stringBuffer);
        stringBuffer.reverse();
        System.out.println(stringBuffer);
    }
}
