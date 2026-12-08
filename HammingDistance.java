import java.util.Scanner;
class HammingDistance{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the 1st number= ");
int x = sc.nextInt();
System.out.println("Enter the 2nd number= ");
int y = sc.nextInt();
int n = x ^ y;
int count = 0;
while(n > 0) 
{ 
if(n % 2 == 1)
{
count++;
}
n = n / 2;
}
System.out.println(count);
    }
}
