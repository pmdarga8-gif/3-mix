# 3 MIX Android — proyek awal

Proyek Android Studio untuk prototipe antarmuka 3 MIX.

## Cara membuka
1. Ekstrak ZIP.
2. Buka Android Studio.
3. Pilih **Open** lalu pilih folder `3MIX_Android_Project`.
4. Tunggu Gradle Sync selesai.
5. Jalankan ke HP Android.

## Yang sudah ada di prototipe ini
- Tampilan 3 MIX dengan kolom pencarian YouTube.
- Tombol Power.
- Tombol ON/OFF Reverb, Delay, Harmony.
- Panel EQ dan panel FX dengan kontrol parameter.
- Empat fader MIC 1, MIC 2, MUSIC, MASTER yang bergerak vertikal.

## Batasan versi awal
- Ini proyek sumber Android, bukan APK siap pasang.
- Tombol pencarian membuka hasil YouTube melalui aplikasi/browser YouTube resmi; pemutar YouTube belum ditanamkan di dalam aplikasi.
- Fader, EQ, dan FX saat ini masih kontrol antarmuka/simulasi, belum memproses sinyal audio.
- Audio dua mikrofon USB terpisah, mesin DSP Reverb/Delay/Harmony, dan routing MASTER perlu implementasi serta pengujian perangkat berikutnya.
- Kompatibilitas RAM 4 GB adalah target optimasi, bukan jaminan sebelum diuji pada perangkat nyata.
