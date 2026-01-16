# TDLib Native Libraries Setup

This directory should contain the native TDLib libraries for different Android architectures.

## Required Files

You need to download the following `.so` files and place them in their respective directories:

- `arm64-v8a/libtdjni.so` - For 64-bit ARM devices
- `armeabi-v7a/libtdjni.so` - For 32-bit ARM devices  
- `x86/libtdjni.so` - For 32-bit x86 devices
- `x86_64/libtdjni.so` - For 64-bit x86 devices

## How to Get the Libraries

### Option 1: Download Pre-built Libraries

1. Visit the official TDLib releases page: [https://github.com/tdlib/td/releases](https://github.com/tdlib/td/releases)
2. Download the latest version (e.g., `td-android-1.8.0.zip`)
3. Extract the ZIP file
4. Copy the `.so` files to their respective architecture directories

### Option 2: Build from Source

1. Clone the TDLib repository:
   ```bash
   git clone https://github.com/tdlib/td.git
   cd td
   git checkout v1.8.0
   ```

2. Build for Android using the Android NDK and CMake

3. Copy the generated `.so` files to this directory structure

## Important Notes

- The native libraries are required for TDLib to work properly
- Without these libraries, the app will crash with "UnsatisfiedLinkError"
- Make sure to use the same version of native libraries as the Java bindings (1.8.0)

## Troubleshooting

If you get "UnsatisfiedLinkError: no tdjni in java.library.path":
1. Verify all `.so` files are in the correct directories
2. Check that the directory names match exactly (case-sensitive)
3. Ensure the files have the correct permissions
4. Clean and rebuild your project