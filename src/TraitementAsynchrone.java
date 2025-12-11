import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TraitementAsynchrone {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        
        // Simuler un téléchargement asynchrone
        CompletableFuture<String> telecharger = CompletableFuture.supplyAsync(() -> {
            System.out.println("Téléchargement... (Thread: " + Thread.currentThread().getName() + ")");
            try {
                TimeUnit.SECONDS.sleep(2); // Simulation de latence réseau
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Données téléchargées";
        }, executor);
        
        // Traiter les données téléchargées
        CompletableFuture<String> traiter = telecharger.thenApplyAsync(donnees -> {
            System.out.println("Traitement... (Thread: " + Thread.currentThread().getName() + ")");
            try {
                TimeUnit.SECONDS.sleep(1); // Simulation de traitement
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return donnees.toUpperCase();
        }, executor);
        
        // Afficher le résultat final
        traiter.thenAccept(resultat -> {
            System.out.println("Résultat final: " + resultat);
        });
        
        // Attendre la fin de tous les traitements
        traiter.join();
        
        // Fermer l'executor
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);
    }
}