package fourmiliere.modele;

// tous les réglages de la simulation sont regroupés ici
// comme ça on peut changer une valeur sans toucher aux traitements
public class Parametres {
	// durées des stades (en jours)
	public int dureeOeuf = 3;
	public int dureeLarve = 10;
	public int dureeNymphe = 17;

	// durée de vie des adultes (en jours, comptée à partir du stade adulte)
	public int vieReine = 1000;
	public int vieOuvriere = 60;
	public int vieSoldat = 50;
	public int vieSexuee = 20;

	// répartition des nouveaux adultes en pourcentage (le reste devient ouvrière)
	public int pourcentSoldats = 15;
	public int pourcentSexuees = 5;

	// ponte : la reine pond seulement si la réserve dépasse le seuil
	public int oeufsParJour = 3;
	public int seuilPonte = 100;

	// nourriture (en unités abstraites)
	public int nourritureDepart = 300;
	public int besoinLarve = 1;
	public int besoinAdulte = 1;
	public int besoinReine = 2;
	// ce qu'une ouvrière peut porter en un voyage
	public int capaciteOuvriere = 10;
	// nombre de jours qu'une fourmi peut passer sans manger avant de mourir
	public int resistanceFaim = 3;

	// colonie au départ : une reine et quelques ouvrières
	public int ouvrieresDepart = 20;

	// terrain : la grille, le nid est au centre
	public int largeur = 60;
	public int hauteur = 40;
	public int metresParCellule = 10;
	public int rayonRechercheMetres = 200;
	public int rayonSoldatMetres = 50;
	// sources de nourriture : nombre au départ et quantité sur chaque case
	public int nbSources = 8;
	public int quantiteParCase = 30;
	public int nbObstacles = 60;
	// une nouvelle source apparaît tous les n jours (0 = jamais)
	public int joursNouvelleSource = 3;

	// temps : nombre de pas de déplacement dans une journée
	public int pasParJour = 50;

	// rayons en nombre de cases
	public int rayonRecherche() {
		return this.rayonRechercheMetres / this.metresParCellule;
	}

	public int rayonSoldat() {
		return this.rayonSoldatMetres / this.metresParCellule;
	}
}