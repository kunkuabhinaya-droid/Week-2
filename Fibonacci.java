import java.util.Scanner;
class Fibonacci {
public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
System.out.println("Enter the Number of terms: ");	
int n=sc.nextInt();
int a=0;
int b=1;
int c=0;
for(int i=2;i<=n;i++) {
c=a+b;
a=b;
b=c;
}
if(n==0) {
System.out.println(0);
} else if(n==1) {
System.out.println(1);
} else {
System.out.println(c);
}
sc.close();
}
}