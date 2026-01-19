package denganDI.calculator;

public class Main {
    public static void main(String[] args) {
        Operation operation = new Addition();
        Calculator calculator = new Calculator(operation);

        System.out.println(calculator.execute(10,5));
    }
}
