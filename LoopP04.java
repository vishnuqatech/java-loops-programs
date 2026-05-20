import java.util.*;
public class LoopP04{
public static void main(String args[] ){
Scanner s=new Scanner(System.in);
System.out.println("Enter the number");
int num=s.nextInt();
int i=1;
while(i<=num){
	if(i%2==0){
System.out.println("even number " + i );
}
i++;
}

}
}