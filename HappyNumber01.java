import java.util.*;
public class HappyNumber01{
 public static void main(String[] args) {
 Scanner s=new Scanner(System.in);
 System.out.println("Enter any number");
 int num=s.nextInt();
 int sum, temp;
 
 while(n!=1 && n!=4){
 sum=0;
 temp=num;
 
 while(temp>0){
 int remainder=temp%10;
 sum=sum+remainder*remainder;
 temp=temp/10;

 }
 num=sum;
 }
 if(num==1){
 System.out.println(" Is A Happy number ");
 }else{
  System.out.println(" Is Not  A Happy number ");

 }
 
 }
 }