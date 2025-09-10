import java.util.Scanner;
public class DaimondHollow{
public static void main(String[]args){
Scanner sc= new Scanner(System.in);
System.out.print("Enter a Number:");
int n = sc.nextInt();
int spaces , number;
for(int i=0;i<=(2*n-1);i++){
if(i<=n){
number=n-i;
spaces=i;
}
else{
number=i-n;
spaces=2*n-i;
}
for(int j=1;j<=spaces;j++)
{
System.out.print(" ");
}
for(int k=1;k<=number;k++)
{
System.out.print(k + " ");
}
System.out.println();
}
}}