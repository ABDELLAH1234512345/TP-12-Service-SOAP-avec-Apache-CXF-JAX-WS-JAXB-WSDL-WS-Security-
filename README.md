# TP12 - Service Web SOAP avec Apache CXF

## 📋 Aperçu

Ce travail pratique démontre l'implémentation d'un service web SOAP en Java en utilisant Apache CXF et JAX-WS. Le projet suit une approche **code-first** où le service est défini via des annotations Java, et le WSDL est généré automatiquement.

## 🎯 Objectifs du TP

1. **Conception d'un service SOAP** avec Apache CXF
2. **Exposition du service** en local via un serveur embarqué Jetty
3. **Compréhension du WSDL** généré automatiquement
4. **Sérialisation d'objets** avec JAXB (Jakarta XML Binding)
5. **Génération et consommation** d'un client SOAP
6. **Ajout de sécurité** WS-Security (UsernameToken) - *à venir*

## 🏗️ Architecture

```
src/main/java/com/example/
├── api/
│   └── HelloService.java          # Interface du service SOAP
├── impl/
│   └── HelloServiceImpl.java      # Implémentation du service
├── model/
│   └── Person.java                # Modèle de données avec annotations JAXB
├── client/
│   └── ClientDemo.java            # Client de démonstration
└── Server.java                    # Serveur SOAP embarqué
```

## 🔧 Technologies Utilisées

- **Java 17**
- **Apache CXF 4.0.3** - Framework pour services web SOAP/REST
- **JAX-WS** - API Java pour services web SOAP
- **JAXB 4.0.1** - Sérialisation/désérialisation XML
- **Maven** - Gestion des dépendances et build
- **Jetty** - Serveur HTTP embarqué

## 📦 Fonctionnalités

Le service expose deux opérations :

### 1. `SayHello`
- **Description** : Envoie un message de salutation personnalisé
- **Paramètre** : `name` (String)
- **Retour** : Message de bienvenue formaté

### 2. `FindPerson`
- **Description** : Recherche une personne par son identifiant
- **Paramètre** : `id` (String)
- **Retour** : Objet `Person` avec id, name et age

## 🚀 Démarrage

### Prérequis
- Java 17 ou supérieur
- Maven 3.6+

### 1. Compiler le projet
```bash
mvn clean compile
```

### 2. Démarrer le serveur SOAP
```bash
mvn exec:java -Dexec.mainClass="com.example.Server"
```

Le service sera disponible à :
- **Endpoint** : `http://localhost:8080/services/hello`
- **WSDL** : `http://localhost:8080/services/hello?wsdl`

### 3. Exécuter le client de test
Dans un nouveau terminal :
```bash
mvn exec:java -Dexec.mainClass="com.example.client.ClientDemo"
```

## 📝 Détails Techniques

### Annotations JAX-WS

- `@WebService` : Marque l'interface comme service web
- `@WebMethod` : Définit une opération du service
- `@WebParam` : Nomme les paramètres dans le WSDL
- `@WebResult` : Nomme le résultat de retour

### Annotations JAXB

- `@XmlRootElement` : Définit l'élément racine XML
- `@XmlElement` : Mappe les propriétés aux éléments XML

### Namespace

Le service utilise le namespace : `http://api.cxf.acme.com/`

## 🔍 Test Manuel avec SoapUI ou Postman

### Exemple de requête SOAP

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:api="http://api.cxf.acme.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <api:SayHello>
         <name>John Doe</name>
      </api:SayHello>
   </soapenv:Body>
</soapenv:Envelope>
```

### Exemple de réponse SOAP

```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:SayHelloResponse xmlns:ns2="http://api.cxf.acme.com/">
         <greeting>Bonjour, John Doe</greeting>
      </ns2:SayHelloResponse>
   </soap:Body>
</soap:Envelope>
```

## 🔐 Sécurité (À venir)

La prochaine étape consistera à ajouter une couche de sécurité WS-Security avec :
- **UsernameToken** : Authentification par nom d'utilisateur et mot de passe
- **Timestamp** : Validation de la fraîcheur des messages
- **Signature** : Intégrité des messages

## 📚 Concepts Clés

### Code-First vs Contract-First
Ce projet utilise l'approche **code-first** :
- On écrit d'abord le code Java avec annotations
- Le WSDL est généré automatiquement par CXF
- Plus rapide pour le développement initial

### Sérialisation JAXB
La classe `Person` est automatiquement convertie en XML grâce à JAXB :
- Constructeur par défaut obligatoire
- Getters/setters pour les propriétés
- Annotations pour contrôler le mapping XML

## 🛠️ Commandes Utiles

```bash
# Nettoyer le projet
mvn clean

# Compiler
mvn compile

# Exécuter les tests
mvn test

# Packager en JAR
mvn package

# Voir le WSDL généré (serveur doit être démarré)
curl http://localhost:8080/services/hello?wsdl
```

## 📖 Ressources

- [Apache CXF Documentation](https://cxf.apache.org/)
- [JAX-WS Specification](https://jakarta.ee/specifications/xml-web-services/)
- [JAXB Tutorial](https://jakarta.ee/specifications/xml-binding/)

## 👤 Auteur

Projet académique - TP12

## 📄 Licence

Projet éducatif
