package fourmiliere.modele;

// le soldat patrouille au hasard autour du nid
public class Soldat extends Categorie {

	@Override
	public String getNom() {
		return "Soldat";
	}

	@Override
	public int dureeDeVie(Parametres p) {
		return p.vieSoldat;
	}

	@Override
	public void unPas(Fourmi f, Colonie c) {
		Position p = c.getTerrain().voisinAuHasard(f.getPosition(), c.getNid(), c.getParametres().rayonSoldat());
		f.deplacer(p);
	}
}
