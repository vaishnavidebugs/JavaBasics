package programs;

public class AscendingPyramid {
    static void main(String[] args) {
        int num=1;
        for(int i=0;i<=4;i++)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print(num);
                System.out.print('\t');
                num++;
            }
            System.out.println();
        }
    }
}
