# Utilisation de l'IA

## 1. Écrire l'application REST (ressource JAX-RS, interface GuideTouristique, LlmClient)

**Problème rencontré :** Je n'ai pas essayé d'écrire le TP3 par moi-même.

**Raison de l'utilisation de l'IA :** J'ai demandé directement une version complète du
projet, ce qui ne respecte pas la consigne (utiliser l'IA seulement quand on est bloqué).

**Prompt utilisé :** « on pass tp3 » avec l'énoncé du TP3 en pièce jointe.

**Réponse de l'IA :** Un projet complet : pom.xml, RestConfig, GuideTouristiqueResource,
GuideTouristique et LlmClientForGuideTouristique, avec le paramètre ?nb= pour le bonus.

**Ce que j'ai appris :** (avec tes mots, après avoir relu le code : le rôle de @Path,
@GET, @QueryParam avec @DefaultValue, @SystemMessage avec {{nb}}, et ResponseFormat.JSON)

## 2. Payara qui ne démarre plus

**Problème rencontré :** asadmin start-domain restait bloqué 600 secondes sans démarrer.

**Raison de l'utilisation de l'IA :** Je ne comprenais pas pourquoi Payara ne répondait pas.

**Prompt utilisé :** La sortie du terminal collée, avec « No response from the Domain
Administration Server (domain1) after 600 seconds ».

**Réponse de l'IA :** Un ancien processus Payara occupait les ports 8080 et 4848. On l'a
trouvé avec netstat -ano puis fermé avec Stop-Process avant de redémarrer.

**Ce que j'ai appris :** (avec tes mots : à quoi sert netstat et pourquoi les ports bloquaient)
