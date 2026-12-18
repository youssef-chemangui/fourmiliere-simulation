package fourmiliere.modele;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// tests de l'alimentation et de la mort de faim
public class NourritureTest {
	private Parametres p;
	private Colonie colonie;

	@BeforeEach
	public void initialiser() {
		this.p = new Parametres();
		this.p.nourritureDepart = 1000;
		this.colonie = new Colonie(this.p, new Random(1));
	}

	private void passerJours(int n) {
		for (int i = 0; i < n; i++) {
			this.colonie.unJour();
		}
	}

	@Test
	public void lesBesoinsDependentDuStadeEtDeLaCategorie() {
		assertEquals(0, new Fourmi(new Oeuf(), this.colonie.getNid()).besoin(this.p));
		assertEquals(this.p.besoinLarve, new Fourmi(new Larve(), this.colonie.getNid()).besoin(this.p));
		assertEquals(0, new Fourmi(new Nymphe(), this.colonie.getNid()).besoin(this.p));
		assertEquals(this.p.besoinReine, new Fourmi(new Adulte(new Reine()), this.colonie.getNid()).besoin(this.p));
		assertEquals(this.p.besoinAdulte, new Fourmi(new Adulte(new Soldat()), this.colonie.getNid()).besoin(this.p));
	}

	@Test
	public void laColonieMangeDansSaReserve() {
		this.colonie.ajouter(new Fourmi(new Larve(), this.colonie.getNid()));
		this.colonie.ajouter(new Fourmi(new Adulte(new Ouvriere()), this.colonie.getNid()));
		this.passerJours(1);
		assertEquals(1000 - this.p.besoinLarve - this.p.besoinAdulte, this.colonie.getNourriture());
	}

	@Test
	public void sansNourritureUneFourmiMeurtDeFaim() {
		this.p.nourritureDepart = 0;
		this.colonie = new Colonie(this.p, new Random(1));
		Fourmi f = new Fourmi(new Adulte(new Ouvriere()), this.colonie.getNid());
		this.colonie.ajouter(f);
		// elle tient resistanceFaim jours puis meurt le jour d'après
		this.passerJours(this.p.resistanceFaim);
		assertTrue(f.estVivante());
		this.passerJours(1);
		assertFalse(f.estVivante());
		assertEquals(1, this.colonie.getMortsDeFaim());
		assertEquals(1, this.colonie.getDeces());
	}

	@Test
	public void mangerRemetLeCompteurDeFaimAZero() {
		this.p.nourritureDepart = 0;
		this.colonie = new Colonie(this.p, new Random(1));
		Fourmi f = new Fourmi(new Adulte(new Ouvriere()), this.colonie.getNid());
		this.colonie.ajouter(f);
		this.passerJours(2);
		assertEquals(2, f.getJoursSansManger());
		this.colonie.ajouterNourriture(10);
		this.passerJours(1);
		assertEquals(0, f.getJoursSansManger());
	}

	@Test
	public void unOeufNeMangePasDoncNeMeurtPasDeFaim() {
		this.p.nourritureDepart = 0;
		this.colonie = new Colonie(this.p, new Random(1));
		Fourmi f = new Fourmi(new Oeuf(), this.colonie.getNid());
		this.colonie.ajouter(f);
		this.passerJours(this.p.dureeOeuf - 1);
		assertTrue(f.estVivante());
	}
}
