package fourmiliere.modele;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// tests des stades : transitions, identité conservée, mort de vieillesse
public class StadeTest {
	private Parametres p;
	private Colonie colonie;

	@BeforeEach
	public void initialiser() {
		this.p = new Parametres();
		this.p.nourritureDepart = 1000;
		// tous les nouveaux adultes deviennent ouvrières pour que les tests soient sûrs
		this.p.pourcentSoldats = 0;
		this.p.pourcentSexuees = 0;
		this.colonie = new Colonie(this.p, new Random(1));
	}

	private Fourmi nouvelOeuf() {
		Fourmi f = new Fourmi(new Oeuf(), this.colonie.getNid());
		this.colonie.ajouter(f);
		return f;
	}

	private void passerJours(int n) {
		for (int i = 0; i < n; i++) {
			this.colonie.unJour();
		}
	}

	@Test
	public void loeufResteOeufJusquaLaFinDeSaDuree() {
		Fourmi f = this.nouvelOeuf();
		this.passerJours(this.p.dureeOeuf - 1);
		assertEquals("Oeuf", f.getNomStade());
		this.passerJours(1);
		assertEquals("Larve", f.getNomStade());
	}

	@Test
	public void cycleCompletJusquaAdulte() {
		Fourmi f = this.nouvelOeuf();
		this.passerJours(this.p.dureeOeuf);
		assertEquals("Larve", f.getNomStade());
		this.passerJours(this.p.dureeLarve);
		assertEquals("Nymphe", f.getNomStade());
		this.passerJours(this.p.dureeNymphe - 1);
		assertEquals("Nymphe", f.getNomStade());
		this.passerJours(1);
		assertEquals("Adulte", f.getNomStade());
		assertEquals("Ouvrière", f.getNomCategorie());
		assertEquals(3, this.colonie.getChangements());
	}

	@Test
	public void cestLaMemeFourmiApresLesChangementsDeStade() {
		Fourmi f = this.nouvelOeuf();
		this.passerJours(this.p.dureeOeuf + this.p.dureeLarve + this.p.dureeNymphe);
		// même objet dans la colonie et l'âge a continué de compter.
		assertSame(f, this.colonie.getFourmis().get(0));
		assertEquals(this.p.dureeOeuf + this.p.dureeLarve + this.p.dureeNymphe, f.getAge());
	}

	@Test
	public void lOuvriereMeurtAuBoutDeSaDureeDeVie() {
		Fourmi f = new Fourmi(new Adulte(new Ouvriere()), this.colonie.getNid());
		this.colonie.ajouter(f);
		this.passerJours(this.p.vieOuvriere - 1);
		assertTrue(f.estVivante());
		this.passerJours(1);
		assertFalse(f.estVivante());
		// elle a été retirée de la colonie et comptée dans les décès
		assertEquals(0, this.colonie.getPopulation());
		assertEquals(1, this.colonie.getDeces());
		assertEquals(0, this.colonie.getMortsDeFaim());
	}

	@Test
	public void laDureeDeVieDependDeLaCategorie() {
		Fourmi soldat = new Fourmi(new Adulte(new Soldat()), this.colonie.getNid());
		Fourmi ouvriere = new Fourmi(new Adulte(new Ouvriere()), this.colonie.getNid());
		this.colonie.ajouter(soldat);
		this.colonie.ajouter(ouvriere);
		this.passerJours(this.p.vieSoldat);
		assertFalse(soldat.estVivante());
		assertTrue(ouvriere.estVivante());
	}
}
