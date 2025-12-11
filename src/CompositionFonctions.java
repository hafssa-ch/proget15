import java.util.function.Function;

public class CompositionFonctions {

    public static void main(String[] args) {

        Function<String, Integer> longueur = String::length;
        Function<Integer, Boolean> estPair = n -> n % 2 == 0;

        Function<String, Boolean> longueurEstPaire = longueur.andThen(estPair);
        System.out.println("'Bonjour' a une longueur paire: " + longueurEstPaire.apply("Bonjour"));

        Function<String, Boolean> longueurEstPaire2 = estPair.compose(longueur);
        System.out.println("'Hello' a une longueur paire: " + longueurEstPaire2.apply("Hello"));
    }
}
