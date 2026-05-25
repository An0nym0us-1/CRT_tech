// Online Java Compiler
// Use this editor to write, compile and run your Java e online
import java.util.*;
class Main {
    public static int fact(int n ){
        if(n == 1 || n==0){
            return 1;
        }
        return n * fact(n-1);
    }
    public static void main(String[] args) {
        
       System.out.println(fact(5));
    }
}