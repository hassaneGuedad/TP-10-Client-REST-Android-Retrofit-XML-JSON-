# RestClient Android App

Une application Android simple qui interagit avec une API REST pour gérer des comptes bancaires.  
L'application utilise **Retrofit** pour les appels HTTP et **Jetpack Compose** pour l'interface utilisateur.

---

## Fonctionnalités

- Affichage de la liste des comptes depuis un serveur REST.
- Ajout, modification et suppression de comptes.
- Support du format JSON et XML pour les requêtes et réponses.
- Interface moderne avec Jetpack Compose.
- Gestion des erreurs avec des messages utilisateur (Toast / AlertDialog).

---

## Technologies utilisées

- **Kotlin**
- **Jetpack Compose**
- **Retrofit 2**
- **OkHttp**
- **Maven / Gradle**
- **Android Studio**
- **Material3 Components**

---

## Installation

1. Cloner le projet :
   ```bash
   git clone https://github.com/votre-utilisateur/restclient.git
Ouvrir le projet dans Android Studio.

Synchroniser Gradle pour télécharger les dépendances.

Lancer l'application sur un émulateur ou un appareil physique.

Configuration
API Base URL à définir dans Retrofit :

kotlin
Copier le code
const val BASE_URL = "http://votre-api.com/api/"
Si vous utilisez XML, ajouter l’en-tête :

kotlin
Copier le code
@Headers("Accept: application/xml")
Structure du projet
bash
Copier le code
restclient/
│
├── app/
│   ├── src/main/
│   │   ├── java/ma/projet/  -> Classes Kotlin (MainActivity, Adapter, Model)
│   │   ├── res/             -> Layouts, icons, themes
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
Usage
Lancer l’application.

Ajouter un compte via le dialog.

Supprimer un compte en appuyant sur l’icône de suppression.

La liste se met automatiquement à jour depuis le serveur après chaque opération.

Auteur
Hassan Guedad

Étudiant MIAGE 5ème année

Email : hassan15guedad@gmail.com
