import java.util.*;
public class LoopPr005{
public static void main(String args[] ){
Scanner s=new Scanner(System.in);
System.out.println("Enter the aplha");
int   ch =s.next().charAt(0);
while(ch<='a' && ch<='z'){
System.out.println("number  : "+ (char) ch);
ch++;
}
}
}