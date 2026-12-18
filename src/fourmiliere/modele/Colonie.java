package fourmiliere.modele;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

// la colonie : ses fourmis, sa réserve de nourriture, son nid et son terrain
// elle ne fait aucun affichage, les vues viennent lire ses informations
public class Colonie {
	private List<Fourmi> fourmis = new ArrayList<>();
	private Parametres parametres;
	private Terrain terrain;
	private Position nid;
	private Random hasard;
	private int nourriture;
	private int jour = 0;

	// compteurs depuis le début (la vue texte fait la différence entre deux bilans)
	private int naissances = 0;
	private int changements = 0;
	private int deces = 0;
	private int mortsDeFaim = 0;

	public Colonie(Parametres parametres, Random hasard) {
		this.parametres = parametres;
		this.hasard = hasard;
		this.terrain = new Terrain(parametres.largeur, parametres.hauteur, hasard);
		this.nid = new Position(parametres.largeur / 2, parametres.hauteur / 2);
		this.nourriture = parametres.nourritureDepart;
	}

	public Colonie(Parametres parametres) {
		this(parametres, new Random());
	}

	public void ajouter(Fourmi f) {
		this.fourmis.add(f);
	}

	// la reine pond des oeufs au nid
	public void pondre(int nombre) {
		for (int i = 0; i < nombre; i++) {
			this.ajouter(new Fourmi(new Oeuf(), this.nid));
			this.naissances++;
		}
	}

	// tirage au hasard selon les pourcentages des paramètres
	public Categorie choisirCategorie() {
		int tirage = this.hasard.nextInt(100);
		if (tirage < this.parametres.pourcentSoldats) {
			return new Soldat();
		}
		if (tirage < this.parametres.pourcentSoldats + this.parametres.pourcentSexuees) {
			return new Sexuee();
		}
		return new Ouvriere();
	}

	// un jour : chaque fourmi vieillit et agit, puis tout le monde mange
	public void unJour() {
		this.jour++;
		// on parcourt une copie car la reine ajoute des oeufs pendant la boucle
		for (Fourmi f : new ArrayList<>(this.fourmis)) {
			f.unJour(this);
		}
		this.nourrir();
		this.retirerMortes();
	}

	// un pas de déplacement
	public void unPas() {
		for (Fourmi f : this.fourmis) {
			f.unPas(this);
		}
	}

	// chaque fourmi prend sa part dans la réserve
	// s'il n'y en a plus assez elle jeûne, et au bout de quelques jours elle meurt de faim
	private void nourrir() {
		for (Fourmi f : this.fourmis) {
			if (f.estVivante()) {
				int besoin = f.besoin(this.parametres);
				if (besoin <= this.nourriture) {
					this.nourriture -= besoin;
					f.manger();
				} else {
					f.jeuner(this.parametres.resistanceFaim);
					if (!f.estVivante()) {
						this.mortsDeFaim++;
					}
				}
			}
		}
	}

	private void retirerMortes() {
		Iterator<Fourmi> it = this.fourmis.iterator();
		while (it.hasNext()) {
			if (!it.next().estVivante()) {
				it.remove();
				this.deces++;
			}
		}
	}

	void noterChangement() {
		this.changements++;
	}

	public void ajouterNourriture(int quantite) {
		this.nourriture += quantite;
	}

	public int compterStade(String nom) {
		int n = 0;
		for (Fourmi f : this.fourmis) {
			if (f.getNomStade().equals(nom)) {
				n++;
			}
		}
		return n;
	}

	public int compterCategorie(String nom) {
		int n = 0;
		for (Fourmi f : this.fourmis) {
			if (f.getNomCategorie().equals(nom)) {
				n++;
			}
		}
		return n;
	}

	// liste en lecture seule pour que les vues ne puissent rien modifier
	public List<Fourmi> getFourmis() {
		return Collections.unmodifiableList(this.fourmis);
	}

	public int getPopulation() {
		return this.fourmis.size();
	}

	public Parametres getParametres() {
		return this.parametres;
	}

	public Terrain getTerrain() {
		return this.terrain;
	}

	public Position getNid() {
		return this.nid;
	}

	public int getNourriture() {
		return this.nourriture;
	}

	public int getJour() {
		return this.jour;
	}

	public int getNaissances() {
		return this.naissances;
	}

	public int getChangements() {
		return this.changements;
	}

	public int getDeces() {
		return this.deces;
	}

	public int getMortsDeFaim() {
		return this.mortsDeFaim;
	}
}
