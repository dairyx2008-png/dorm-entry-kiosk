# dorm-entry-kiosk

_Working notes for a small project. Work in progress. Things move around between releases._

## Where it is at

A full-screen kiosk for the residence entrance that resets itself after every resident and has an operator fallback. The use case I had in mind: opens a residence hall door for enrolled students and logs who came in.

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

## What I learned

- Idle reset is what stops the next person seeing the last result. Do not lengthen it carelessly.
- Pin the app with Android's screen pinning or a device-owner policy, or someone will just leave it.
- The operator PIN comes from `local.properties`. It is not a secret worth much, only a speed bump.
- Late at night the lobby is dark. Check the minimum light your tablet needs and add a lamp rather than lowering the threshold.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.82 match, 0.55 liveness) are a first guess, not a measurement.

## Next

- [x] Full-screen, keeps the screen on
- [ ] Device-owner lock task mode
- [ ] Attract screen with rotating instructions
- [ ] Remote reset over MQTT
- [ ] Accessibility pass (large text, voice prompts)

## Running it

- [ ] Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
- [ ] Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- [ ] Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- [ ] Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- [ ] Tap the screen to start a check. Long-press anywhere to open the operator PIN prompt.

## See also

When you outgrow a single on-device check, [idv-agent](https://github.com/faceonlive/idv-agent) is the FaceOnLive reference for the complete identity-verification flow.
