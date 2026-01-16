# Claude Code Instructions

## Build Verification

After making any code changes, always verify that the project builds successfully by running:

```bash
./gradlew build
```

This ensures:
- All compilation errors are caught
- Dependencies are properly resolved
- The APK can be generated successfully

For additional verification, you can also run:
- `./gradlew assembleDebug` - Build debug APK
- `./gradlew test` - Run unit tests
- `./gradlew connectedAndroidTest` - Run instrumented tests (requires connected device/emulator)