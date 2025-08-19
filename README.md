# Projet MOBG5

Ce dépôt contient les sources du projet.

---

## Description

**CarFinder** est une application Android (Kotlin + Jetpack Compose) utilisant l'architecture MVVM pour **rechercher**, **enregistrer** et **comparer** des véhicules.  
Les données techniques proviennent de l’API publique **CarQuery** et sont **persistées en local** avec **Room**.

---

## Fonctionnalités

- **Recherche par marque et modèle**
  - Saisie assistée (suggestions dynamiques)
  - Sélection **année** et **version/finition**
- **Enregistrement local** d’un véhicule (Room)
- **Liste** des véhicules enregistrés
- **Détail** d’un véhicule (catégories de specs : moteur, dimensions, perfs, conso…)
- **Comparaison** côte à côte de 2 véhicules
- **Navigation** avec Bottom Bar (Recherche / Mes véhicules / Comparer)

---

## Architecture

**MVVM** modulaire, un `ViewModel` par flux fonctionnel :

---

## Persistance des données

L'application conserve les données suivantes :

- **Liste des véhicules** : Les véhicules ajoutés par chaque utilisateur sont sauvegardés pour un accès ultérieur.
- **Détails des véhicules** : Informations spécifiques sur chaque véhicule, récupérées via l'API.

---

## Service REST

Pour obtenir les données relatives aux modèles de véhicules, l'application utilise l'API publique suivante :

- **Lien de l'API** : [https://www.carqueryapi.com/api/0.3/](https://www.carqueryapi.com/api/0.3/)

---

## **Auteur**

Kanan Hosam - g54356