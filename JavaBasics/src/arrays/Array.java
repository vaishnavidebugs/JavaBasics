package arrays;

public class Array {
    static void main(String[] args) {
        int a[][]={{2,4,5},{-3,4,7},{1,2,9}};
        int min = a[0][0];
        for(int i=0;i<a.length;i++)
        {
            for(int j=0;j<a[i].length;j++)
            {
               if(a[i][j]<min)
               {
                   min = a[i][j];
               }
            }
        }
        System.out.println(min +" is the smallest value from the matrix");
    }
}
