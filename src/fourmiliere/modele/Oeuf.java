package fourmiliere.modele;

public class Oeuf extends Stade {

	@Override
	public String getNom() {
		return "Oeuf";
	}

	@Override
	public int besoin(Parametres p) {
		return 0;
	}

	@Override
	public int duree(Parametres p) {
		return p.dureeOeuf;
	}

	@Override
	public Stade suivant(Colonie c) {
		return new Larve();
	}
}
