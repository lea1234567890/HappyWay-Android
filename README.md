# Happy Way Android

Projet réalisé en Licence, dans le cadre d'un projet intégrateur Android.

Happy Way est une application Android orientée mobilité, avec sélection de profil utilisateur, navigation cartographique et intégration Mapbox. Le projet met en avant la construction d'une application mobile native avec plusieurs écrans, gestion de permissions et affichage de carte.

## Compétences mises en avant

- Développement Android natif en Java.
- Construction d'interfaces XML.
- Navigation entre activités.
- Intégration Mapbox pour la carte et la géolocalisation.
- Gestion des permissions Android.
- Utilisation de Gradle et Android Studio.

## Fonctionnalités

- Écran de sélection de profil.
- Parcours différenciés selon le type d'utilisateur.
- Carte interactive Mapbox.
- Géolocalisation utilisateur.
- Écrans descriptifs et navigation entre activités.

## Technologies

Java, Android SDK, XML layouts, Gradle, Mapbox.

## Configuration Mapbox

Créer un fichier local `gradle.properties` ou définir la propriété suivante dans l'environnement Gradle :

```text
MAPBOX_DOWNLOADS_TOKEN=replace_me
```

Le token réel n'est pas versionné.

## Lancement

Ouvrir le projet avec Android Studio, renseigner un token Mapbox valide, puis lancer l'application sur simulateur ou appareil Android.

## Notes

Les dossiers `.gradle`, `.idea`, `build`, `local.properties` et les tokens ont été retirés de la version publique.
