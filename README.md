# TP Java : Classe, héritage et polymorphisme

Application pédagogique qui modélise les personnes d'un établissement
(étudiants et enseignants). Projet réalisé avec Eclipse.

## Contenu du projet (package `ecole`)

- `Personne` : classe abstraite (nom, prénom, email, méthode abstraite `getRole()`)
- `Etudiant` : hérite de `Personne` (matricule, notes, calcul de la moyenne)
- `Enseignant` : hérite de `Personne` (spécialité, nombre d'heures)
- `Cours` : bonus, affiche le meilleur étudiant d'un cours
- `Main` : crée un tableau `Personne[]` et illustre le polymorphisme

## Notions illustrées

- Classe abstraite et méthode abstraite
- Héritage (`extends`, `super`)
- Redéfinition de méthodes (`@Override`)
- Polymorphisme

## Exécution

Lancer la classe `Main` (Run As > Java Application).

## Rapport

Le rapport du TP (captures d'écran, lien GitHub, réponse à la question 11) se trouve dans le fichier `TP_Java_ChaabaYesmine.pdf`.

## Auteure

Yesmine Chaaba
