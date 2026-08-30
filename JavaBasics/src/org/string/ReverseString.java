package org.string;

public class ReverseString {
    static void main(String[] args) {
        String s = "madam";
        String a = "";
        for (int i = s.length() - 1; i > 0; i--) {
            a = a + s.charAt(i);
        }
    }
    }

