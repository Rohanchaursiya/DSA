import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class Undirected_Graph_Adjacency_List {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int V=sc.nextInt();
        List<List<Integer>> adjList=new ArrayList<>();
        int vertices,edge;
        for(int i=0;i<V;i++){
            adjList.add(new ArrayList<>());
        }
        for(int i=0;i<V;i++){
            vertices=sc.nextInt();
            edge=sc.nextInt();
            adjList.get(vertices).add(edge);
            adjList.get(edge).add(vertices);
        }
        System.out.println(adjList);
        sc.close();
    }
    
}
