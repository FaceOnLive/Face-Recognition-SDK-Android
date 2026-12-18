<!-- faceonlive-brand:start -->
<p align="center">
  <a href="https://faceonlive.com/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/faceonlive-banner.svg" alt="FaceOnLive" width="288" height="100"></a>
</p>

<p align="center">
<a href="https://solutions.faceonlive.si/docs?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/buttons/docs.svg" alt="Read the docs" width="137" height="28"></a>&nbsp;
<a href="https://huggingface.co/FaceOnLive"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/buttons/demos.svg" alt="Try live demos" width="142" height="28"></a>&nbsp;
<a href="https://faceonlive.com/contacts/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/buttons/evaluation.svg" alt="Request evaluation" width="152" height="28"></a>
<br>
<a href="https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android"><img src="https://raw.githubusercontent.com/FaceOnLive/.github/main/profile/assets/agent-solutions-badge.png" alt="Agent Solutions" width="168" height="23" align="absmiddle"></a>&nbsp;
Self-hosted identity checks for AI agents via MCP and REST.
</p>
<div align="center"><a href="https://trendshift.io/repositories/405621?utm_source=trendshift-badge&amp;utm_medium=badge&amp;utm_campaign=badge-trendshift-405621" target="_blank" rel="noopener noreferrer"><img src="https://trendshift.io/api/badge/trendshift/repositories/405621/daily?language=Kotlin" alt="FaceOnLive%2FFace-Recognition-SDK-Android | Trendshift" width="250" height="55"/></a></div>
<p align="center"><sub><b>On-device face recognition, 1:N identification and passive liveness detection SDK for Android (AAR, Kotlin/Java). Offline, no cloud. FaceOnLive.</b></sub></p>

