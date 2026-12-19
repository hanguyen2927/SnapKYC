# SnapKYC

On-device eKYC demo for Android: scan an ID card, prove the user is live, and match their selfie
to the ID photo, without sending any biometric data to a server.

> Status: in progress (part of my 8-week "AI on Android" learning plan)

## Features (planned)
- [ ] ID card scanning with ML Kit Text Recognition + field parsing
- [ ] Active liveness check (blink, head turn) with ML Kit Face Detection
- [ ] Face match with a LiteRT face-embedding model
- [ ] Encrypted, auto-deleted biometric data

## Architecture
MVVM + Clean Architecture, multi-module (`:app`, `:core`, `:feature-scan`, `:feature-face`).
_Diagram coming in week 4._

## Tech stack
Kotlin · Jetpack Compose · CameraX · ML Kit · LiteRT · Hilt · Coroutines/Flow · JUnit5 · MockK · Paparazzi

## Privacy
All processing happens on the device. No images or biometric data leave the phone.
Only synthetic sample data is used in this repo.

## What I learned
_Weekly notes go here._

## How I used AI tools
_Notes on how I used Claude Code / Copilot while building this._
