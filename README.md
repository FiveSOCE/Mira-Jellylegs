# ValkyriaJellylegs

Persistent per-player fall-damage toggle.

## Downloads and compatibility

| Server target | Java | Final JAR name | Download |
| --- | --- | --- | --- |
| **Paper 1.18.2** | 17 | `MiraJellylegs_1.18.2.jar` | [Download 1.18.2 JAR](https://github.com/FiveSOCE/Valkyria-Jellylegs/releases/download/dev-1.18.2/MiraJellylegs_1.18.2.jar) |
| **Paper 1.21.11–26.3** | Java 21 baseline; Paper 26.3 requires Java 25 | `ValkyriaJellylegs_1.21.11-26.3.jar` | [Download modern JAR](https://github.com/FiveSOCE/Valkyria-Jellylegs/releases/download/valkyria-modern-1.21.11-26.3/ValkyriaJellylegs_1.21.11-26.3.jar) |

**Build status:** Modern build passed ([CI run 46897633109](https://github.com/FiveSOCE/Valkyria-Jellylegs/actions/runs/46897633109)), source `fe473388713dc994fcc46e0ccd5325107a988d70`. Published JAR SHA-256: `c60089e2f3ca22c4feed1bb39aed428f2ba903962e2414be732c0a5313195723`. In-game testing remains outstanding.

**Installation:** Back up plugin data, remove older JAR copies and install only the build matching your server. Never install both builds together.

[Legacy source](https://github.com/FiveSOCE/Valkyria-Jellylegs/tree/compat/1.18.2) · [Modern source](https://github.com/FiveSOCE/Valkyria-Jellylegs) · [All releases](https://github.com/FiveSOCE/Valkyria-Jellylegs/releases)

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

## Modern installation

Fresh Valkyria data directory; no automatic legacy data import. Legacy API and permission compatibility remain during the coordinated rebrand. Never install both JARs.
