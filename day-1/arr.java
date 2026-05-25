// Online Java Compiler
// Use this editor to write, compile and run your Java e online
import java.util.*;
class Main {
    public static void main(String[] args) {
        int arr[] = new int[20];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size");
        int n = sc.nextInt();
        for(int i = 0; i<5 ; i++){
            arr[i] = i+1;
        }
        for(int i = 0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
         System.out.println();
        System.out.println("Enter loc:");
        int loc = sc.nextInt();
        System.out.println("Enter new ele:");
        int newEle = sc.nextInt();
        
        for(int i=n-1; i>=0; i--){
            arr[i+1]= arr[i];
            if(i == loc){
                arr[loc] = newEle;
                break;
            }
        }
        for(int i = 0; i<n+1; i++){
            System.out.print(arr[i]+" ");
        }
       
    }
}