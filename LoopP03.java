import java.util.*;
public class LoopP03{
public static void main(String args[] ){
Scanner s=new Scanner(System.in);
System.out.println("Enter the number");
char  ch =s.next().charAt(0);
while(ch<='z'){
System.out.println("number  : "+ ch);
ch++;
}

}

}