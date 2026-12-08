import java.util.Scanner;
class Power {
public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
System.out.println("Enter the Number: ");	
double x=sc.nextDouble();
System.out.println("Enter the Power: ");
int n=sc.nextInt();
long power=n;
if(power<0) {
power=-power;
}
double result=1;
while(power>0) {
if(power%2==1) {
result=result*x;
}
x=x*x;
power=power/2;
}
if(n<0) {
result=1/result;
}
System.out.println("RESULT= "+result);
sc.close();
}
}