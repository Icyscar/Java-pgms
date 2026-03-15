/* 
Q2: Switch case CLA [Simple Calculator]
 */
import java.io.*;
class _02cla2sw{
	public static void main(String args[])
	{
		if (args.length != 3)    //check for 3 args
		{
    		System.out.println("Usage: java Cla <num1> <num2> <operation>");
    		System.out.println("operation: 0 for add, 1 for sub, 2 for pro, 3 for div and 4 for mod");
        	return;
        }
		int a,b,c,s;
		a= Integer.parseInt(args[0]);
		b= Integer.parseInt(args[1]);
		c= Integer.parseInt(args[2]);
		switch(c)
		{
			case 0: s=a+b;
					System.out.println(a+"+"+b+"="+s);
					break;
			case 1: s=a-b;
					System.out.println(a+"-"+b+"="+s);
					break;
			case 2: s=a*b;
					System.out.println(a+"*"+b+"="+s);
					break;
			case 3: if(b==0)
						System.out.println("Divison By 0 not possible");
					else
					{
						s=a/b;
						System.out.println(a+"/"+b+"="+s);
					}
					break;
			case 4: if(b==0)
						System.out.println("Divison By 0 not possible");
					else
					{
						s=a%b;
						System.out.println(a+"%"+b+"="+s);
					}
					break;
			default:System.out.println("Invalid choice between 0 to 4");
		}
	}
}