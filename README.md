# Gestion de Produits (TP Spring Boot & Spring Security)

Cette application est une application JEE Spring Boot permettant de gérer des produits. Elle intègre la persistance des données avec Spring Data JPA, un moteur de template Thymeleaf avec Bootstrap 5 pour le design, et une sécurisation robuste avec Spring Security.

---

## 🚀 Fonctionnalités implémentées

- **Catalogue & Recherche** : Affichage de la liste des produits avec pagination et recherche dynamique par mot-clé (désignation).
- **Gestion des Produits** :
  - **Ajout** : Formulaire d'ajout de produit avec validation stricte (nom entre 4 et 50 caractères, prix et quantité $\ge 0$).
  - **Modification** : Édition en conservant l'identifiant et la pagination/recherche active.
  - **Suppression** : Bouton de suppression directe avec boîte de confirmation.
- **Sécurité et Contrôle d'Accès** :
  - Page de connexion personnalisée et sécurisée.
  - Gestion des rôles avec accès restreints :
    - Rôle `ADMIN` : Accès complet (Ajouter, Modifier, Supprimer).
    - Rôle `USER` : Consultation et recherche uniquement (les boutons d'action sont masqués dans l'interface et les routes sont protégées).
  - Gestion d'une page personnalisée en cas d'accès refusé (Erreur 403).
- **Design moderne** : Interface soignée utilisant Bootstrap 5, des polices personnalisées et des indicateurs visuels colorés pour l'état des stocks (Disponible, Stock faible, Rupture).
- **Initialisation automatique** : Données de démonstration chargées en base au démarrage.

---

## 🔑 Comptes de Test

| Rôle | Nom d'utilisateur | Mot de passe | Droits |
| :--- | :--- | :--- | :--- |
| **USER** | `user` | `1234` | Lecture, recherche et pagination uniquement. |
| **ADMIN** | `admin` | `1234` | Tous les droits (lecture, recherche, ajout, édition, suppression). |

---

## 🛠️ Installation et Démarrage

### Prérequis
- Un JDK 17 (disponible dans le dossier `.tools/jdk/` de ce projet).

### Démarrage du projet
Exécutez la commande suivante dans le dossier racine du projet pour lancer le serveur :
```bash
JAVA_HOME=.tools/jdk ./mvnw spring-boot:run
```

L'application sera alors accessible sur : **[http://localhost:8080/](http://localhost:8080/)**

### Accès à la Console H2 Database
Pour visualiser la base de données en mémoire :
- URL : **[http://localhost:8080/h2-console](http://localhost:8080/h2-console)**
- JDBC URL : `jdbc:h2:mem:productsdb`
- Nom d'utilisateur : `sa`
- Mot de passe : *(laisser vide)*

---

## 🧪 Exécution des Tests

Pour valider le fonctionnement de la couche DAO (ProductRepository), exécutez la suite de tests unitaires avec :
```bash
JAVA_HOME=.tools/jdk ./mvnw test
```
