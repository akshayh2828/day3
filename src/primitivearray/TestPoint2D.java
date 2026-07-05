package primitivearray;

import java.util.Scanner;

public class TestPoint2D {
	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the numer x and u axis");
		Point2D p=new Point2D(sc.nextInt(), sc.nextInt());
		Point2D p1=new Point2D(sc.nextInt(), sc.nextInt());
		double distace=p.calculateDistance(p1);
		System.out.println(distace);
		System.out.println(p.getDetails());
		if(p.samePointxyAxis(p1))
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("no");
		}
		
		
	
	}

}
