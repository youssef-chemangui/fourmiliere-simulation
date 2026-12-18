package fourmiliere.modele;

// un stade de développement : chaque stade a son propre comportement
public abstract class Stade {
	// nombre de jours passés dans ce stade
	protected int jours = 0;

	public abstract String getNom();

	public abstract int besoin(Parametres p);

	// combien de jours on reste dans ce stade
	public abstract int duree(Parametres p);

	// le stade d'après, ou null s'il n'y en a pas (la fourmi meurt)
	public abstract Stade suivant(Colonie c);

	// règle commune à tous les stades : au bout de la durée on passe au suivant
	public void unJour(Fourmi f, Colonie c) {
		this.jours++;
		if (this.jours >= this.duree(c.getParametres())) {
			Stade prochain = this.suivant(c);
			if (prochain == null) {
				f.mourir();
			} else {
				f.changerStade(prochain);
				c.noterChangement();
			}
		}
	}

	// par défaut une fourmi ne bouge pas (oeuf, larve, nymphe)
	public void unPas(Fourmi f, Colonie c) {
	}

	// seul un adulte a une catégorie et une activité
	public String getNomCategorie() {
		return "";
	}

	public String getNomActivite() {
		return "";
	}

	public int getJours() {
		return this.jours;
	}
}
