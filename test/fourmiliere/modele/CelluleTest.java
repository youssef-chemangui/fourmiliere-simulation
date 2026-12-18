package fourmiliere.modele;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

import org.junit.jupiter.api.Test;

// tests de la nourriture posée sur les cases du terrain
public class CelluleTest {

	@Test
	public void auDepartUneCaseEstVide() {
		Cellule c = new Cellule();
		assertEquals(0, c.getNourriture());
		assertTrue(c.estAccessible());
	}

	@Test
	public void onPrendCeQuOnDemande() {
		Cellule c = new Cellule();
		c.ajouterNourriture(30);
		assertEquals(10, c.prendreNourriture(10));
		assertEquals(20, c.getNourriture());
	}

	@Test
	public void onNePrendPasPlusQueCeQuIlYA() {
		Cellule c = new Cellule();
		c.ajouterNourriture(4);
		assertEquals(4, c.prendreNourriture(10));
		assertEquals(0, c.getNourriture());
		// une case vide ne donne plus rien
		assertEquals(0, c.prendreNourriture(10));
	}

	@Test
	public void leTerrainPoseLaNourritureSurLaBonneCase() {
		Terrain t = new Terrain(10, 10, new Random(1));
		t.ajouterNourriture(new Position(3, 4), 30);
		assertEquals(30, t.getCellule(new Position(3, 4)).getNourriture());
		assertEquals(0, t.getCellule(new Position(4, 4)).getNourriture());
	}

	@Test
	public void uneCaseAvecDeLaNourritureResteAccessible() {
		Terrain t = new Terrain(10, 10, new Random(1));
		t.ajouterNourriture(new Position(3, 4), 30);
		assertTrue(t.estAccessible(new Position(3, 4)));
	}
}
