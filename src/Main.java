import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        // Création de l'objet AffectationHashMap
        AffectationHashMap gestionAffectations = new AffectationHashMap();

        // Création des employés
        Employe e1 = new Employe(1, "Dupont", "Jean");
        Employe e2 = new Employe(2, "Martin", "Marie");
        Employe e3 = new Employe(3, "Bernard", "Pierre");
        Employe e4 = new Employe(4, "Thomas", "Sophie");

        // Création des départements
        Departement d1 = new Departement(101, "Ressources Humaines");
        Departement d2 = new Departement(102, "Informatique");
        Departement d3 = new Departement(103, "Finance");

        // Ajout des affectations
        gestionAffectations.ajouterEmployeDepartement(e1, d1);
        gestionAffectations.ajouterEmployeDepartement(e2, d2);
        gestionAffectations.ajouterEmployeDepartement(e3, d3);

        // Instruction 3: Test d'affichage initial
        System.out.println("Affichage initial:");
        gestionAffectations.afficherEmployesEtDepartements();

        // Test: Ajouter le même employé dans deux départements différents
        System.out.println("Test: Ajout du même employé e1 dans un autre département:");
        gestionAffectations.ajouterEmployeDepartement(e1, d2);
        gestionAffectations.afficherEmployesEtDepartements();
        System.out.println("Remarque: L'employé ne peut être affecté qu'à un seul département.");
        System.out.println("L'ancienne affectation est remplacée par la nouvelle.\n");

        // Instruction 4: Test de suppression d'employé
        System.out.println("Suppression de l'employé e2:");
        gestionAffectations.supprimerEmploye(e2);
        gestionAffectations.afficherEmployesEtDepartements();

        // Instruction 5: Test de suppression avec département spécifique
        System.out.println("Suppression de l'employé e3 du département Finance:");
        gestionAffectations.supprimerEmployeEtDepartement(e3, d3);
        gestionAffectations.afficherEmployesEtDepartements();

        // Réajout de quelques employés pour les tests suivants
        gestionAffectations.ajouterEmployeDepartement(e2, d2);
        gestionAffectations.ajouterEmployeDepartement(e3, d3);
        gestionAffectations.ajouterEmployeDepartement(e4, d1);

        // Instruction 6: Afficher les employés
        System.out.println("Liste des employés:");
        gestionAffectations.afficherEmployes();

        // Instruction 7: Afficher les départements
        System.out.println("Liste des départements:");
        gestionAffectations.afficherDepartements();

        // Instruction 8: Recherche d'employé
        System.out.println("Recherche de l'employé e1: " +
                gestionAffectations.rechercherEmploye(e1));
        System.out.println("Recherche d'un employé inexistant: " +
                gestionAffectations.rechercherEmploye(new Employe(99, "Inconnu", "Test")));

        // Instruction 9: Recherche de département
        System.out.println("Recherche du département Informatique: " +
                gestionAffectations.rechercherDepartement(d2));
        System.out.println("Recherche d'un département inexistant: " +
                gestionAffectations.rechercherDepartement(new Departement(999, "Inexistant")));

        // Instruction 10: Tri de la map
        System.out.println("\nMap triée par identifiant des employés:");
        TreeMap<Employe, Departement> mapTriee = gestionAffectations.trierMap();
        for (Map.Entry<Employe, Departement> entry : mapTriee.entrySet()) {
            System.out.println("Employé: " + entry.getKey() +
                    " -> Département: " + entry.getValue());
        }
    }
}