package fourmiliere.modele;

public class Larve extends Stade {

	@Override
	public String getNom() {
		return "Larve";
	}

	// les larves sont les seules à manger avant l'âge adulte
	@Override
	public int besoin(Parametres p) {
		return p.besoinLarve;
	}

	@Override
	public int duree(Parametres p) {
		return p.dureeLarve;
	}

	@Override
	public Stade suivant(Colonie c) {
		return new Nymphe();
	}
}
