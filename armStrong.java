package you.methods;

import java.util.Scanner;

public class armStrong {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        boolean a=isArmstrong(n);
        System.out.println(a);
        for (int i = 0;i<1000;i++){
            if (isArmstrong(i)){
                System.out.println(i + "  ");
            }
        }
    }

    static boolean isArmstrong(int n) {
        int rev = 0;
        int rem;
        int on = n;
        while (n > 0) {
            rem = n % 10;
            rev = rev + rem * rem * rem;
            n /= 10;
        }
        if (rev == on) {
            return true;
        }
        return false;
    }
}