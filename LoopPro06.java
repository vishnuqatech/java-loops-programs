import java.util.*;
public class LoopPro06{
public static void main(String args[] ){
Scanner s=new Scanner(System.in);
System.out.println("Enter the number");
int num=s.nextInt();
int sum=0;
while(num>=1){
sum=sum+num;
System.out.println(" num " + num + " sum"+  sum);
num--;
}
System.out.println("total sum " + sum );
}
}