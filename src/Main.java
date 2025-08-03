import java.sql.SQLOutput;
import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        MathOperation addition = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a+b;
            }
        };
        StringManipulator toUpperCase = str -> str.toUpperCase();
        Function<String, Integer> countUpper = StringListProcessor::countUpperCase;
        Supplier<Integer> randomSupplier = () -> RandomNumberGenerator.generateRandomNumber(1, 100);
        System.out.println("Addition (5 + 3): " + addition.operate(5, 3));
        System.out.println("Uppercase: " + toUpperCase.manipulate("hello world"));
        System.out.println("Uppercase count: " + countUpper.apply("HeLlO wOrLd"));
        System.out.println("Random number (1-100) " + randomSupplier.get());
    }
}
