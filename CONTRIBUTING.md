# Contributing

## Build

```
./gradlew
```

Runs all checks and installs the library to the local Maven repository (`~/.m2`). Artifacts are **not** signed by default.

## Release

Releases are published to Maven Central and must be signed with GPG.

1. Make sure `~/.gradle/gradle.properties` contains your Maven Central credentials and GPG key name:

   ```
   mavenCentralUsername=...
   mavenCentralPassword=...
   signing.gnupg.keyName=...
   ```

2. Unlock your GPG key (so gpg-agent can ask for the passphrase), then run:

   ```
   ./gradlew publish -i -Psign.artifacts
   ```

To test signing locally without publishing:

```
./gradlew publishToMavenLocal -Psign.artifacts
```
