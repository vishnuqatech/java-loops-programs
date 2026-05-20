import java.util.*;
public class LoopPr004{
public static void main(String args[] ){
Scanner s=new Scanner(System.in);
System.out.println("Enter the aplha");
int   ch =s.next().charAt(0);
while(ch<=122){
System.out.println("number  : "+ (char) ch);
ch++;
}
}
}