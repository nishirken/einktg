{ pkgs, ... }:

{
  android = {
    enable = true;
    emulator.enable = true;
    android-studio.enable = true;

    # SDK platforms
    platforms.version = [ "31" "35" ];  # 31 = Android 12 (Mudita Kompakt)

    # Build tools
    buildTools.version = [ "35.0.0" ];

    # System images for emulator (AOSP/degoogled)
    systemImages.enable = true;
    systemImageTypes = [ "default" ];  # AOSP without Google services

    # CPU architectures
    abis = [ "x86_64" ];
  };
  dotenv.enable = true;
}
