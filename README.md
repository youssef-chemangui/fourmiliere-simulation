# Fourmilière

Simulation d'une colonie de fourmis en Java, réalisée à l'UBO (Master 1).

## Fonctionnalités
- Cycle de vie : œuf, larve, nymphe, adulte, puis mort
- Catégories : reine (ponte), ouvrières (exploration et retour au nid), soldats (patrouille), sexuées
- Gestion de la nourriture : faim, mort de faim, nouvelles sources
- Deux vues : console (bilan) et graphique (animation)

## Architecture
- `modele` : colonie, fourmis, terrain
- `vue` : VueTexte, VueGraphique
- `controle` : Simulation, MainTexte, MainGraphique
- Patron State pour les stades de vie et les activités de l'ouvrière

## Lancer
- Console : `MainTexte`
- Graphique : `MainGraphique`
