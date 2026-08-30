package org.string;

public class BufferBuilder {
    static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "Hello";
        StringBuffer s3 = new StringBuffer("Hello");
        StringBuffer s4 = new StringBuffer("Hello");
        System.out.println(s1.equals(s2));
        System.out.println(s1==s2);
        System.out.println(s3==s4);

    }
}
