package githubproject;

import java.util.Scanner;

public class test1 {
public static void main(String[] args) {
		
		String s="abc";
		
		s="pqe";
		
		System.out.println(s);
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter size of array");
		int size=sc.nextInt();
		
		int arr[]= new int[size];
		
		System.out.println("enter array elements");
		for (int i=0;i<arr.length;i++) {
			
			arr[i]=sc.nextInt();
		}
		System.out.println("elements are:");
		for (int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
		
	}
	}

}
