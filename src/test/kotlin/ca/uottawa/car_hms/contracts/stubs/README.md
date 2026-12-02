# Stubs

Placez ici les stubs utilisés par les définitions d'étapes :

- un stub par fabrique du domaine (interface dans `domain/<sous-domaine>`)
- un stub par dépôt du domaine (en mémoire, p. ex. une `MutableMap` par id)
- un stub par service de `application.services` (p. ex. `EmailService`), qui enregistre les appels
- un stub de l'émetteur d'événements de domaine, qui garde la liste des événements émis
  pour que les étapes `Then` puissent les vérifier

Les implémentations réelles viendront au livrable 3.
