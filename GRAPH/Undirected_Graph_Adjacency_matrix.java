import java.util.Scanner;
public class Undirected_Graph_Adjacency_matrix {
    public static void main(String Args[]){
        Scanner sc=new Scanner(System.in);
        //V is Number of Vertices
        int V=sc.nextInt();
        //adjMat is adjacency matrix of VxV;
        int adjMat[][]=new int[V][V];
        int vertices,edge;
        for(int i=0;i<V;i++){
            vertices=sc.nextInt();
            edge=sc.nextInt();
            adjMat[vertices][edge]=1;
            adjMat[edge][vertices]=1;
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
