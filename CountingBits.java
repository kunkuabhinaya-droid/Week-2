import java.util.Scanner;
public class CountingBits {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter n: ");
int n = sc.nextInt();
int[] ans = new int[n + 1];
for (int i = 0; i <= n; i++) {
int num = i;
int count = 0;
while (num > 0) {
if (num % 2 == 1) {
count++;
}
num = num / 2;
}
ans[i] = count;
}
System.out.print("Output: [");
for (int i = 0; i <= n; i++) {
System.out.print(ans[i]);
if (i < n) {
System.out.print(",");
}
}
System.out.println("]");
sc.close();
}
}