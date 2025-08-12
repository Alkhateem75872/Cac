class Callc {
    int number1;
    int number2;

    Callc(int n1, int n2) {
        number1 = n1;
        number2 = n2;
    }

    int add() {
        return number1 + number2;
    }
    int subtract() {
        return number1 - number2;
    }
    int multiply() {
        return num1 * number2;
    }
    double divide() {
        return (double) number1 / number2;
    }
}
public class Main {
    public static void main(String[] args) {
        Callc calc = new Callc(10, 5);   

        System.out.println("the sum result = " + calc.add());
        System.out.println("the subtraction result = " + calc.subtract());
        System.out.println("the multiplication result = " + calc.multiply());
        System.out.println("the division result = " + calc.divide());

        System.out.println("my name: Mohammed Kabashi Hamad");
        System.out.println("my number: 1-17-11497136");
    }
}