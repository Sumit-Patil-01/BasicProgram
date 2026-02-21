package BasicProgram;
import java.util.*;

public class Year {
        public static void main(String args[]){
            Scanner sc = new Scanner(System.in);

            System.out.print("Input the Year : ");
            int year = sc.nextInt();

            boolean X = (year % 4) == 0;
            boolean Y = (year % 100) != 0;
            boolean Z = ((year % 100 == 0) && (year % 400 == 0));

            if ( X && ( Y || Z)){
                System.out.println(year    +  "  is the leap year.");
            }
            else {
                System.out.println(year + "is not a leap year.");  
        }
        sc.close();  
     }    
}

