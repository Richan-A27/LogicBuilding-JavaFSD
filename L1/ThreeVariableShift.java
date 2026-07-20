package L1;

public class ThreeVariableShift {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;
        int c = 30;

        int temp = c;

        c = b;
        b = a;
        a = temp;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
    }

}