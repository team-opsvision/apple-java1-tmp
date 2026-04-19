# apple-java1

Sonatype sample app — **Java 21 / Spring Boot** dependency explorer.

Part of a 10-app set for testing Sonatype Lifecycle scanning, golden versions, continuous monitoring, and automated remediation.

## Quick Start

```bash
make up
# → http://localhost:8081
```

## What This App Does

A web UI for browsing this app's direct dependencies. Search by name or version, click through to a detail page with a link to Sonatype's OSS Index for component research.

## Dependencies

This app ships with **22 direct dependencies** intentionally chosen to produce interesting Sonatype Lifecycle scan results. Some are shared with `banana-java2` (the paired Java/Dropwizard app) at different versions to exercise cross-app upgrade recommendations.

## Commands

| Command | What it does |
|---------|-------------|
| `make up` | Build and start via Docker |
| `make down` | Stop |
| `make test` | Run tests in Docker |
| `make scan` | Sonatype CLI scan (requires IQ_SERVER_URL, IQ_USERNAME, IQ_TOKEN) |
| `make logs` | Tail container logs |
| `make build` | Build production Docker image |

## Endpoints

| Path | Description |
|------|-------------|
| `/` | Homepage — search bar + dependency grid |
| `/dep/{name}/{version}` | Dependency detail page with Sonatype research link |
| `/info` | JSON: app name, framework, ecosystem, dep count |
| `/actuator/health` | Health check |
| `/api/search?q=term` | JSON search API for dependencies |

## Paired With

**banana-java2** (Dropwizard) — shares jackson-databind, log4j-core, commons-compress, guava, httpclient5 at different versions plus snakeyaml, slf4j-api, commons-lang3 at the same version.
