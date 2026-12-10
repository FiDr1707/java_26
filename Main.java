import java.util.function.UnaryOperator;
public class Main {
    public static void main(String[] args)
    {
        boolean result;
        UnaryOperator<Integer> triplet = t->t*t*t;
        System.out.println(triplet.apply(5));
    }
}