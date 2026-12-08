import java.util.Scanner;
class CountCollisions {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number: ");
int n = sc.nextInt();
long mod = 1000000007;
long result = 1;
long a = 2;
while(n > 0) {
if(n % 2 == 1) {
result = (result * a) % mod;
}
a = (a * a) % mod; 
n = n / 2;
        }
result = (result - 2 + mod) % mod;
System.out.println(result);
    }
}
