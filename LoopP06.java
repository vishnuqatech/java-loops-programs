import java.util.*;
public class LoopP06{
public static void main(String args[] ){
Scanner s=new Scanner(System.in);
System.out.println("Enter the number");
int num=s.nextInt();
int sum=0;
int i=1;
while(i<=num){
sum=sum+i;
System.out.println("sum of all  :"+ sum);
i++;
}
System.out.println("total sum " + sum );
}
}