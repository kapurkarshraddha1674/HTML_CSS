import java.util.*;
public class PatternP
{
 public static void main(String args[])
 {
   int i,j;
   boolean flag=true;
   for(i=1;i<=7;i++)
   {
    for(j=1;j<=7;j++)
	{
	 	 if((j<=8-i&&j>=i&&flag&&i<=4)||(j>=8-i&&j<=i+1&&flag&&i>4))

	  {
		 
	   System.out.print("*");
	   flag=false;
	   
	   }
	   else
	   {
	     System.out.print(" ");
		 flag=true;
		
		 }
		 
		
	}
	System.out.println("");
	}
	}
	}