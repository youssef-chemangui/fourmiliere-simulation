package fourmiliere.modele;

import java.util.List;

// l'ouvrière refait son chemin à l'envers pour ramener sa charge au nid
public class RetourNid implements Activite {
	private List<Position> chemin;
	private int charge;

	public RetourNid(List<Position> chemin, int charge) {
		this.chemin = chemin;
		this.charge = charge;
	}

	@Override
	public String getNom() {
		return "Retour au nid";
	}

	@Override
	public Activite agir(Fourmi f, Colonie c) {
		if (this.chemin.isEmpty()) {
			// on est arrivé au nid
			c.ajouterNourriture(this.charge);
			return new Exploration();
		}
		Position precedente = this.chemin.remove(this.chemin.size() - 1);
		f.deplacer(precedente);
		return this;
	}

	public int getCharge() {
		return this.charge;
	}
}