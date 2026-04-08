# AppHotel — Système de gestion d’hôtel

*Hotel management desktop app — JavaFX + MySQL + Maven*

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square)
![JavaFX](https://img.shields.io/badge/JavaFX-21-2F6FAD?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?style=flat-square&logo=mysql&logoColor=white)

Application **bureau** pour gérer les **chambres**, **clients**, **réservations** et consulter des **statistiques**, avec persistance **MySQL** et interface **JavaFX**. Architecture en couches : **UI → DAO → JDBC**.

---

## Aperçu

| | |
|---|---|
| **Objectif** | Gestion opérationnelle d’un hôtel (données réelles en base) |
| **Point d’entrée** | `ui.App` ou `ui.MainApp` |
| **Module Maven** | [`JavaGestionHotel/`](JavaGestionHotel/) |

### Démo visuelle

<!-- Décommente ou ajoute tes images après les avoir placées dans docs/screenshots/ -->

<!--
![Tableau de bord](docs/screenshots/accueil.png)
![Chambres](docs/screenshots/chambres.png)
-->

**Vidéo (optionnel) :** [Lien vers ta démo Loom / YouTube]

---

## Fonctionnalités

- **Tableau de bord** — Synthèse (chambres, disponibilité, clients, réservations), accès rapide aux modules.
- **Chambres** — CRUD, détails, filtre (toutes / disponibles), types *simple*, *double*, *suite*.
- **Clients** — Gestion de la base clients.
- **Réservations** — Création et suivi des séjours.
- **Statistiques** — Indicateurs calculés depuis la BDD (occupation, revenus, etc.).

---

## Prérequis

- **JDK 21+** (aligné sur le `pom.xml`)
- **Maven 3.8+**
- **MySQL 8** (ou compatible)
- Outil pour importer le script SQL (phpMyAdmin, MySQL Workbench, CLI)

---

## Installation & lancement

### 1. Cloner le dépôt

```bash
git clone https://github.com/itskanoute/AppHotel.git
cd AppHotel
```

### 2. Base de données

1. Créer / utiliser la base **`gestion_hotel`**.
2. Importer le script SQL à la racine : [`gestion_hotel (1).sql`](gestion_hotel%20(1).sql)  
   *(Tu peux le renommer en `gestion_hotel.sql` pour plus de clarté.)*

### 3. Connexion JDBC

Modifier si besoin :

`JavaGestionHotel/src/dao/DatabaseConnection.java`

(URL, utilisateur, mot de passe.)

> **Dépôt public :** ne commite pas de mots de passe réels. Préfère des valeurs locales ou une config non versionnée.

### 4. Lancer l’application

```bash
cd JavaGestionHotel
mvn javafx:run
```

**IDE :** exécuter `ui.App` ou `ui.MainApp`.

### 5. Tests

```bash
cd JavaGestionHotel
mvn test
```

---

## Structure du projet

```
AppHotel/
├── JavaGestionHotel/
│   ├── pom.xml
│   └── src/
│       ├── ui/          # Vues JavaFX
│       ├── dao/         # Accès données (JDBC)
│       ├── models/      # Modèles métier
│       └── test/        # JUnit + programmes de test manuels
├── docs/screenshots/    # Captures pour ce README (optionnel)
├── gestion_hotel (1).sql
└── README.md
```

---

## Roadmap (idées)

- Authentification / rôles
- Export PDF ou Excel
- Configuration externalisée (`application.properties`)
- Tests d’intégration DAO (base de test / Testcontainers)

---

## Auteurs

- [@itskanoute](https://github.com/itskanoute)
- <!-- Ajoute les coéquipiers ici -->

---

## Licence

Ce projet est fourni à des fins **éducatives**. Choisis et indique une licence si tu ouvres le code (ex. [MIT](https://choosealicense.com/licenses/mit/)) en ajoutant un fichier `LICENSE` à la racine.
