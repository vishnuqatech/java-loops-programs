nimport java.util.*;
public class LoopP0014{
public static void main(String args[] ){
Scanner s=new Scanner(System.in);
System.out.println("Enter the number");
int num=s.nextInt();

int temp=num;
int res=0;

while(temp!=0){
int digit=temp%10;
res=res*10+digit;
temp=temp/10;

}

if(res==temp ){
	System.out.println("this is a palirome number ");
}else{
		System.out.println("this is Not a palirome number ");
}

}
}