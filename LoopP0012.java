import java.util.*;
public class LoopP0012{
public static void main(String args[] ){
Scanner s=new Scanner(System.in);
System.out.println("Enter the number");
int num=s.nextInt();
int prod=1;
while(num>0){
int digit=num%10;
prod=prod*digit;
num=num/10;
}
System.out.println("sum "+prod);
}
}