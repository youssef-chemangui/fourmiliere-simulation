package fourmiliere.modele;

// l'ouvrière fait ce que lui dit son activité du moment
public class Ouvriere extends Categorie {
	private Activite activite = new Exploration();

	@Override
	public String getNom() {
		return "Ouvrière";
	}

	@Override
	public int dureeDeVie(Parametres p) {
		return p.vieOuvriere;
	}

	// l'activité renvoie l'activité suivante (elle-même ou une autre)
	@Override
	public void unPas(Fourmi f, Colonie c) {
		this.activite = this.activite.agir(f, c);
	}

	@Override
	public String getNomActivite() {
		return this.activite.getNom();
	}

	public Activite getActivite() {
		return this.activite;
	}
}