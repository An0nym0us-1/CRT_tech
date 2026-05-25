// Online Java Compiler
// Use this editor to write, compile and run your Java e online

class Main {
    public static void main(String[] args) {
        int n=123, rev;
        // Scanner sc = new Scanner(System.in);
        // sv 
        rev = ((n%10) * 100) + ((n%100) * 10) + (n/10);
        System.out.print(rev);
    }
}