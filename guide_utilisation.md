# Guide d'utilisation

Ce guide explique comment lancer une partie du Village du Père Noël et comment jouer. Pour l'installation, les tests et la structure du code, voir le [README](README.md).

## Lancer une partie

Il faut **Java 21**. Depuis la racine du projet, compiler les sources :

```bash
javac -d out/production/TD3 $(find src -name "*.java")
```

Puis lancer le jeu :

```bash
java -cp out/production/TD3 village.VillagePereNoel
```

Le jeu utilise des couleurs : utilisez un terminal qui les affiche (Terminal de macOS, terminal d'IntelliJ, etc.).

## But du jeu

Vous êtes le Père Noël et vous devez préserver la **magie de Noël** du village, c'est-à-dire la somme de la magie de tous les personnages.

- Si la magie totale descend **sous 200**, vous **perdez**.
- Si elle dépasse **3 000**, vous **gagnez**.
- Sinon, la partie s'arrête à la fin des tours.

Au départ, le village compte **40 personnages** (5 de chaque type) avec 10 points de magie chacun, soit 400 au total. Ils sont répartis au hasard dans les bâtiments qui les acceptent : la répartition change à chaque partie.

## Le village au départ

| N° | Bâtiment |
|---|---|
| 0 | Extérieur (pas un vrai bâtiment, mais traité comme tel) |
| 1 | Chalet (réservé aux personnages masculins) |
| 2 | Chalet (réservé aux personnages féminins) |
| 3 | Enclos (réservé aux rennes) |
| 4 | Enclos (réservé aux esprits) |
| 5 | Enclos (réservé aux bonshommes de neige) |
| 6 | Enclos (réservé aux lycanthropes) |
| 7 | Confiserie |
| 8 | Atelier |
| 9 | Bureau de poste |
| 10 | École |
| 11 | Boutique |
| 12 | Aire de jeu |
| 13 | Réserve |
| 14 | Maison du Père Noël |
| 15 | Tour de l'horloge |

Les numéros sont ceux à taper quand le jeu demande un bâtiment.

## Déroulement d'un tour

Chaque tour commence par un bandeau `===>> Tour N/20 <<===` et le nombre de personnages présents. Le village évolue alors tout seul :

- certains personnages ont plus faim et sont plus fatigués (de 1 à 9 points) ; on n'a pas plus faim à la confiserie, et on ne se fatigue pas quand on se repose ;
- chaque bâtiment fait réaliser son activité à ses occupants : les lutins et les fées travaillent à l'atelier, les elfes au bureau de poste, on se repose au cottage et dans les enclosure, etc. Ces activités font gagner de la magie ;
- certains bâtiments se salissent ;
- les réserves reçoivent de la nourriture ;
- certains personnages font du bruit (message `… emmets un son...`) ;
- parfois, une **créature dévore un humanoïde** du même bâtiment, surtout s'il se repose ou s'il est bruyant. Les humanoïdes témoins perdent alors **50 points de magie** chacun.

Vous avez ensuite **10 actions**.

## Les actions

À chaque action, le menu s'affiche :

```text
 >  Action 1/10 : 1) Examiner  2) Demander entretien  3) Transferer  4) Interagir avec l'horloge  0) Finir le tour
```

Tapez le numéro de l'action puis Entrée.

### 1) Examiner un bâtiment

Choisissez un bâtiment par son numéro. Le jeu affiche son remplissage, sa propreté et l'état de ses occupants :

```text
Batiment : Atelier (8)
--Propriétés
    Capacité : 4/10
    Propreté : bon
--Personnage présents
    0) Lutin (1) (Grelot, 85 ans, M) - Fatigue = 1 - Faim = 0 - Magie = 12
    1) Lutin (3) (Praline, 95 ans, F) - Fatigue = 1 - Faim = 7 - Magie = 12
    2) Elfe (8) (Thranduil, 400 ans, M) - Fatigue = 0 - Faim = 0 - Magie = 10
    3) Fee (10) (Aurora, 90 ans, F) - Fatigue = 1 - Faim = 0 - Magie = 12
```

Le nombre entre parenthèses après le type est l'identifiant du personnage ou du bâtiment. L'extérieur n'affiche pas de propreté.

### 2) Demander l'entretien

Choisissez un bâtiment : sa propreté monte d'un niveau (de `terrible` jusqu'à `excellent`). L'entretien n'est possible que si le bâtiment est **vide** et n'est pas déjà `excellent` ; sinon le jeu répond qu'il « n'est pas sale ou est vide ». L'extérieur ne peut jamais être nettoyé.

Astuce : videz d'abord un bâtiment avec des transferts, puis faites-le entretenir.

### 3) Transférer un personnage

Le jeu demande, dans l'ordre :

1. le **bâtiment source** ;
2. le **personnage** à déplacer, par son numéro dans ce bâtiment ;
3. le **bâtiment de destination**.

Le transfert est refusé (`access interdit`) si la destination est pleine, si le personnage y est déjà, ou s'il ne respecte pas ses règles d'accès. Par exemple :

- l'atelier, la boutique et le bureau de poste n'accueillent que des humanoïdes ;
- chaque enclosure n'accueille que son type de créature ;
- chaque cottage n'accueille que des personnages de son sexe ;
- la maison du Père Noël, la réserve et la tour de l'horloge n'accueillent personne ;
- l'extérieur accueille tout le monde.

Transferts utiles :

- éloigner un humanoïde d'un bâtiment où se trouve une créature, pour éviter qu'il soit dévoré (le lycanthrope est la créature la plus dangereuse) ;
- envoyer les lutins et les fées à l'atelier, et les elfes au bureau de poste, pour qu'ils travaillent et gagnent de la magie ;
- envoyer un humanoïde fatigué au cottage pour qu'il se repose ;
- envoyer un personnage affamé à la confiserie : il y mange la nourriture de la réserve du village (si elle n'est pas vide), et n'y a pas plus faim.

### 4) Interagir avec l'horloge

Affiche la magie totale du village et l'heure :

```text
Quantité de magie : 420 - Heure : 20:35:35
```

C'est le meilleur moyen de savoir où vous en êtes par rapport aux seuils de 200 et 3 000.

### 0) Finir le tour

Termine le tour tout de suite, sans utiliser les actions restantes.

## Problèmes connus

- **« Entrez un nombre : » s'affiche alors que vous n'avez rien fait de mal.** Après le choix d'une action, le jeu affiche souvent ce message au moment de demander un bâtiment. Tapez simplement le numéro voulu : il est pris en compte.
- **Une saisie qui n'est pas un nombre au menu des actions** (une lettre, par exemple) arrête le jeu avec une erreur. Tapez uniquement des chiffres.
- **Un numéro invalide** (bâtiment ou personnage inexistant) affiche `Choix invalide` et consomme l'action.

Pour quitter avant la fin, appuyez sur `Ctrl` + `C`.
