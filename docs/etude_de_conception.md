# Étude de conception — Village du Père Noël

Ce document présente la spécification fonctionnelle et technique de l'application : ce qu'elle fait, comment elle est organisée et pourquoi ces choix ont été faits. Pour l'utilisation, voir le [guide d'utilisation](../guide_utilisation.md) ; pour l'installation, le [README](../README.md).

## 1. Contexte et objectifs

L'application simule, dans le terminal, la vie d'un village du Père Noël. Elle répond à trois objectifs :

- **modéliser** un village composé de bâtiments, de personnages et de réserves de nourriture, avec des règles de comportement propres à chaque type ;
- **simuler** son évolution tour par tour, avec des événements aléatoires ;
- **faire jouer** l'utilisateur, dans le rôle du Père Noël, qui dispose d'un nombre limité d'actions par tour pour préserver la magie de Noël du village.

Le projet sert aussi d'exercice de qualité de développement : tests automatisés, mesure de la couverture, analyse statique et intégration continue.

## 2. Spécification fonctionnelle

### 2.1 Acteurs

| Acteur | Rôle |
|---|---|
| Joueur (Père Noël) | Examine les bâtiments, demande leur entretien, transfère des personnages et consulte la magie totale |
| Simulation | Fait évoluer le village à chaque tour : faim, fatigue, activités des bâtiments, saleté, nourriture, bruit et rencontres funèbres |

### 2.2 Règles du village

**Personnages.** Chaque personnage a un nom, un sexe, un âge et trois jauges : faim, fatigue et magie de Noël. Il peut être au repos et bruyant. La faim et la fatigue ne descendent jamais sous 0 ; la magie peut devenir négative.

| Catégorie | Types | Règles |
|---|---|---|
| Humanoïdes | Elfe, Lutin, Fée, Enfant | Travailler rapporte 2 de magie et 1 de fatigue, sauf au-delà de 3 de fatigue. Une farce rapporte 2 de magie s'ils ne travaillent pas. |
| Créatures | Renne, Esprit, Lycanthrope, Bonhomme de neige | Une farce leur fait perdre 1 de magie. Elles peuvent dévorer un humanoïde. |

Règles particulières :

- **Enfant :** tout gain de magie est doublé ; se déplacer le fait se divertir.
- **Lutin :** en se divertissant ou en étant fantastique, il a 10 % de chances de faire une farce aux autres occupants de son bâtiment.
- **Lycanthrope :** dangerosité de 1,5, contre 1 pour les autres créatures.
- **Bonhomme de neige :** 5 points de vie ; chaque repas le fait fondre d'un point. Une fois fondu, sa magie tombe à 0 et il ne peut plus être fantastique.

**Bâtiments.** Chaque bâtiment a une superficie, une capacité et une propreté parmi `terrible`, `mauvais`, `correct`, `bon` et `excellent`. Un personnage peut y entrer :

- s'il n'y est pas déjà et qu'il reste de la place ;
- s'il appartient à la **catégorie autorisée**, quand elle est définie (par exemple les humanoïdes) ;
- s'il est d'un des **types autorisés**, quand ils sont définis (par exemple les rennes) ;
- pour un cottage, s'il est du sexe du cottage (dortoirs non mixtes).

Une restriction non définie ne bloque personne. Un refus affiche un message d'erreur.

| Bâtiment | Restriction d'accès | Activité |
|---|---|---|
| Atelier | Humanoïdes | Les lutins et les fées travaillent |
| Bureau de poste | Humanoïdes | Les elfes travaillent |
| Boutique | Humanoïdes | Les personnages se divertissent |
| Aire de jeu | Aucune | Divertissement et magie des êtres fantastiques |
| École | Aucune | Les êtres fantastiques exercent leur magie |
| Chalet | Sexe du cottage | Les humanoïdes se reposent |
| Enclos | Un seul type, choisi à la construction | Tous les occupants se reposent |
| Confiserie | Aucune | Les affamés mangent une nourriture de sa réserve |
| Réserve | Personne (capacité 0) | Stocke la nourriture dans une limite de capacité |
| Tour de l'horloge | Personne | Calcule la magie totale du village |
| Maison du Père Noël | Personne | Aucune |

