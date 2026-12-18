package fourmiliere.modele;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// tests de la recherche de nourriture par les ouvrières
public class ActiviteTest {
	private Parametres p;
	private Colonie colonie;

	@BeforeEach
	public void initialiser() {
		this.p = new Parametres();
		this.p.nourritureDepart = 0;
		this.colonie = new Colonie(this.p, new Random(1));
	}

	private Fourmi nouvelleOuvriere() {
		Fourmi f = new Fourmi(new Adulte(new Ouvriere()), this.colonie.getNid());
		this.colonie.ajouter(f);
		return f;
	}

	@Test
	public void uneOuvriereCommenceParExplorer() {
		Fourmi f = this.nouvelleOuvriere();
		assertEquals("Exploration", f.getNomActivite());
	}

	@Test
	public void lesAutresFourmisNOntPasDActivite() {
		Fourmi reine = new Fourmi(new Adulte(new Reine()), this.colonie.getNid());
		Fourmi larve = new Fourmi(new Larve(), this.colonie.getNid());
		assertEquals("", reine.getNomActivite());
		assertEquals("", larve.getNomActivite());
	}

	@Test
	public void lOuvrierePrendDeLaNourritureEtRentre() {
		Position nid = this.colonie.getNid();
		this.colonie.getTerrain().ajouterNourriture(nid, 100);
		Fourmi f = this.nouvelleOuvriere();
		this.colonie.unPas();
		assertEquals("Retour au nid", f.getNomActivite());
		assertEquals(100 - this.p.capaciteOuvriere, this.colonie.getTerrain().getCellule(nid).getNourriture());
		// elle est déjà au nid donc au pas suivant elle dépose sa charge
		this.colonie.unPas();
		assertEquals(this.p.capaciteOuvriere, this.colonie.getNourriture());
		assertEquals("Exploration", f.getNomActivite());
	}

	@Test
	public void elleNePrendPasPlusQueCeQuIlYA() {
		Position nid = this.colonie.getNid();
		this.colonie.getTerrain().ajouterNourriture(nid, 4);
		this.nouvelleOuvriere();
		this.colonie.unPas();
		this.colonie.unPas();
		assertEquals(4, this.colonie.getNourriture());
		assertEquals(0, this.colonie.getTerrain().getCellule(nid).getNourriture());
	}

	@Test
	public void leRetourSuitLeCheminJusquAuNid() {
		Fourmi f = this.nouvelleOuvriere();
		// elle explore un moment sur un terrain vide
		for (int i = 0; i < 30; i++) {
			this.colonie.unPas();
		}
		// on pose de la nourriture sous ses pattes
		this.colonie.getTerrain().ajouterNourriture(f.getPosition(), 50);
		this.colonie.unPas();
		assertEquals("Retour au nid", f.getNomActivite());
		// pendant le retour chaque pas va sur une case voisine
		int pas = 0;
		while (f.getNomActivite().equals("Retour au nid") && pas < 100) {
			Position avant = f.getPosition();
			this.colonie.unPas();
			assertTrue(avant.distance(f.getPosition()) <= 1);
			pas++;
		}
		assertEquals(this.colonie.getNid(), f.getPosition());
		assertEquals(this.p.capaciteOuvriere, this.colonie.getNourriture());
	}
}
