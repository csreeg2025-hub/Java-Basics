package javaexpert;
import java.lang.String;
import java.lang.System;
import java.util.Scanner;
public class PatternDemo4 
{

	public static void main(String[] args) 
	{
		Scanner s = new Scanner(System.in);
		System.out.print("Enter n: ");
		int n = s.nextInt();
		
		for(int i=1;i<=n;i++)
			{for(int j=1;j<=n;j++)
			{ if(j==1 || i==n || i==j)
				System.out.print(" * ");
			else
				System.out.print("   ");
			}
		System.out.println();
			}
			}
	}

