package fourmiliere.modele;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// tests de l'étape 1 : création des fourmis et composition de la colonie
public class CycleDeVieTest {
	private Parametres p;
	private Colonie colonie;

	@BeforeEach
	public void initialiser() {
		this.p = new Parametres();
		this.colonie = new Colonie(this.p);
	}

	@Test
	public void uneNouvelleFourmiEstUnOeuf() {
		Fourmi f = new Fourmi(new Oeuf(), this.colonie.getNid());
		assertEquals("Oeuf", f.getNomStade());
		assertEquals(0, f.getAge());
		assertEquals("", f.getNomCategorie());
	}

	@Test
	public void deuxFourmisSontDeuxObjetsDifferents() {
		Fourmi a = new Fourmi(new Oeuf(), this.colonie.getNid());
		Fourmi b = new Fourmi(new Oeuf(), this.colonie.getNid());
		assertNotSame(a, b);
	}

	@Test
	public void unAdulteASaCategorie() {
		Fourmi f = new Fourmi(new Adulte(new Soldat()), this.colonie.getNid());
		assertEquals("Adulte", f.getNomStade());
		assertEquals("Soldat", f.getNomCategorie());
	}

	@Test
	public void laDureeDeVieDependDeLaCategorie() {
		assertEquals(this.p.vieReine, new Reine().dureeDeVie(this.p));
		assertEquals(this.p.vieOuvriere, new Ouvriere().dureeDeVie(this.p));
		assertEquals(this.p.vieSoldat, new Soldat().dureeDeVie(this.p));
		assertEquals(this.p.vieSexuee, new Sexuee().dureeDeVie(this.p));
	}

	@Test
	public void leBilanCompteParStadeEtParCategorie() {
		this.colonie.ajouter(new Fourmi(new Oeuf(), this.colonie.getNid()));
		this.colonie.ajouter(new Fourmi(new Oeuf(), this.colonie.getNid()));
		this.colonie.ajouter(new Fourmi(new Larve(), this.colonie.getNid()));
		this.colonie.ajouter(new Fourmi(new Adulte(new Reine()), this.colonie.getNid()));
		this.colonie.ajouter(new Fourmi(new Adulte(new Soldat()), this.colonie.getNid()));
		assertEquals(2, this.colonie.compterStade("Oeuf"));
		assertEquals(1, this.colonie.compterStade("Larve"));
		assertEquals(2, this.colonie.compterStade("Adulte"));
		assertEquals(1, this.colonie.compterCategorie("Reine"));
		assertEquals(1, this.colonie.compterCategorie("Soldat"));
		assertEquals(5, this.colonie.getPopulation());
	}

	@Test
	public void lesVuesNePeuventPasModifierLaListe() {
		this.colonie.ajouter(new Fourmi(new Oeuf(), this.colonie.getNid()));
		assertThrows(UnsupportedOperationException.class, () -> this.colonie.getFourmis().clear());
	}
}