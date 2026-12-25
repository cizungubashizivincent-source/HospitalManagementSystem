# Hospital Management System (Kotlin)

Système complet de gestion hospitalière développé en **Kotlin** suivant une architecture propre (Domain-Driven Design).

## Fonctionnalités

1. **Gestion des Patients** : Enregistrement, dossier médical, historique des consultations et hospitalisations.
2. **Gestion des Médecins** : Spécialisations, honoraires et planning.
3. **Rendez-vous & Consultations** : Planification, suivi, diagnostic, prescription d'ordonnances et génération automatique des factures.
4. **Gestion des Chambres** : Chambres standard, soins intensifs (ICU), suivi d'occupation et tarification journalière.
5. **Facturation & Paiement** : Suivi des factures de consultation et d'hospitalisation, états de paiement.

## Structure du Projet

- `src/main/kotlin/com/hospital/management/model/` : Entités du domaine (Patient, Doctor, Appointment, Room, Bill).
- `src/main/kotlin/com/hospital/management/repository/` : Stockage et persistance en mémoire.
- `src/main/kotlin/com/hospital/management/service/` : Logique métier (HospitalService).
- `src/main/kotlin/com/hospital/management/Main.kt` : Point d'entrée et scénario de démonstration CLI.
- `src/test/kotlin/` : Tests unitaires JUnit 5.
- `.github/workflows/ci.yml` : Pipeline CI/CD GitHub Actions pour la compilation et les tests automatiques.

## Compilation et Exécution (Local)

Assurez-vous d'avoir installé **Java JDK 17** et **Gradle**.

```bash
# Compiler le projet
gradle build

# Exécuter l'application
gradle run

# Lancer les tests unitaires
gradle test
```

## GitHub Actions CI/CD

À chaque `push` ou `pull_request` sur la branche `main` / `master`, GitHub Actions exécute automatiquement :
1. L'installation de Java 17.
2. La compilation du projet Kotlin.
3. L'exécution de la suite de tests unitaires.
