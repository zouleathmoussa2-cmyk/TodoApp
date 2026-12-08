# TodoApp

Application Android de gestion de tâches (Todo list), développée en **Kotlin** avec des layouts **XML** dans le cadre d'un TP.

**Video de presentation:** https://drive.google.com/file/d/1WG5NxQv2DEA342Qj86q5SVwPErayOT9w/view?usp=sharing 

## Fonctionnalités

- Afficher la liste des tâches (titre, date de fin, case à cocher, bouton supprimer)
- Ajouter une tâche (titre, description, date de fin, statut)
- Voir le détail d'une tâche
- Modifier une tâche
- Supprimer une tâche
- Cocher une tâche pour la marquer comme terminée (le titre est barré)

## Écrans

| Écran | Fichier layout | Rôle |
|---|---|---|
| Liste | `activity_main.xml` | Titre, bouton **Add** et `RecyclerView` des tâches |
| Ligne de liste | `item_task.xml` | Une tâche : case à cocher, titre, date, poubelle |
| Détail | `activity_task_detail.xml` | Titre, date, statut et description |
| Formulaire | `activity_task_form.xml` | Ajout ou modification d'une tâche |

## Structure du projet

```
app/src/main/
├── java/com/example/todoapp/
│   ├── MainActivity.kt            # Écran de liste
│   ├── model/Task.kt              # Modèle Task + enum Status
│   ├── data/TaskRepository.kt     # Stockage en mémoire (ajout, modif, suppression)
│   ├── ui/
│   │   ├── TaskAdapter.kt         # Adapter du RecyclerView
│   │   ├── TaskDetailActivity.kt  # Écran de détail
│   │   └── TaskFormActivity.kt    # Écran d'ajout / modification
│   └── utils/DateFormatter.kt     # Formatage des dates
└── res/layout/                    # Les 4 layouts XML
```

## Prérequis

- Android Studio (version récente)
- JDK 11 ou plus (inclus avec Android Studio)
- Un téléphone Android (Android 7.0 / API 24 minimum) ou un émulateur

## Installation et lancement

1. Cloner le dépôt :
   ```
   git clone <URL_DU_DEPOT>
   ```
2. Ouvrir le dossier dans Android Studio (**File > Open**).
3. Attendre la fin du Gradle Sync.
4. Brancher un téléphone avec le **débogage USB** activé, ou démarrer un émulateur.
5. Cliquer sur **Run** (triangle vert).

## Flux de mise à jour du statut

1. L'utilisateur coche la case d'une tâche dans la liste.
2. `TaskAdapter` appelle le callback `onToggle`.
3. `MainActivity` appelle `TaskRepository.toggleDone(id)`, qui passe le statut de `TODO` à `DONE` (ou l'inverse).
4. `MainActivity.refresh()` recharge la liste.
5. `TaskAdapter.onBindViewHolder` affiche le titre barré si le statut est `DONE`.

Le statut peut aussi être changé depuis le formulaire (menu déroulant **Status**), via `TaskFormActivity.save()`.

## Limites

Les tâches sont stockées en mémoire : elles sont perdues à la fermeture de l'application.

## Auteur

Projet réalisé par **<MOUSSA ZOULEATH RIT3>**.
