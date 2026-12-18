package fourmiliere.modele;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// tests du terrain : grille, obstacles et choix d'une case voisine
public class TerrainTest {
	private Terrain terrain;
	private Position centre;

	@BeforeEach
	public void initialiser() {
		this.terrain = new Terrain(20, 10, new Random(1));
		this.centre = new Position(10, 5);
	}

	@Test
	public void laGrilleALaBonneTaille() {
		assertEquals(20, this.terrain.getLargeur());
		assertEquals(10, this.terrain.getHauteur());
	}

	@Test
	public void horsDeLaGrilleCeNestPasAccessible() {
		assertFalse(this.terrain.estAccessible(new Position(-1, 0)));
		assertFalse(this.terrain.estAccessible(new Position(20, 0)));
		assertTrue(this.terrain.estAccessible(new Position(0, 0)));
	}

	@Test
	public void unObstacleNestPasAccessible() {
		Position p = new Position(3, 3);
		this.terrain.ajouterObstacle(p);
		assertFalse(this.terrain.estAccessible(p));
	}

	@Test
	public void leVoisinEstACoteEtDansLeRayon() {
		Position p = this.centre;
		for (int i = 0; i < 500; i++) {
			Position v = this.terrain.voisinAuHasard(p, this.centre, 3);
			assertEquals(1, p.distance(v));
			assertTrue(v.distance(this.centre) <= 3);
			p = v;
		}
	}

	@Test
	public void sansCaseLibreOnResteSurPlace() {
		for (int dx = -1; dx <= 1; dx++) {
			for (int dy = -1; dy <= 1; dy++) {
				if (!(dx == 0 && dy == 0)) {
					this.terrain.ajouterObstacle(new Position(this.centre.getX() + dx, this.centre.getY() + dy));
				}
			}
		}
		assertEquals(this.centre, this.terrain.voisinAuHasard(this.centre, this.centre, 5));
	}
}
