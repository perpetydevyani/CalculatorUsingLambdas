@FunctionalInterface
interface Add {
    int operation(int a, int b);
}

@FunctionalInterface
interface Subtract {
    int operation(int a, int b);
}

@FunctionalInterface
interface Multiply {
    int operation(int a, int b);
}

@FunctionalInterface
interface Divide {
    int operation(int a, int b);
}

public class CalculatorLambda {
    public static void main(String[] args) {
        Add add = (a, b) -> a + b;
        Subtract sub = (a, b) -> a - b;
        Multiply mul = (a, b) -> a * b;
        Divide div = (a, b) -> b != 0 ? a / b : 0;

        int a = 20, b = 5;

        System.out.println("Addition: " + add.operation(a, b));
        System.out.println("Subtraction: " + sub.operation(a, b));
        System.out.println("Multiplication: " + mul.operation(a, b));
        System.out.println("Division: " + div.operation(a, b));
    }
}
