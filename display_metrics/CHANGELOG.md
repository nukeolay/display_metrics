## 2.7.1
* Updated `display_metrics_android` to ^1.1.1 to fix compatibility with Android Gradle Plugin 9 projects using built-in Kotlin ([#33](https://github.com/nukeolay/display_metrics/issues/33)).

## 2.7.0
* Added iPhone Duo support (foldable, inner and outer display) (thanks @Tilmanfs95, [#39](https://github.com/nukeolay/display_metrics/pull/39))

## 2.6.0
* Added *onUnknownDisplay* callback to **DisplayMetricsWidget** to provide the diagonal of displays unknown to the package ([#35](https://github.com/nukeolay/display_metrics/issues/35), [#37](https://github.com/nukeolay/display_metrics/issues/37))
* Unknown devices no longer cause an uncaught error on app startup
* Load error now names the unknown device (iOS model identifier)
* Display metrics are reloaded when the physical window size changes (e.g. foldable devices)
* iPhone Duo (`iPhone19,4`) is not built in yet — provide its diagonal via *onUnknownDisplay* (see README)
* **DisplayMetricsWidget** now calls *DisplayMetricsPlatform.getDisplaysReport* instead of *getDisplays*. Test mocks that `implements DisplayMetricsPlatform` (e.g. with mocktail) must stub *getDisplaysReport* too

## 2.5.0
* Added Fall 2026 Apple devices support:
  * iPhone 18 Pro
  * iPhone 18 Pro Max

## 2.4.0
* Added Swift Package Manager compatibility

## 2.3.0
* Added Spring 2026 Apple devices support:
  * iPhone 17e
  * iPad Air M4 11"
  * iPad Air M4 13"
* Added missing device mappings:
  * iPad mini 7 (2024)
  * iPad Pro M5 11" (2025)
  * iPad Pro M5 13" (2025)
* Corrected iPad mini (6th gen) sizing from 7.9" to 8.3"

## 2.2.1
* Fixed issue with `ensureInitialized` method

## 2.2.0
* Added Fall 2025 iOS devices support (thanks @rotsen24154):
  * iPhone 17
  * iPhone 17 Pro
  * iPhone 17 Pro Max
  * iPhone 17 Air

## 2.1.0
* WASM support

## 2.0.1
* README.md updated

## 2.0.0
* [BREAKING CHANGE]:
  * Removed `updateSizeOnRotate` from `DisplayMetricsWidget`
* Multi-display, foldable devices support (Android)
* Implemented `getDisplays` method
* Updated dependencies

## 1.1.0
* Added `ensureInitialized` method
* Added `mounted` check
* Updated `display_metrics_ios` dependency (added Spring 2025 iOS devices support: iPhone 16e, iPad Air M3 (7th gen) 11", 13", iPad A16 (11th gen) 11")

## 1.0.0
* Added **Linux** platform support

## 0.6.0
* Added **macOS** platform support

## 0.5.1
* Added unit tests (**100%** coverage)

## 0.5.0
* Refactored plugin to follow the federated plugin architecture
* Added **Web** platform support

## 0.4.1
* Updated dependencies in `example`
* Fixed code formatting issues

## 0.4.0
* Added **Windows** platform support
* Added unit tests (**84%** coverage)

## 0.3.0
* Added *mmToPixels(mm)* & *pixelsToMm(pixels)* methods
* *cmToPixels* & *pixelsToCm* are deprecated (use *mmToPixels* & *pixelsToMm* instead)
* Added *updateSizeOnRotate* to **DisplayMetricsWidget**. If you need to update size when orientation of your device changes set updateSizeOnRotate to 'true'

## 0.2.0
* Added 2024 iOS devices support:
  * iPhone 16
  * iPhone 16 Plus
  * iPhone 16 Pro
  * iPhone 16 Pro Max
  * iPad Air M2 (6th gen) 11", 13"
  * iPad Pro M4 (7 th gen) 11", 13"

## 0.1.5
* Added example app image

## 0.1.4
* Example app updated

## 0.1.3
* README.md updated

## 0.1.2
* Fixed iOS dependency error issue

## 0.1.1
* README.md updated

## 0.1.0
* Initial release
