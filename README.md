# APEX RIDGE — Extreme Open World

A browser-first alpine freeride game prototype built with SvelteKit, Svelte 5, pure JavaScript, Three.js, Python telemetry helpers and a Capacitor Android build workflow.

## Run locally
```bash
npm install
npm run dev
```
Use 1–5 to switch sports, WASD or arrows to steer, Space to jump, and the action buttons for in-game events.

## Build
```bash
npm run check
npm run build
```

## Android
GitHub Actions generates a Capacitor Android project and uploads a debug APK artifact. Push a version tag such as `v1.0.0` to publish a GitHub Release. The download UI only offers an APK when a real package exists; it does not fabricate an installable archive.

## Vercel
Import this repository and deploy with the SvelteKit adapter. Python telemetry source is in `api/ridge_telemetry.py`.

## Milestone scope
This commit is a playable visual prototype, not the complete 32 km² AAA simulation. Advanced world streaming, native plugin registration/signing, true replay capture, leaderboard persistence and final mobile performance tuning remain future milestones. Physics panels are game simulations, not real-world extreme-sports guidance.