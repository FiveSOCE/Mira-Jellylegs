# MiraJellylegs

Persistent per-player fall-damage toggle.

The sections below cover version-specific downloads, dependencies, commands, permissions and plugin features for the Mira server ecosystem.

## Downloads and compatibility

| Server target | Java | Final JAR name | Download |
| --- | --- | --- | --- |
| **Paper 1.18.2** | 17 | `MiraJellylegs_1.18.2.jar` | [Download 1.18.2 JAR](https://github.com/FiveSOCE/Mira-Jellylegs/releases/download/dev-1.18.2/MiraJellylegs_1.18.2.jar) |
| **Paper 1.21.11–26.2** | Java 21 baseline; Paper 26.2 may require Java 25 | Not published | [Check releases](https://github.com/FiveSOCE/Mira-Jellylegs/releases) |

Install only one versioned JAR. A successful compilation is not a guarantee of in-game feature compatibility.

[Legacy source](https://github.com/FiveSOCE/Mira-Jellylegs/tree/compat/1.18.2) · [Modern source](https://github.com/FiveSOCE/Mira-Jellylegs) · [All releases](https://github.com/FiveSOCE/Mira-Jellylegs/releases)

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

## Dependencies and installation

- **Required:** MiraCore; matching Paper version and Java runtime.
- **Optional integrations:** None declared.
- Back up plugin data, remove old JARs, and restart after installing the appropriate release.

## Permissions

| Permission | Default | Description |
| --- | --- | --- |
| `mirajellylegs.use` | true | Plugin permission |

## Commands

| Command | Purpose |
| --- | --- |
| `/jellylegs` | Toggle all fall damage on or off for yourself. |