Un bâtiment ne peut être entretenu (propreté +1 niveau) que s'il est **vide** et pas déjà `excellent` ; l'extérieur ne peut jamais l'être.

**Village de départ.** 16 bâtiments : l'extérieur, deux chalets (masculin et féminin), quatre enclosure (rennes, esprits, bonshommes de neige, lycanthropes) et un exemplaire de chacun des autres. 40 personnages (5 de chaque type, 10 de magie chacun) y sont répartis au hasard parmi les bâtiments qui les acceptent.

**Nourritures.** Biscuits (3), chocolat chaud (5), guimauves (2), gruau (2) et friandise (2) ; la valeur indique de combien elles réduisent la faim.

### 2.3 Déroulement d'une partie

La partie dure au plus **20 tours**. À chaque tour, la simulation applique les événements suivants, avec les probabilités indiquées :

| Événement | Probabilité | Effet |
|---|---|---|
| Réinitialisation | Toujours | Les personnages ne sont plus bruyants |
| Faim et fatigue | 20 % par personnage, tirés séparément | +1 à 9 de faim (sauf à la confiserie), +1 à 9 de fatigue (sauf au repos) |
| Activités | Toujours, pour chaque bâtiment | Les occupants réalisent l'activité du bâtiment |
| Saleté | 10 % par bâtiment | Propreté −1 niveau |
| Approvisionnement | 30 % par nourriture et par réserve | +1 à 3 unités |
| Bruit | 30 % par personnage | Le personnage devient bruyant |
| Rencontre funèbre | 10 % par bâtiment contenant créature et humanoïde | Voir ci-dessous |

Lors d'une rencontre funèbre, une créature et un humanoïde du bâtiment sont tirés au sort. L'humanoïde est dévoré avec une probabilité de 70 % s'il se repose, 20 % s'il est bruyant et 0 % sinon, multipliée par la dangerosité de la créature. La victime quitte le village et chaque humanoïde témoin perd 50 de magie.

Le joueur dispose ensuite de **10 actions** : examiner un bâtiment, demander son entretien, transférer un personnage, consulter l'horloge, ou finir le tour.

**Fin de partie :** défaite si la magie totale passe sous 200, victoire si elle dépasse 3 000.

## 3. Architecture technique

### 3.1 Choix techniques

| Élément | Choix | Raison |
|---|---|---|
| Langage | Java 21 | Langage du cours ; classes `sealed` et filtrage par motif (`instanceof Type t`) |
| Interface | Terminal, couleurs ANSI | Simple à mettre en œuvre, sans dépendance |
| Tests | JUnit 5 (console standalone) | Pas d'outil de build à installer : un seul `.jar` dans `lib/` |
| Couverture | JaCoCo | Seuils de 90 % de lignes et 85 % de branches |
| Analyse statique | PMD et SpotBugs | Détection des erreurs courantes et des mauvaises pratiques |
| Intégration continue | GitHub Actions | Les trois vérifications à chaque push |

Le projet n'utilise ni Maven ni Gradle : de simples scripts bash compilent et lancent les outils, ce qui le garde utilisable depuis IntelliJ comme depuis un terminal.

### 3.2 Paquets

| Paquet | Contenu |
|---|---|
| `personnages` | Hiérarchie des personnages, interfaces de comportement, farces |
| `batiments` | Hiérarchie des bâtiments, propreté, réserve |
| `nourritures` | Nourritures et valeurs nutritives |
| `village` | Village (boucle de jeu, événements, menu) et Père Noël |
| `meutes` | Lycanthropes organisés en meutes (en cours de développement) |
| `_systeme` | Codes de couleur pour le terminal |

