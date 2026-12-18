package fourmiliere.modele;

// une case du terrain : elle peut être bloquée ou avoir de la nourriture
public class Cellule {
	private int nourriture = 0;
	private boolean accessible = true;

	public int getNourriture() {
		return this.nourriture;
	}

	public boolean estAccessible() {
		return this.accessible;
	}

	void ajouterNourriture(int quantite) {
		this.nourriture += quantite;
	}

	// renvoie ce qui a vraiment été pris (il peut en rester moins que max)
	int prendreNourriture(int max) {
		int prise = Math.min(max, this.nourriture);
		this.nourriture -= prise;
		return prise;
	}

	void bloquer() {
		this.accessible = false;
	}
}
