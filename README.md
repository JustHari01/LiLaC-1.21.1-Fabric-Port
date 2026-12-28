# LiLaC (UNOFFICIAL) for Fabric 1.21.1

This unofficial compatibility port brings the LiLaC library by opekope2 to Minecraft Java 1.21.1. It provides shared APIs for resource loading, registry lookup, metadata serialization and world tick notifications.

## Requirements

- Minecraft Java 1.21.1 and Java 21
- Fabric Loader 0.16.14 or newer
- Fabric API and Fabric Language Kotlin for Minecraft 1.21.1

Install the remapped JAR in the `mods` folder. The implementation provides `lilac-api` as well as `lilac`. This port targets 1.21.1 only.

## Development

Run `./gradlew build` with Java 21. The remapped JAR is in `build/libs`. The public API remains under `opekope2.lilac.api`.
The `-api.jar` artifact contains the standalone API for optional embedding. Install the main JAR for the implementation.

## Verification

The port was built with Java 21. Isolated Fabric 1.21.1 client and dedicated-server smoke tests exercised codec serialization, world tick notifications and forced ticks. The client test also exercised resource loading and session closure. These smoke tests do not cover every downstream mod.

## Credits and license

- [Original LiLaC project](https://modrinth.com/mod/lilac) by opekope2
- [Original source](https://github.com/opekope2/LiLaC), MIT license
- [Listing icon](art/listing-icon.png), adapted from the original MIT-licensed icon
- [Source for this unofficial port](https://github.com/JustHari01/LiLaC-1.21.1-Fabric-Port)

The original copyright and MIT license are included in `LICENSE`. This port is unaffiliated with the original author.

AI tools assisted with the compatibility changes and documentation.
