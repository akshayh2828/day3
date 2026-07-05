package primitivearray;

import java.util.Scanner;

public class Test {
	/*
	 * Objective -- Accept no of data samples (of type double) from User(using
	 * scanner)
	 * Create suitable array & display it using for-loop, to confirm default values.
	 * Accept data from User(scanner) & store it in the array.
	 * 
	 * Display array data using for loop.
	 */
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array");
		double[] data; //reference type of variable it store in stack if i dont initizalize then javac error
		data=new double[sc.nextInt()];
		for(int i=0;i<data.length;i++)
		{
			System.out.println("arrays data=");
			data[i]=sc.nextDouble();
		}
		
		//via for loop
		for(double d:data)
		{
			System.out.println("d="+d);
		}
		
		
	}
}
