package fourmiliere.controle;

import fourmiliere.modele.Parametres;

// les scénarios de l'étape 6 : on part des paramètres normaux et on en change un seul
// comme ça on sait que la différence avec le scénario normal vient de ce paramètre
public class Scenarios {

	// la référence : tous les paramètres par défaut
	public static Parametres normal() {
		return new Parametres();
	}

	// très peu de nourriture : 2 sources au départ et plus jamais de nouvelles
	public static Parametres famine() {
		Parametres p = new Parametres();
		p.nbSources = 2;
		p.joursNouvelleSource = 0;
		return p;
	}

	// beaucoup de nourriture : une nouvelle source tous les jours au lieu de tous les 3 jours
	public static Parametres abondance() {
		Parametres p = new Parametres();
		p.joursNouvelleSource = 1;
		return p;
	}

	// les adultes vivent deux fois moins longtemps (sauf la reine)
	public static Parametres vieCourte() {
		Parametres p = new Parametres();
		p.vieOuvriere = 30;
		p.vieSoldat = 25;
		p.vieSexuee = 10;
		return p;
	}

	// 60 % de soldats au lieu de 15 %, donc beaucoup moins d'ouvrières pour chercher à manger
	public static Parametres beaucoupDeSoldats() {
		Parametres p = new Parametres();
		p.pourcentSoldats = 60;
		return p;
	}
}
