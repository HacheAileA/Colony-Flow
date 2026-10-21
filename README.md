# HS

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

...

---

## Architecture

Organisation du projet :

```
./
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── hs/
    │   │           ├── app/
    │   │           ├── controller/
    │   │           ├── model/
    │   │           └── view/
    │   │
    │   └── resources/
    │       ├── images/
    │       ├── levels/
    │       └── sounds/
    │
    └── test/
        ├── java/
        └── resources/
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

- **Lancer le build complet :**
  ```bash
  mvn clean package
  ```

### Exécution

Pour exécuter le programme, lancez simplement la commande suivante :
...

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
- Maven (build & dépendances)

### Dépendences

- Checkstyle (qualité du code)
- JUnit 5 et Mockito (tests)

---

## Auteurs

Les auteurs sont consignés dans le fichier [AUTHORS](./AUTHORS.md).

Projet réalisé dans le cadre de l'UE Compléments de Programmation Orientée Objet (Université Paris Cité – 2026–2027).  
Serveur GitLab : ...

Projet académique — Licence libre MIT (voir fichier [LICENSE](./LICENSE)).

---

PROXY_HOST : 194.254.199.96
PROXY_PORT : 3128