package you.methods;

import java.util.Scanner;

public class isPrime {
    static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    int n = in.nextInt();
    boolean a = isPrime(n);
        System.out.println(a);
    }
        static boolean isPrime(int n){
            if (n<=1){
                return false;
            }
            for (int i = 2;i<=n;i++){
                if (n%i==0){
                    return false;
                }
                return true;
            }

            return false;
        }
           }

