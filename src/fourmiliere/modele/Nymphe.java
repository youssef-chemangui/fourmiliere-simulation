package fourmiliere.modele;

public class Nymphe extends Stade {

	@Override
	public String getNom() {
		return "Nymphe";
	}

	@Override
	public int besoin(Parametres p) {
		return 0;
	}

	@Override
	public int duree(Parametres p) {
		return p.dureeNymphe;
	}

	// c'est la colonie qui décide de la catégorie du nouvel adulte
	@Override
	public Stade suivant(Colonie c) {
		return new Adulte(c.choisirCategorie());
	}
}
