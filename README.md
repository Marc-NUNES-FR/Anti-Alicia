# Anti-Alicia

Une app Android **invisible** : aucune icône dans le lanceur, aucun écran. Elle vit uniquement dans la **barre de contrôle (tuiles Quick Settings)** sous forme d'un bouton façon « mode avion ».

English version below.

## Ce que fait la tuile

Un appui sur la tuile **Anti-Alicia** :

- ** Coupe internet** (Wi-Fi / données), sans passer par le vrai mode avion — les appels et SMS continuent de fonctionner ;
- Active le **mode silencieux / muet** ;
- Active le mode **Ne pas déranger (NPD)** ;
- La tuile **change d'apparence** quand elle est active : icône barrée, état allumé, libellé « Internet coupé ».

Un second appui restaure l'internet, la sonnerie et le filtre Ne pas déranger précédents.

## Ajouter la tuile

1. Installer l'APK (`app/build/outputs/apk/debug/app-debug.apk`).
2. Ouvrir la barre de contrôle, appuyer sur le crayon (modifier), faire défiler jusqu'à **Anti-Alicia** et la glisser dans les tuiles actives.

Au premier appui, Android demande l'autorisation **« Ne pas déranger »** : l'app ouvre directement le bon écran de réglages, il suffit d'accepter.

## Limitation connue (Android 10+)

Depuis Android 10, une app normale n'a plus le droit de couper le Wi-Fi / les données en silence. Sur Android 10+, l'app ouvre donc le **panneau Internet** du système (un seul appui de plus pour couper/relancer), tout en activant automatiquement le silence et le NPD. Sur Android 9 et moins, le Wi-Fi est coupé automatiquement.

## Build

Le workflow GitHub Actions **Build APK** (repris de Calculator) compile `assembleDebug` + `assembleRelease` à chaque push/PR et dépose les APK en artifacts. S'il n'y a pas de keystore configuré (`secrets.SIGNING_KEYSTORE_BASE64`, etc.), la release retombe sur la signature debug.

En local :

```bash
./gradlew assembleDebug
```

## License

GPL-3.0 (voir [LICENSE](LICENSE)).
