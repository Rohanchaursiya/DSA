import java.util.Scanner;
public class Directed_Graph_Adjacency_Matrix {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int V=sc.nextInt();
        int[][] adjMat=new int[V][V];
        int vertices,edge;
        for(int i=0;i<V;i++){
            vertices=sc.nextInt();
            edge=sc.nextInt();
            adjMat[vertices][edge]=1;
        }

        for(int[] row : adjMat){
            for(int val : row){
                System.out.print(val+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
