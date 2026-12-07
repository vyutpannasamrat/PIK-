# PIK — Performance and Reliability Report

- **Date**: 2026-12-07
- **Branch**: `main`

## Observed Backend Metrics (`npm test`)
- **50-Request Concurrency Load Test** (`circuit breaker, environment config, and 50-request concurrency load test`): `totalMs=377.25`, `avgMs=4.36`, `p95Ms=6.4`, `0` errors.
- **20-Journey E2E Latency**: `requests=36`, `avgMs=21.51`, `maxMs=135.63`.
- **Backup & Restore Drill**: `PASS` (recovers persisted support and finance data).
- **Startup Hydration**: `server.mjs` awaits `repository.hydrate()` before serving requests and returns `503 SERVICE_NOT_HYDRATED` if hydration fails.

## Android Performance Metrics
- **Release Minification**: R8 (`isMinifyEnabled = true`, `isShrinkResources = true`) verified on CI Ubuntu runner (`Run 47724104259`); local Windows `:app:minifyReleaseWithR8` stalled and was cancelled.
- **On-Device Cold Start, Frame Timing & Memory**: **NOT TESTED** (Macrobenchmark / physical Android 16 device execution pending hardware connection).
