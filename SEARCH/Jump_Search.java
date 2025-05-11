import java.util.*;
public class Jump_Search {
    public static int JumpSearch(int a[],int key){
        int n=a.length;
        int step=(int)Math.floor(Math.sqrt(n));
        int prev=0;
        while(a[Math.min(step,n)-1]<key){
            prev=step;
            step+=(int)Math.floor(Math.sqrt(n));
            if(prev>=n){
                return -1;
            }
        }
        while(a[prev]<key){
            prev++;
            if(prev==Math.min(step,n)){
                return -1;
            }
        }
        if(a[prev]==key){
            return prev;
        }
        return -1;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int key=sc.nextInt();
        int idx=JumpSearch(a,key);
        if(idx==-1){
            System.out.println("Key not found");
        }else{
            System.out.println("Key found at index "+idx);
        }
        sc.close();
    }
}
