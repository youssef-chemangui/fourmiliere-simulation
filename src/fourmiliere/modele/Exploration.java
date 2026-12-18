package fourmiliere.modele;

import java.util.ArrayList;
import java.util.List;

// l'ouvrière se balade au hasard autour du nid en retenant son chemin
// quand elle tombe sur de la nourriture elle en prend et rentre
public class Exploration implements Activite {
	private List<Position> chemin = new ArrayList<>();

	@Override
	public String getNom() {
		return "Exploration";
	}

	@Override
	public Activite agir(Fourmi f, Colonie c) {
		Cellule ici = c.getTerrain().getCellule(f.getPosition());
		if (ici.getNourriture() > 0) {
			int prise = ici.prendreNourriture(c.getParametres().capaciteOuvriere);
			return new RetourNid(this.chemin, prise);
		}
		// si on repasse sur une case déjà dans le chemin on enlève la boucle, le retour sera plus court
		int i = this.chemin.indexOf(f.getPosition());
		if (i >= 0) {
			this.chemin.subList(i, this.chemin.size()).clear();
		}
		this.chemin.add(f.getPosition());
		Position suivante = c.getTerrain().voisinAuHasard(f.getPosition(), c.getNid(), c.getParametres().rayonRecherche());
		f.deplacer(suivante);
		return this;
	}

	public List<Position> getChemin() {
		return this.chemin;
	}
}