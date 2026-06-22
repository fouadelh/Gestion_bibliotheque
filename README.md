# projet Java Gestion_bibliotheque


## 1. Présentation du projet

Ce projet consiste à développer une application Java de gestion d'une bibliothèque universitaire avec une interface console. L'objectif est de mettre en pratique les concepts de programmation orientée objet (POO) et UML étudiés pendant le cours.

## 2. Objectif de l'application

Application console permettant de gérer:
- Les documents (Livres, Magazines, Mémoires)
- Les utilisateurs (Étudiants, Enseignants)
- Les emprunts et retours de documents
- La recherche de documents
- L'affichage des emprunts

## 3. Explication des principales classes

### Classes abstraites:
- **Document**: Classe mère avec attributs communs (id, titre, auteur, année, disponible)
- **Utilisateur**: Classe mère avec attributs communs (id, nom, email)

### Classes filles (Document):
- **Livre**: nombrePages, genre
- **Magazine**: numeroEdition, moisPublication
- **Memoire**: niveau, encadrant

### Classes filles (Utilisateur):
- **Etudiant**: filiere, niveau
- **Enseignant**: departement, specialite

### Classes métier:
- **Emprunt**: Utilisateur, Document, dateEmprunt, dateRetourPrevue
- **Gestionnaire<T>**: Classe générique pour gérer les listes d'objets
- **BibliothequeService**: Logique principale de l'application
- **MenuConsole**: Interface utilisateur en mode console

## 4. Collections Java utilisées

1. **ArrayList<Document>**: Stocke tous les documents
2. **ArrayList<Utilisateur>**: Stocke tous les utilisateurs
3. **ArrayList<Emprunt>**: Stocke tous les emprunts en cours
4. **HashSet<String>**: Stocke les emails pour éviter les doublons

## 5. Exceptions personnalisées

1. **DocumentIndisponibleException**: Document déjà emprunté
2. **DocumentIntrouvableException**: Document non trouvé
3. **UtilisateurIntrouvableException**: Utilisateur non trouvé
4. **EmpruntImpossibleException**: Erreur lors de l'emprunt
5. **EmailDejaExisteException**: Email déjà utilisé par un utilisateur
   c'est Gestion des cas d'erreur: documents non trouvés, indisponibles, emails dupliqués.

## 6. Organisation en packages

```
src/
└── ma/ensate/bibliotheque/
    ├── Main.java
    ├── models/
    │   ├── Document.java (abstraite)
    │   ├── Livre.java
    │   ├── Magazine.java
    │   ├── Memoire.java
    │   ├── Utilisateur.java (abstraite)
    │   ├── Etudiant.java
    │   ├── Enseignant.java
    │   └── Emprunt.java
    ├── services/
    │   ├── BibliothequeService.java
    │   └── Gestionnaire.java
    ├── exceptions/
    │   ├── DocumentIndisponibleException.java
    │   ├── DocumentIntrouvableException.java
    │   ├── UtilisateurIntrouvableException.java
    │   ├── EmpruntImpossibleException.java
    │   └── EmailDejaExisteException.java
    └── app/
        └── MenuConsole.java
```

## 7. Diagrammes UML

### Diagramme de classes
Voir fichier: `java_fin_module/UML/Diagramme_Classes.png`

### Diagramme de cas d'utilisation
Voir fichier: `java_fin_module/UML/Diagramme_Cas_Utilisation.png`

## 8. Conclusion

Ce projet démontre:
- La modélisation UML d'une application réelle
- L'utilisation des concepts POO (héritage, encapsulation, polymorphisme)
- L'utilisation des collections Java et classes génériques
- La gestion des exceptions personnalisées
- L'organisation d'un projet en packages clairs
