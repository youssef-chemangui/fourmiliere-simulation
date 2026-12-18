package fourmiliere.modele;

// ce que fait une ouvrière à un instant donné
// agir() renvoie l'activité à faire au pas suivant
public interface Activite {

	String getNom();

	Activite agir(Fourmi f, Colonie c);
}