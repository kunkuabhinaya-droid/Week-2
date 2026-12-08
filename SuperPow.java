import java.util.Scanner;
class SuperPow {
static int power(int a, int b) {
int result = 1;
for(int i = 1; i <= b; i++) {
result = (result * a) % 1337;
}
return result;
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number: ");
int a = sc.nextInt();
System.out.println("Enter the Exponent: ");
int n = sc.nextInt();
int b[] = new int[n];
for(int i = 0; i < n; i++) {
b[i] = sc.nextInt();
}
int result = 1;
for(int i = 0; i < n; i++) {
result = power(result, 10);
result = (result * power(a, b[i])) % 1337;
        }
System.out.println(result);
    }
}
