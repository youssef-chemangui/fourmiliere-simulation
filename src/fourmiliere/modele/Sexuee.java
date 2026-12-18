package fourmiliere.modele;

public class Sexuee extends Categorie {

	@Override
	public String getNom() {
		return "Sexuée";
	}

	@Override
	public int dureeDeVie(Parametres p) {
		return p.vieSexuee;
	}
}