import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Memoizer {

    public static void main(String[] args) {

        // Trick pour récursion dans une lambda : un tableau de taille 1
        final Function<Integer, Long>[] fib = new Function[1];

        // Version non-memoized
        fib[0] = n -> {
            if (n <= 1) return (long) n;
            System.out.println("Calcul de fibonacci(" + n + ")");
            return fib[0].apply(n - 1) + fib[0].apply(n - 2);
        };

        // Version memoized (même trick)
        final Function<Integer, Long>[] fibMemo = new Function[1];

        fibMemo[0] = memoize(n -> {
            if (n <= 1) return (long) n;
            System.out.println("Calcul de fibonacci(" + n + ")");
            return fibMemo[0].apply(n - 1) + fibMemo[0].apply(n - 2);
        });

        // Test non-memoized
        System.out.println("Version non-memoized:");
        long start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fib[0].apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");

        // Test memoized
        System.out.println("\nVersion memoized:");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibMemo[0].apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");

        // Deuxième appel (instantané)
        System.out.println("\nDeuxième appel memoized:");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibMemo[0].apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");
    }

    // Méthode memoize générique
    public static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return input -> cache.computeIfAbsent(input, function);
    }
}
