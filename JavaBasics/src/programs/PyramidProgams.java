package programs;

public class PyramidProgams {
    static void main(String[] args) {
        int num = 1;
        for(int i=0;i<4;i++)
        {
            for(int j=0;j<4-i;j++) {
                System.out.print(num);
                System.out.print('\t');
                num++;
            }
            System.out.println("");
        }


    }
}