> Part of the [FaceOnLive](https://faceonlive.com/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android) on-premises identity verification suite · [solutions.faceonlive.si](https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android) · [Face-Recognition-SDK-Android on GitHub](https://github.com/FaceOnLive/Face-Recognition-SDK-Android)
<!-- faceonlive-brand:end -->

# FaceOnLive Face Recognition & Liveness Detection SDK for Android — On-Device, Offline

<!-- faceonlive-overview:start -->
<p align="center">
<img src="https://img.shields.io/badge/platform-Android-7A5BC4?style=flat-square&logo=android&logoColor=white" alt="badge">
<img src="https://img.shields.io/badge/runs-100%25_offline-2A1E3D?style=flat-square" alt="badge">
<img src="https://img.shields.io/badge/liveness-passive-C0541A?style=flat-square" alt="badge">
<img src="https://img.shields.io/badge/by-FaceOnLive-EC8A3A?style=flat-square" alt="badge">
</p>

On-device **face recognition SDK for Android** with passive **liveness detection (anti-spoofing)**, 1:1 face matching and 1:N face identification. Everything runs offline on the phone: no images or biometric data leave the device.

| | |
| --- | --- |
| **Platform** | Android |
| **Integration** | AAR · Kotlin / Java |
| **Deployment** | On-device — runs inside your app, no backend needed |
| **Website** | [faceonlive.com](https://faceonlive.com/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android) · [solutions.faceonlive.si](https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android) |

### Highlights

- **Passive liveness detection** — one capture, no blinks or head turns; rejects photo, screen-replay and mask attacks
- **Face recognition** — detection, 1:1 matching and 1:N identification against your own enrolled people
- **Private by design** — offline, no cloud calls; biometric data stays on your device or server
- **Production licensing** — license keys bound to your app id or machine code

### Use cases

eKYC and customer onboarding · access control and face attendance · visitor and workforce check-in · fraud prevention · presentation-attack detection.
<!-- faceonlive-overview:end -->

<!-- faceonlive-seo:start -->
## Face recognition & liveness on Android: FAQ

**What is a face recognition SDK for Android?**
A library you embed to detect faces, match two faces (1:1) and identify people against enrolled faces (1:N). This SDK also includes passive liveness detection to reject printed photos, screen replays and masks, and it runs on the phone with no cloud calls.

**How does liveness detection stop spoofing in an eKYC flow?**
Run it on the selfie before you trust the face match. Combine it with a check that the ID document is genuine, and keep a manual review path for borderline scores.

**Does it work offline? Where does biometric data go?**
It works offline. Images and biometric data stay on the device; nothing is sent to FaceOnLive.

**Can I use it for face attendance, access control or customer identification?**
Yes. Enrol people once, then identify them against the gallery (1:N), or match a selfie to a single ID portrait (1:1) for eKYC.

**How do I get a license?**
Request a trial at [solutions.faceonlive.si](https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android). License keys are bound to your Android `applicationId`.

**Prefer an API to hosting it yourself?**
See the [hosted API option](https://solutions.faceonlive.si/hosted-api?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android): the same kinds of checks as REST endpoints, with nothing to host.

### Related repositories

| Need | Repository |
|---|---|
| Face liveness / anti-spoofing (Android) | [Face-Liveness-Detection-SDK-Android](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android) |
| ID card, passport & driver license OCR (with document liveness) (Android) | [ID-Card-Passport-Recognition-SDK-Android](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Android) |
| Face attendance system (open source) | [face-attendance-system](https://github.com/FaceOnLive/face-attendance-system) |
| Face access control (open source) | [face-access-control](https://github.com/FaceOnLive/face-access-control) |
| Python client for the Identity Hub API | [faceonlive-python](https://github.com/FaceOnLive/faceonlive-python) |
| eKYC, liveness and ID verification guides | [kyc-guides](https://github.com/FaceOnLive/kyc-guides) |
| Identity verification for AI agents (MCP) | [IDV-Agent](https://github.com/FaceOnLive/IDV-Agent) |

**Next step:** [read the Android docs](https://solutions.faceonlive.si/docs?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android#fr-android) or [request a trial](https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android).

<!-- faceonlive-seo:end -->


Jump: [Quick start](#quick-start) · [Get the library](#get-the-library-facerecognitionsdkaar) · [Run the demo](#run-the-demo) · [SDK License](#sdk-license) · [Setup on your own app](#setup-on-your-own-app) · [About SDK](#about-sdk)

## Quick start

- [ ] Clone Face-Recognition-SDK-Android
- [ ] Download `facerecognitionsdk.aar` from [Releases](https://github.com/FaceOnLive/Face-Recognition-SDK-Android/releases) into `libs/` — [Get the library](#get-the-library-facerecognitionsdkaar)
- [ ] Open the folder in Android Studio and run `:app` on a **physical** phone
- [ ] The demo ships with a license key for `com.facesdk.facerecognitionsdk`; contact FaceOnLive for your own `applicationId`

## Features

| Feature | API |
| ------- | --- |
| **1:N identification** against the on-device gallery | `FaceGallery.identify` |
| Face detection (bounding box, landmarks, pose, attributes) | `FaceDetector.detect` |
| Passive liveness (anti-spoofing) | `face.liveness` · `FaceLimits.isLive` |
| Face image quality | `face.face_quality` |
| Face template extraction and similarity | `FaceDetector.template` · `FaceDetector.similarity` |
| Enrollment with duplicate check | `FaceGallery.enroll` |
| Guided camera capture (oval overlay, live coaching) | `FaceCaptureActivity` |
| License and engine lifecycle | `FaceEngine.start` · `FaceEngine.licenseStatus` · `FaceEngine.machineCode` |

## Before you start

| Step | What you need |
| ---- | ------------- |
| 1 | Android Studio (Hedgehog or newer) and Java 17 |
| 2 | `libs/facerecognitionsdk.aar` from the [release page](https://github.com/FaceOnLive/Face-Recognition-SDK-Android/releases) — see [Get the library](#get-the-library-facerecognitionsdkaar) |
| 3 | A **physical** phone. The emulator has no usable camera for liveness |
| 4 | A license key for your `applicationId`. The demo already has one for `com.facesdk.facerecognitionsdk` |

### System requirements

| Item | Minimum | Recommended |
| ---- | ------- | ----------- |
| Android | `minSdk 24` (Android 7.0) | Android 10 or newer |
| ABI | `arm64-v8a` or `armeabi-v7a` | `arm64-v8a` |
| RAM | 4 GB | 6 GB or more |
| CPU | 4+ cores | Mid-range SoC from ~2019 or newer |
| Camera | Front camera | 1080p, autofocus |
| Device | Physical device | Same; the emulator is not for camera work |

## Get the library (`facerecognitionsdk.aar`)

`libs/facerecognitionsdk.aar` is empty on GitHub because the binary is too large. Gradle fails fast when the file is missing.

**Download the engine from [Releases](https://github.com/FaceOnLive/Face-Recognition-SDK-Android/releases)**

```bash
cd Face-Recognition-SDK-Android
```

Put the file **here** — not in a nested folder:

```text
Face-Recognition-SDK-Android/
└── libs/
    └── facerecognitionsdk.aar
```

The engine is about 80 MB, so use ABI splits or an app bundle for release builds.

## Run the demo

1. Open **this** folder in Android Studio.
2. Select a physical device and Run. Keep `applicationId` as `com.facesdk.facerecognitionsdk` — the bundled license key is tied to it.
3. Wait for the engine to report **Ready** before using the camera.

The demo is the `:app` module, with five tabs:

| Tab | What it shows |
| --- | ------------- |
| **Identify** | Live 1:N against everyone enrolled, with liveness, then a result screen with the ranked matches |
| **People** | Add one person with the capture coach, add many from photos or a folder, search, edit, delete |
| **Attribute** | Every face in a photo: liveness, quality, detection score, pose, expression, age, gender, landmarks, closest match |
| **Liveness** | Live anti-spoofing check on the camera feed |
| **Settings** | Match, liveness, and pose thresholds; license status |

## SDK License

The demo runs as it is: a FaceOnLive key for `com.facesdk.facerecognitionsdk` is already in the code. Licenses are **offline** — once activated, nothing phones home — and each one is bound to your `applicationId`, so your own app needs its own key.

### Set your SDK license

| What | File | What to find |
| ---- | ---- | ------------ |
| The key itself | [`BuiltInLicense.kt`](app/src/main/java/com/facesdk/facerecognitionsdk/shell/engine/BuiltInLicense.kt) | `const val KEY` |
| Where it is used | [`ShellApp.kt`](app/src/main/java/com/facesdk/facerecognitionsdk/shell/ShellApp.kt) | `FaceEngine.start(this, BuiltInLicense.KEY)` |
| The id it is bound to | [`app/build.gradle`](app/build.gradle) | `applicationId` |

Find this, and put your key in place of the demo one:

```kotlin
const val KEY =
    "<YOUR_LICENSE_KEY>"
```

Rebuild and run. The Settings tab shows the license state, and the engine reports `NOT_ACTIVATED`, `LICENSE_INVALID` or `LICENSE_EXPIRED` when a key does not fit the app.

### How to get a key

Contact FaceOnLive with the id you will ship. If we ask for a machine code, `FaceEngine.machineCode(context)` returns it. After activation, `FaceEngine.licenseStatus()` reports what the key unlocks.

### License capabilities (Recognition + Liveness)

| Capability | Meaning |
| ---------- | ------- |
| **Recognition** | Detection, attributes, quality, templates, 1:1 similarity, and 1:N identification |
| **Liveness** | Passive anti-spoofing on camera frames and stills |

## Setup on your own app

You integrate from **this repository** — there is no package server, no Maven coordinate, and no remote dependency to add.

1. Clone this repository and put `facerecognitionsdk.aar` in `libs/` ([above](#get-the-library-facerecognitionsdkaar)).
2. Copy the two library modules into your project (or point at the clone):

   ```text
   face-recognition-kit/        FaceEngine, FaceGallery, FaceDetector, FaceLimits, image and camera helpers
   face-recognition-capture/    FaceCaptureActivity, CaptureView, FaceCaptureState (optional capture coach)
   ```

3. `settings.gradle`:

   ```groovy
   include ':face-recognition-kit'
   include ':face-recognition-capture'   // only if you want the capture coach
   ```

4. `app/build.gradle` — the app supplies the engine, because an Android library cannot package a local `.aar`:

   ```groovy
   android {
       defaultConfig {
           minSdk 24
           ndk { abiFilters 'arm64-v8a', 'armeabi-v7a' }
       }
       compileOptions {
           sourceCompatibility JavaVersion.VERSION_17
           targetCompatibility JavaVersion.VERSION_17
       }
   }

   dependencies {
       implementation project(':face-recognition-kit')
       implementation project(':face-recognition-capture')
       implementation files(rootProject.file('libs/facerecognitionsdk.aar'))
   }
   ```

5. Start the engine once per process, with **your** license key.

You do **not** need the demo's `:app` module.

## About SDK

Activate once at start-up, then call the engine. The first start loads the on-device models, so it takes a few seconds. Call it from a background thread.

**1. Activate and initialize**

```kotlin
// Application.onCreate
FaceEngine.start(context, "YOUR_LICENSE_KEY") { code ->
    // code == IdentityEngine.SUCCESS when the engine is ready
}

FaceEngine.addListener { state -> /* LOADING, READY, NOT_ACTIVATED, LICENSE_EXPIRED, … */ }
FaceEngine.isReady
FaceEngine.licenseStatus()
FaceEngine.machineCode(context)
```

**2. Read a face**

```kotlin
val faces = FaceDetector.detect(bitmap, FaceDetectionParam.allAttributes())
val face = faces.first()
face.liveness; face.face_quality; face.yaw; face.roll; face.pitch
face.age; face.genderLabel; face.smile; face.mouth_opened

val template = FaceDetector.template(bitmap, face)      // 1040 bytes
val score = FaceDetector.similarity(templateA, templateB)
```

Detector tuning (`patchMode`, `patchSize`, `detectionThreshold`, `maxFaces`,
`keepPartialFaces`) lives on the engine `FaceEngine.DetectOptions` — the defaults are
`fast` / `640` / `0.64` / `100` / trim edge faces.

**3. Enroll and identify (1:N)**

```kotlin
val gallery = FaceGallery.get(context)

when (val outcome = gallery.enroll("Mina Ortiz", "Front desk", photo, limits)) {
    is EnrollOutcome.Enrolled -> outcome.record.id       // and outcome.duplicate, outcome.report
    is EnrollOutcome.Rejected -> outcome.reason
}

when (val outcome = gallery.identify(probe, limits, livenessOn = true)) {
    is IdentifyOutcome.Done -> outcome.result.primary.best   // name, id, similarity
    is IdentifyOutcome.Rejected -> outcome.reason            // no face, liveness failed, no template
}
```

Enrolled people live in SQLite, with their photos in app-private storage. Ids are never reused.

**4. The capture coach (optional)**

Subclass `FaceCaptureActivity` for the oval guide, live coaching, and a hold-to-capture that only fires on a good frame:

```kotlin
class AddPersonActivity : FaceCaptureActivity() {
    override fun resultPanelLayout() = R.layout.view_enroll_panel
    override fun limits() = myLimits
    override fun onCaptureAnalyzed(face: FaceBox?, faceCount: Int) { /* capturedPhoto(), retakeCapture() */ }
}
```

**5. Thresholds**

`FaceLimits` holds every threshold the checks use, so the library never reads your settings:

```kotlin
val limits = FaceLimits(
    match = 0.80f,      // lowest similarity that counts as the same person
    liveness = 0.50f,   // lowest liveness score that counts as a live face
    yaw = 20f, roll = 20f, pitch = 20f,
)
```

`FaceLimits.DEFAULT` is the engine's operating points. The helpers `isLive`, `poseOk`, and `matches` apply the same rule everywhere, so the capture coach, identify, and the attribute screen agree.

**6. What each action did**

`enroll`, `identify`, and `attributes` return a `CallReport`: the engine calls they made, what each returned, whether it passed, and how long it took.

```kotlin
report.success
report.totalMs
report.steps            // faceDetection, templateExtraction, similarity, duplicateCheck, save…
report.steps[0].detail  // "1 face"
```

<!-- faceonlive-footer:start -->
---

## More from FaceOnLive

| Product | Platforms |
| ------- | --------- |
| **Face Recognition + Liveness** | [Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android) · [iOS](https://github.com/FaceOnLive/Face-Recognition-SDK-iOS) · [Flutter](https://github.com/FaceOnLive/Face-Recognition-SDK-Flutter) · [Linux](https://github.com/FaceOnLive/Face-Recognition-SDK-Linux) · [Windows](https://github.com/FaceOnLive/Face-Recognition-SDK-Windows) · [.NET](https://github.com/FaceOnLive/Face-Recognition-SDK-Windows-DotNet) |
| **Face Liveness Detection (anti-spoofing)** | [Android](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android) · [iOS](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-iOS) · [Linux](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Linux) |
| **ID Card, Passport & Driver License** | [Android](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Android) · [iOS](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-iOS) · [Flutter](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Flutter) · [Linux](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Linux) · [Windows](https://github.com/FaceOnLive/ID-Card-Passport-Recognition-SDK-Windows) |
| **ID Document Liveness** | [Linux](https://github.com/FaceOnLive/ID-Document-Liveness-Detection-SDK-Linux) |
| **DeepFake Detection** | [Linux](https://github.com/FaceOnLive/DeepFake-Detection-SDK-Linux) |
| **AI agents & MCP** | [IDV-Agent](https://github.com/FaceOnLive/IDV-Agent) · [solutions.faceonlive.si](https://solutions.faceonlive.si/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android) |

**Website** [faceonlive.com](https://faceonlive.com/?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android) · **Docs** [solutions.faceonlive.si/docs](https://solutions.faceonlive.si/docs?utm_source=github&utm_medium=readme&utm_campaign=Face-Recognition-SDK-Android) · **Demos** [Hugging Face](https://huggingface.co/FaceOnLive) · **Contact** [contact@faceonlive.com](mailto:contact@faceonlive.com) · [LinkedIn](https://www.linkedin.com/company/faceonlive-sdk/) · [X](https://x.com/face_on_live)
<!-- faceonlive-footer:end -->
