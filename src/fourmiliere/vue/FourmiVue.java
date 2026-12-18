package fourmiliere.vue;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;

import fourmiliere.modele.Fourmi;
import nicellipse.component.NiEllipse;

// un rond qui représente une fourmi adulte, la couleur dépend de la catégorie
// la vue est créée une seule fois puis on la met à jour (comme SomethingView dans l'exemple MovingThings)
public class FourmiVue extends NiEllipse {
	private static final long serialVersionUID = 1L;
	private Fourmi fourmi;

	public FourmiVue(Fourmi fourmi) {
		this.fourmi = fourmi;
		this.setDimension(new Dimension(VueGraphique.TAILLE, VueGraphique.TAILLE));
		this.fourmiAChange();
	}

	// on relit la fourmi : nouvelle position et peut-être nouvelle couleur
	public void fourmiAChange() {
		this.setBackground(this.couleur());
		this.setLocation(new Point(this.fourmi.getPosition().getX() * VueGraphique.TAILLE, this.fourmi.getPosition().getY() * VueGraphique.TAILLE));
	}

	private Color couleur() {
		String categorie = this.fourmi.getNomCategorie();
		if (categorie.equals("Reine")) {
			return Color.magenta;
		}
		if (categorie.equals("Soldat")) {
			return Color.red;
		}
		if (categorie.equals("Sexuée")) {
			return Color.yellow;
		}
		// une ouvrière qui rapporte de la nourriture est en orange
		if (this.fourmi.getNomActivite().equals("Retour au nid")) {
			return Color.orange;
		}
		return Color.black;
	}
}