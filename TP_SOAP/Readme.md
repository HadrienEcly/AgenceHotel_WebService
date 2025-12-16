## Hadrien Clement M1 ICO
# TP Jakarta SOAP : Système de Réservation d'Hôtels

Ce projet implémente une distribution de réservation d'hôtels utilisant **Jakarta SOAP (JAX-WS)** et **Spring Boot**. 
Depuis une interface client faites en Swing on peut gérer la recherche d'hotel et la réservation de chambres.

## Architecture du projet

Le système est organisé autour de trois composants principaux :

1. **Hôtel Service (Serveur)** : Publie des hotels de villes différentes avec un certains nombres de chambres.
2. **Agence Service (Serveur)** : Intermédiaire qui interroge les hôtels, traite les données, appelle les webmethodes des hotels pour rechercher une disponibilité ou reserver encapsule les réponses dans la classe `HotelInfo`.
3. **Client Agence (UI Swing)** : Interface graphique permettant à l'utilisateur de saisir la ville, les dates de séjour et le nombre de lits, les infos récupérés sont celles des HotelInfo.



## Procédure de Lancement

Les composants doivent être lancés dans l'ordre suivant :

1. **Hôtel Service** : Exécuter la classe `HotelPublisherServer`.
   * Le service est publié sur : `http://localhost:8080/IbisMTP_service_web?wsdl` etc...
2. **Agence Service** : Exécuter la classe `AgencePublisherServer`.
   * Ce serveur récupère les données des hôtels et les redistribue sur : `http://localhost:8090/booking_agence_service_web?wsdl`
3. **Interface Client** : Exécuter la classe `ClientAgence`.
   * L'interface Swing permet d'effectuer les recherches et les réservations.

## Vérification de la compatibilité Jakarta

Ce projet utilise le namespace **Jakarta EE**. En cas d'erreur de liaison lors de l'exécution, il est nécessaire de vérifier que les classes générées dans le dossier `target/` utilisent bien les bonnes annotations.

Ouvrez une classe de réponse (ex: `RechercherDispoAgenceResponse.java`) et vérifiez les imports :
* **Correct** : `import jakarta.xml.bind.annotation.*;`
* **Incorrect** : `import javax.xml.bind.annotation.*;`


## Fonctionnalités

* **Critères de recherche** : Saisie de la ville, des dates de début/fin et de la capacité requise (nombre de lits).
* **Gestion des disponibilités** : L'agence renvoie uniquement les hôtels disposant de chambres libres aux dates demandées.
* **Réservation** : Possibilité de valider une réservation dans l'hôtel sélectionné depuis l'interface Swing.
* **2 serveurs** : indépendance du serveur hotel/agence, possibilité de publié plusieurs hotels et plusieurs agences séparément.