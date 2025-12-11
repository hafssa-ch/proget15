# TP 15 : Expressions Lambda en Java

## Objectif
Ce TP a pour but d'explorer les **expressions lambda** en Java depuis les bases jusqu'aux usages avancés. Vous apprendrez à :

- Utiliser les **interfaces fonctionnelles standard** et personnalisées.
- Maîtriser la **syntaxe des lambdas** et les références de méthodes.
- Exploiter l'**API Stream** pour des traitements déclaratifs.
- Composer des fonctions pour créer des comportements complexes.
- Gérer les exceptions dans un contexte fonctionnel.
- Appliquer les lambdas à des cas pratiques comme la validation et le traitement asynchrone.

---

##  Étapes et Exercices

### 1. Introduction aux lambdas
- Fichier : `LambdaIntro.java`
- Concepts : fonctions anonymes, interfaces fonctionnelles.
<img width="638" height="156" alt="image" src="https://github.com/user-attachments/assets/9d4cd617-e622-412f-8e33-ef14dbd74e9e" />


### 2. Interfaces fonctionnelles standard

Fichier : InterfacesFonctionnelles.java

Interfaces : Predicate, Consumer, Function, Supplier.

Exemple :

Predicate<String> estVide = s -> s.isEmpty();
Consumer<String> afficheur = s -> System.out.println(s);
Function<String, Integer> longueur = s -> s.length();
Supplier<Double> nombreAleatoire = () -> Math.random();
<img width="679" height="141" alt="image" src="https://github.com/user-attachments/assets/10fac353-4187-4c2a-8823-fa3dccc82c3d" />

### 3. Interfaces pour types primitifs

Fichier : InterfacesPrimitives.java

Interfaces : IntPredicate, IntConsumer, IntFunction, IntSupplier.
<img width="645" height="137" alt="image" src="https://github.com/user-attachments/assets/32ef3bef-84a2-456c-a27e-e308b59fac13" />

### 4. Différentes syntaxes de lambda

Fichier : SyntaxeLambda.java

Lambda sans paramètre, avec un paramètre, plusieurs paramètres, bloc de code.
<img width="644" height="153" alt="image" src="https://github.com/user-attachments/assets/5f66e06e-c4b0-4cfb-b48a-5706f2d4c5d3" />

### 5. Capture de variables

Fichier : CaptureLambda.java

Concepts : capture de variables locales et this dans une lambda.
<img width="647" height="147" alt="image" src="https://github.com/user-attachments/assets/ee0d371f-6374-4cc5-b0f8-90e97b0b30da" />

### 6. Références de méthodes

Fichier : ReferencesMethodes.java

Types : méthode statique, méthode d’instance, constructeur, tableau.
<img width="665" height="150" alt="image" src="https://github.com/user-attachments/assets/cf6fc349-8fbd-4ead-9e75-89db5289d245" />

### 7. API Stream

Fichiers : StreamBasics.java, StreamAvance.java

Opérations de base : filter, map, collect, count.

Opérations avancées : groupingBy, max, mapToInt.
<img width="1713" height="167" alt="image" src="https://github.com/user-attachments/assets/c8d5c62d-4946-4340-a7eb-d1b5791528a2" />
<img width="1356" height="157" alt="image" src="https://github.com/user-attachments/assets/671ebd2c-adef-4756-8b51-4b6d785a4b99" />

### 8. Composition de fonctions

Fichier : CompositionFonctions.java

Méthodes : andThen, compose pour Function et and, or, negate pour Predicate.
<img width="657" height="159" alt="image" src="https://github.com/user-attachments/assets/727d8d61-a1ae-415b-8535-f504e37e997f" />

### 9. Gestion des exceptions dans les lambdas

Fichier : ExceptionsLambda.java

Interface personnalisée : IOFunction avec gestion d’IOException.

10. Validation de formulaire

Fichier : ValidationFormulaire.java

Création d’un validateur flexible avec des lambdas.
<img width="1332" height="126" alt="image" src="https://github.com/user-attachments/assets/06c4293f-d837-4357-aed8-a2a36a4b30e4" />

### 11. Traitement asynchrone

Fichier : TraitementAsynchrone.java

Utilisation de CompletableFuture et lambdas pour exécuter des tâches asynchrones.
<img width="592" height="151" alt="image" src="https://github.com/user-attachments/assets/288c465e-fbd2-46b1-b4cc-96ea9cdda459" />

### 12. Interface TriFunction

Fichier : TriFunctionDemo.java

Interface fonctionnelle à trois paramètres avec méthode andThen.
<img width="613" height="135" alt="image" src="https://github.com/user-attachments/assets/d8f030a6-b01f-4ac9-96c7-b43b8d152b6e" />

### 13. Compteur de TODO

Fichier : CompteurTODO.java

Analyse des fichiers .java avec Stream pour compter les TODO.
<img width="606" height="152" alt="image" src="https://github.com/user-attachments/assets/264c4427-dbbc-46b5-b23b-cf98a92b6a9c" />

### 14. Comparateur composé

Fichier : ComparateurCompose.java

Tri complexe de listes avec Comparator.comparing() et thenComparing().
<img width="575" height="139" alt="image" src="https://github.com/user-attachments/assets/f5a8d010-104e-4751-a7db-b354cf67506d" />

### 15. Factorielle avec IntStream

Fichier : FactorielleStream.java

Conversion d’un algorithme impératif en version fonctionnelle.
<img width="608" height="154" alt="image" src="https://github.com/user-attachments/assets/6f68e389-12b3-4a94-96c9-cbaecb5cb398" />

### 16. Memoizer générique

Fichier : Memoizer.java

Mise en cache des résultats de fonctions coûteuses (exemple Fibonacci).
<img width="600" height="168" alt="image" src="https://github.com/user-attachments/assets/0c1bfb16-24fa-43a7-b18c-b9ab2ada580d" />
