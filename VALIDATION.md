## Vérification du projet

Plusieurs scripts permettent de vérifier le bon fonctionnement et la qualité du code.

### Exécution individuelle

Depuis la racine du projet :

```bash
# Exécuter les tests unitaires (JUnit 5)
./run_tests.sh

# Effectuer l'analyse statique du code
./run_static_analysis.sh

# Générer le rapport de couverture des tests
./run_coverage.sh
```

### Exécution complète

Pour lancer automatiquement les trois vérifications dans l'ordre, utiliser :

```bash
./validation.sh
```

Le script exécute successivement les tests unitaires, l'analyse statique et la couverture de code. L'exécution s'arrête dès qu'une étape échoue.

### Permissions d'exécution

Si nécessaire, accorder les permissions d'exécution aux scripts :

```bash
chmod +x run_tests.sh run_static_analysis.sh run_coverage.sh validation.sh
```