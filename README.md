# Shopee Patches

Patches for Shopee (`com.shopee.br`), for use with [Morphe](https://morphe.software), by roveridev.

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/GabrielCR99/shopee-morphe-patches

<a href="https://morphe.software/add-source?github=GabrielCR99/shopee-morphe-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches

<!-- PATCHES_START -->

<!-- Do not modify this section by hand. The patch list is generated when release.yml creates a new release.

     This section shows one row for each app. The details of each patch are in PATCHES.md,
     which is generated at the same time.

     If you wish to manually keep this list updated then remove the PATCHES_START and PATCHES_END
     comment blocks entirely. -->

| Patch | What it does |
|---|---|
| Spoof signature | Reports Shopee's original signing certificate to the app and its libraries, so their integrity checks see a stock install. |
| GmsCore support | Lets the patched app use Google sign-in and other Google services through GmsCore. |
| Reject cookies | Rejects all optional cookies (analytics and advertising) every time the app starts. |
| Disable analytics | Stops usage tracking by Shopee's own trackers, AppsFlyer, Firebase Analytics and Facebook App Events. |
| Remove sponsored items | Removes paid placements from search results, the Home feed, search suggestions and recommendations. |
| Remove promotional popups | Stops the campaign popup over Home and hides the promotional banner strip. |
| Floating navigation bar | Shows the bottom tabs in a floating Material 3 bar of frosted glass. |
| Dark mode | Follows the phone's dark mode, and keeps dark icons visible. |

<!-- PATCHES_END -->

Supported version: Shopee 3.85.37. Patch the original APK from the Play Store: the patches check
that it carries Shopee's own signature.

## 🛠️ Building

- Run `./gradlew :patches:buildAndroid`. Run it last: the other build tasks write a patches file
  without the Android code, which Morphe Manager shows with zero patches.
- The bundle is `patches/build/libs/patches-*.mpp`. Add it to Morphe Manager as a local source,
  or patch with [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop).
- `scripts/generate_gmscore_names.py` regenerates the GmsCore name list from a GmsCore APK.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

Shopee Patches are licensed under the [GNU General Public License v3.0](LICENSE).
Built from the [Morphe patches template](https://github.com/MorpheApp/morphe-patches-template); see [NOTICE](NOTICE).
