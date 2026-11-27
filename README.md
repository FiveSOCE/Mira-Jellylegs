
## Version-specific source branches

- **Modern Paper 1.21.11 and newer:** [main](https://github.com/FiveSOCE/Mira-Jellylegs/tree/main) (existing implementation, retained unchanged).
- **Legacy Paper 1.18.2 / Java 17:** [compat/1.18.2](https://github.com/FiveSOCE/Mira-Jellylegs/tree/compat/1.18.2) (migration branch, with an automated compile check).

**Important:** The legacy branch explicitly targets the Paper 1.18.2 API, but runtime support and working release downloads are **not yet verified**. Do not substitute the modern JAR for the legacy version. The build workflow must pass and 1.18.2 server testing must be completed before this can be marked a supported release.

# MiraJellylegs

## Download

**Latest compatibility release: v0.1.1**

[**Download MiraJellylegs-0.1.1.jar**](https://github.com/FiveSOCE/Mira-Jellylegs/releases/download/v0.1.1/MiraJellylegs-0.1.1.jar)

[View all releases](https://github.com/FiveSOCE/Mira-Jellylegs/releases)

Persistent per-player fall-damage toggle.

- `/jellylegs` toggles the feature
- ON = zero fall damage anywhere
- OFF = normal fall damage
- state persists across restarts

Permission: `mirajellylegs.use`

Requires MiraCore.

Release: https://github.com/FiveSOCE/Mira-Jellylegs/releases/tag/v0.1.0
SHA-256: `5886967376b66f092f1eb601b75433de09f353d538b52cdfc593010f817acbc9`
