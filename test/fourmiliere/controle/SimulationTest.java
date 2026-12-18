package fourmiliere.controle;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fourmiliere.modele.Colonie;
import fourmiliere.modele.Fourmi;
import fourmiliere.modele.Parametres;

// tests du contrôle de la simulation : initialisation et temps
public class SimulationTest {

	@Test
	public void auDepartUneReineEtDesOuvrieres() {
		Parametres p = new Parametres();
		Simulation s = new Simulation(p, 42);
		Colonie c = s.getColonie();
		assertEquals(1, c.compterCategorie("Reine"));
		assertEquals(p.ouvrieresDepart, c.compterCategorie("Ouvrière"));
		assertEquals(0, c.getJour());
	}

	@Test
	public void unJourPasseTousLesPasParJourPas() {
		Parametres p = new Parametres();
		Simulation s = new Simulation(p, 42);
		for (int i = 0; i < p.pasParJour - 1; i++) {
			s.unPas();
		}
		assertEquals(0, s.getColonie().getJour());
		s.unPas();
		assertEquals(1, s.getColonie().getJour());
	}

	@Test
	public void avancerJoursFaitPasserLeBonNombreDeJours() {
		Simulation s = new Simulation(new Parametres(), 42);
		s.avancerJours(5);
		assertEquals(5, s.getColonie().getJour());
	}

	@Test
	public void pasDObstacleSurLeNid() {
		Parametres p = new Parametres();
		p.nbObstacles = 500;
		Simulation s = new Simulation(p, 42);
		Colonie c = s.getColonie();
		assertTrue(c.getTerrain().estAccessible(c.getNid()));
	}

	@Test
	public void memeGraineMemeSimulation() {
		Simulation a = new Simulation(new Parametres(), 7);
		Simulation b = new Simulation(new Parametres(), 7);
		a.avancerJours(10);
		b.avancerJours(10);
		assertEquals(a.getColonie().getPopulation(), b.getColonie().getPopulation());
		assertEquals(a.getColonie().getNourriture(), b.getColonie().getNourriture());
		for (int i = 0; i < a.getColonie().getPopulation(); i++) {
			Fourmi fa = a.getColonie().getFourmis().get(i);
			Fourmi fb = b.getColonie().getFourmis().get(i);
			assertEquals(fa.getPosition(), fb.getPosition());
		}
	}
}
