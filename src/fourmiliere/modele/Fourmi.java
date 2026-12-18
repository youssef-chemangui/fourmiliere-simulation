package fourmiliere.modele;

// un individu de la colonie
// c'est toujours le même objet de l'oeuf jusqu'à la mort, seul son stade change
public class Fourmi {
	private static int prochainId = 1;

	private int age = 0;
	private Stade stade;
	private boolean vivante = true;
	private int joursSansManger = 0;
	private Position position;

	public Fourmi(Stade stade, Position position) {
		this.stade = stade;
		this.position = position;
	}

	// chaque jour la fourmi vieillit et son stade décide de ce qui se passe
	public void unJour(Colonie colonie) {
		if (this.vivante) {
			this.age++;
			this.stade.unJour(this, colonie);
		}
	}

	public void unPas(Colonie colonie) {
		if (this.vivante) {
			this.stade.unPas(this, colonie);
		}
	}

	public int besoin(Parametres p) {
		return this.stade.besoin(p);
	}

	// ces méthodes ne sont pas publiques : seul le modèle peut modifier une fourmi
	void changerStade(Stade nouveau) {
		this.stade = nouveau;
	}

	void manger() {
		this.joursSansManger = 0;
	}

	// au delà de resistance jours sans manger la fourmi meurt
	void jeuner(int resistance) {
		this.joursSansManger++;
		if (this.joursSansManger > resistance) {
			this.mourir();
		}
	}

	void mourir() {
		this.vivante = false;
	}

	void deplacer(Position p) {
		this.position = p;
	}

	public int getAge() {
		return this.age;
	}

	public int getJoursSansManger() {
		return this.joursSansManger;
	}

	public boolean estVivante() {
		return this.vivante;
	}

	public Position getPosition() {
		return this.position;
	}

	public String getNomStade() {
		return this.stade.getNom();
	}

	public String getNomCategorie() {
		return this.stade.getNomCategorie();
	}
	

	// seule une ouvrière a une activité (exploration ou retour au nid)
	public String getNomActivite() {
		return this.stade.getNomActivite();
	}
}
