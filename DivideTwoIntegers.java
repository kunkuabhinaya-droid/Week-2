import java.util.Scanner;
class DivideTwoIntegers {
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in);
System.out.println("Enter Dividend: ");
int dividend = sc.nextInt();
System.out.println("Enter Divisor: ");
int divisor = sc.nextInt();
long a = Math.abs((long)dividend);
long b = Math.abs((long)divisor);
long count = 0;
while(a >= b){
a = a - b;
count++;
}
if((dividend < 0 && divisor > 0) ||(dividend > 0 && divisor < 0)) {
count = -count;
        }
if(count > Integer.MAX_VALUE)
count = Integer.MAX_VALUE;
if(count < Integer.MIN_VALUE)
count = Integer.MIN_VALUE;
System.out.println(count);
    }
}

