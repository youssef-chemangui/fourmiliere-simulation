package fourmiliere.vue;

import java.awt.Color;
import java.awt.Dimension;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import javax.swing.JLabel;

import fourmiliere.modele.Cellule;
import fourmiliere.modele.Colonie;
import fourmiliere.modele.Fourmi;
import fourmiliere.modele.Position;
import fourmiliere.modele.Terrain;
import nicellipse.component.NiRectangle;

// vue 2D avec Nicellipse : elle interroge le modèle à chaque mise à jour
// on ne recrée pas tout : chaque fourmi garde sa FourmiVue et on la déplace,
// le nid et les obstacles sont dessinés une seule fois au début
public class VueGraphique {
	// taille d'une cellule en pixels
	public static final int TAILLE = 12;
	private Colonie colonie;
	private NiRectangle zone;
	private JLabel infos;
	// une vue par fourmi adulte, gardée d'une mise à jour à l'autre
	private Map<Fourmi, FourmiVue> vuesFourmis = new HashMap<>();
	// les cases qui peuvent changer (nourriture), null quand il n'y a rien à dessiner
	private NiRectangle[][] cases;

	public VueGraphique(Colonie colonie) {
		this.colonie = colonie;
		Terrain t = colonie.getTerrain();
		this.zone = new NiRectangle();
		Dimension dim = new Dimension(t.getLargeur() * TAILLE, t.getHauteur() * TAILLE);
		this.zone.setDimension(dim);
		this.zone.setPreferredSize(dim);
		this.zone.setBackground(new Color(225, 210, 170));
		this.cases = new NiRectangle[t.getLargeur()][t.getHauteur()];
		this.infos = new JLabel();
		this.dessinerDecor();
		this.miseAJour();
	}

	// le nid et les obstacles ne changent jamais : on les dessine une seule fois
	private void dessinerDecor() {
		Terrain t = this.colonie.getTerrain();
		this.zone.add(this.nouvelleCase(this.colonie.getNid(), new Color(120, 70, 30)));
		for (int x = 0; x < t.getLargeur(); x++) {
			for (int y = 0; y < t.getHauteur(); y++) {
				Position p = new Position(x, y);
				if (!t.getCellule(p).estAccessible()) {
					this.zone.add(this.nouvelleCase(p, Color.gray));
				}
			}
		}
	}

	public void miseAJour() {
		this.mettreAJourFourmis();
		this.mettreAJourCases();
		this.infos.setText("Jour " + this.colonie.getJour() + "   Population : " + this.colonie.getPopulation()
				+ "   Nourriture : " + this.colonie.getNourriture()
				+ "   Ouvrières : " + this.colonie.compterCategorie("Ouvrière")
				+ "   Soldats : " + this.colonie.compterCategorie("Soldat"));
		this.zone.repaint();
	}

	// on ne dessine que les adultes vivants, les oeufs larves et nymphes sont dans le nid
	private void mettreAJourFourmis() {
		Set<Fourmi> adultes = new HashSet<>();
		for (Fourmi f : this.colonie.getFourmis()) {
			if (f.estVivante() && f.getNomStade().equals("Adulte")) {
				adultes.add(f);
				FourmiVue v = this.vuesFourmis.get(f);
				if (v == null) {
					// nouvelle adulte : on crée sa vue une seule fois
					// les fourmis sont au début de la zone, comme ça elles sont dessinées au dessus des cases
					v = new FourmiVue(f);
					this.zone.add(v, this.vuesFourmis.size());
					this.vuesFourmis.put(f, v);
				} else {
					// fourmi déjà connue : on la déplace seulement
					v.fourmiAChange();
				}
			}
		}
		// les fourmis mortes ne sont plus là : on enlève leur vue
		Iterator<Fourmi> it = this.vuesFourmis.keySet().iterator();
		while (it.hasNext()) {
			Fourmi f = it.next();
			if (!adultes.contains(f)) {
				this.zone.remove(this.vuesFourmis.get(f));
				it.remove();
			}
		}
	}

	// une case de nourriture apparaît, change ou disparaît
	private void mettreAJourCases() {
		Terrain t = this.colonie.getTerrain();
		for (int x = 0; x < t.getLargeur(); x++) {
			for (int y = 0; y < t.getHauteur(); y++) {
				Position p = new Position(x, y);
				Color couleur = this.couleurCase(t.getCellule(p));
				NiRectangle r = this.cases[x][y];
				if (couleur == null && r != null) {
					this.zone.remove(r);
					this.cases[x][y] = null;
				} else if (couleur != null && r == null) {
					this.cases[x][y] = this.nouvelleCase(p, couleur);
					this.zone.add(this.cases[x][y]);
				} else if (couleur != null) {
					r.setBackground(couleur);
				}
			}
		}
	}

	// la couleur d'une case qui peut changer, ou null s'il n'y a rien à dessiner
	private Color couleurCase(Cellule c) {
		if (c.estAccessible() && c.getNourriture() > 0) {
			return new Color(60, 170, 60);
		}
		return null;
	}

	private NiRectangle nouvelleCase(Position p, Color couleur) {
		NiRectangle r = new NiRectangle();
		r.setBounds(p.getX() * TAILLE, p.getY() * TAILLE, TAILLE, TAILLE);
		r.setBackground(couleur);
		return r;
	}

	public NiRectangle getZone() {
		return this.zone;
	}

	public JLabel getInfos() {
		return this.infos;
	}
}