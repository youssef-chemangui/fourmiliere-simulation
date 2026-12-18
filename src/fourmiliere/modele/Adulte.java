package fourmiliere.modele;

// le stade adulte délègue presque tout à sa catégorie
public class Adulte extends Stade {
	private Categorie categorie;

	public Adulte(Categorie categorie) {
		this.categorie = categorie;
	}

	@Override
	public String getNom() {
		return "Adulte";
	}

	@Override
	public int besoin(Parametres p) {
		return this.categorie.besoin(p);
	}

	// pour un adulte la durée du stade c'est sa durée de vie
	// (comptée à partir du passage adulte)
	@Override
	public int duree(Parametres p) {
		return this.categorie.dureeDeVie(p);
	}

	// pas de stade après adulte : à la fin la fourmi meurt
	@Override
	public Stade suivant(Colonie c) {
		return null;
	}

	@Override
	public void unJour(Fourmi f, Colonie c) {
		super.unJour(f, c);
		if (f.estVivante()) {
			this.categorie.unJour(f, c);
		}
	}

	@Override
	public void unPas(Fourmi f, Colonie c) {
		this.categorie.unPas(f, c);
	}

	@Override
	public String getNomCategorie() {
		return this.categorie.getNom();
	}

	@Override
	public String getNomActivite() {
		return this.categorie.getNomActivite();
	}

	public Categorie getCategorie() {
		return this.categorie;
	}
}
