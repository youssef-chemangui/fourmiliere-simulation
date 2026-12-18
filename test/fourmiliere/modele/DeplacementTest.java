package fourmiliere.modele;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// tests des déplacements des fourmis sur la grille
public class DeplacementTest {
	private Parametres p;
	private Colonie colonie;

	@BeforeEach
	public void initialiser() {
		this.p = new Parametres();
		this.colonie = new Colonie(this.p, new Random(1));
	}

	private Fourmi ajouter(Stade stade) {
		Fourmi f = new Fourmi(stade, this.colonie.getNid());
		this.colonie.ajouter(f);
		return f;
	}

	@Test
	public void lesFourmisImmaturesEtLaReineNeBougentPas() {
		Fourmi oeuf = this.ajouter(new Oeuf());
		Fourmi larve = this.ajouter(new Larve());
		Fourmi reine = this.ajouter(new Adulte(new Reine()));
		for (int i = 0; i < 20; i++) {
			this.colonie.unPas();
		}
		assertEquals(this.colonie.getNid(), oeuf.getPosition());
		assertEquals(this.colonie.getNid(), larve.getPosition());
		assertEquals(this.colonie.getNid(), reine.getPosition());
	}

	@Test
	public void uneOuvriereBouge() {
		Fourmi f = this.ajouter(new Adulte(new Ouvriere()));
		this.colonie.unPas();
		assertNotEquals(this.colonie.getNid(), f.getPosition());
	}

	@Test
	public void lOuvriereResteDansLaZoneDeRecherche() {
		Fourmi f = this.ajouter(new Adulte(new Ouvriere()));
		for (int i = 0; i < 2000; i++) {
			this.colonie.unPas();
			assertTrue(f.getPosition().distance(this.colonie.getNid()) <= this.p.rayonRecherche());
		}
	}

	@Test
	public void leSoldatResteProcheDuNid() {
		Fourmi f = this.ajouter(new Adulte(new Soldat()));
		for (int i = 0; i < 2000; i++) {
			this.colonie.unPas();
			assertTrue(f.getPosition().distance(this.colonie.getNid()) <= this.p.rayonSoldat());
		}
	}

	@Test
	public void uneFourmiNeVaJamaisSurUnObstacle() {
		Terrain t = this.colonie.getTerrain();
		Position nid = this.colonie.getNid();
		// on entoure presque le nid d'obstacles : il ne reste qu'une sortie à droite
		for (int dx = -1; dx <= 1; dx++) {
			for (int dy = -1; dy <= 1; dy++) {
				if (!(dx == 0 && dy == 0) && !(dx == 1 && dy == 0)) {
					t.ajouterObstacle(new Position(nid.getX() + dx, nid.getY() + dy));
				}
			}
		}
		Fourmi f = this.ajouter(new Adulte(new Ouvriere()));
		this.colonie.unPas();
		assertEquals(new Position(nid.getX() + 1, nid.getY()), f.getPosition());
		for (int i = 0; i < 500; i++) {
			this.colonie.unPas();
			assertTrue(t.getCellule(f.getPosition()).estAccessible());
		}
	}

	@Test
	public void unDeplacementNeChangePasLaFourmi() {
		Fourmi f = this.ajouter(new Adulte(new Ouvriere()));
		for (int i = 0; i < 10; i++) {
			this.colonie.unPas();
		}
		assertSame(f, this.colonie.getFourmis().get(0));
	}
}
