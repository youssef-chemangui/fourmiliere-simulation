package fourmiliere.modele;

public class Reine extends Categorie {

	@Override
	public String getNom() {
		return "Reine";
	}

	@Override
	public int dureeDeVie(Parametres p) {
		return p.vieReine;
	}

	@Override
	public int besoin(Parametres p) {
		return p.besoinReine;
	}

	// la reine pond tous les jours s'il y a assez de réserves
	@Override
	public void unJour(Fourmi f, Colonie c) {
		if (c.getNourriture() >= c.getParametres().seuilPonte) {
			c.pondre(c.getParametres().oeufsParJour);
		}
	}
}