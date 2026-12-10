# Village du Père Noël

Simulation en Java d'un village du Père Noël, jouée dans le terminal. Le village contient des bâtiments, des personnages et des réserves de nourriture. À chaque tour, les personnages vivent leurs activités et des événements aléatoires modifient leur état, puis le joueur, dans le rôle du Père Noël, dispose de quelques actions pour s'occuper du village.

## Règles du jeu

Au début de la partie, **40 personnages** sont répartis au hasard dans les bâtiments qui les acceptent. La partie dure au plus **20 tours**, avec une pause d'une seconde entre chaque tour.

À chaque tour, le village :

1. réinitialise les états temporaires (les personnages ne sont plus bruyants) ;
2. augmente au hasard la faim et la fatigue de certains personnages (sauf la faim à la confiserie et la fatigue de ceux qui se reposent), puis fait réaliser à chaque bâtiment son activité ;
3. salit certains bâtiments ;
4. remplit certaines réserves de nourriture ;
5. fait émettre des sons à certains personnages ;
6. provoque parfois des **rencontres funèbres** : une créature peut dévorer un humanoïde, surtout s'il se repose ou, dans une moindre mesure, s'il est bruyant. Les humanoïdes témoins perdent alors 50 points de magie chacun.

Le Père Noël a ensuite **10 actions** par tour :

| Choix | Action |
|---|---|
| `1` | Examiner un bâtiment |
| `2` | Demander l'entretien d'un bâtiment (seulement s'il est vide) |
| `3` | Transférer un personnage vers un autre bâtiment |
| `4` | Consulter la tour de l'horloge (magie totale du village) |
| `0` | Finir le tour |

**Fin de partie :** si la magie totale du village descend sous 200, la partie est perdue ; si elle dépasse 3 000, elle est gagnée.

## Contenu du village

### Personnages

| Catégorie | Personnages | Particularités |
|---|---|---|
| Humanoïdes | Elfe, Lutin, Fée, Enfant | Gagnent de la magie en travaillant ou en se divertissant ; rient des farces quand ils ne travaillent pas |
| Créatures | Renne, Esprit, Lycanthrope, Bonhomme de neige | Perdent de la magie à cause des farces ; peuvent dévorer des humanoïdes |

Quelques règles propres à certains personnages :

- **Lutin :** peut faire des farces aux autres occupants de son bâtiment.
- **Enfant :** gagne deux fois plus de magie.
- **Lycanthrope :** plus dangereux que les autres créatures.
- **Bonhomme de neige :** fond un peu à chaque repas et perd sa magie une fois fondu.
- **Humanoïdes :** refusent de travailler s'ils sont trop fatigués.

### Bâtiments

| Bâtiment | Activité |
|---|---|
| Extérieur | Accueille tout le monde ; aucune activité ; ne peut pas être nettoyé |
| Atelier | Les lutins et les fées travaillent |
| Bureau de poste | Les elfes travaillent |
| Boutique | Les personnages se divertissent |
| Aire de jeu | Divertissement et magie des êtres fantastiques |
| École | Les êtres fantastiques exercent leur magie |
| Chalet | Les humanoïdes se reposent ; chaque cottage est non mixte |
| Enclos | Réservé à un seul type de personnage, qui s'y repose |
| Confiserie | Nourrit les personnages affamés avec sa réserve |
| Réserve | Stocke la nourriture, dans une limite de capacité |
| Tour de l'horloge | Calcule la magie totale du village |
| Maison du Père Noël | Aucune activité |

Chaque bâtiment a une superficie, une capacité et un degré de propreté (`terrible`, `mauvais`, `correct`, `bon`, `excellent`). Il peut limiter qui y entre par catégorie (par exemple les humanoïdes) et par type de personnage ; une restriction non définie ne bloque personne.

Le village de départ compte 16 bâtiments : l'extérieur, deux chalets (masculin et féminin), quatre enclosure (rennes, esprits, bonshommes de neige, lycanthropes) et un exemplaire de chacun des autres.

## Structure du projet

```text
src/
├── batiments/     Bâtiments, propreté et réserve
├── personnages/   Personnages, farces et interfaces de comportement
├── nourritures/   Nourritures et leur valeur nutritive
├── meutes/        Lycanthropes en meute (en cours de développement)
├── village/       Village (boucle de jeu, menu) et Père Noël
└── _systeme/      Couleurs pour l'affichage dans le terminal
test/              Tests JUnit 5, organisés selon les mêmes paquets
docs/              Étude de conception et clôture du projet
config/            Règles PMD et exclusions SpotBugs
lib/               JUnit 5 (console standalone)
```

Les noms de classes, d'interfaces et de paquets sont en français ; les noms de méthodes et de variables sont en anglais.

## Prérequis

- **Java 21** (JDK), la version utilisée par l'intégration continue.
- **bash**, pour les scripts.
- **curl** et **unzip**, pour télécharger PMD, SpotBugs et JaCoCo lors de la première analyse ou mesure de couverture (ils sont placés dans `.tools/`, ignoré par git).

Sur macOS avec Homebrew :

```bash
brew install openjdk@21
```

Puis ajouter Java 21 au `PATH` :

```bash
echo 'export PATH="/opt/homebrew/opt/openjdk@21/bin:$PATH"' >> ~/.zshrc
```

## Lancer la simulation

Depuis la racine du projet, compiler les sources :

```bash
javac -d out/production/TD3 $(find src -name "*.java")
```

Puis lancer la partie :

```bash
java -cp out/production/TD3 village.VillagePereNoel
```

Le [guide d'utilisation](guide_utilisation.md) explique comment jouer, action par action.

## Tests et qualité

| Script | Rôle |
|---|---|
| `./run_tests.sh` | Compile le projet et lance les tests JUnit 5 |
| `./run_static_analysis.sh` | Analyse statique avec PMD et SpotBugs (`pmd` ou `spotbugs` pour n'en lancer qu'un) |
| `./run_coverage.sh` | Tests avec JaCoCo ; échoue sous 90 % de lignes ou 85 % de branches couvertes |
| `./validation.sh` | Lance les trois vérifications à la suite et s'arrête à la première erreur |

Le rapport de couverture se trouve ensuite dans `out/coverage/report/html/index.html`. Plus de détails dans [VALIDATION.md](VALIDATION.md).

En cas d'erreur `NoSuchMethodError` après un changement de branche, supprimer les anciennes classes compilées :

```bash
rm -rf out
```

### Intégration continue

À chaque push, GitHub Actions ([.github/workflows/ci.yml](.github/workflows/ci.yml)) lance PMD, SpotBugs et les tests avec couverture. Le rapport JaCoCo est disponible dans les artefacts de l'exécution.

## Documentation

- [Guide d'utilisation](guide_utilisation.md) : comment jouer.
- [Étude de conception](docs/etude_de_conception.md) : spécification fonctionnelle et technique, diagrammes de classes.
- [Clôture du projet](docs/cloture_du_projet.md) : synthèse, bilan technique, problèmes rencontrés et améliorations.

Le code est commenté en Javadoc. Pour générer la documentation, y compris les méthodes privées :

```bash
javadoc -private -encoding UTF-8 -d out/javadoc -sourcepath src -subpackages batiments:personnages:nourritures:village:meutes:_systeme
```

Puis ouvrir `out/javadoc/index.html`.
