package fourmiliere.controle;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fourmiliere.modele.Cellule;
import fourmiliere.modele.Colonie;
import fourmiliere.modele.Parametres;
import fourmiliere.modele.Position;
import fourmiliere.modele.Terrain;

// tests des sources de nourriture placées par la simulation
public class SourceTest {

	// toute la nourriture posée sur le terrain
	private int nourritureSurLeTerrain(Terrain t) {
		int total = 0;
		for (int x = 0; x < t.getLargeur(); x++) {
			for (int y = 0; y < t.getHauteur(); y++) {
				total += t.getCellule(new Position(x, y)).getNourriture();
			}
		}
		return total;
	}

	@Test
	public void auDepartIlYADeLaNourritureMaisPasSurLeNid() {
		Simulation s = new Simulation(new Parametres(), 42);
		Colonie c = s.getColonie();
		assertTrue(this.nourritureSurLeTerrain(c.getTerrain()) > 0);
		assertEquals(0, c.getTerrain().getCellule(c.getNid()).getNourriture());
	}

	@Test
	public void pasDObstacleSurUneSource() {
		Parametres p = new Parametres();
		p.nbObstacles = 500;
		Simulation s = new Simulation(p, 42);
		Terrain t = s.getColonie().getTerrain();
		for (int x = 0; x < t.getLargeur(); x++) {
			for (int y = 0; y < t.getHauteur(); y++) {
				Cellule c = t.getCellule(new Position(x, y));
				if (c.getNourriture() > 0) {
					assertTrue(c.estAccessible());
				}
			}
		}
	}

	@Test
	public void uneNouvelleSourceApparaitTousLesNJours() {
		Parametres p = new Parametres();
		// personne ne ramasse et aucune source au départ
		p.ouvrieresDepart = 0;
		p.nbSources = 0;
		p.joursNouvelleSource = 3;
		Simulation s = new Simulation(p, 42);
		Terrain t = s.getColonie().getTerrain();
		s.avancerJours(2);
		assertEquals(0, this.nourritureSurLeTerrain(t));
		s.avancerJours(1);
		assertTrue(this.nourritureSurLeTerrain(t) > 0);
	}

	@Test
	public void avecZeroIlNApparaitJamaisDeSource() {
		Parametres p = new Parametres();
		p.ouvrieresDepart = 0;
		p.nbSources = 0;
		p.joursNouvelleSource = 0;
		Simulation s = new Simulation(p, 42);
		s.avancerJours(10);
		assertEquals(0, this.nourritureSurLeTerrain(s.getColonie().getTerrain()));
	}

	@Test
	public void lesOuvrieresRemplissentLaReserve() {
		Parametres p = new Parametres();
		// personne ne mange et la reine ne pond pas : la réserve ne peut que monter
		p.besoinAdulte = 0;
		p.besoinReine = 0;
		p.oeufsParJour = 0;
		Simulation s = new Simulation(p, 42);
		s.avancerJours(5);
		assertTrue(s.getColonie().getNourriture() > p.nourritureDepart);
	}
}
