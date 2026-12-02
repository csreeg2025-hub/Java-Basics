package javaexpert;
import java.util.Scanner;
public class CopyTwoDArrayDemo
{

	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		System.out.print("Enter no of rows and cols: ");
		int m = s.nextInt();
		int n = s.nextInt();
		
		int[][] x = new int[m][n];
		int[][] y = new int[m][n];
		
		System.out.println("Enter X-matrix elements: ");
		for(int i=0;i<m;i++)
		for(int j=0; j<n;j++)
			x[i][j]=s.nextInt();
		
		for(int i=0;i<m;i++)
			for(int j=0;j<n;j++)
				y[i][j] = x[i][j];
		
		System.out.println("Y-matrix elements are: ");
		for(int i=0;i<m;i++)
		{ for(int j=0;j<n;j++)
			System.out.print(y[i][j] + "   ");
		    System.out.println();	
		    }
		
		
		
		
			
		
		
		

	}

}
