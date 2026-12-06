# Utilisation de l'IA

## 1. Écrire l'application REST (ressource JAX-RS, interface GuideTouristique, LlmClient)

**Problème rencontré :** J'ai pas compris Tp et les etapes d'initiale pour commencer .

**Raison de l'utilisation de l'IA :** J'ai demandé m'expliquer le tp et comment je peux faire tp etape par etape pour comprendre et aux meme temps pour preparer controle .

**Prompt utilisé :**Possible m'aider pour comprendre le tp et besoin pour reasliser le tp a moi sans besoin d'utiliser IA pour faire 

**Réponse de l'IA :** L'objectif : Créer une API REST (sans interface graphique) sous Payara 7 qui reçoit une ville ou un pays dans l'URL (GET .../api/guide/lieu/{ville}) et renvoie en JSON les 2 lieux principaux à visiter ainsi que le prix moyen d'un repas grâce à Gemini (LangChain4j).

Étapes essentielles :
Projet & Git : Crée un projet Jakarta EE avec le template REST service (serveur Payara 7), initialise Git et fais un 1er commit/push sur GitHub.

Test REST sans IA : Crée GuideTouristiqueResource avec @Path("/guide") et une méthode @GET @Path("lieu/{ville_ou_pays}") qui retourne un simple tableau new String[]{villeOuPays}. Teste l'URL dans le navigateur, note le résultat pour ton mail, puis fais un 2e commit/push.

Dépendances : Copie les dépendances langchain4j et langchain4j-google-ai-gemini depuis ton pom.xml du TP 2.

Interface IA (GuideTouristique) : Définis une méthode avec un @SystemMessage imposant la réponse stricte en JSON (ville_ou_pays, endroits_a_visiter, prix_moyen_repas).

Client LLM (LlmClientForGuideTouristique) : Reprends ta classe du TP 2 avec AiServices et ajoute .responseFormat(ResponseFormat.JSON) sur le modèle Gemini (via GEMINI_API_KEY).

Connexion : Injecte (@Inject) ton client LLM dans GuideTouristiqueResource pour renvoyer directement la réponse JSON de Gemini.

**Ce que j'ai appris :** Ce TP m’a permis de concevoir et de déployer une API REST sous Jakarta EE (JAX-RS) avec le serveur Payara 7, capable de traiter des paramètres dynamiques dans l’URL et de renvoyer des réponses au format JSON. J’ai également appris à intégrer un modèle de langage (Gemini) dans une architecture backend via LangChain4j et l’injection de dépendances CDI, tout en maîtrisant l'ingénierie de prompts et le formatage structuré (ResponseFormat.JSON) pour contraindre l'IA à produire des données directement exploitables sans texte superflu. Enfin, ce travail a renforcé ma pratique du versionnement progressif avec Git et GitHub à travers des étapes incrémentales de développement et de test.

## 2. Payara qui ne démarre plus

**Problème rencontré :** asadmin start-domain restait bloqué 600 secondes sans démarrer.

**Raison de l'utilisation de l'IA :** Je ne comprenais pas pourquoi Payara ne répondait pas.

**Prompt utilisé :** La sortie du terminal collée, avec « No response from the Domain
Administration Server (domain1) after 600 seconds ».

**Réponse de l'IA :** Un ancien processus Payara occupait les ports 8080 et 4848. On l'a
trouvé avec netstat -ano puis fermé avec Stop-Process avant de redémarrer.

**Ce que j'ai appris :** J'ai compris que lorsqu'un serveur ne s'arrête pas proprement, son processus reste actif en arrière-plan et monopolise ses ports réseau (ici le port 8080 pour l'application et le 4848 pour l'administration), ce qui empêche toute nouvelle instance de démarrer et provoque le blocage. J'ai également appris à utiliser la commande netstat -ano pour lister les connexions actives, repérer quel port est occupé et récupérer l'identifiant du processus bloquant (le PID) afin de le fermer manuellement.
