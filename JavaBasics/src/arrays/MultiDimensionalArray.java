package arrays;

public class MultiDimensionalArray {
    static void main(String[] args) {
//        int a[][]= new int[3][3];
//        a[0][0]=1;
//        a[0][1]=2;
//        a[0][2]=3;
//        a[1][0]=4;
//        a[1][1]=5;
//        a[1][2]=6;
//        a[2][0]=7;
//        a[2][1]=8;
//        a[2][2]=9;
        int num[][]={{1,2,3},{6,7,8}};
        for(int i=0;i<num.length;i++)
        {
        for(int j=0;j<num[i].length;j++) {
            System.out.print(num[i][j]);
        }
        }


    }
}
