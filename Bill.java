package BasicProgram;
import java.util.*;
public class Bill {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        float pencial = sc.nextFloat();
        float pen = sc.nextFloat();
        float eraser = sc.nextFloat();

        float total = pencial + pen + eraser;

        System.out.println("Bill is : "+total);

        float newToatl = total + (0.18f * total);

        System.out.println("Bill with 18% tax : "+newToatl);

        sc.close();
    }    
}
