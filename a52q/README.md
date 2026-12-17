# VoLTE for the Galaxy A52 4G (a52q) on /e/OS with Android 15

**English** · [Deutsch](README.de.md)

> [!CAUTION]
> **NO EMERGENCY CALLS.** This package does not support emergency calls (112, 911, ...). In a
> network without 2G and 3G, for example in Switzerland, the phone **cannot reach emergency
> services at all**. Always keep another phone at hand. Never test this with a real emergency call.

> [!WARNING]
> Experimental and at your own risk. The package changes the system partition and the SELinux
> policy. In the worst case the phone no longer boots and has to be set up again. Back up first.

/e/OS has no IMS service for Samsung phones, because Samsung's only runs on One UI. Without it
calls need 2G or 3G. Where both are gone, SMS and data work but calls do not. This package adds
the open-source IMS stack [PhhIms](https://github.com/krazey/ims) as a recovery zip.

## Supported

Only the **SM-A525F (a52q)** with **/e/OS based on Android 15**, built and used on /e/OS 4.5.1. The
installer checks the model and Android 15, but not whether the ROM is /e/OS, and it does not check the
security policy first. Do not install it on anything else. Not for the A52 5G, the A52s 5G ([separate project](https://github.com/pheineke/ims-a52sxq)),
LineageOS or stock firmware.

| Carrier | Status |
| --- | --- |
| Swisscom (Switzerland) | Registration, calls and two-way audio worked on one phone with /e/OS 4.5.1 |
| All others | Not tested |

## Limits

- No emergency calls, no Wi-Fi calling, no video or conference calls.
- SMS over IMS, call waiting and calls abroad are not tested.
- Use package `1.0-a52q-2` or newer. In the first test release the phone stopped renewing its registration,
  so incoming calls went to voicemail after a while. The fixed package has been in daily use on one phone
  since 15 December 2026; longer use is not tested.
- The app logs phone numbers, the IMSI and the IMEI. Never post raw `logcat` output.

## Install

You need a computer with `adb`, a charged battery and a backup. Download the install **and** the
uninstall zip and check their SHA-256 sums. Also keep the full /e/OS zip of your version.

1. `adb reboot recovery`
2. On the phone: **Apply update → Apply update from ADB**.
   Never choose "Factory reset" or "Format data": that erases everything.
3. `adb sideload VoLTE-A52-installieren.zip`
4. Confirm the signature warning. It appears because the zip is not signed by /e/OS.
5. Wait for `Done.`, then choose **Reboot system now**. On `ERROR`, do not reboot; note the text.
6. Dial `*#*#4636#*#*` → Phone information → ⋮ → IMS status. It should say registered.
   Then test a call in both directions.

## If something goes wrong

Boot to recovery (power off, connect USB to a computer, hold Volume Up + Power) and sideload the
uninstall zip (`VoLTE-A52-entfernen.zip`) the same way. If that does not help, sideload the full /e/OS zip of the same version.

## Updates

The zip installs an `addon.d` script, so /e/OS updates that stay on Android 15 should keep VoLTE.
This has only been simulated on a computer. Make a test call after each update. If the new security
policy is not compatible, VoLTE is switched off so that the phone still boots. An upgrade to
Android 16 or later removes the package; it then has to be rebuilt.

## What it changes

- Adds the privileged app `me.phh.ims`, two resource overlays and their configuration files.
- Lets privileged apps set one new property type (`phhims_prop`, `phhims.call.*`). Samsung's audio
  HAL wrapper waits for a call flag that only Samsung's radio layer sets; without it calls hang.
  Android's `neverallow` rules normally forbid this access.

## Build

As described in [a52sxq/README.md](../a52sxq/README.md#building), with these differences: install
`platforms;android-33` and `android-35`, skip `make-vowifi-sdk.sh`, and connect an a52q with
/e/OS for `pull-device-framework.sh`. The zips end up in `a52sxq/zip/out`. The directory keeps its
original name to make merging upstream changes easy.

Do not use the a52sxq policy snippet on Android 15. It names the domain `priv_app_36`, which does
not exist there, so the policy does not compile and the phone will not boot.

## Reporting problems

State the /e/OS version, package version, carrier, what you did and the time. Remove phone numbers,
IMSI and IMEI from any log.

## Credits and license

[phhusson/ims](https://github.com/phhusson/ims) by Pierre-Hugues Husson and contributors,
[amikhasenko/ims](https://github.com/amikhasenko/ims), [krazey/ims](https://github.com/krazey/ims)
and the recovery package of [pheineke/ims-a52sxq](https://github.com/pheineke/ims-a52sxq).
License: GPL-2.0, see [LICENSE](../LICENSE). The app includes the carrier list that the upstream
project imported from Samsung firmware.

Not affiliated with Samsung, Murena, the e Foundation, LineageOS or any carrier.
