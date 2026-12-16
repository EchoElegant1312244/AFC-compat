# Building AFC Compat 1.0.0

Install Java 21 and Python 3.10 or newer. Confirm that `java -version` reports 21. Run commands from the directory containing this file.

1. Create a folder named `libs` if needed. Place exactly one unmodified `create-fire-control-1.0.5.1.jar` or `create-fire-control-1.0.6beta3.jar` inside it.
2. Run `py -3 build.py` on Windows or `python3 build.py` on macOS or Linux.
3. Find `build/afc-compat-1.0.0.jar`. Install it in a separate test profile with the dependencies in the README.

The script downloads the Eclipse Java compiler and compile dependencies from their Maven repositories, verifies the SHA-256 hashes pinned in dependencies.json and caches them under build/deps. It uses small compile-time stand-ins under build-support/stubs for missing APIs. These are incomplete and should never be installed. Only dev/afc/compat classes and src/main/resources enter the addon. There is no bundled Minecraft runtime or Gradle runClient task.

Compilation cannot verify mixin application, class loading in game or server networking. Before releasing changes, test clean startup, old settings import, F5, pod movement and exit, saved bindings, Input Capture, held and released inputs, dismount and multiplayer. Check both supported FC versions separately. ZIP timestamps may vary between builds.

Do not commit the libs or build folders, game files, player settings or logs. Check that the version in neoforge.mods.toml, build.py and the release tag agree before publishing a new release.
