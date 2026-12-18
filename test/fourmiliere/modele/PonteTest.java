package fourmiliere.modele;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// tests de la ponte et du choix de la catégorie des nouveaux adultes
public class PonteTest {
	private Parametres p;
	private Colonie colonie;

	@BeforeEach
	public void initialiser() {
		this.p = new Parametres();
		this.p.nourritureDepart = 1000;
		this.colonie = new Colonie(this.p, new Random(1));
	}

	@Test
	public void laReinePondSIlYAAssezDeNourriture() {
		this.colonie.ajouter(new Fourmi(new Adulte(new Reine()), this.colonie.getNid()));
		this.colonie.unJour();
		assertEquals(this.p.oeufsParJour, this.colonie.compterStade("Oeuf"));
		assertEquals(this.p.oeufsParJour, this.colonie.getNaissances());
	}

	@Test
	public void laReineNePondPasSousLeSeuil() {
		this.p.nourritureDepart = this.p.seuilPonte - 1;
		this.colonie = new Colonie(this.p, new Random(1));
		this.colonie.ajouter(new Fourmi(new Adulte(new Reine()), this.colonie.getNid()));
		this.colonie.unJour();
		assertEquals(0, this.colonie.compterStade("Oeuf"));
	}

	@Test
	public void lesOeufsSontPondusAuNid() {
		this.colonie.pondre(2);
		for (Fourmi f : this.colonie.getFourmis()) {
			assertEquals(this.colonie.getNid(), f.getPosition());
		}
	}

	@Test
	public void lesCategoriesSuiventLesPourcentages() {
		this.p.pourcentSoldats = 100;
		assertEquals("Soldat", this.colonie.choisirCategorie().getNom());
		this.p.pourcentSoldats = 0;
		this.p.pourcentSexuees = 100;
		assertEquals("Sexuée", this.colonie.choisirCategorie().getNom());
		this.p.pourcentSexuees = 0;
		assertEquals("Ouvrière", this.colonie.choisirCategorie().getNom());
	}
}
