public class TimesheetCalculator {
    
    // Problème 1 corrigé: Nom de méthode plus clair
    public int additionner(int a, int b) {
        int resultat = a + b;  // Problème 2 corrigé: Nom de variable clair
        return resultat;
    }
    
    // Problème 3 amélioré: Méthode simplifiée
    public void processTimesheet(String[] jours, int[] heures) {
        System.out.println("Début du traitement");
        
        // Vérification de la validité des données
        if (jours.length != heures.length) {
            System.out.println("Erreur: Les tableaux n'ont pas la même taille");
            return;
        }
        
        // Traitement des jours et heures (simplifié)
        for (int i = 0; i < jours.length; i++) {
            if (jours[i] != null) {
                if (heures[i] > 0 && heures[i] < 24) {
                    System.out.println(jours[i] + ": " + heures[i] + " heures");
                } else {
                    System.out.println("Erreur: heures invalides pour " + jours[i]);
                }
            } else {
                System.out.println("Erreur: jour null détecté");
            }
        }
        
        // Problème 5 et 6 corrigés: Plus de code dupliqué
        int total = 0;
        for (int heure : heures) {
            total += heure;
        }
        
        System.out.println("Total des heures: " + total);
        System.out.println("Fin du traitement");
    }
    
    // Problème 7: Méthode supprimée (code mort)
    // La méthode unusedMethod a été supprimée car elle ne sert à rien
    
    public static void main(String[] args) {
        TimesheetCalculator calculateur = new TimesheetCalculator(); // Nom de variable plus clair
        
        // Test de la méthode additionner
        int resultat = calculateur.additionner(5, 3);
        System.out.println("5 + 3 = " + resultat);
        
        // Test de processTimesheet
        String[] jours = {"Lundi", "Mardi", "Mercredi"};
        int[] heures = {8, 7, 9};
        calculateur.processTimesheet(jours, heures);
    }
}
