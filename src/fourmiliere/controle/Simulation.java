package fourmiliere.controle;

import java.util.Random;

import fourmiliere.modele.Adulte;
import fourmiliere.modele.Colonie;
import fourmiliere.modele.Fourmi;
import fourmiliere.modele.Ouvriere;
import fourmiliere.modele.Parametres;
import fourmiliere.modele.Position;
import fourmiliere.modele.Reine;
import fourmiliere.modele.Terrain;

// contrôle de la simulation : initialise la colonie et fait avancer le temps
// un jour = parametres.pasParJour pas de déplacement
public class Simulation {
	private Parametres parametres;
	private Colonie colonie;
	private Random hasard;
	private int pas = 0;

	// la graine permet de rejouer exactement la même simulation
	public Simulation(Parametres parametres, long graine) {
		this.parametres = parametres;
		this.hasard = new Random(graine);
		this.colonie = new Colonie(parametres, this.hasard);
		this.initialiser();
	}

	private void initialiser() {
		Position nid = this.colonie.getNid();
		this.colonie.ajouter(new Fourmi(new Adulte(new Reine()), nid));
		for (int i = 0; i < this.parametres.ouvrieresDepart; i++) {
			this.colonie.ajouter(new Fourmi(new Adulte(new Ouvriere()), nid));
		}
		Terrain terrain = this.colonie.getTerrain();
		for (int i = 0; i < this.parametres.nbSources; i++) {
			this.placerSource(this.positionAuHasard());
		}
		// pas d'obstacle sur une source de nourriture
		for (int i = 0; i < this.parametres.nbObstacles; i++) {
			Position p = this.positionAuHasard();
			if (terrain.getCellule(p).getNourriture() == 0) {
				terrain.ajouterObstacle(p);
			}
		}
	}

	// une source est un petit carré de 3 x 3 cases autour de centre
	private void placerSource(Position centre) {
		Terrain terrain = this.colonie.getTerrain();
		for (int dx = -1; dx <= 1; dx++) {
			for (int dy = -1; dy <= 1; dy++) {
				Position p = new Position(centre.getX() + dx, centre.getY() + dy);
				if (terrain.estDansLaGrille(p) && !p.equals(this.colonie.getNid())) {
					terrain.ajouterNourriture(p, this.parametres.quantiteParCase);
				}
			}
		}
	}

	// une case dans la zone de recherche, mais pas le nid
	private Position positionAuHasard() {
		int r = this.parametres.rayonRecherche();
		Position nid = this.colonie.getNid();
		Position p;
		do {
			int x = nid.getX() + this.hasard.nextInt(2 * r + 1) - r;
			int y = nid.getY() + this.hasard.nextInt(2 * r + 1) - r;
			p = new Position(x, y);
		} while (p.equals(nid) || !this.colonie.getTerrain().estDansLaGrille(p));
		return p;
	}

	public void unPas() {
		this.pas++;
		this.colonie.unPas();
		if (this.pas % this.parametres.pasParJour == 0) {
			this.colonie.unJour();
			this.nouvelleSource();
		}
	}

	// les ressources de l'environnement se renouvellent de temps en temps
	private void nouvelleSource() {
		int n = this.parametres.joursNouvelleSource;
		if (n > 0 && this.colonie.getJour() % n == 0) {
			this.placerSource(this.positionAuHasard());
		}
	}

	public void avancerJours(int nbJours) {
		for (int i = 0; i < nbJours * this.parametres.pasParJour; i++) {
			this.unPas();
		}
	}

	public Colonie getColonie() {
		return this.colonie;
	}
}
