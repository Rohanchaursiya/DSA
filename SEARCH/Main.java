import java.util.*;
public class Main {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int ans[]=new int[n];
        Arrays.fill(ans,-1);
        for(int i=0;i<n;i++){
            int index=a[i]%3;
            if(ans[index]==-1){
                ans[index]=a[i];
            }else{
                while(ans[index]!=-1){
                    index++;
                }
                ans[index]=a[i];
            }
        }
        for(int i=0;i<n;i++){
            System.out.println(ans[i]+" ");
        }
    }
}
