package denganDI.calculator;

public class Calculator {
    private Operation operation;

    public Calculator (Operation operation){
        this.operation = operation;
    }

    public int execute(int a, int b){
        return operation.calculate(a,b);
    }
}
