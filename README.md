# Shopee Patches

Patches for Shopee (`com.shopee.br`), for use with [Morphe](https://morphe.software), by roveridev.

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/GabrielCR99/shopee-morphe-patches

<a href="https://morphe.software/add-source?github=GabrielCR99/shopee-morphe-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches

<!-- PATCHES_START -->
> **[v1.0.0](https://github.com/GabrielCR99/shopee-morphe-patches/releases/tag/v1.0.0)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`main`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**8 patches** across **1 app**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**Shopee**](PATCHES.md#shopee-comshopeebr) | 8 | `3.85.37` | [`com.shopee.br`](https://play.google.com/store/apps/details?id=com.shopee.br) |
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
