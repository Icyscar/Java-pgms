/* 
Q4: Implement searching and sorting elements in an Array
 */
import java.io.*;
import java.util.*;
class Adisp{
	Scanner s=new Scanner(System.in);
	public int[] read(int n){
		int i;
		int a[]=new int[n];
		System.out.print("Enter Elements : ");
		for(i=0;i<n;i++){
			a[i]=s.nextInt();
		}
		return a;
	}
	public void disp(int a[],int n){
		int i;
		for(i=0;i<n;i++){
			System.out.print(a[i]+" ");
		}
		System.out.println();
	}
	public int search(int a[],int n,int e){
		int i;
		for(i=0;i<n;i++){
			if(e==a[i]){
				return i;
			}
		}
		return -1;
	}
	public void sort(int a[],int n)
	{
		int i,j,temp;
		for(i=0;i<n;i++){
			for(j=i+1;j<n;j++){
				if(a[i]>a[j]){
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
	}
}
class _04arrf{
	public static void main(String args[]){
		Scanner s=new Scanner(System.in);
		int a,n,i;
		Adisp obj=new Adisp();
		System.out.print("Enter the size : ");
		n=s.nextInt();
		int[] arr=new int[n];
		arr=obj.read(n);
		System.out.print("Elements are : ");		
		obj.disp(arr,n);
		obj.sort(arr, n);
		System.err.println("After sorting : ");
		obj.disp(arr, n);
		System.out.print("Enter the element to seacrh : ");
		a=s.nextInt();
		i=obj.search(arr,n,a);
		if(i<0)
			System.out.print("Element not found.");
		else
			System.out.print("Element found at postion "+(i+1));
	}
}