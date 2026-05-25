// Online Java Compiler
// Use this editor to write, compile and run your Java e online
import java.util.*;
class Main {
    public static int sum(int x){
        if( x == 0){
            return 0;
        }
       
        return x + sum(x-1);
    }
    public static void main(String[] args) {
        
       System.out.println(sum(10));
    }
}