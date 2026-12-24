<div align="center">
  <h1>🌌 PRISM TRANSLATE (Android)</h1>
  <p><b>Saf Kotlin ve Jetpack Compose ile Geliştirilmiş, Sıfır Kayıt (Zero-Log) ve Sezonluk Dinamik Temalı Çeviri Uygulaması</b></p>

  <p>
    <img src="https://shields.io/badge/Platform-Android%20(API%2024%2B)-00E5FF?style=for-the-badge&logo=android&logoColor=black" alt="Platform" />
    <img src="https://shields.io/badge/Language-Kotlin%202.0-7C4DFF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
    <img src="https://shields.io/badge/UI-Jetpack%20Compose-FF2A85?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Compose" />
    <img src="https://shields.io/badge/Team-Prism%20Crew-10B981?style=for-the-badge" alt="Prism Crew" />
  </p>
</div>

---

## 🚀 Proje Hakkında

**Prism Translate**, web/PWA sürümünün ardından **Android Studio kullanılmadan**, tamamen **VS Code** ve **Gradle CLI** araçlarıyla sıfırdan **Saf Kotlin** olarak inşa edilmiş yerel bir Android uygulamasıdır.

### ✨ Öne Çıkan Özellikler

* **⚡ Gerçek Zamanlı Bağlantı & Ping Telemetrisi:** Uygulama açılışında (`LoadingScreen`) sunucu gecikmesini milisaniye (`ms`) cinsinden ölçer, çeviri hızını (`s`) canlı HUD barında gösterir.
* **🔒 Zero-Log & Yerel Gizlilik Filtresi:** Metinler cihazdan çıkmadan önce içindeki e-posta adresleri otomatik olarak `[E-POSTA GİZLENDİ]` şeklinde maskelenir; hiçbir çeviri geçmişi sunucularda tutulmaz.
* **🎭 Otomatik Sezonluk Tema Motoru (`SeasonManager`):** Sistem takvimine göre uygulama atmosferini, parçacık efektlerini ve renk paletini otomatik değiştirir:
  * **🎄 New Year Special (30 Aralık – 5 Ocak):** Kırmızı-yeşil gradyan ve kar yağışı efektleri.
  * **🎃 Spooky Month (25 Ekim – 2 Kasım):** Turuncu-mor neon tema ve Cadılar Bayramı parçacıkları.
  * **☀️ Summer Funkin' (15 Haziran – 31 Ağustos):** Yaz renkleri ve tropikal parçacıklar.
* **🎵 Entegre Arka Plan Müziği:** Yaşam döngüsüne duyarlı (`onResume` / `onPause`) döngüsel arka plan müziği ve tek dokunuşla sessize alma kontrolü.
* **📱 Akıllı Sürüm Uyumluluğu (`DeviceCompatManager`):** Android 7.0 (`API 24`) ile Android 15+ (`API 35`) arasındaki cihazların donanım/sürüm seviyesini algılayarak GPU efektlerini otomatik optimize eder.
* **🛡️ Dahili Çökme Yakalayıcı (`CrashHandler`):** Beklenmeyen hataları yakalayıp doğrudan uygulama içinde kopyalanabilir hata raporu ekranı (`CrashActivity`) sunar.
## 🏗️ Proje Mimarisi

```text
app/src/main/
├── AndroidManifest.xml
├── java/com/prismcrew/translate/
│   ├── MainActivity.kt                  # Ana giriş ve yaşam döngüsü yönetimi
│   ├── backend/
│   │   ├── TranslateBackend.kt          # Sunucusuz çeviri motoru & gizlilik filtresi
│   │   └── core/
│   │       ├── AppNavigator.kt          # Crossfade ekran yönlendirici
│   │       ├── CrashHandler.kt          # Küresel hata yakalayıcı
│   │       ├── DeviceCompatManager.kt   # Android sürüm profili yöneticisi
│   │       └── SeasonManager.kt         # Tarih bazlı tema ve ses kontrolcüsü
│   ├── states/
│   │   └── ScreenState.kt               # Ekran durum tanımları
│   └── ui/
│       ├── CrashActivity.kt             # Prizma temalı hata rapor arayüzü
│       ├── LoadingScreen.kt             # Optik prizma & ping ölçüm açılış ekranı
│       └── translate/
│           ├── TranslateScreen.kt       # Ana çeviri ekranı
│           └── components/              # Modüler UI bileşenleri
│               ├── LanguageSelectorBar.kt
│               ├── PrismDesignTokens.kt
│               ├── PrismHeaderHud.kt
│               ├── SeasonOverlay.kt
│               └── TranslationCards.kt
└── res/
    ├── drawable/                        # Vektör logolar ve eski API ikonları
    ├── drawable-v26/                    # Adaptif uygulama ikonu
    └── raw/                             # Arka plan ses dosyası (freaky_menu.ogg)
```

---

## 🛠️ Kurulum ve Derleme (CLI / VS Code)

1. Depoyu bilgisayarınıza klonlayın:
   ```bash
   git clone https://github.com
   cd Prism-Translate
   ```
2. Proje kök dizininde kendi Android SDK yolunuzu içeren `local.properties` dosyasını oluşturun:
   ```properties
   sdk.dir=C:\\Users\\KULLANICI_ADINIZ\\AppData\\Local\\Android\\Sdk
   ```
3. Debug APK derleyin ve bağlı cihaza yükleyin:
   ```bash
   ./gradlew :app:assembleDebug
   adb install -r app/build/outputs/apk/debug/app-debug.apk
   ```

---

## 📜 Lisans ve Atıflar

* **Lisans:** Bu proje **Prism Crew License (PCSL) v1.0** kapsamında lisanslanmıştır. Detaylar için `LICENSE.md` dosyasına göz atabilirsiniz.
* **Ses Atfı:** Arka plan müziği (*Freaky Menu*), **Kawai Sprite / Friday Night Funkin'** projesine aittir.

<div align="center">
  <sub>⭐ Coded With Love and Respect 💜</sub>
</div>