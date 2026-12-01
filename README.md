# Malaysia Visa Check — updated Android project

## Updated in this version
- Welcome screen uses the agreed two-line title: “Malaysia” then “Visa Check”, with clear vertical spacing.
- Updated blue, white, and red visual theme with Malaysian flag motif.
- Home screen contains the six agreed service cards.
- Bottom navigation contains only Home, Services, and About.
- Removed the extra “About this app” home-screen link/card.
- About page includes owner name, email, and independent-app disclaimer.
- All six user-supplied service URLs are wired to their service buttons.

## Important logo status
The layout includes clearly labelled spaces for both the Malaysian National Coat of Arms (Jata Negara) and the Jabatan Imigresen Malaysia emblem. The original image files could not be retrieved into this build environment, so the official artwork itself is **not embedded yet**. Add the verified image files as `app/src/main/res/drawable/jata_negara.png` and `app/src/main/res/drawable/logo_imigresen.png`, then replace the placeholder emblem component before release. Do not use the mockup's AI-rendered crests as official marks.

Official references:
- Jata Negara: https://www.malaysia.gov.my/en/government/kenali-malaysia/jata-negara
- Immigration Department: https://www.imi.gov.my/
- Immigration emblem reference image page: https://commons.wikimedia.org/wiki/File:Logo_of_Department_of_Immigration_Malaysia.svg

## Build a debug APK
Open this folder in Android Studio, allow Gradle sync, then Build > Build Bundle(s) / APK(s) > Build APK(s). A GitHub Actions workflow is also included at `.github/workflows/build-apk.yml`.

This environment does not have the Android SDK/Gradle build toolchain, so no APK has been compiled or device-tested here. The ZIP contains the updated project source, not an installable APK.
