# Pik System & Android Architecture

## 1. Android Modular Architecture (`34` Included Modules + `build-logic` = `35` Projects)
- **Stack**: Kotlin, Jetpack Compose, Material 3 (`PikTheme`, 6-state `PikUiState`), Navigation Compose type-safe routes (`PikRoute`), Hilt DI, Room + SQLCipher, DataStore, Retrofit + OkHttp, WorkManager, Paging 3, Coil, CameraX, Media3.
- **Module Layout**:
  - `:app` (`MainActivity`, `MainViewModel` with `SavedStateHandle`, `PikApplication` with debug `StrictMode`, `InAppUpdatePolicy`)
  - `:core:*` (`common`, `designsystem`, `database`, `network`, `security`, `navigation`, `analytics`, `notifications`, `testing`)
  - `:domain`, `:data`
  - `:feature:*` (`authentication`, `onboarding`, `verification`, `profile`, `discovery`, `matching`, `social`, `feed`, `stories`, `chat`, `calls`, `connection`, `intelligence` [non-AI Relationship Analytics], `expenses`, `gifts`, `recommendations`, `promises`, `selfcare`, `achievements`, `settings`, `safety`, `support`)
- **Strict Isolation**: Feature modules never directly query another feature's Room tables; communicate via `:domain` interfaces and domain events.

## 2. Navigation & Process-Death Resilience (`ADR-019` / `REM-009`)
- **6 Locked Top-Level Tabs**: `Home`, `Discover`, `Create`, `Inbox` (+ `InboxThread(conversationId)` deep link), `Explore`, `You` (with `ConnectionPortal`, `DuoWallet`, `ConsentCentre`, `HelpSupport`).
- **State Persistence**: `MainViewModel` persists `selectedTab`, `youSubScreen`, and onboarding `Set<ConnectionMode>` in `SavedStateHandle`. `BackHandler` handles predictive back navigation.

## 3. Android Media Pipeline & Play Compliance
- **Photo Picker & Persistence**: Use Android `PickVisualMedia` / `PickMultipleVisualMedia` (no `READ_MEDIA_IMAGES` needed) + `PersistableUriHelper.takePersistableReadPermission()` (`REM-005`).
- **Sanitization & Encryption**: `ExifMetadataStripper` strips all EXIF/GPS/XMP metadata before `AttachmentAesGcmCipher` encrypts with an explicit 96-bit `SecureRandom` nonce + AAD (`attachmentId|conversationId`) and Keystore key wrapping (`REM-004`, `REM-018`).
- **Background Upload**: `AttachmentUploadWorker` (`CoroutineWorker` with `NetworkType.CONNECTED`) uploads ciphertext to signed URLs.

## 4. Notifications & India OEM Delivery Guide
- **Channels (`PikNotificationChannels`)**: `pik_chat_messages`, `pik_matches`, `pik_safety_alerts`, `pik_quiet_digest` — all `VISIBILITY_PRIVATE` on lock screen (never leak plaintext message bodies).
- **India OEM Reliability (`NG-04` / `REM-062`)**: `OemBatteryExemptionHelper` (`core-notifications`) is wired into `SettingsScreen` to detect MIUI/HyperOS, ColorOS/Realme UI, OxygenOS, and Vivo FuntouchOS devices and open battery-exemption settings with safe app-details fallback.