### 3.3 Diagramme de classes — personnages

```mermaid
classDiagram
    direction TB
    class Personnage {
        <<abstract sealed>>
        -name, sex, age
        -hunger, fatigue, magic
        -resting, noisy
        -building
        +rest()
        +eat(Nourritures)
        +makeNoise()
        +perceivePrank()*
    }
    class Humanoide {
        <<abstract>>
        -working
        #doWork() boolean
    }
    class Creature {
        <<abstract>>
        +getDangerousness() double
        +devour(Humanoide, Batiment)
    }
    class PeutTravailler {
        <<interface>>
        +work()
    }
    class PeutSeDivertir {
        <<interface>>
        +haveFun()
    }
    class EtreFantastique {
        <<interface>>
        +beFantastic()
        -nom, sexe, age
        -faim, fatigue, magie
        -enRepos, bruyant
        -batiment
        +seReposer()
        +seRestaurer(Nourritures)
        +emettreSon()
        +percevoirFarce()*
    }
    class Humanoide {
        <<abstract>>
        -auTravail
        #executerTravail() boolean
    }
    class Creature {
        <<abstract>>
        +getDangerosite() double
        +devorer(Humanoide, Batiment)
    }
    class PeutTravailler {
        <<interface>>
        +travailler()
    }
    class PeutSeDivertir {
        <<interface>>
        +seDivertir()
    }
    class EtreFantastique {
        <<interface>>
        +etreFantastique()
    }
    Personnage <|-- Humanoide
    Personnage <|-- Creature
    Humanoide <|-- Elfe
    Humanoide <|-- Lutin
    Humanoide <|-- Fee
    Humanoide <|-- Enfant
    Creature <|-- Renne
    Creature <|-- Esprit
    Creature <|-- Lycanthrope
    Creature <|-- BonshommeDeNeige
    PeutTravailler <|.. Elfe
    PeutTravailler <|.. Lutin
    PeutTravailler <|.. Fee
    PeutSeDivertir <|.. Lutin
    PeutSeDivertir <|.. Enfant
    EtreFantastique <|.. Lutin
    EtreFantastique <|.. Fee
    EtreFantastique <|.. Esprit
    EtreFantastique <|.. Lycanthrope
    EtreFantastique <|.. BonshommeDeNeige
```

### 3.4 Diagramme de classes — bâtiments et village

```mermaid
classDiagram
    direction TB
    class Batiment {
        <<abstract>>
        -area, capacity
        -cleanliness : Proprete
        -allowedCategory
        -allowedTypes
        +canAccept(Personnage) boolean
        +join(Personnage) boolean
        +removeCharacter(Personnage)
        +getCleaned() boolean
        +runActivities()*
    }
    class Proprete {
        <<enumeration>>
        terrible, mauvais, correct, bon, excellent
    }
    class Reserve {
        -foodStock
        +increaseStock(Nourritures, int)
    }
    class Confiserie
    class Chalet {
        -sex
    }
    class TourHorloge {
        +countMagic(List) int
    }
    class VillagePereNoel {
        -currentBuildings
        +main(String[])
    }
    class PereNoel {
        <<singleton>>
        +examineBuilding(Batiment) String
        +requestCleaning(Batiment) String
        +transferCharacter(...)
    }
    Batiment <|-- Atelier
    Batiment <|-- BureauDePoste
    Batiment <|-- Boutique
    Batiment <|-- AireDeJeu
    Batiment <|-- Ecole
    Batiment <|-- Chalet
    Batiment <|-- Enclos
    Batiment <|-- Confiserie
    Batiment <|-- Reserve
    Batiment <|-- TourHorloge
    Batiment <|-- MaisonPN
    Batiment --> Proprete
    Batiment "1" o-- "*" Personnage : occupants
    Confiserie --> Reserve : s'approvisionne
    VillagePereNoel "1" o-- "*" Batiment
    VillagePereNoel --> PereNoel
```

