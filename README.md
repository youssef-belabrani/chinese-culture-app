# Chinese Culture App — Setup Guide
## Topic: Chinese Cuisine (中华美食)

---

## How to open in Android Studio

1. Open Android Studio
2. Choose **File → Open**
3. Navigate to this folder (`ChineseCultureApp`) and click **OK**
4. Wait for Gradle sync to finish (first time may take a few minutes)
5. Run on an emulator or real device (Android 5.0+)

---

## ⚠️ IMPORTANT: Replace placeholder images

The `res/drawable/` folder contains colored placeholder images.  
**You MUST replace them with real food photos before submission.**

| File | Food |
|------|------|
| `img_dimsum.png` | Dim Sum |
| `img_hotpot.png` | Hot Pot |
| `img_peking.png` | Peking Duck |
| `img_noodles.png` | Lanzhou Noodles |
| `img_mapo.png` | Mapo Tofu |
| `img_dumplings.png` | Dumplings |
| `img_tangyuan.png` | Tangyuan |
| `img_mooncake.png` | Mooncake |
| `thumb_*.png` | Thumbnails (same food, square crop) |
| `bg_splash.png` | Splash background |

**Where to get free photos:**
- https://unsplash.com (search the food name)
- https://pixabay.com
- https://www.pexels.com

Resize images: large = ~800×500px, thumbs = ~200×200px

---

## Files to submit (per assignment requirements)

From `app/src/main/`:
- `java/com/example/chinesecultureapp/*.java` (all 5 Java files)
- `res/layout/*.xml` (4 XML files)
- `res/layout-land/activity_splash.xml`
- `res/values/strings.xml`
- `res/values-zh/strings.xml`
- `res/values/styles.xml`
- `res/drawable/*.png` (after replacing with real photos)
- `AndroidManifest.xml`

Do NOT submit: gradle files, test files, `.idea/`, `build/`

---

## App Structure

```
SplashActivity  →  MainActivity  →  DetailActivity
  (Landing)         (List: 8        (One food: big
  3s timeout +      food items)     image + desc +
  click to go                       RatingBar saved
  to list)                          to SharedPrefs)
```

## Language Support
- English: `res/values/strings.xml`
- Chinese: `res/values-zh/strings.xml`
- Android picks the right one automatically based on system language
