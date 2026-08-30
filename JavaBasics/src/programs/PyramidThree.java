package programs;

public class PyramidThree {
    static void main(String[] args) {
        int num=3;
        for(int i=0;i<=3;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(num);
                System.out.print("\t");
                num = num+3;

            }
            System.out.println("");
        }
    }
}
