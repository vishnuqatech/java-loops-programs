import java.util.*;
public class LoopP0010{
public static void main(String args[] ){
Scanner s=new Scanner(System.in);
System.out.println("Enter the number");
int num=s.nextInt();
int count=0;
num = Math.abs(num);
if(num==0){
	count=1;
}
while(num!=0){
	num=num/10;
	count++;
}
System.out.println("count" +count );
}
}
