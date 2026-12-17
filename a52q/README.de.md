# VoLTE für das Galaxy A52 4G (a52q) mit /e/OS und Android 15

[English](README.md) · **Deutsch**

> [!CAUTION]
> **KEINE NOTRUFE.** Dieses Paket unterstützt keine Notrufe (112, 117, 144 usw.). In einem Netz ohne
> 2G und 3G, zum Beispiel in der Schweiz, erreicht das Handy **gar keinen Notruf**. Halte immer ein
> anderes Telefon bereit. Teste das nie mit einem echten Notruf.

> [!WARNING]
> Experimentell und auf eigene Gefahr. Das Paket verändert die Systempartition und die
> SELinux-Regeln. Im schlimmsten Fall startet das Handy nicht mehr und muss neu eingerichtet werden.
> Sichere vorher deine Daten.

In /e/OS fehlt auf Samsung-Handys der Dienst für VoLTE, weil der von Samsung nur mit One UI läuft.
Ohne ihn brauchen Anrufe 2G oder 3G. Wo beides abgeschaltet ist, gehen SMS und Internet, aber keine
Anrufe. Dieses Paket ergänzt den freien Dienst [PhhIms](https://github.com/krazey/ims).

## Unterstützt

Nur das **SM-A525F (a52q)** mit **/e/OS auf Basis von Android 15**, gebaut und genutzt mit /e/OS
4.5.1. Der Installer prüft Modell und Android 15, aber nicht, ob wirklich /e/OS läuft, und er prüft die
Sicherheitsregeln nicht vorab. Installiere es auf nichts anderem. Nicht geeignet für das A52 5G, das A52s 5G
([eigenes Projekt](https://github.com/pheineke/ims-a52sxq)), LineageOS oder die Samsung-Software.

| Anbieter | Stand |
| --- | --- |
| Swisscom (Schweiz) | Anmeldung, Anrufe und Ton in beide Richtungen gingen auf einem Handy mit /e/OS 4.5.1 |
| Alle anderen | Nicht getestet |

## Einschränkungen

- Keine Notrufe, keine Anrufe über WLAN, keine Video- oder Konferenzanrufe.
- Nicht getestet: SMS über VoLTE, Anklopfen und Anrufe im Ausland.
- Nimm Paket `1.0-a52q-2` oder neuer. In der ersten Testversion erneuerte das Handy seine Anmeldung nicht,
  eingehende Anrufe landeten nach einiger Zeit auf der Combox. Das reparierte Paket läuft seit dem
  15. Dezember 2026 auf einem Handy im Alltag; längerer Betrieb ist nicht getestet.
- Die App schreibt Telefonnummern, IMSI und IMEI ins Protokoll. Veröffentliche nie ein unbearbeitetes
  `logcat`.

## Installieren

Du brauchst einen Computer mit `adb`, einen geladenen Akku und eine Datensicherung. Lade das Paket
zum Installieren **und** das zum Entfernen herunter und vergleiche die SHA-256-Prüfsummen. Bewahre
auch die vollständige /e/OS-Datei deiner Version auf.

1. `adb reboot recovery`
2. Am Handy: **Apply update → Apply update from ADB**.
   Wähle nie „Factory reset“ oder „Format data“, das löscht alles.
3. `adb sideload VoLTE-A52-installieren.zip`
4. Bestätige die Signaturwarnung. Sie erscheint, weil das Paket nicht von /e/OS signiert ist.
5. Warte auf `Done.` und wähle **Reboot system now**. Bei `ERROR` nicht neu starten, sondern den Text
   notieren.
6. Wähle `*#*#4636#*#*` → Telefoninformationen → ⋮ → IMS-Status. Dort sollte „Registriert“ stehen.
   Teste dann einen Anruf in beide Richtungen.

## Wenn etwas schiefgeht

Starte die Recovery (Handy ausschalten, per USB an den Computer anschliessen, Lauter + Ein/Aus halten)
und übertrage das Paket zum Entfernen
(`VoLTE-A52-entfernen.zip`) auf dieselbe Weise. Hilft das nicht, übertrage die vollständige
/e/OS-Datei derselben Version.

## Updates

Das Paket installiert ein `addon.d`-Skript. VoLTE sollte deshalb bei /e/OS-Updates erhalten bleiben,
solange es Android 15 bleibt. Das wurde bisher nur am Computer durchgespielt. Mach nach jedem Update
einen Testanruf. Passen die neuen Sicherheitsregeln nicht, schaltet sich VoLTE ab, damit das Handy
trotzdem startet. Ein Wechsel auf Android 16 oder neuer entfernt das Paket, es muss dann neu gebaut
werden.

## Was geändert wird

- Neu sind die privilegierte App `me.phh.ims`, zwei Overlays und ihre Konfigurationsdateien.
- Privilegierte Apps dürfen einen neuen Property-Typ setzen (`phhims_prop`, `phhims.call.*`). Samsungs
  Audio-Dienst wartet auf ein Anrufsignal, das nur Samsungs Funkdienst setzt; ohne es hängen Anrufe.
  Die `neverallow`-Regeln von Android verbieten diesen Zugriff normalerweise.

## Selbst bauen

Siehe die [englische Anleitung](README.md#build).

## Probleme melden

Nenne /e/OS-Version, Paketversion, Anbieter, Ablauf und Uhrzeit. Entferne Telefonnummern, IMSI und IMEI
aus jedem Protokoll.

## Dank und Lizenz

[phhusson/ims](https://github.com/phhusson/ims) von Pierre-Hugues Husson und weiteren,
[amikhasenko/ims](https://github.com/amikhasenko/ims), [krazey/ims](https://github.com/krazey/ims) und
das Recovery-Paket von [pheineke/ims-a52sxq](https://github.com/pheineke/ims-a52sxq). Lizenz: GPL-2.0,
siehe [LICENSE](../LICENSE). Die App enthält die Anbieterliste, die das Ursprungsprojekt aus
Samsung-Firmware übernommen hat.

Keine Verbindung zu Samsung, Murena, der e Foundation, LineageOS oder einem Mobilfunkanbieter.
