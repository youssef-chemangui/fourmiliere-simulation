package fourmiliere.vue;

import fourmiliere.modele.Colonie;

// vue console : affiche un bilan de la colonie
// elle retient les compteurs du dernier bilan pour afficher ce qui s'est passé entre les deux
public class VueTexte {
	private Colonie colonie;
	private int naissancesAvant = 0;
	private int changementsAvant = 0;
	private int decesAvant = 0;
	private int faimAvant = 0;

	public VueTexte(Colonie colonie) {
		this.colonie = colonie;
	}

	public void afficherBilan() {
		Colonie c = this.colonie;
		System.out.println("--- Jour " + c.getJour() + " ---");
		System.out.println("Population : " + c.getPopulation() + "   Nourriture : " + c.getNourriture());
		System.out.println("Stades     : oeufs " + c.compterStade("Oeuf") + ", larves " + c.compterStade("Larve")
				+ ", nymphes " + c.compterStade("Nymphe") + ", adultes " + c.compterStade("Adulte"));
		System.out.println("Catégories : reine " + c.compterCategorie("Reine") + ", ouvrières " + c.compterCategorie("Ouvrière")
				+ ", soldats " + c.compterCategorie("Soldat") + ", sexuées " + c.compterCategorie("Sexuée"));
		System.out.println("Depuis le dernier bilan : " + (c.getNaissances() - this.naissancesAvant) + " naissances, "
				+ (c.getChangements() - this.changementsAvant) + " changements de stade, "
				+ (c.getDeces() - this.decesAvant) + " décès (dont " + (c.getMortsDeFaim() - this.faimAvant) + " de faim)");
		this.naissancesAvant = c.getNaissances();
		this.changementsAvant = c.getChangements();
		this.decesAvant = c.getDeces();
		this.faimAvant = c.getMortsDeFaim();
	}
}
