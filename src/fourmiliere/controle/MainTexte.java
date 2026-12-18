package fourmiliere.controle;

import fourmiliere.modele.Parametres;
import fourmiliere.vue.VueTexte;

// étape 6 : on lance chaque scénario avec la même graine (42)
// et on affiche un bilan tous les 50 jours pendant 200 jours
public class MainTexte {

	public static void main(String[] args) {
		lancer("Normal", Scenarios.normal());
		lancer("Famine", Scenarios.famine());
		lancer("Abondance", Scenarios.abondance());
		lancer("Vie courte", Scenarios.vieCourte());
		lancer("Beaucoup de soldats", Scenarios.beaucoupDeSoldats());
	}

	private static void lancer(String nom, Parametres p) {
		System.out.println("========== Scénario : " + nom + " ==========");
		Simulation simulation = new Simulation(p, 42);
		VueTexte vue = new VueTexte(simulation.getColonie());
		vue.afficherBilan();
		for (int i = 0; i < 4; i++) {
			simulation.avancerJours(50);
			vue.afficherBilan();
		}
		System.out.println();
	}
}
