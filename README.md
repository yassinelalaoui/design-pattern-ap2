# Patron Observer en Java

Ce petit projet reprend la démonstration du cours autour du patron Observer. Il présente deux manières de transmettre un changement :

- **Push** : le sujet envoie directement la nouvelle valeur à chaque observateur.
- **Pull** : le sujet signale le changement; l’observateur récupère ensuite l’état auprès de lui.

La démonstration inclut un observateur qui affiche les valeurs, un autre qui garde un historique et en calcule la moyenne, les opérations d’abonnement et de désabonnement, puis des exemples avec classe anonyme et lambda.

## Lancer la démonstration

Avec Java 17 et Maven installés, depuis ce dossier :

```powershell
mvn -DskipTests compile
java -cp target/classes ma.glsid.designpatterns.obs.Main
```

Les démonstrations sont séparées dans les packages `obs.push` et `obs.pull`. Les rapports, captures et transcriptions de travail sont conservés localement et exclus du dépôt.
