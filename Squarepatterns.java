import java.util.Scanner;
public class Squarepatterns{
public static void main(String[]args){
Scanner sc= new Scanner(System.in);
System.out.print("Enter a Number:");
int n = sc.nextInt();
int[][] pattern=new int[n][n];
int start=0;
int end =n-1;
int num=n;
char ch='A';
while(start<=end){
for(int i=start;i<=end;i++)
{
for(int j=start;j<=end;j++)
{
pattern[i][j]=ch;
}
}
start++;
end--;
ch++;
}
for(int i=0;i<n;i++){
for(int j=0;j<n;j++){
System.out.print(pattern[i][j]);
}
System.out.println();}
sc.close();
}}