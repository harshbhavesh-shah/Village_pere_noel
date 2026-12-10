# Clôture du projet — Village du Père Noël

Ce document fait le bilan du projet : ce qui a été réalisé, comment le travail s'est déroulé, les problèmes rencontrés, les écarts avec les prévisions et les améliorations proposées. La conception est décrite dans l'[étude de conception](etude_de_conception.md).

## 1. Synthèse

L'application livrée est une simulation jouable dans le terminal :

- **8 types de personnages** (4 humanoïdes, 4 créatures) et **12 types de bâtiments** (dont l'extérieur), avec leurs règles propres ;
- un village de départ de **16 bâtiments et 40 personnages** répartis au hasard ;
- une **boucle de jeu** de 20 tours où chaque bâtiment fait réaliser son activité à ses occupants, avec 6 types d'événements aléatoires, dont les rencontres funèbres ;
- un **menu** de 4 actions (10 par tour) pour le Père Noël et des **conditions de victoire et de défaite** fondées sur la magie totale ;
- un affichage en couleurs avec un identifiant par personnage et par bâtiment.

Côté qualité, le projet compte **190 tests** automatisés (1 désactivé volontairement), une **couverture de 92 % des lignes et 91 % des branches**, une analyse statique PMD et SpotBugs sans erreur, et une intégration continue qui vérifie tout à chaque push. La documentation comprend un README, un guide d'utilisation, une procédure de validation, la Javadoc du code et ce dossier.

| Indicateur | Valeur |
|---|---|
| Fichiers source | 40 (environ 2 200 lignes) |
| Fichiers de test | 22 |
| Tests | 189 réussis, 1 désactivé |
| Couverture | 92 % des lignes, 91 % des branches (minimum 90 % et 85 %) |
| Durée | Du 13 novembre au 10 décembre 2026 |

## 2. Déroulement

Le travail s'est fait sur GitHub, avec une branche et une pull request par fonctionnalité, et des messages de commit au format `feat:`, `fix:`, `refactor:`, `docs:`.

| Période | Étapes |
|---|---|
| 13 nov. | Lancement du projet en séance en ligne |
| 20 nov. | Création du dépôt ; premiers personnages et nourritures |
| 27 nov. | Bâtiments ; mise en place des tests JUnit, de JaCoCo, PMD, SpotBugs et de l'intégration continue |
| 28 nov. | Règles des bâtiments (entretien, accès, chalet non mixte) ; rencontres funèbres ; Père Noël en singleton ; boucle de simulation et menu |
| 1er–5 déc. | Refonte des personnages (états de repos, bruit, fatigue) |
| 8 déc. | Mise à jour des tests et seuils de couverture ; correction des bogues d'accès et des jauges négatives ; Javadoc ; début des meutes ; simulation jouable (couleurs, horloge, victoire/défaite) |
| 9 déc. | `sealed`/`final` sur les personnages ; renommage des interfaces ; script `validation.sh` |
| 10 déc. | Simulation v2 (extérieur, 40 personnages, activités des bâtiments à chaque tour, rééquilibrage) ; README et guide d'utilisation ; noms de méthodes et de variables en anglais ; colonies, couple alpha et hurlements (branches en cours) |

**Répartition du travail** (d'après l'historique git) :

| Membre | Contributions principales |
|---|---|
| Ethan René | Initialisation, bâtiments, simulation jouable (affichage, horloge, victoire/défaite), simulation v2 (extérieur, personnages, activités, équilibrage) |
| Mathis Vidal | Personnages et nourritures, refonte des personnages, base des meutes |
| Alam Yotzan Aguilar Chavez | Règles des bâtiments, village et événements aléatoires, Père Noël, `sealed`/`final`, validation, colonies |
| Harsh Shah | Outils qualité (tests, JaCoCo, PMD, SpotBugs, CI), mise à jour des tests, corrections de bogues, Javadoc, README et guide, noms en anglais |

## 3. Bilan technique

**Ce qui fonctionne bien**

- La hiérarchie `sealed` des personnages et les interfaces de comportement rendent les règles faciles à lire et à étendre.
- La séparation `canAccept` / `join` a permis de corriger les règles d'accès à un seul endroit pour tous les bâtiments.
- Les outils qualité, en place dès la deuxième semaine, ont révélé plusieurs bogues avant la livraison (voir la section 4).
- La boucle de jeu est entièrement paramétrée par des constantes nommées.

**Limites connues**

- Après le choix d'une action, le menu affiche « Entrez un nombre » à tort, et une lettre tapée au menu des actions arrête le programme (voir 4.3).
- Le paquet `meutes` est inachevé et sa classe `Lycanthrope` est distincte de celle des personnages.
- La méthode `main` n'est pas testée automatiquement : une partie complète dure jusqu'à 20 secondes à cause de la pause entre les tours.

## 4. Problèmes rencontrés

### 4.1 Aucun personnage ne pouvait entrer dans un bâtiment

`peutAccueillir` refusait tout personnage quand la catégorie ou les types autorisés n'étaient pas définis. Or aucun bâtiment ne définissait les deux : en pratique, **personne ne pouvait entrer nulle part**. Les tests sur l'enclos et l'atelier l'ont révélé.

Une première correction définissait les restrictions manquantes dans l'atelier et l'enclos seulement. Elle a été remplacée par une **règle générale** dans `Batiment` : une restriction non définie ne bloque personne. Les tests ont été adaptés à cette nouvelle règle.

### 4.2 Faim et fatigue négatives

Se reposer avec 1 de fatigue donnait −1, et manger plus que sa faim la rendait négative. Les méthodes `decreaseHunger` et `decreaseFatigue` bornent désormais les valeurs à 0.

### 4.3 Saisie au clavier du menu

Le menu lit l'action avec `nextInt()`, qui laisse la fin de ligne dans le tampon ; la lecture suivante (`nextLine()`) la prend pour une saisie vide et affiche « Entrez un nombre ». **Ce bogue n'est pas corrigé** : un test documente le comportement attendu et reste désactivé.

### 4.4 Fusions de branches et intégration continue

Plusieurs fusions ont fait échouer l'intégration continue :

- une fusion a retiré des imports d'un fichier de test, qui ne compilait plus, et a perdu trois tests ;
- des fonctionnalités ont été fusionnées sans mettre à jour les tests qui en dépendaient (format de l'examen d'un bâtiment, ordre des questions du transfert) ;
- du code nouveau sans test (paquet `meutes`, tour de l'horloge, extérieur, ajout des 40 personnages) a fait passer la couverture sous le seuil de 90 % ;
- un rééquilibrage du jeu (témoins d'un repas qui perdent 50 de magie au lieu de 5, faim et fatigue aléatoires) a fait échouer deux tests, fusionné sans les mettre à jour.

Chaque fois, les tests ont été corrigés ou complétés. Une pull request a aussi dû être annulée (`revert`) au début du projet.

### 4.5 Environnement

Les membres de l'équipe travaillent avec des environnements différents (IntelliJ, terminal). Sans outil de build, il a fallu installer Java 21 et l'ajouter au `PATH` pour lancer les scripts hors d'IntelliJ. Des classes compilées par une autre branche (`out/`) ont aussi provoqué des erreurs `NoSuchMethodError`, résolues en supprimant ce dossier.

### 4.6 Boucle de jeu

En jouant une partie complète après la simulation v2, trois défauts sont apparus : la boucle s'arrêtait au tour 19 (`turn < TURN_COUNT`), le message « Nombre de tours dépassé » s'affichait aussi après une victoire ou une défaite, et la confiserie du village n'était reliée à aucune réserve, si bien que personne ne mangeait. Les trois ont été corrigés dans `main` : la boucle va jusqu'au tour 20 inclus, un indicateur de fin de partie évite le message en trop, et la confiserie reçoit la réserve du village.

## 5. Écarts avec les prévisions

| Prévu | Réalisé | Écart |
|---|---|---|
| Village, personnages, bâtiments et simulation jouable | Livrés | Aucun |
| Activités des bâtiments pendant la partie | Appelées à chaque tour depuis la simulation v2 | Ajoutées en fin de projet, avec un rééquilibrage des seuils (200 et 3 000) |
| Repas des personnages | Confiserie reliée à la réserve du village | Lien oublié lors de la simulation v2, corrigé le 10 décembre |
| Meutes et colonies de lycanthropes | Structure de base seulement | Commencées en fin de projet, le 8 décembre |
| Tests et couverture | 190 tests, 92 % de couverture | Seuils de couverture ajoutés en cours de projet ; plusieurs fusions ont temporairement fait échouer l'intégration continue |
| Saisie du menu robuste | Bogue de lecture au clavier connu, non corrigé | Correction reportée |

## 6. Mesures d'amélioration

### Pour l'application

1. Corriger la lecture du menu en lisant toutes les saisies avec `nextLine()`, et gérer les saisies non numériques ; puis réactiver le test désactivé.
2. Unifier les deux classes `Lycanthrope` et terminer les meutes et colonies.
3. Supprimer le code mort (`findCharacterBuilding`, ancienne version commentée du singleton).
4. Rendre la pause entre les tours configurable, pour pouvoir tester une partie complète.

### Pour l'organisation

1. **Pas de fusion avec une intégration continue en échec** : protéger la branche `main` sur GitHub pour l'exiger.
2. **Mettre à jour les tests dans la même pull request** que la fonctionnalité qui change un comportement.
3. Après une fusion avec conflits, **compiler et lancer `./validation.sh`** avant de pousser.
4. Faire relire chaque pull request par un autre membre de l'équipe.
5. Fixer dès le départ les règles du jeu ambiguës (qui peut entrer où) pour éviter les corrections en cascade.
