# Livrable 2 : Domaine

**Projet :** Système de gestion d'événements de randonnée Cairn (CAR-HMS)
**Équipe :** _[nom de l'équipe]_
**Cours :** SEG 3502, automne 2026
**Professeur :** Kalonji Kalala
**Date :** _[date de remise]_
**Numéro du livrable :** 2

| Membre | Numéro d'étudiant | Nom d'utilisateur GitHub |
|---|---|---|
| Bwen Kayembe Entus | 300308680 | _[à compléter]_ |
| Derrian Cole McFarlane | 300307495 | _[à compléter]_ |

---

## 1. Sommaire exécutif

_[Une ou deux phrases : objet du document, lecteur visé, résumé du contenu.]_

## 2. Description de l'équipe et des rôles

| Membre | Tâches réalisées | % du travail | Heures |
|---|---|---|---|
| Bwen Kayembe Entus | | | |
| Derrian Cole McFarlane | | | |

_[Si la répartition est inégale, expliquez pourquoi dans un court paragraphe.]_

## 3. Hypothèses et décisions de conception

> Section à rédiger par l'équipe, sans IA générative.
> Listez toute décision des diagrammes de classes ou des réalisations qui ne découle pas
> directement des contrats ou des exigences.

1. _[...]_

## 4. Modèle du domaine

> Section à réaliser par l'équipe, sans IA générative.
> Un diagramme de classes UML par sous-domaine. Liste de vérification pour chaque diagramme :
>
> - [ ] chaque concept est marqué entité ou objet-valeur
> - [ ] les agrégats sont visibles, chacun avec son entité racine
> - [ ] les associations à l'intérieur d'un agrégat sont des agrégations UML
> - [ ] les associations entre agrégats différents sont des références par id
>       (ensemble ou liste d'ids quand la multiplicité est « plusieurs »)
> - [ ] toutes les associations ont leurs multiplicités

### 4.1 _[Sous-domaine]_

```mermaid
classDiagram
    %% à compléter par l'équipe
```

## 5. Réalisations de cas d'utilisation

> Section à réaliser par l'équipe, sans IA générative.
> Diagrammes de séquence de niveau 1 et de niveau 2 pour chaque cas ci-dessous.
> Chaque réalisation utilise la façade du sous-domaine, des fabriques pour créer les entités,
> des dépôts pour les récupérer et les stocker, et émet un événement de domaine pour chaque
> changement d'état des postconditions.

### 5.1 Parcourir les randonnées
#### Niveau 1
```mermaid
sequenceDiagram
    %% à compléter par l'équipe
```
#### Niveau 2
```mermaid
sequenceDiagram
    %% à compléter par l'équipe
```

### 5.2 Enregistrer un randonneur
### 5.3 S'inscrire à une randonnée
### 5.4 Annuler une inscription
### 5.5 Mettre à jour un randonneur
### 5.6 Fermer une randonnée
### 5.7 Envoyer un rappel de randonnée
### 5.8 Créer une randonnée
### 5.9 Annuler une randonnée

## 6. Déclaration d'utilisation de l'IA générative

**Conception (sections 3, 4 et 5) :** _[déclarez ici ; l'IA générative n'est pas permise pour ces sections.]_

**Implémentation (code et bonus) :**

| Outil (nom et version) | Parties du code | Ce qui a été demandé | Comment le résultat a été vérifié |
|---|---|---|---|
| Claude (Fable 5.2), Anthropic | `build.gradle.kts` (dépendances Cucumber), `.github/workflows/contracts.yml`, `RunContractsTest.kt`, squelettes des définitions d'étapes (`contracts/steps`), classes vides de `application.usecases.implementation`, `EmailService.kt`, gabarit de ce document | Générer l'échafaudage du dépôt à partir des contrats et des interfaces du livrable 1 | _[à compléter par l'équipe]_ |
| _[autres utilisations]_ | | | |

## 7. Intégration continue (bonus)

- Première exécution, tous les contrats échouent : _[lien]_
- Exécution où tous les tests réussissent : _[lien]_

## 8. Références

1. Kalala, K. (2026). _SEG 3502 : Automne 2026, projet, livrable 2 : Domaine_. Université d'Ottawa.
2. Kalala, K. (2026). _Système de gestion des événements de randonnée du Cairn (CAR-HMS) : Document des exigences initiales (CAR-Req-01)_. Université d'Ottawa.
3. _[solution de référence du livrable 1, tutoriels du cours, etc.]_
