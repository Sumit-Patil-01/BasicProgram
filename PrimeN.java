package BasicProgram;

import java.util.*;

public class PrimeN {
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n==2){
            System.out.println("N is an Prime");
        }
        else{
            boolean isPrime=true;
            for(int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0){
                    isPrime=false;
                }

            }
            if(isPrime==true){
                System.out.println("N is an Prime Number");
            }
            else{
                System.out.println("N is Not a Prime Number");
            }
        }
        sc.close();

    }
}
