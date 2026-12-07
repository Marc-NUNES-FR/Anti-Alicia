# Anti-Alicia

Une app Android **invisible** : aucun écran, elle n'ouvre jamais rien. Elle vit uniquement dans la **barre de contrôle (tuiles Quick Settings)** sous la forme d'une tuile **« Mode avion »**.

Le nom affiché est volontairement banal — **« Nettoyeur Ultra »** — et le logo une étoile de propreté sur dégradé violet/cyan, pour passer inaperçue dans la liste des apps (personne n'a besoin de savoir qu'elle pilote le mode Ne pas déranger 😉).

English version below.

## Ce que fait la tuile

Un appui sur la tuile **Anti-Alicia** :

- Active le **mode muet / silencieux** ;
- Active le mode **Ne pas déranger (NPD)** en silence total ;
- La tuile **change d'apparence** quand elle est active : icône cloche barrée, état allumé, libellé « Mode silence ».

Un second appui restaure la sonnerie et le filtre Ne pas déranger précédents.

## Ajouter la tuile

1. Installer l'APK (`app/build/outputs/apk/debug/app-debug.apk`).
2. Ouvrir la barre de contrôle, appuyer sur le crayon (modifier), faire défiler jusqu'à **Anti-Alicia** et la glisser dans les tuiles actives.

Au tout premier appui uniquement, Android demande l'autorisation **« Ne pas déranger »** : c'est la seule chose que l'app peut ouvrir, et une seule fois. Ensuite, plus rien ne s'ouvre jamais.

## Build

Le workflow GitHub Actions **Build APK** (repris de Calculator) compile `assembleDebug` + `assembleRelease` à chaque push/PR et dépose les APK en artifacts. S'il n'y a pas de keystore configuré (`secrets.SIGNING_KEYSTORE_BASE64`, etc.), la release retombe sur la signature debug.

En local :

```bash
./gradlew assembleDebug
```

## License

GPL-3.0 (voir [LICENSE](LICENSE)).

---

# Anti-Alicia (English)

An **invisible** Android app: no launcher icon, no screen, it never opens anything. It only lives in the **Quick Settings control bar** as an **Anti-Alicia** tile.

Tapping the tile enables **silent mode** and **Do Not Disturb** (total silence), and the tile changes appearance while active (crossed bell icon, active state, "Silent mode" label). Tapping again restores the previous ringer mode and DND filter.

On the very first tap only, Android asks for the **"Do Not Disturb"** access permission — the only screen the app can ever open.
