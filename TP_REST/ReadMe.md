# TP REST – Agence et Hôtels

## Présentation

Ce projet est une implémentation d’une agence de voyage utilisant des Web Services REST.  
L’agence récupère des informations sur des hôtels et appelle leurs services (disponibilité, réservation) via HTTP.

Le projet est composé de trois applications Spring Boot distinctes :
- un serveur hôtel
- un serveur agence
- un client avec une interface utilisateur simple

---

## Contenu du projet

### 1. Hotel Server
Ce serveur gère les hôtels, les chambres et les réservations.  
Il expose les services REST utilisés par l’agence.

Classe de démarrage : HotelServerApplication  
Package principal : hadrienClement.hotel_server  

---

### 2. Agence Server
Ce serveur représente l’agence de voyage.  
Il communique avec le serveur hôtel uniquement via des appels REST et n’utilise pas directement ses classes métier.

Classe de démarrage : AgenceServerApplication  
Package principal : hadrienClement.agence_server  

---

### 3. Client
Le client consomme les services REST exposés par l’agence et fournit une interface utilisateur simple.

Classe de démarrage : TPrestClientApplication  
Package principal : hadrienClement.TPrest_client  

---

## Lancement du projet

L’ordre de lancement est important.

1. Lancer le serveur hôtel  
   Démarrer la classe HotelServerApplication du projet hotel_server.

2. Lancer le serveur agence  
   Démarrer la classe AgenceServerApplication du projet agence_server.

3. Lancer le client  
   Démarrer la classe TPrestClientApplication du projet client.

---

## Technologies utilisées

- Java
- Spring Boot
- REST (JSON)
- Maven

---

## Informations complémentaires

- Les dates doivent être fournies au format yyyy-MM-dd dans les URIs et dd-MM-yyyy dans l'UI
- Les villes sont représentées par un enum (PARIS, MARSEILLE, LYON)
- Le projet met l’accent sur la séparation des responsabilités entre les différents serveurs
