import java.util.Scanner;

class Primenum_day8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter No: ");
        int num = sc.nextInt();

        int count = 0;

        for(int i = 1; i <= Math.sqrt(num); i++) {
            if(num % i == 0) {
                count++;
            }
        }

        if(count == 1) {
            System.out.print("Prime Number");
        } else {
            System.out.print("Not a Prime Number");
        }
    }
}