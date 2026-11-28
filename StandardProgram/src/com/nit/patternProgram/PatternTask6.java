package com.nit.patternProgram;

public class PatternTask6 {
	public static void main(String[] args) 
	{
	   for(int i=1; i<=5; i++)
	   {
		   //spacing
		   for(int sp=5; sp>=i; sp--)
		   {
			   IO.print("  ");
		   }
		   
		   for(int j=1; j<=i; j++)
		   {
			   if(i==3 && j==2)
			   {
				   IO.print("0 ");
			   }
			   else if((i==4 && j==2) || (i==4 && j==3))
			   {
				   IO.print("0 ");
			   }
			   else {
				   IO.print("# ");
			   }
		   }
		   
		   IO.println();
	   }
	}
	

}
