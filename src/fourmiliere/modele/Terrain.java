package fourmiliere.modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// la grille de l'environnement autour du nid
public class Terrain {
	private Cellule[][] cellules;
	private Random hasard;

	public Terrain(int largeur, int hauteur, Random hasard) {
		this.hasard = hasard;
		this.cellules = new Cellule[largeur][hauteur];
		for (int x = 0; x < largeur; x++) {
			for (int y = 0; y < hauteur; y++) {
				this.cellules[x][y] = new Cellule();
			}
		}
	}

	public int getLargeur() {
		return this.cellules.length;
	}

	public int getHauteur() {
		return this.cellules[0].length;
	}

	public boolean estDansLaGrille(Position p) {
		return p.getX() >= 0 && p.getX() < this.getLargeur() && p.getY() >= 0 && p.getY() < this.getHauteur();
	}

	public Cellule getCellule(Position p) {
		return this.cellules[p.getX()][p.getY()];
	}

	public boolean estAccessible(Position p) {
		return this.estDansLaGrille(p) && this.getCellule(p).estAccessible();
	}

	public void ajouterNourriture(Position p, int quantite) {
		this.getCellule(p).ajouterNourriture(quantite);
	}

	public void ajouterObstacle(Position p) {
		this.getCellule(p).bloquer();
	}

	// une case voisine accessible au hasard, sans s'éloigner du centre de plus de rayon
	// si aucune case ne convient la fourmi reste sur place
	public Position voisinAuHasard(Position p, Position centre, int rayon) {
		List<Position> possibles = new ArrayList<>();
		for (int dx = -1; dx <= 1; dx++) {
			for (int dy = -1; dy <= 1; dy++) {
				Position v = new Position(p.getX() + dx, p.getY() + dy);
				if (!v.equals(p) && this.estAccessible(v) && v.distance(centre) <= rayon) {
					possibles.add(v);
				}
			}
		}
		if (possibles.isEmpty()) {
			return p;
		}
		return possibles.get(this.hasard.nextInt(possibles.size()));
	}
}
