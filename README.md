# Projet CPOO5 2026-2027 - Colony-Flow - HS

## Table des matières

- [Description du projet](#description-du-projet)
- [Architecture](#architecture)
- [Prérequis](#prérequis)
- [Compilation et exécution](#compilation-et-exécution)
- [Tests](#tests)
- [Outils et dépendences](#outils-et-dépendences)
- [Auteurs](#auteurs)

---

## Description du projet

Le projet consiste à concevoir et programmer en Java un jeu de réflexion en 2D, basé sur le même principe que Colony Flow.

Le joueur choisit des colonnes de cases contenant des insectes mangeurs de pixels afin de faire disparaître progressivement une image en pixel art.

Le projet utilise l'architecture MVC (Modèle-Vue-Contrôleur) pour séparer clairement :
- la logique des données (modèle)
- l'interface graphique (vue)
- la logique métier (contrôleur)

---

## Architecture

Organisation du projet :

```
./
└── src/
    ├── main/
    │   ├── java/com/hs/
    │   │	├── app/
    │   │   ├── controller/
    │   │   ├── error/
    │   │   ├── model/
    │   │   ├── utils/
    │   │   └── view/
    │   │
    │   └── resources/
    │       ├── images/
    │       ├── levels/
    │       ├── sounds/
    │       └── styles/
    │
    └── test/java/com/hs
        ├── app/
    	├── controller/
    	├── error/
    	├── model/
    	├── utils/
    	└── view/
```

---

## Prérequis

- **Java 25**
- **Maven** (gestion du build et des dépendances)

---

## Compilation et exécution

⚠️⚠️⚠️ L'utilisation des commandes nécessite le JDK 25 activé.⚠️⚠️⚠️

Pour compiler, placez-vous à la racine du projet (`./`) pour utiliser les commandes Maven.  

**La compilation est obligatoire quand le dépôt est cloné**  
**L'utilisation des scripts Maven dépend de son exécutant** :

- `./mvnw` -> Utilisation du wrapper local
- `mvn` -> Utilisation du module Maven (si installé)
- `wsl mvn` -> Utilisation du module Maven sous WSL

### Compilation

Lancer le build complet :
  ```bash
  mvn clean package
  ```

### Exécution

Pour exécuter le programme, lancez simplement la commande suivante :
  ```bash
  java -jar target/colony-flow-0.2.jar
  ```

---

## Tests

### Vérifications

Les commandes suivantes permettent de s'assurer que le projet ne possède pas de problèmes autres que la compilation ou les tests unitaires.

-   **Checkstyle :**
    ```bash
    mvn checkstyle:check -B
    ```

-   **Javadoc :**
    ```bash
    mvn javadoc:javadoc -B
    ```

### Tests unitaires

Les tests unitaires (avec JUnit) seront ajoutés au fur et à mesure dans le dossier `src/test/java/`.

-   **Lancer les tests :**
    ```bash
    mvn test -B
    ```

---

## Outils et dépendences

### Outils

- GitLab (système de gestion de versions, CI/CD)
- Java 25
- JavaFX (interface graphique)
- Maven (build & dépendances)

### Dépendences

- Checkstyle (qualité du code)
- JUnit 5 et Mockito (tests)

---

## Fonctionnalités

Le jeu propose la sélection d'un niveau avec progression (le joueur commence au premier niveau ne peux pas passer au suivant qu'après l'avoir réussi). En choisissant une boîte parmi les 5 disponibles dans la ligne la plus en haut, tant qu'il reste des emplacements disponibles dans la zone de lancement, le joueur peux retirer les pixels de l'image de la même couleur que la boîte en y envoyant des fourmis, tant que celle-ci en contient encore. Seuls les pixels sur les bords ou à côté de pixel vide peuvent être manger par les fourmis. Le joueur dispose également de bonus (payant en pièces) pour l'aider dans sa progression : un empalcement de boîte en plus et une fusée, permettant de supprimer tous les pixels d'une couleur choisie. Ces pièces sont gagnées quand le joueur termine un niveau.

La progression est sauvegardée dans un fichier, ainsi que les différents paramètres (sons et animations et pièces).

Chaque écran présenter au joueur est dans son propre fichier, ce qui permet d'avoir une interface claire et modifiable facilement.

Le jeu propose également un système audio (musique de jeu et de fin de niveau) ainsi qu'un système d'animations (clic des boîtes, dépalcement des fourmis, etc.).

---

## Auteurs

Les auteurs sont consignés dans le fichier [AUTHORS](./AUTHORS.md).

Projet réalisé dans le cadre de l'UE Compléments de Programmation Orientée Objet (Université Paris Cité – 2026–2027).

Projet académique — Licence libre MIT (voir fichier [LICENSE](./LICENSE)).

---
