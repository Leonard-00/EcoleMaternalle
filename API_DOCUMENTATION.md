# Service Gestion des Classes - Documentation API

## Vue d'ensemble
Ce service gère les classes de l'école maternelle, leur affectation aux enseignants et la gestion des promotions.

## Base de données
- **SGBD** : Apache Derby
- **Schéma** : 2 tables principales (CLASSE et ENSEIGNANT)
- **Configuration** : DataSource JNDI "jdbc/derby"

---

## 📚 API REST - Enseignants

### 1. Récupérer tous les enseignants
```
GET /resources/enseignants
Response: 200 OK - Liste d'enseignants (JSON/XML)
```

**Exemple de réponse :**
```json
[
  {
    "id": 1,
    "nom": "Dupont",
    "prenom": "Marie",
    "email": "marie.dupont@school.fr",
    "telephone": "06-12-34-56-78",
    "specialite": "Maternelle"
  }
]
```

### 2. Récupérer un enseignant par ID
```
GET /resources/enseignants/{id}
Parameters:
  - id (Path) : ID de l'enseignant
Response: 200 OK | 404 Not Found
```

**Exemple :**
```
GET /resources/enseignants/1
```

### 3. Créer un nouvel enseignant
```
POST /resources/enseignants
Content-Type: application/json

Body:
{
  "nom": "Martin",
  "prenom": "Sophie",
  "email": "sophie.martin@school.fr",
  "telephone": "06-98-76-54-32",
  "specialite": "Petite Section"
}

Response: 201 Created | 400 Bad Request
```

### 4. Mettre à jour un enseignant
```
PUT /resources/enseignants/{id}
Content-Type: application/json

Body: Objet Enseignant complet
Response: 200 OK | 404 Not Found
```

### 5. Supprimer un enseignant
```
DELETE /resources/enseignants/{id}
Response: 204 No Content | 404 Not Found
```

### 6. Rechercher des enseignants par nom
```
GET /resources/enseignants/recherche/{nom}
Parameters:
  - nom (Path) : Nom partiel ou complet
Response: 200 OK - Liste d'enseignants
```

**Exemple :**
```
GET /resources/enseignants/recherche/Dupont
```

---

## 🎓 API REST - Classes

### 1. Récupérer toutes les classes
```
GET /resources/classes
Response: 200 OK - Liste de classes (JSON/XML)
```

**Exemple de réponse :**
```json
[
  {
    "id": 1,
    "nom": "Petite Section A",
    "promotion": "2024-2025",
    "capacite": 25,
    "enseignant": {
      "id": 1,
      "nom": "Dupont",
      "prenom": "Marie"
    },
    "description": "Classe pour enfants de 2-3 ans"
  }
]
```

### 2. Récupérer une classe par ID
```
GET /resources/classes/{id}
Parameters:
  - id (Path) : ID de la classe
Response: 200 OK | 404 Not Found
```

### 3. Créer une nouvelle classe
```
POST /resources/classes
Content-Type: application/json

Body:
{
  "nom": "Moyenne Section B",
  "promotion": "2024-2025",
  "capacite": 28,
  "enseignant": {
    "id": 2
  },
  "description": "Classe pour enfants de 3-4 ans"
}

Response: 201 Created | 400 Bad Request
```

**Validation requise :**
- `nom` : obligatoire, unique
- `promotion` : obligatoire
- `capacite` : obligatoire, > 0
- `enseignant.id` : obligatoire, doit exister

### 4. Mettre à jour une classe
```
PUT /resources/classes/{id}
Content-Type: application/json

Body: Objet Classe complet
Response: 200 OK | 404 Not Found | 400 Bad Request
```

### 5. Supprimer une classe
```
DELETE /resources/classes/{id}
Response: 204 No Content | 404 Not Found
```

### 6. Récupérer les classes par promotion
```
GET /resources/classes/promotion/{promotion}
Parameters:
  - promotion (Path) : Année scolaire (ex: 2024-2025)
Response: 200 OK - Liste de classes
```

**Exemple :**
```
GET /resources/classes/promotion/2024-2025
```

### 7. Récupérer les classes d'un enseignant
```
GET /resources/classes/enseignant/{enseignantId}
Parameters:
  - enseignantId (Path) : ID de l'enseignant
Response: 200 OK - Liste de classes | 404 Not Found (enseignant)
```

**Exemple :**
```
GET /resources/classes/enseignant/1
```

### 8. Récupérer une classe par nom
```
GET /resources/classes/nom/{nom}
Parameters:
  - nom (Path) : Nom exact de la classe
Response: 200 OK | 404 Not Found
```

**Exemple :**
```
GET /resources/classes/nom/Petite%20Section%20A
```

---

## 🔄 Intégration avec d'autres services

### Service Gestion des Enfants
- **Requête vers Classes** : Récupérer la classe d'un enfant
- **Endpoint** : `GET /resources/classes/{id}`

### Service Gestion de la Mobilité
- **Requête vers Classes** : Obtenir la classe d'un enfant pour afficher son historique
- **Endpoint** : `GET /resources/classes/enseignant/{enseignantId}`

---

## 📊 Entités de données

### Classe
```java
@Entity
public class Classe {
    Long id;                      // ID généré automatiquement
    String nom;                   // Nom unique de la classe
    String promotion;             // Année scolaire (ex: 2024-2025)
    Integer capacite;             // Nombre maximum d'enfants
    Enseignant enseignant;        // Référence à l'enseignant (obligatoire)
    String description;           // Description optionnelle
}
```

### Enseignant
```java
@Entity
public class Enseignant {
    Long id;                      // ID généré automatiquement
    String nom;                   // Nom (obligatoire)
    String prenom;                // Prénom (obligatoire)
    String email;                 // Email (optionnel)
    String telephone;             // Téléphone (optionnel)
    String specialite;            // Spécialité pédagogique (optionnel)
}
```

---

## 🛠️ Configuration requise

### DataSource Derby
Le serveur GlassFish doit avoir configuré une DataSource JNDI :
- **Nom JNDI** : `jdbc/derby`
- **Type** : Apache Derby Embedded Database
- **Base** : `EcoleMatertelleDB`

### Persistence Unit
- **Nom** : `my_persistence_unit`
- **Type de transaction** : JTA
- **DDL** : Auto-création des tables (create-or-extend-tables)

---

## 🧪 Tests des API

### Avec cURL

**Créer un enseignant :**
```bash
curl -X POST http://localhost:8080/EcoleMaternelle/resources/enseignants \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Martin",
    "prenom": "Sophie",
    "email": "sophie@school.fr"
  }'
```

**Créer une classe :**
```bash
curl -X POST http://localhost:8080/EcoleMaternelle/resources/classes \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Petite Section A",
    "promotion": "2024-2025",
    "capacite": 25,
    "enseignant": {"id": 1}
  }'
```

**Récupérer toutes les classes :**
```bash
curl http://localhost:8080/EcoleMaternelle/resources/classes
```

---

## ✅ Checklist de déploiement

- [ ] Base de données Derby configurée sur GlassFish
- [ ] DataSource JNDI `jdbc/derby` créée
- [ ] Application compilée avec Maven
- [ ] Déployée sur GlassFish
- [ ] Tables CLASSE et ENSEIGNANT créées automatiquement
- [ ] API REST testées
