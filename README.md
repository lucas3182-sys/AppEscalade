# Validation sécuritaire en escalade — projet Android

Application native **Kotlin + Jetpack Compose** pour tablette Android, conçue
pour un usage EPS : évaluer la sécurité des élèves en escalade (nœuds,
installation du système, assurage en 5 temps, contre-assurage, descente).

## Ouvrir le projet

1. Installer [Android Studio](https://developer.android.com/studio) (dernière version stable).
2. `Fichier > Ouvrir` puis sélectionner le dossier `EscaladeApp`.
3. Laisser Gradle synchroniser (le wrapper Gradle sera généré automatiquement
   par Android Studio si besoin — sinon `File > Sync Project with Gradle Files`).
4. Lancer sur un émulateur tablette ou un appareil réel (`minSdk 26`, soit
   Android 8.0+).

> Le dossier ne contient pas le binaire `gradle-wrapper.jar` (fichier binaire
> non inclus dans cette livraison texte). Android Studio le régénère
> automatiquement à l'ouverture du projet. Si besoin manuellement :
> `gradle wrapper --gradle-version 8.7`.

## Architecture

```
app/src/main/java/com/eps/escalade/
├── MainActivity.kt              # Point d'entrée, thème + navigation
├── data/                        # Modèle de données + persistance locale (Room)
│   ├── Skill.kt                 # Les 5 compétences évaluées
│   ├── EvalColor.kt             # Les 4 niveaux (blanc/rouge/jaune/vert)
│   ├── ClassGroup.kt            # Liste fixe des classes (6A...5F + AS)
│   ├── StudentEntity.kt         # Table "students"
│   ├── EvaluationEntity.kt      # Table "evaluations" (1 ligne par élève+compétence)
│   ├── StudentDao.kt / EvaluationDao.kt
│   ├── AppDatabase.kt           # Base SQLite locale (Room), stockée sur la tablette
│   └── EscaladeRepository.kt
├── viewmodel/AppViewModel.kt    # État de l'appli, exposé aux écrans Compose
└── ui/
    ├── screens/                 # HomeScreen, MenuScreen, ClassListScreen,
    │                            # ValidationTableScreen, ModificationScreen
    ├── components/               # AppTopBar, CarabinerIcon (logo, réutilisable
    │                            # si besoin de le réafficher)
    ├── theme/                    # Couleurs, typographie
    └── Navigation.kt             # NavHost reliant tous les écrans
```

## Fonctionnement

- **Écran d'accueil** : photo/illustration fournie par l'utilisateur en fond
  plein écran + bouton `START`.
- **Menu principal** : même image en fond plein écran, avec la barre du haut
  ("Menu principal" + retour) posée en overlay par-dessus (elle ne réduit
  donc pas la zone visible de l'image) ; deux boutons `Validations
  sécuritaires` / `Modifications`.
- **Validations sécuritaires** → liste des classes → tableau élèves × 5
  compétences (ronds de couleur, tous de même taille). Appuyer sur un rond
  ouvre une fenêtre pour choisir la couleur (blanc = non évalué, rouge = non
  acquis, jaune = en cours d'acquisition, vert = acquis).
- **Modifications** → liste des classes → ajouter / renommer / supprimer des
  élèves. Les changements sont immédiatement visibles côté Validations
  (même base de données).
- Bouton retour (flèche noire) présent sur tous les écrans internes, en plus
  du bouton retour matériel/système Android.
- La classe "Autres élèves à l'AS" s'affiche sous la forme raccourcie "AS"
  dans les en-têtes ("Validations — AS", "Modifications — AS").

## Persistance des données

Toutes les données (élèves, évaluations) sont stockées **localement sur la
tablette** via une base **Room/SQLite** (`escalade.db`), donc disponibles
hors connexion et conservées entre les sessions. Chaque nouvelle évaluation
écrase la précédente pour la paire (élève, compétence) — pas d'historique
par date, conformément au besoin exprimé.

## Pistes d'évolution (non incluses ici, faciles à ajouter)

- Export CSV/PDF des résultats par classe (utile pour les bulletins).
- Écran de connexion par code si l'appareil est partagé entre professeurs.
- Icônes de lancement en PNG haute résolution (le launcher actuel utilise un
  icône vectoriel adaptatif, suffisant à partir d'Android 8).
