// Online Java Compiler
// Use this editor to write, compile and run your Java e online
import java.util.*;
class Main {
    public static void main(String[] args) {
        int arr[] = new int[20];
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        for(int i = 0; i<5 ; i++){
            arr[i] = i+21;
        }
        
        //max ele
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0; i<5; i++){
            if(arr[i] > max){
                max = arr[i];
            }
            else if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println(max);
        System.out.println(min);
        
       
    }
}