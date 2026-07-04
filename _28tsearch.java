import java.io.*;
import java.util.*;
class search extends Thread{
    int[] a;
    int f,l,e;
    public search(int a[],int f,int l,int e){
        this.a=a;
        this.f=f;
        this.l=l;
        this.e=e;
    }
    public synchronized void run(){
        for(int i=f;i<l;i++){
            if(a[i]==e)
                System.out.print((i+1)+" ");
        }
    }
}
class _28tsearch{
    public static void main(String args[]){
        int a[],n,e;
        Scanner s=new Scanner(System.in);
        System.out.print("Enter value of n : ");
        n=s.nextInt();
        a=new int[n];
        System.out.println("Enter values : ");
        for(int i=0;i<n;i++){
            a[i]=s.nextInt();
        }
        System.out.print("Enter value to search : ");
        e=s.nextInt();
        int f,l,m=n/5;
        System.err.print(e+" found at positions : ");
        for(int i=0;i<5;i++){
            f=i*m;
            l=(i==4)?n:f+m;
            search se=new search(a,f,l,e);
            se.start();
        }
    }
}