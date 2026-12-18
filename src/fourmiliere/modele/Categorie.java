package fourmiliere.modele;

// catégorie d'un adulte : reine, ouvrière, soldat ou sexuée
public abstract class Categorie {

	public abstract String getNom();

	public abstract int dureeDeVie(Parametres p);

	public int besoin(Parametres p) {
		return p.besoinAdulte;
	}

	// par défaut rien de spécial chaque jour
	public void unJour(Fourmi f, Colonie c) {
	}

	// par défaut l'adulte reste au nid
	public void unPas(Fourmi f, Colonie c) {
	}

	// seule l'ouvrière a une activité, pour les autres on renvoie une chaîne vide
	public String getNomActivite() {
		return "";
	}
}