# Configuration GlassFish pour EcoleMaternelle

## 📌 Créer la Connection Pool Derby (Option ligne de commande)

Si vous préférez faire via la ligne de commande au lieu de l'admin console :

```bash
# Naviguer vers GlassFish
cd "C:\glassfish\bin"

# Créer la Connection Pool
asadmin create-jdbc-connection-pool --datasourceclassname org.apache.derby.jdbc.EmbeddedDataSource --property DatabaseName=EcoleMaternelleDB DerbyPool

# Créer la JDBC Resource
asadmin create-jdbc-resource --connectionpoolid DerbyPool jdbc/derby
```

## 📋 Configuration manuelle (Admin Console - http://localhost:4848)

### 1. Créer Connection Pool
- **Resources** → **JDBC** → **Connection Pools** → **New**
  - Name: `DerbyPool`
  - Resource Type: `javax.sql.DataSource`
  - Database Driver Vendor: `Apache Derby`
  
### 2. Propriétés optionnelles
- User: `APP`
- Password: `APP`
- DatabaseName: `EcoleMaternelleDB`

### 3. Créer JDBC Resource
- **Resources** → **JDBC** → **JDBC Resources** → **New**
  - JNDI Name: `jdbc/derby`
  - Pool Name: `DerbyPool`
  - Click **OK**

### 4. Tester la connexion
- Allez au **Connection Pool** → **Ping**

---

## ✅ Vérifier la persistence.xml

La configuration actuelle utilise :

```xml
<persistence-unit name="my_persistence_unit" transaction-type="JTA">
    <provider>org.eclipse.persistence.jpa.PersistenceProvider</provider>
    <jta-data-source>jdbc/derby</jta-data-source>
    ...
</persistence-unit>
```

C'est correct ! Assurez-vous que `jdbc/derby` est créé dans GlassFish.

---

## 🔍 Dépannage

### Erreur : "Cannot find DataSource"
→ La DataSource JNDI n'existe pas. Créez-la comme décrit ci-dessus.

### Erreur : "Connection refused"
→ Le serveur Derby n'est pas lancé. GlassFish inclut Derby, il démarre généralement avec GlassFish.

### Erreur : "Cannot create table"
→ Vérifiez que les permissions d'accès à la base sont correctes, ou videz la base et redéployez.

### Redéployer complètement

```bash
# Nettoyer et recompiler
mvn clean package

# Redéployer via GlassFish CLI (asadmin)
asadmin undeploy EcoleMaternelle
asadmin deploy target/EcoleMaternelle-1.0.war
```
