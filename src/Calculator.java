class InvalidInputException extends Exception{
    @Override
    public String toString() {
        return "Cannot Add 8 & 9";
    }
    @Override
    public String getMessage(){
        return "I am getMessage()";
    }
}
class CannotDivideByZeroException extends Exception{
    @Override
    public String toString() {
        return "Cannot Divide by 0 ";
    }
    @Override
    public String getMessage(){
        return "I am getMessage()";
    }
}
class CustomCalculator {
    double add(double a, double b) throws InvalidInputException {
        if (a == 8 || b == 9) {
            throw new InvalidInputException();
        }
        return a + b;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    double divide(double a, double b) throws CannotDivideByZeroException {
        if (b == 0) {
            throw new CannotDivideByZeroException();
        }
        return a / b;
    }
}

public class Calculator {
    static void main(String[] args) throws IllegalArgumentException, InvalidInputException, CannotDivideByZeroException {
        CustomCalculator c = new CustomCalculator();
//        c.add(8,9);
        c.divide(5,0);
    }
}
