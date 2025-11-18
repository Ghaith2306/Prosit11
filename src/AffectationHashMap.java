import java.util.*;

public class AffectationHashMap {
    // Instruction 1: Créer la collection HashMap
    private HashMap<Employe, Departement> affectations;

    public AffectationHashMap() {
        this.affectations = new HashMap<>();
    }

    // Instruction 2: Méthode pour ajouter un employé à un département
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (e != null && d != null) {
            affectations.put(e, d);
        }
    }

    // Instruction 3: Afficher tous les employés et leurs départements
    public void afficherEmployesEtDepartements() {
        System.out.println("=== Liste des affectations ===");
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println("Employé: " + entry.getKey() +
                    " -> Département: " + entry.getValue());
        }
        System.out.println("===============================");
    }

    // Instruction 4: Supprimer un employé
    public boolean supprimerEmploye(Employe e) {
        if (e != null) {
            return affectations.remove(e) != null;
        }
        return false;
    }

    // Instruction 5: Supprimer un employé d'un département spécifique
    public boolean supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (e != null && d != null) {
            // Vérifier si l'employé est bien affecté au département spécifié
            if (affectations.containsKey(e) && affectations.get(e).equals(d)) {
                affectations.remove(e);
                return true;
            }
        }
        return false;
    }

    // Instruction 6: Afficher la liste des employés
    public void afficherEmployes() {
        System.out.println("=== Liste des employés ===");
        for (Employe e : affectations.keySet()) {
            System.out.println(e);
        }
        System.out.println("===========================");
    }

    // Instruction 7: Afficher la liste des départements
    public void afficherDepartements() {
        System.out.println("=== Liste des départements ===");
        // Utiliser un HashSet pour éviter les doublons
        Set<Departement> departementsUniques = new HashSet<>(affectations.values());
        for (Departement d : departementsUniques) {
            System.out.println(d);
        }
        System.out.println("==============================");
    }

    // Instruction 8: Rechercher un employé
    public boolean rechercherEmploye(Employe e) {
        return e != null && affectations.containsKey(e);
    }

    // Instruction 9: Rechercher un département
    public boolean rechercherDepartement(Departement d) {
        return d != null && affectations.containsValue(d);
    }

    // Instruction 10: Trier la map par identifiant des employés
    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(affectations);
    }

    // Méthode utilitaire pour obtenir le nombre d'affectations
    public int getNombreAffectations() {
        return affectations.size();
    }
}