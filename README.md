# Patron Observer en Java

Ce projet reprend les patrons étudiés dans l’AP. Il présente deux manières de transmettre un changement avec Observer :

- **Push** : le sujet envoie directement la nouvelle valeur à chaque observateur.
- **Pull** : le sujet signale le changement; l’observateur récupère ensuite l’état auprès de lui.

La démonstration inclut un observateur qui affiche les valeurs, un autre qui garde un historique et en calcule la moyenne, les opérations d’abonnement et de désabonnement, puis des exemples avec classe anonyme et lambda.

Il présente aussi le patron Décorateur sous une forme générale (composant et décorateurs chaînables), puis avec l’exemple des boissons. Chaque supplément enveloppe la boisson courante, ajoute son prix et enrichit sa description; on peut répéter un supplément ou en combiner plusieurs sans créer une classe pour chaque combinaison.

## Lancer la démonstration

Avec Java 17 et Maven installés, depuis ce dossier :

```powershell
mvn -DskipTests compile
java -cp target/classes ma.glsid.designpatterns.obs.Main
```

Les exemples sont organisés dans les packages `obs.push`, `obs.pull` et `decorator`. Les rapports, captures et transcriptions de travail sont conservés localement et exclus du dépôt.
