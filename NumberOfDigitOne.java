import java.util.Scanner;
class NumberOfDigitOne {
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number: ");
int n = sc.nextInt();
int count = 0;
for(int i = 1; i <= n; i++) {
int num = i;
while(num > 0) {
if(num % 10 == 1) {
count++;
}
num = num / 10;
}
}
System.out.println(count);
    }
}
