# PIK Android — FCM OEM Battery Exemption Guide (India Launch)

**Status**: Approved India Reliability Spec (`NG-04` / `REM-062` / `ADR-038`)  
**Scope**: Xiaomi (`MIUI`/`HyperOS`), Realme/OPPO (`ColorOS`), OnePlus (`OxygenOS`), Vivo (`FuntouchOS`)

---

## 1. Problem
Aggressive OEM background process killers on Indian Android devices silently drop FCM data pushes when the app is swiped from recents or idle.

## 2. Dual Mitigation Strategy
1. **Primary (Foreground)**: Maintain a lightweight **Supabase Realtime** WebSocket subscription while Pik is active so message delivery never depends solely on FCM.
2. **Secondary (Background OEM Guide)**:
   - After the user grants `POST_NOTIFICATIONS`, detect OEM manufacturer (`Build.MANUFACTURER` in `xiaomi`, `redmi`, `poco`, `oppo`, `realme`, `oneplus`, `vivo`).
   - Show a non-intrusive, dismissible **"Keep Messages Reliable"** card explaining how to set Battery Saver to **No restrictions** / **Allow background activity**, deep-linking to `Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS` or the OEM autostart settings screen (never nagging on every launch).
