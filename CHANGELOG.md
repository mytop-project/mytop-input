# Changelog

All notable changes to mytop-input. Versions follow [Semantic Versioning](https://semver.org/)
(in 0.x, only a new minor version may break the API; CI enforces it).

## [0.1.5]

### Changed
- Release qualified unstable, testing and stable source from their matching branches; preserve existing version tags.
- Qualify and publish the library specification; the public API is unchanged.

## [0.1.4]

### Added
- `:seat`: `PointerTransform` and `OutputPoint` (a view's touch onto a compositor output, letterboxed or stretched) and
  `PointerTarget` (which output a surface's pointer motion goes to), moved unchanged from droidtop's `:input-seat`
  (mytop-project/tracker#908, #960). Package `dev.droidtop.input`; plain JVM. `PointerTransformTest` moved with it.

## [0.1.3]

### Added
- `:mapping`: the controls engine (`MappingEngine`, `ControllerLayout`, `PadInputs`, `SteamKeys`, `KeyValues`,
  `HoldCombo`), moved unchanged from droidtop's `:input-mapping` (mytop-project/tracker#618 C3, #208, #960). Package
  `dev.droidtop.mapping`, plain JVM with no Android types (key codes are written out as ints), so Enginehost and Pythia
  can bind the same layouts. Its four test classes moved with it.

## [0.1.2]

### Added
- `FaceLayout`, `FaceRole`, `FacePosition` and `LayoutSource` in `:pads`: how a pad's face buttons behave (which one
  confirms, whether the system reports them swapped) and the glyph printed on the button that does each job. This is
  droidtop runtime-common's `FaceLayout.kt` over `PadFamily`, so droidtop's shared UI can draw its hints from here
  (mytop-project/tracker#867, the owner's "FaceRole to mytop-input"). New tests cover it; droidtop had none.

## [0.1.1]

### Added
- The public API is checked in (`pads/api/pads.api`) and CI holds the code to it: `apiCheck` fails on any difference,
  and `scripts/check-api-compat.sh` fails when an API line is removed since the last release without a breaking
  version (mytop-project/tracker#867). The API itself is unchanged.

## [0.1.0]

### Added
- `:pads`: `PadFamily` and `PadFamilies.classify`, the face-button family of a pad from its vendor and product id
  (SDL's `SdlControllerIds`, generated from SDL commit 4c2d9014) with its name as the fallback. droidtop's
  `ControllerClassifier` and Enginehost's `PadFamilies` were this code twice, line for line, each with its own
  copy of the generator; the generator and its zlib notice moved here from Enginehost's
  `third_party/sdl_controller_list`, and their tests with them. `PadFamily.fromId` reads Enginehost's stored ids
  and droidtop's enum names alike. mytop-project/tracker#867 D4.
