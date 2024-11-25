# Projet MOBG5

Ce dépôt contient les sources du projet.

---

## **Description**

**CarFinder** est une application Android développée en Kotlin qui permet aux utilisateurs de répertorier les véhicules qu'ils ont conduits. Les utilisateurs peuvent s'inscrire, se connecter et ajouter des véhicules à leur collection personnelle. L'application utilise une API pour récupérer des informations détaillées sur les modèles de véhicules. De plus, les utilisateurs peuvent consulter les détails spécifiques de chaque véhicule ajouté.

---

## **Persistance des données**

L'application conserve les données suivantes :

- **Comptes utilisateurs** : Informations d'authentification et données personnelles.
- **Liste des véhicules** : Les véhicules ajoutés par chaque utilisateur sont sauvegardés pour un accès ultérieur.
- **Détails des véhicules** : Informations spécifiques sur chaque véhicule, récupérées via l'API.

---

## **Authentification**

L'application utilise **Firebase Authentication** pour gérer de manière sécurisée l'inscription et la connexion des utilisateurs.

---

## **Service REST**

Pour obtenir les données relatives aux modèles de véhicules, l'application utilise l'API publique suivante, qui est complète et facile à utiliser pour ce cas d'utilisation :

- **Lien de l'API** : [https://vpic.nhtsa.dot.gov/api/](https://vpic.nhtsa.dot.gov/api/)

Cette API offre un large éventail d'informations sur les véhicules, y compris les marques, les modèles, les années et d'autres spécifications techniques.

---

## **Auteur**

Kanan Hosam g54356