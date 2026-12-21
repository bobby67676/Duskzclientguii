# DuskZ Client

A client-side Fabric mod for Minecraft Java 1.21.11. See [the project README](duskz-client/README.md) for features and limitations.

## Download the JAR from GitHub

1. Open the repository's **Actions** tab and choose **Build mod JAR**.
2. Open a successful run for the desired branch or commit.
3. Download the **duskz-client-mod** artifact and extract its ZIP. Put the resulting JAR in your Minecraft `mods` folder.

The mod requires Java 21, Fabric Loader 0.19.2 or newer, and Fabric API for Minecraft 1.21.11. It is a Minecraft mod, not a standalone executable JAR.

## Build locally

With JDK 21 installed, run `cd duskz-client && ./gradlew build`. The mod JAR is written to `duskz-client/build/libs/`.
