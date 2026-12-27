# SMMFOLOMAX Audio Converter 2027 Edition

تطبيق أندرويد احترافي لتحويل الفيديو إلى صوت (MP3, AAC, M4A, WAV, FLAC, OPUS).

## المالك والمطور الرسمي
**SMMFOLOMAX**  
Developer: **King Ahmed (الكنج أحمد)**  
© 2027 SMMFOLOMAX. All Rights Reserved.

## المميزات

- اختيار فيديو أو عدة فيديوهات من الهاتف
- تحويل الفيديو إلى صيغ صوتية متعددة: MP3, AAC, M4A, WAV, FLAC, OPUS
- اختيار جودة الصوت: 64 kbps إلى 320 kbps
- اختيار معدل العينة (Sample Rate)
- وضع مونوستريو/ستيريو
- إشعار التقدم أثناء التحويل في الخلفية
- مشغل صوت داخلي لتشغيل الملفات المحولة
- مكتبة الملفات المحولة مع بحث وترتيب ومشاركة وحذف
- اختيار مجلد الحفظ عبر Storage Access Framework
- وضع داكن وفاتح
- دعم اللغة العربية والإنجليزية (RTL)
- تطبيق محلي بالكامل - لا يحتاج إنترنت، لا collects بيانات شخصية

## المتطلبات

- Android 7.0 (API 24) أو أحدث
- معالجات مدعومة: armeabi-v7a (32-bit), arm64-v8a (64-bit)

## البناء عبر GitHub Actions

1. ارفع محتويات هذا المجلد إلى مستودع جديد على GitHub
2. اذهب إلى تبويب **Actions**
3. شغّل workflow "Build Android APK"
4. سيتم إنتاج ملفات APK:
   - `app-debug.apk` — للاختبار
   - `app-armeabi-v7a-release.apk` — إصدار 32 بت
   - `app-arm64-v8a-release.apk` — إصدار 64 بت

## البناء محلياً

```bash
cd SMMFOLOMAX-Audio-Converter
chmod +x gradlew
./gradlew assembleDebug
```

سيتم إنشاء APK في: `app/build/outputs/apk/debug/`

## هيكل المشروع

```
SMMFOLOMAX-Audio-Converter/
├── .github/workflows/build-android.yml
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/smmfolomax/audioconverter/
│       └── res/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── README.md
└── LICENSE
```

## الترخيص

© 2027 SMMFOLOMAX. جميع الحقوق محفوظة.
