package dataTypes;

public class NonPrimitiveDataType {
    public static void main(String[] args) {
        String Str = "Automation";
        char rpt;
        System.out.println(Str.length());
        for(int i = getLength(Str); i<=Str.length(); i--)
        {
        char c = Str.charAt(i);

            System.out.println(c);
        }


    }

    private static int getLength(String Str) {
        return Str.length();
    }
}

// Character iteration
//word iteration