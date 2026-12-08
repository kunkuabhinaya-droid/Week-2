import java.util.Scanner;
public class PowerOfTwo {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter a number: ");
int n = sc.nextInt();
while (n > 1 && n % 2 == 0) {
n = n / 2;
}
if (n == 1) {
System.out.println("true");
} else {
System.out.println("false");
}
sc.close();
}
}
