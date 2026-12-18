package fourmiliere.controle;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.Timer;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import fourmiliere.modele.Parametres;
import fourmiliere.vue.VueGraphique;
import fourmiliere.vue.VueTexte;
import nicellipse.component.NiSpace;

// fenêtre Nicellipse avec Start / Stop et la vitesse (comme dans l'exemple Exercice1V3)
public class MainGraphique {
	final int VITESSE_MIN = 1;
	final int VITESSE_MAX = 100;
	final int VITESSE_INIT = 20;
	Simulation simulation;
	VueGraphique vue;
	VueTexte vueTexte;
	Timer animation;

	public MainGraphique() {
		// maintenant les ouvrières ramènent la nourriture, on garde les paramètres normaux
		this.simulation = new Simulation(new Parametres(), 42);
		this.vue = new VueGraphique(this.simulation.getColonie());
		// la vue texte marche toujours en même temps, sur le même modèle
		this.vueTexte = new VueTexte(this.simulation.getColonie());

		// à chaque tick : un pas de simulation puis on redessine
		this.animation = new Timer(1000 / VITESSE_INIT, new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int jourAvant = simulation.getColonie().getJour();
				simulation.unPas();
				vue.miseAJour();
				if (simulation.getColonie().getJour() != jourAvant && simulation.getColonie().getJour() % 10 == 0) {
					vueTexte.afficherBilan();
				}
			}
		});

		NiSpace space = new NiSpace("Fourmilière", new Dimension(720, 545));
		space.setLayout(new BoxLayout(space, BoxLayout.Y_AXIS));
		space.add(this.vue.getZone());
		space.add(this.vue.getInfos());
		space.add(this.boutons());
		space.openInWindow();
	}

	private JPanel boutons() {
		JButton start = new JButton("Start");
		JButton stop = new JButton("Stop");
		stop.setEnabled(false);
		start.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				animation.start();
				start.setEnabled(false);
				stop.setEnabled(true);
			}
		});
		stop.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				animation.stop();
				start.setEnabled(true);
				stop.setEnabled(false);
			}
		});

		JSlider vitesse = new JSlider(JSlider.HORIZONTAL, VITESSE_MIN, VITESSE_MAX, VITESSE_INIT);
		vitesse.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				JSlider source = (JSlider) e.getSource();
				if (!source.getValueIsAdjusting()) {
					animation.setDelay(1000 / source.getValue());
				}
			}
		});

		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
		panel.add(start);
		panel.add(stop);
		panel.add(new JLabel(" Vitesse : "));
		panel.add(vitesse);
		return panel;
	}

	public static void main(String[] args) {
		new MainGraphique();
	}
}