### 3.5 Choix de conception

| Choix | Justification |
|---|---|
| `Personnage` est `sealed` et n'autorise que `Humanoide` et `Creature` ; les types concrets sont `final` | Garantit qu'un personnage est soit humanoïde, soit créature, ce dont dépendent les farces et les rencontres funèbres |
| Comportements portés par des **interfaces** (`PeutTravailler`, `PeutSeDivertir`, `EtreFantastique`) | Un lutin travaille, se divertit et est fantastique ; un elfe ne fait que travailler. L'héritage seul ne permet pas ces combinaisons. |
| `runActivities()` abstraite dans `Building` | Chaque bâtiment définit sa propre activité (polymorphisme) |
| Règles d'accès séparées de l'ajout : `canAccept` / `join` | Le Père Noël peut vérifier un transfert avant de retirer le personnage de son bâtiment ; une sous-classe (le cottage) ajoute sa règle en redéfinissant `canAccept` |
| Restrictions d'accès décrites par des classes (`Class<? extends Personnage>`) | Un même mécanisme couvre une catégorie (humanoïdes) ou un type précis (rennes) |
| `PereNoel` est un **singleton** | Il n'existe qu'un Père Noël |
| Propreté et nourritures en **énumérations** | Valeurs fixes et ordonnées ; `clean()` et `dirty()` se déplacent dans l'ordre de l'énumération |
| Probabilités et valeurs en **constantes nommées** | L'équilibrage se règle à un seul endroit |
| Noms de classes, d'interfaces et de paquets en français ; méthodes et variables en anglais | Les classes reprennent le vocabulaire du sujet ; les noms de méthodes suivent les conventions Java habituelles (`getName`, `isResting`) |
| Identifiant unique par personnage et par bâtiment | Distingue deux objets du même type dans l'affichage |

### 3.6 Déroulement d'un tour

```mermaid
sequenceDiagram
    participant M as main
    participant V as VillagePereNoel
    participant J as Joueur
    participant P as PereNoel
    loop jusqu'à 20 tours
        M->>V: réinitialiser, faim/fatigue, activités, saleté, nourriture, bruit
        M->>V: rencontres funèbres
        loop 10 actions au plus
        M->>V: réinitialiser, faim/fatigue, saleté, nourriture, bruit
        M->>V: rencontres funèbres
        loop 3 actions au plus
            V->>J: menu des actions
            J->>V: choix
            V->>P: examiner / entretenir / transférer
        end
        M->>V: magie totale (tour de l'horloge)
        alt magie < 200
            M-->>J: défaite
        else magie > 3000
            M-->>J: victoire
        end
    end
```

## 4. Qualité et vérification

| Vérification | Outil | Commande |
|---|---|---|
| Tests unitaires et d'intégration | JUnit 5 | `./run_tests.sh` |
| Couverture (≥ 90 % lignes, ≥ 85 % branches) | JaCoCo | `./run_coverage.sh` |
| Analyse statique | PMD, SpotBugs | `./run_static_analysis.sh` |
| Les trois à la suite | — | `./validation.sh` |

Les tests suivent la structure des paquets. Ils vérifient les règles de chaque personnage et de chaque bâtiment, les accès, le Père Noël, les événements du village et le menu (en simulant la saisie au clavier). Les événements aléatoires sont répétés un grand nombre de fois pour que le test ne dépende pas du hasard.

Le code est documenté en Javadoc (méthodes, paramètres et valeurs de retour).

## 5. Évolutions prévues

- **Meutes de lycanthropes** (paquet `meutes`) : rangs de α à ω, hurlements, forme humaine ou de loup, meutes et colonies. La structure de base existe ; les comportements restent à écrire.
- **Unification des deux classes `Lycanthrope`** (`personnages` et `meutes`), pour que les lycanthropes des meutes soient aussi des personnages du village.
