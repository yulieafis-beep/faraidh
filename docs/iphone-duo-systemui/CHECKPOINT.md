# CHECKPOINT INDUK
# Port iPhone Duo Kw (A10) ke SystemUI Android 17

## ATURAN WAJIB ALUR KERJA AUDIT

Aturan ini berlaku untuk seluruh proses porting iPhone Duo ke SystemUI Project Infinity X Android 17.

Setiap satu tahap audit wajib mengikuti urutan berikut:

1. Assistant memberikan satu perintah audit Termux.
2. User menjalankan perintah dan mengirimkan hasilnya.
3. Assistant menganalisis hasil audit yang diterima.
4. Assistant wajib membuat satu paket perintah yang mencakup:
   - Menambahkan hasil dan temuan terverifikasi ke file checkpoint induk ini.
   - Git add.
   - Git commit.
   - Git push ke repository GitHub.
5. Assistant berhenti dan menunggu konfirmasi user.
6. Jika user menjawab "lanjut", anggap checkpoint telah berhasil di-commit dan di-push. Jangan meminta konfirmasi ulang. Baru setelah itu berikan satu perintah audit berikutnya.

KETENTUAN PENTING:
- Tahap checkpoint dan Git commit/push wajib digabung dalam satu paket perintah.
- Jangan memberikan perintah audit berikutnya sebelum user mengonfirmasi "lanjut".
- Jangan melewati tahap checkpoint setelah menerima hasil audit.
- Gunakan satu file induk: docs/iphone-duo-systemui/CHECKPOINT.md.
- Jangan membuat file checkpoint terpisah untuk setiap audit.
- Jangan mengklaim checkpoint berhasil disimpan atau di-push sebelum ada konfirmasi.
- Pertahankan aturan ini ketika melanjutkan proyek di percakapan baru.

---


Tanggal checkpoint: 16 Desember 2026

## 1. Tujuan proyek

Port tampilan status bar iPhone Duo Kw (A10) ke SystemUI asli Redmi Note 7 (Lavender) yang menggunakan Project Infinity X Android 17.

Metode yang dipilih:
- Modifikasi langsung SystemUI.apk.
- Tidak membuat modul KernelSU, Magisk, atau Xposed.
- Mempertahankan fitur dan stabilitas bawaan Project Infinity X.
- Seluruh pekerjaan dilakukan melalui HP menggunakan Termux dan APKTool M.
- Audit dilakukan bertahap sebelum mengubah file apa pun.

## 2. Perangkat dan lingkungan

- Perangkat: Redmi Note 7 (Lavender)
- ROM: Project Infinity X v4.2 Unofficial
- Android: 17
- Kernel: SONiX-Rc6
- Versi kernel yang pernah dicatat: 4.19.325
- RAM: 4 GB
- Root: KernelSU ZL 32696
- Lingkungan kerja: Termux di Android
- Tidak menggunakan PC.

## 3. Lokasi kerja

Repository checkpoint:
https://github.com/yulieafis-beep/faraidh

Branch: main

Clone lokal:
~/faraidh-systemui-checkpoints

Dokumen induk:
docs/iphone-duo-systemui/CHECKPOINT.md

Folder SystemUI hasil decompile:
~/yuli-bar/SystemUI_decompiled

APK SystemUI asli:
 /system_ext/priv-app/SystemUI/SystemUI.apk

Catatan:
Folder proyek lama tidak boleh diubah remote Git-nya atau dicampur dengan repository checkpoint. Repository faraidh digunakan khusus untuk menyimpan dokumen checkpoint. Jangan mengunggah APK atau folder decompile ke repository ini.

## 4. Panduan iPhone Duo A10

Arsip panduan yang pernah diberikan berisi antara lain:
- classes.dex
- system_icons.xml
- Guide.xml
- Drawable XML untuk Wi-Fi, airplane, signal, dan ikon terkait.

Nama class yang ditemukan dalam panduan:
- IPhoneDuoBatteryView
- IPhoneDuoNetworkView
- HideLayout
- ShowLayout
- NetworkTrafficSB
- BatteryMeterView

Nama pengaturan yang ditemukan:
- iphone_duo_status_bar_icon
- iphone_duo_battery_percent
- iphone_duo_battery_rainbow
- iphone_duo_charging_anim

Catatan audit panduan:
- Guide.xml memiliki deklarasi ganda iphone_duo_charging_anim_title.
- Referensi iphone_duo_charging_anim_summary tidak ditemukan di Guide.xml.
- classes.dex menunjukkan bahwa implementasi membutuhkan integrasi kode/DEX, bukan sekadar menyalin XML.
- Detail integrasi harus diperiksa terhadap SystemUI target sebelum diterapkan.

## 5. Hasil audit SystemUI target

Folder hasil decompile tersedia:
~/yuli-bar/SystemUI_decompiled

Isi utama yang telah dikonfirmasi:
- AndroidManifest.xml
- apktool.yml
- original/
- res/
- smali/
- smali_classes2/
- smali_classes3/
- unknown/

Daftar layout relevan yang ditemukan:
- res/layout/status_bar.xml
- res/layout/system_icons.xml
- res/layout/super_status_bar.xml
- res/layout/status_bar_wifi_group_inner.xml
- res/layout/status_bar_mobile_signal_group_inner.xml
- res/layout/status_bar_mobile_signal_group_new.xml
- res/layout/new_status_bar_wifi_group.xml
- res/layout/keyguard_status_bar.xml

### 5.1 system_icons.xml

Lokasi:
res/layout/system_icons.xml

Struktur yang sudah diperiksa:
- Root: LinearLayout dengan ID system_icons.
- Anak pertama: StatusIconContainer dengan ID statusIcons.
- Anak kedua: AlphaOptimizedLinearLayout dengan ID right_clock_layout.
- Di dalam right_clock_layout terdapat Clock dengan ID clock_right.
- clock_right memiliki visibility gone.

### 5.2 status_bar.xml

Lokasi:
res/layout/status_bar.xml

Hasil pencarian BatteryMeterView dan ID battery:
- Ditemukan com.android.systemui.infinity.batterybar.BatteryBarController.
- ID: battery_bar.
- Tinggi: 1.0dp.
- Lokasi: res/layout/status_bar.xml.

Temuan ini perlu diperiksa lebih lanjut agar modifikasi tidak merusak fitur battery bar bawaan Infinity X.

### 5.3 Audit Smali

Pencarian nama class:
- BatteryMeterView
- HideLayout
- ShowLayout
- IPhoneDuoBatteryView
- IPhoneDuoNetworkView
- NetworkTrafficSB

Hasil:
- Class standar BatteryMeterViewController ditemukan.
- Class HideLayout, ShowLayout, IPhoneDuoBatteryView, IPhoneDuoNetworkView, dan NetworkTrafficSB belum ditemukan dalam folder Smali target berdasarkan pencarian yang telah dilakukan.

BatteryMeterViewController ditemukan di area:
- smali/com/android/systemui/battery/
- smali_classes2/com/android/systemui/shade/ui/viewmodel/

Belum ada integrasi kode iPhone Duo yang diterapkan.

## 6. Status pekerjaan

Status: AUDIT AWAL

Sudah dilakukan:
- Menentukan target porting.
- Menentukan metode modifikasi langsung SystemUI.apk.
- Memastikan folder decompile tersedia.
- Mengidentifikasi layout status bar dan system icons.
- Mengidentifikasi BatteryBarController milik Infinity X.
- Melakukan pencarian awal class terkait baterai dan jaringan.
- Membuat clone repository checkpoint terpisah.

Belum dilakukan:
- Mengubah XML SystemUI.
- Menambahkan resource iPhone Duo.
- Mengintegrasikan class atau DEX iPhone Duo.
- Mengubah Smali.
- Build ulang SystemUI.apk.
- Sign dan uji hasil modifikasi.

Tidak ada perubahan SystemUI yang dilakukan dalam tahap audit ini.

## 7. Langkah berikutnya

Lanjutkan audit BatteryBarController dan isi status_bar.xml.

Jalankan:

cd ~/yuli-bar/SystemUI_decompiled

sed -n '1,55p' res/layout/status_bar.xml

Kemudian:

find smali smali_classes2 smali_classes3 \
-path '*infinity*batterybar*' -type f

Kirim seluruh output Termux untuk dianalisis.

Setelah hasil dianalisis:
1. Perbarui dokumen checkpoint induk ini.
2. Berikan perintah Git untuk commit dan push.
3. Tunggu konfirmasi push berhasil.
4. Baru lanjut ke tahap audit berikutnya.

## 8. Aturan kerja proyek

- Satu langkah audit dalam satu siklus.
- Jangan menebak struktur SystemUI; periksa berdasarkan output nyata.
- Jangan mengubah file sebelum audit yang diperlukan selesai.
- Jangan menghapus fitur bawaan Infinity X tanpa alasan teknis yang terverifikasi.
- Jangan mengulang decompile jika folder hasil decompile masih tersedia.
- Setiap temuan penting harus dicatat di dokumen checkpoint induk.
- Gunakan commit Git sebagai riwayat perkembangan.
- Jangan mengklaim checkpoint sudah tersimpan di GitHub sebelum push berhasil dikonfirmasi.


## 9. Audit lanjutan: status_bar.xml dan BatteryBarController

Tanggal: 16 Desember 2026

Hasil pemeriksaan langsung dari folder decompile:

### 9.1 Struktur status_bar.xml

Root:
- PhoneStatusBarView
- ID: status_bar

Susunan status bar:
- status_bar_start_side_container
  - status_bar_start_side_content
  - status_bar_start_side_except_heads_up
  - operator_name_stub
  - statusbar_logo
  - clock
  - notification_icon_area
- cutout_space_view
- status_bar_end_side_container
  - status_bar_end_side_content
  - network_traffic_holder
  - user_switcher_container
  - system_icons
  - statusbar_logo_right
- centered_area
  - clock_center
- battery_bar

BatteryBarController:
- Class: com.android.systemui.infinity.batterybar.BatteryBarController
- ID: battery_bar
- Width: match_parent
- Height: 1.0dp
- Berada sebagai elemen langsung di dalam PhoneStatusBarView.

Temuan: BatteryBarController merupakan elemen terpisah dari system_icons. Fungsi internal dan perilaku tampilannya belum dipastikan; perlu membaca Smali.

### 9.2 File Smali Battery Bar

Ditemukan lima file:

- smali/com/android/systemui/infinity/batterybar/BatteryBar.smali
- smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali
- smali/com/android/systemui/infinity/batterybar/BatteryBarController$1.smali
- smali/com/android/systemui/infinity/batterybar/BatteryBarController$2.smali
- smali/com/android/systemui/infinity/batterybar/BatteryBar$1.smali

### 9.3 Kesimpulan sementara

- Struktur status bar Android 17 sudah diperiksa.
- Titik BatteryBarController sudah diketahui.
- File implementasi Battery Bar Infinity X sudah ditemukan.
- Belum ada perubahan XML atau Smali.
- Belum dipastikan apakah BatteryBarController berinteraksi dengan ikon baterai standar.

### 9.4 Langkah audit berikutnya

Periksa implementasi:
- BatteryBarController.smali
- BatteryBar.smali

Tujuan:
Memahami lifecycle, fungsi, dan ketergantungan Battery Bar bawaan sebelum menentukan strategi integrasi iPhone Duo.


## 10. Audit Smali BatteryBarController dan BatteryBar

Tanggal: 16 Desember 2026

### 10.1 BatteryBarController.smali

Class:
com.android.systemui.infinity.batterybar.BatteryBarController

- Extends android.widget.LinearLayout.
- Implements TunerService.Tunable.
- Menyimpan status attached, battery level, charging, orientation, location, style, dan thickness.
- Memiliki receiver BatteryBarController$1.
- Method addBars() menghapus view sebelumnya dan membuat BatteryBar sesuai konfigurasi.
- mLocation = 0 menyebabkan tidak ada bar yang ditambahkan.
- mStyle = 0 membuat satu BatteryBar.
- mStyle = 1 membuat dua BatteryBar.
- mStyle = 2 membuat satu BatteryBar yang dirotasi 180 derajat.
- configThickness() mengatur dimensi berdasarkan density dan ketebalan.

### 10.2 BatteryBar.smali

Class:
com.android.systemui.infinity.batterybar.BatteryBar

- Extends android.widget.RelativeLayout.
- Implements android.graphics.drawable.Animatable.
- Implements TunerService.Tunable.
- Memiliki view untuk battery bar dan charger.
- Membuat komponen tampilan secara dinamis di onAttachedToWindow().
- Mendaftarkan receiver untuk:
  - android.intent.action.BATTERY_CHANGED
  - android.intent.action.SCREEN_OFF
  - android.intent.action.SCREEN_ON
- Terlihat menggunakan TunerServiceImpl.

### 10.3 Kesimpulan sementara

BatteryBar Infinity X merupakan komponen mandiri yang memiliki pengaturan, receiver, dan tampilan dinamis.

Keputusan sementara:
- Jangan menghapus BatteryBarController.
- Jangan mengganti BatteryBar bawaan tanpa bukti kebutuhan teknis.
- Pertahankan fitur Infinity X selama integrasi iPhone Duo.
- Pemeriksaan belum lengkap karena output kedua file terpotong pada batas perintah sed.

Belum ada perubahan pada file SystemUI.

### 10.4 Langkah berikutnya

Periksa sisa implementasi BatteryBarController.smali, BatteryBar.smali, serta receiver internalnya untuk mengetahui lifecycle, konfigurasi TunerService, dan pembaruan tampilan baterai.


## 10. Audit Smali BatteryBarController dan BatteryBar

Tanggal: 16 Desember 2026

### 10.1 BatteryBarController.smali

Class:
com.android.systemui.infinity.batterybar.BatteryBarController

- Extends android.widget.LinearLayout.
- Implements TunerService.Tunable.
- Menyimpan status attached, battery level, charging, orientation, location, style, dan thickness.
- Memiliki receiver BatteryBarController$1.
- Method addBars() menghapus view sebelumnya dan membuat BatteryBar sesuai konfigurasi.
- mLocation = 0 menyebabkan tidak ada bar yang ditambahkan.
- mStyle = 0 membuat satu BatteryBar.
- mStyle = 1 membuat dua BatteryBar.
- mStyle = 2 membuat satu BatteryBar yang dirotasi 180 derajat.
- configThickness() mengatur dimensi berdasarkan density dan ketebalan.

### 10.2 BatteryBar.smali

Class:
com.android.systemui.infinity.batterybar.BatteryBar

- Extends android.widget.RelativeLayout.
- Implements android.graphics.drawable.Animatable.
- Implements TunerService.Tunable.
- Memiliki view untuk battery bar dan charger.
- Membuat komponen tampilan secara dinamis di onAttachedToWindow().
- Mendaftarkan receiver untuk:
  - android.intent.action.BATTERY_CHANGED
  - android.intent.action.SCREEN_OFF
  - android.intent.action.SCREEN_ON
- Terlihat menggunakan TunerServiceImpl.

### 10.3 Kesimpulan sementara

BatteryBar Infinity X merupakan komponen mandiri yang memiliki pengaturan, receiver, dan tampilan dinamis.

Keputusan sementara:
- Jangan menghapus BatteryBarController.
- Jangan mengganti BatteryBar bawaan tanpa bukti kebutuhan teknis.
- Pertahankan fitur Infinity X selama integrasi iPhone Duo.
- Pemeriksaan belum lengkap karena output kedua file terpotong pada batas perintah sed.

Belum ada perubahan pada file SystemUI.

### 10.4 Langkah berikutnya

Periksa sisa implementasi BatteryBarController.smali, BatteryBar.smali, serta receiver internalnya untuk mengetahui lifecycle, konfigurasi TunerService, dan pembaruan tampilan baterai.


## 11. Audit lanjutan BatteryBar lifecycle dan receiver

Tanggal: 16 Desember 2026

### 11.1 BatteryBarController lifecycle

onAttachedToWindow():
- Memeriksa status mAttached.
- Menentukan orientasi berdasarkan layout height.
- Mendaftarkan receiver BATTERY_CHANGED.
- Mengambil TunerServiceImpl melalui Dependency.
- Mendaftarkan tiga pengaturan:
  - system:statusbar_battery_bar
  - system:statusbar_battery_bar_style
  - system:statusbar_battery_bar_thickness

onDetachedFromWindow():
- Menghapus listener TunerService.
- Membatalkan receiver.

onConfigurationChanged():
- Menjadwalkan Runnable setelah 500 ms untuk pembaruan konfigurasi.

onTuningChanged():
- Memproses pengaturan lokasi, style, dan thickness.
- Output pemeriksaan belum mencakup seluruh method.

### 11.2 BatteryBar konfigurasi

Pengaturan TunerService yang ditemukan:
- system:statusbar_battery_bar
- system:statusbar_battery_bar_color
- system:statusbar_battery_bar_charging_color
- system:statusbar_battery_bar_battery_low_color
- system:statusbar_battery_bar_animate
- system:statusbar_battery_bar_enable_charging_color
- system:statusbar_battery_bar_blend_color
- system:statusbar_battery_bar_blend_color_reverse

### 11.3 Receiver

BatteryBarController$1:
- Menerima BATTERY_CHANGED.
- Membaca level dan status charging.
- Menyimpan last_battery_level pada SharedPreferences status_bar.

BatteryBar$1:
- Menerima BATTERY_CHANGED, SCREEN_OFF, dan SCREEN_ON.
- Memperbarui level baterai.
- Mengatur animasi charging.
- Menghentikan animasi ketika layar mati.
- Dapat memulai animasi kembali ketika layar menyala jika sedang charging dan level belum 100%.

### 11.4 Kesimpulan

Battery Bar Infinity X merupakan subsistem mandiri yang terhubung dengan TunerService dan broadcast baterai.

Keputusan:
- Pertahankan implementasi Battery Bar bawaan.
- Jangan menghapus receiver atau pengaturan TunerService.
- Integrasi iPhone Duo harus mempertimbangkan subsistem ini.

Pemeriksaan beberapa method masih belum lengkap karena output terminal belum menampilkan keseluruhan file.

Belum ada perubahan SystemUI.

### 11.5 Langkah berikutnya

Audit sisa method BatteryBarController, BatteryBar, serta Runnable BatteryBarController$2.smali untuk melengkapi pemahaman lifecycle dan pembaruan konfigurasi.

## Audit lanjutan — BatteryBar Infinity X

### BatteryBarController.onTuningChanged()
Tiga tuning key terverifikasi:
- system:statusbar_battery_bar
  - Mengubah mLocation dan memanggil addBars().
- system:statusbar_battery_bar_style
  - Mengubah mStyle dan memanggil addBars().
- system:statusbar_battery_bar_thickness
  - Mengubah mThickness dan memanggil configThickness().

Saat onDetachedFromWindow(), controller menghapus tunable dan unregister receiver.

### BatteryBar.onTuningChanged()
Pengaturan yang teridentifikasi:
- Animasi pengisian daya.
- Arah perpaduan warna.
- Warna pengisian daya.
- Mode perpaduan warna.
- Warna baterai lemah.
- Lokasi BatteryBar.
- Warna utama BatteryBar.
- Penggunaan warna khusus saat mengisi daya.

Setelah tuning berubah, komponen mengevaluasi kondisi animasi dan memperbarui progress baterai.

### BatteryBar.setProgress$1(I)
Bagian yang terlihat menunjukkan:
- Progress vertikal dihitung berdasarkan tinggi tampilan.
- Progress horizontal dihitung berdasarkan lebar tampilan.
- Warna dapat berubah berdasarkan status charging.
- Mode blend menghitung transisi warna berdasarkan persentase baterai.

Catatan: output audit berhenti di tengah metode setProgress$1(I), sehingga bagian selanjutnya belum diverifikasi.

### BatteryBarController$2
Runnable hanya memanggil BatteryBarController.addBars().

### Keputusan integrasi
Pertahankan BatteryBar bawaan Infinity X. Jangan menghapus controller, mengganti keseluruhan status_bar.xml, atau menimpa sistem BatteryBar sebelum integrasi iPhone Duo dipetakan secara lengkap.

### Status
Audit lanjutan BatteryBar selesai untuk bagian yang terlihat. Belum ada perubahan pada SystemUI asli maupun hasil decompile.

## Audit BatteryBar — pemeriksaan akhir metode

### BatteryBar.setProgress$1(I) — bagian akhir
Temuan terverifikasi:
- Mode blend menggunakan interpolasi HSV antara warna utama dan warna baterai lemah.
- Tanpa blend, level di atas 20% menggunakan warna utama.
- Level 20% atau kurang menggunakan warna baterai lemah.
- Saat charging dan penggunaan warna charging aktif, warna charging digunakan.
- Warna diterapkan pada view BatteryBar dan view charger.

### BatteryBar.start()
- Menggunakan TranslateAnimation.
- Durasi 1000 ms.
- Repeat count -1 (berulang tanpa batas).
- Mendukung orientasi vertikal dan horizontal.
- Menampilkan charger layout dan menandai isAnimating=true.

### BatteryBar.stop()
- Memanggil clearAnimation().
- Menyembunyikan charger layout.
- Mengatur isAnimating=false.

### Indeks metode lengkap
BatteryBar.smali:
- <clinit>
- <init>
- isRunning
- onAttachedToWindow
- onDetachedFromWindow
- onTuningChanged
- setProgress$1
- start
- stop

BatteryBarController.smali:
- <init>
- addBars
- configThickness
- onAttachedToWindow
- onConfigurationChanged
- onDetachedFromWindow
- onTuningChanged

Catatan: indeks metode sudah diperiksa sampai akhir file. Implementasi isRunning() belum dianalisis secara terpisah.

### Kesimpulan audit BatteryBar
Komponen BatteryBar Infinity X memiliki pengelolaan lifecycle, konfigurasi, progress, warna, dan animasi charging sendiri. Komponen ini harus dipertahankan selama integrasi iPhone Duo.

Belum ada modifikasi pada SystemUI asli maupun hasil decompile.

## Audit final BatteryBar — isRunning dan constructor

### isRunning()
Mengembalikan nilai boolean dari field isAnimating.
- true: animasi berjalan.
- false: animasi tidak berjalan.

### Constructor BatteryBar
Nilai awal yang terverifikasi:
- mBatteryLevel = 0
- mBatteryCharging = false
- shouldAnimateCharging = true
- isAnimating = false
- vertical = false
- Membuat instance BatteryBar$1 sebagai receiver.
- Menerima level baterai, status charging, dan orientasi melalui parameter constructor.

### Status akhir audit BatteryBar
Pemeriksaan metode BatteryBar dan BatteryBarController telah selesai berdasarkan hasil Smali yang diberikan.
Keputusan: pertahankan implementasi BatteryBar Infinity X saat porting iPhone Duo.
Tidak ada modifikasi SystemUI yang dilakukan selama audit.

## Pemetaan awal komponen status bar Android 17

### Baterai
Ditemukan:
- BatteryMeterViewController
- BatteryViewModel
- UnifiedBatteryViewBinder
- UnifiedBatteryKt
- BatteryGlyph dan turunannya
- Battery pipeline repository dan interactor

Pencarian layout belum menemukan lokasi langsung ikon baterai pada status bar.

### Sinyal seluler
Layout:
- res/layout/status_bar_mobile_signal_group_new.xml
- res/layout/status_bar_mobile_signal_group_inner.xml
- res/layout/mobile_signal_group.xml

Komponen modern:
- ModernStatusBarMobileView
- mobile_combo
- mobile_signal
- mobile_in
- mobile_out

### Wi-Fi
Layout:
- res/layout/new_status_bar_wifi_group.xml
- res/layout/status_bar_wifi_group_inner.xml

Komponen modern:
- ModernStatusBarWifiView
- wifi_combo
- wifi_group
- wifi_in
- wifi_out

### Keputusan
Belum mengubah layout maupun Smali.
Jangan mengganti system_icons.xml sebelum lokasi dan mekanisme pemasangan baterai modern diketahui.
Pertahankan pipeline baterai, sinyal seluler, dan Wi-Fi bawaan Infinity X.

### Status
Pemetaan awal selesai. Lokasi integrasi baterai status bar masih perlu ditemukan.

## Audit lokasi integrasi baterai Compose

### Temuan terverifikasi
- UnifiedBatteryViewBinder memiliki metode bind() dengan parameter:
  - ComposeView
  - BatteryViewModel.Factory
  - Flow
- Pemanggil binder yang ditemukan:
  - KeyguardStatusBarViewController.smali
- BatteryWithPercent() juga dipanggil dari:
  - ShadeHeaderController$$ExternalSyntheticLambda0.smali
- Resource ID yang tersedia:
  - battery_meter_composable_view
  - battery_meter_view

### Analisis sementara
- Binder baterai Compose terhubung langsung dengan KeyguardStatusBarViewController.
- BatteryWithPercent juga digunakan oleh ShadeHeaderController.
- Lokasi pemasangan baterai pada status bar utama belum dipastikan.
- Belum boleh menyimpulkan bahwa binder Keyguard merupakan titik integrasi status bar utama.

### Keputusan
- Tidak mengubah XML maupun Smali.
- Mempertahankan pipeline baterai bawaan Infinity X.
- Audit berikutnya memeriksa referensi kedua ID baterai dan pemanggilan binder untuk memastikan lokasi masing-masing.

### Status
Audit awal lokasi baterai Compose selesai.
Titik integrasi baterai status bar utama masih belum terverifikasi.

## Audit lanjutan pemasangan baterai Compose

### Temuan terverifikasi
- KeyguardStatusBarViewController memiliki field mBatteryComposeView bertipe ComposeView.
- Dalam onViewAttached():
  1. Membuat objek ComposeView.
  2. Memanggil UnifiedBatteryViewBinder.bind().
  3. Menyimpan ComposeView ke mBatteryComposeView.
  4. Menambahkan ComposeView ke mSystemIconsContainer menggunakan addView().
- ShadeHeaderController juga memanggil BatteryWithPercent() melalui Compose.
- ID battery_meter_composable_view dan battery_meter_view ditemukan pada ids.xml dan public.xml.
- Pencarian belum menemukan pemanggil kedua ID tersebut.

### Kesimpulan
- Jalur pemasangan baterai Compose pada Keyguard telah teridentifikasi.
- Pemanggilan BatteryWithPercent pada ShadeHeader merupakan jalur Compose lain.
- Titik pemasangan baterai pada status bar utama belum terverifikasi.
- Deklarasi ID saja belum membuktikan lokasi penggunaan.

### Keputusan
- Belum mengubah XML maupun Smali.
- Tidak menganggap jalur Keyguard sebagai jalur status bar utama.
- Audit selanjutnya mencari controller status bar utama dan mekanisme pemasangan baterainya.
- Pertahankan fitur baterai bawaan Infinity X.

### Status
Audit pemasangan baterai Keyguard selesai.
Audit baterai status bar utama masih berlangsung.

## Audit: BatteryMeterViewController dan jalur status bar utama

Tanggal: 2026-12-16

### Hasil terverifikasi
- BatteryMeterViewController ditemukan di:
  - smali/com/android/systemui/battery/BatteryMeterViewController.smali
  - BatteryMeterViewController$1 sampai $4
  - BatteryMeterViewController$Factory
- Referensi tambahan ditemukan di:
  - smali/com/android/systemui/dagger/DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider$137.smali
  - smali_classes2/com/android/systemui/shade/ui/viewmodel/ShadeHeaderViewModel.smali
  - smali_classes2/com/android/systemui/shade/ui/viewmodel/ShadeHeaderViewModel$createBatteryMeterViewController$1.smali
- Pencarian literal `BatteryMeterView;` tidak menghasilkan keluaran.
- PhoneStatusBarViewController ditemukan di:
  - smali_classes2/com/android/systemui/statusbar/phone/PhoneStatusBarViewController.smali
  - beserta beberapa class pendamping.
- Pencarian battery_meter_composable_view dan battery_meter_view di direktori Smali tidak menghasilkan keluaran.

### Kesimpulan
- BatteryMeterViewController terhubung dengan ShadeHeaderViewModel, tetapi belum terbukti sebagai jalur baterai status bar utama.
- Jalur baterai status bar utama masih belum teridentifikasi.
- PhoneStatusBarViewController menjadi kandidat audit selanjutnya.
- Tidak ada XML atau Smali SystemUI yang diubah.
- BatteryBar Infinity X tetap harus dipertahankan.

### Langkah berikutnya
Audit PhoneStatusBarViewController untuk mencari pemasangan view, pengelolaan icon container, dan hubungan dengan status bar icon pipeline. Jangan mengubah file SystemUI sebelum jalur komponen terbukti.

## Audit: PhoneStatusBarViewController (temuan awal)

Tanggal: 2026-12-16

### Hasil terverifikasi
- Class utama:
  smali_classes2/com/android/systemui/statusbar/phone/PhoneStatusBarViewController.smali
- Metode yang teridentifikasi:
  createClickListener(), onInit(), onTuningChanged(),
  onViewAttached(), onViewDetached(), updateStartSideContainerHoverListener().
- onViewAttached() menggunakan requireViewById() untuk mengambil beberapa view Clock.
- Controller menyimpan referensi clock, clockCenter, dan clockRight.
- PhoneStatusBarView memiliki field terkait cutout, padding status bar,
  rotasi, touch handler, dan command queue.
- Belum ada bukti pemasangan baterai utama atau system_icons langsung
  dari potongan hasil audit ini.

### Kesimpulan sementara
- onViewAttached() merupakan titik penting untuk ditelusuri lebih lanjut.
- Belum boleh menetapkan titik integrasi iPhone Duo.
- Tidak ada perubahan pada XML atau Smali SystemUI.

### Langkah berikutnya
Baca isi lengkap onViewAttached() dan onViewDetached() untuk
mengidentifikasi semua view yang diikat, container, dan listener.

## Audit: Isi lengkap PhoneStatusBarViewController

Tanggal: 2026-12-16

### Hasil terverifikasi: onViewAttached()
- Mengambil tiga Clock melalui requireViewById:
  - 0x7f0b0234
  - 0x7f0b023a
  - 0x7f0b0240
- Ketiganya didaftarkan ke DarkIconDispatcher.
- Mengambil endSideContainer dengan ID 0x7f0b0958.
- Mengambil startSideContainer dengan ID 0x7f0b08cf.
- Mengatur hover listener dan touch listener pada container.
- Menghubungkan StatusBarLongPressGestureDetector.
- Mendaftarkan ConfigurationListener.
- Mendaftarkan tiga TunerService key:
  - system:statusbar_extra_padding_start
  - system:statusbar_extra_padding_top
  - system:statusbar_extra_padding_end

### Hasil terverifikasi: onViewDetached()
- Menghapus TunerService listener.
- Menghapus DarkIconDispatcher receiver untuk ketiga Clock.
- Menghapus hover listener dari startSideContainer dan endSideContainer.
- Menonaktifkan kesiapan ScopedUnfoldTransitionProgressProvider.
- Menghapus ConfigurationListener.

### Kesimpulan
- PhoneStatusBarViewController mengelola Clock, interaksi container,
  padding, konfigurasi, dan transisi status bar.
- Tidak ditemukan pemasangan BatteryMeterView, UnifiedBatteryViewBinder,
  ComposeView, atau system_icons secara langsung dalam dua metode ini.
- Belum terbukti sebagai titik integrasi baterai iPhone Duo.
- Tidak ada file XML atau Smali SystemUI yang diubah.

### Langkah berikutnya
Audit StatusBarIconController dan jalur StatusIconContainer untuk
menemukan pengelola ikon status bar utama. Pertahankan komponen
Infinity X yang sudah ada.

## Audit berikutnya — StatusBarIconController dan StatusIconContainer

### Hasil terverifikasi
- `StatusBarIconController.smali` berada di `smali_classes2/com/android/systemui/statusbar/phone/ui/`.
- Kelas tersebut hanya memiliki method `getIconHideList(Context, String)`; tidak ditemukan pengelolaan langsung StatusIconContainer, baterai, Wi-Fi, atau sinyal.
- Kelas utama StatusIconContainer:
  `smali_classes2/com/android/systemui/statusbar/phone/StatusIconContainer.smali`
- Kelas pendamping:
  `smali_classes2/com/android/systemui/statusbar/phone/StatusIconContainer$StatusIconState.smali`
- `IconManager.smali` ditemukan di:
  `smali_classes2/com/android/systemui/statusbar/phone/ui/IconManager.smali`
- `res/layout/system_icons.xml` memasang StatusIconContainer dengan ID `statusIcons`.
- Layout `system_icons.xml` digunakan oleh `status_bar.xml` dan `keyguard_status_bar.xml`.
- `combined_qs_header.xml` juga memiliki StatusIconContainer dengan ID `statusIcons`.

### Kesimpulan
StatusBarIconController bukan titik integrasi utama ikon. StatusIconContainer dan IconManager menjadi kandidat audit berikutnya. Titik integrasi ikon iPhone Duo belum dipastikan.

### Status perubahan
Belum ada perubahan XML atau Smali pada SystemUI.

### Langkah berikutnya
Audit method dan field StatusIconContainer serta IconManager untuk mengetahui mekanisme pemasangan, pengurutan, dan pengelolaan ikon status bar.

## Audit StatusIconContainer dan IconManager

### Hasil terverifikasi

StatusIconContainer:
- File: smali_classes2/com/android/systemui/statusbar/phone/StatusIconContainer.smali
- Mengatur tata letak ikon melalui onMeasure() dan onLayout().
- Mengelola pemasangan view melalui onViewAdded().
- Mengelola pelepasan view melalui onViewRemoved().
- Memiliki pengaturan icon spacing, dot, underflow, ignored slots, dan pembatasan ikon.

IconManager:
- File: smali_classes2/com/android/systemui/statusbar/phone/ui/IconManager.smali
- Memiliki method addHolder(), onRemoveIcon(), onSetIcon(), dan setBlockList().
- addHolder() membuat view dan memasukkannya ke mGroup.
- Mendukung ModernStatusBarView melalui ModernStatusBarViewCreator.createAndBind().
- Mendukung ikon lama melalui StatusBarIconView.
- Menyimpan mBindableIcons, mWifiViewModel, dan mMobileIconsViewModel.
- Mengelola demo icons dan block list.

### Kesimpulan
StatusIconContainer merupakan pengatur tata letak dan lifecycle view ikon.
IconManager merupakan kandidat jalur integrasi ikon karena menangani pembuatan, pemasangan, pembaruan, dan penghapusan ikon.
Belum ditetapkan perubahan Smali atau XML apa pun.

### Status perubahan
SystemUI masih belum dimodifikasi.

### Langkah berikutnya
Audit detail method IconManager.addHolder(), khususnya percabangan pembuatan ModernStatusBarView dan StatusBarIconView. Telusuri juga onRemoveIcon() dan onSetIcon() untuk memahami lifecycle ikon.

## Audit IconManager.addHolder()

### Hasil terverifikasi
File:
smali_classes2/com/android/systemui/statusbar/phone/ui/IconManager.smali

Method:
addHolder(ILjava/lang/String;ZLcom/android/systemui/statusbar/phone/StatusBarIconHolder;)Lcom/android/systemui/statusbar/StatusIconDisplayable;

Percabangan berdasarkan StatusBarIconHolder.getType():

- Type 0: membuat StatusBarIconView untuk ikon standar.
- Type 3: membuat ModernStatusBarMobileView menggunakan MobileIconsViewModel dan MobileContextProvider.
- Type 4: membuat ModernStatusBarWifiView menggunakan LocationBasedWifiViewModel.
- Type 5: membuat ModernStatusBarView melalui BindableIconHolder.initializer.createAndBind().
- Type 6: membuat NetworkTraffic melalui NetworkTraffic.fromContext().
- Tipe lain yang tidak ditangani mengembalikan null.

### Mekanisme pemasangan
- View dimasukkan ke mGroup menggunakan ViewGroup.addView().
- Layout parameter dibuat melalui onCreateLayoutParams().
- Ikon modern dan ikon standar memiliki jalur pembuatan berbeda.
- mBlockList dapat memengaruhi status iconBlocked atau parameter blocked.
- Mode demo memiliki jalur tambahan untuk ikon modern.

### Kesimpulan
Wi-Fi dan mobile signal merupakan view modern yang terhubung ke ViewModel. Integrasi iPhone Duo harus mempertahankan sumber data dan lifecycle view asli.
Belum ada keputusan untuk mengganti IconManager atau membuat view pengganti.
Belum ada XML atau Smali SystemUI yang diubah.

### Langkah berikutnya
Audit method IconManager.onRemoveIcon() dan onSetIcon() untuk mengetahui cara pembaruan dan penghapusan ikon setelah dibuat.

## Audit IconManager.onRemoveIcon() dan onSetIcon()

### Hasil terverifikasi

onRemoveIcon(I):
- Menghapus view dari mGroup menggunakan removeViewAt(index).
- Dalam demo mode, menangani pelepasan ModernStatusBarWifiView.
- Dalam demo mode, mencari ModernStatusBarMobileView berdasarkan subId, lalu menghapus view dan entry dari mModernMobileViews.

onSetIcon(ILcom/android/internal/statusbar/StatusBarIcon;):
- Mengambil child mGroup berdasarkan indeks.
- Melakukan cast ke StatusBarIconView.
- Menghitung ulang layout params berdasarkan StatusBarIcon.Shape.
- Memperbarui layout params bila ukuran berubah.
- Memperbarui ikon melalui StatusBarIconView.set().

StatusBarIconControllerImpl:
- File: smali_classes2/com/android/systemui/statusbar/phone/ui/StatusBarIconControllerImpl.smali
- Method penting yang teridentifikasi:
  addIconGroup()
  handleSet()
  refreshIconGroups()
  removeAllIconsForSlot()
  removeIconGroup()
  setIcon()
  setIconVisibility()
  setNewMobileIconSubIds()
  setResourceIconInternal()

### Kesimpulan
onSetIcon() menangani StatusBarIconView standar, bukan pembaruan langsung view Wi-Fi/mobile modern.
StatusBarIconControllerImpl merupakan pengelola tingkat lebih tinggi yang meneruskan perubahan ikon ke IconManager.
Alur lengkap pembaruan ikon belum selesai diaudit.

### Status perubahan
Tidak ada perubahan XML atau Smali SystemUI.

### Langkah berikutnya
Audit handleSet(), addIconGroup(), dan refreshIconGroups() pada StatusBarIconControllerImpl.

## Audit StatusBarIconControllerImpl

File:
smali_classes2/com/android/systemui/statusbar/phone/ui/StatusBarIconControllerImpl.smali

### addIconGroup()

- Mendaftarkan IconManager ke mIconGroups.
- Mengatur mController pada IconManager.
- Mengambil ukuran ikon dari resource 0x105037e.
- Mengiterasi mViewOnlySlots pada StatusBarIconList.
- Mengambil holder dan menghitung posisi melalui getViewIndex().
- Memasang view melalui IconManager.onIconAdded().

### handleSet()

- Menghitung posisi holder menggunakan StatusBarIconList.getViewIndex().
- Meneruskan indeks dan StatusBarIconHolder ke seluruh mIconGroups menggunakan ArrayList.forEach().
- Callback yang menangani pembaruan diteruskan melalui ExternalSyntheticLambda0.
- Isi callback belum diaudit.

### refreshIconGroups()

- Mengiterasi mIconGroups dari indeks terakhir.
- Memeriksa display ID dari context masing-masing group.
- Jika display ID cocok, memanggil IconManager.destroy().
- Menghapus group lama dari mIconGroups.
- Mendaftarkan kembali group melalui addIconGroup().

### Kesimpulan
StatusBarIconControllerImpl mengatur registrasi IconManager, distribusi perubahan holder, dan pembangunan ulang group berdasarkan display.
Lifecycle destroy dan add ulang harus dipertahankan dalam integrasi iPhone Duo.
Callback handleSet belum diperiksa.

### Status perubahan
Tidak ada perubahan XML atau Smali SystemUI.

### Langkah berikutnya
Audit ExternalSyntheticLambda0 milik StatusBarIconControllerImpl untuk memastikan method IconManager yang dipanggil ketika handleSet menerima perubahan holder.

## Audit StatusBarIconControllerImpl Lambda0

File:
smali_classes2/com/android/systemui/statusbar/phone/ui/StatusBarIconControllerImpl$$ExternalSyntheticLambda0.smali

Method:
accept(Ljava/lang/Object;)V

### Hasil terverifikasi
- Mengambil indeks view dari field f$0.
- Mengambil StatusBarIconHolder dari field f$1.
- Memeriksa holder melalui getType().
- Jika type bukan 0, callback langsung return.
- Jika type 0, mengambil holder.icon.
- Memanggil IconManager.onSetIcon(index, icon).

### Kesimpulan
Callback handleSet() hanya meneruskan pembaruan ikon bertipe 0 ke onSetIcon().
Holder bertipe modern seperti mobile type 3 dan Wi-Fi type 4 tidak diperbarui melalui callback ini.
Jalur pembaruan modern perlu diaudit terpisah; belum boleh menyimpulkan seluruh mekanisme pembaruannya.

### Status perubahan
Tidak ada perubahan XML atau Smali SystemUI.

### Langkah berikutnya
Audit IconManager.onIconAdded() untuk memetakan proses pembuatan view berdasarkan tipe holder dan menemukan jalur lifecycle ikon modern.

---

## Audit Terbaru — IconManager.onIconAdded()

Tanggal: 16 Desember 2026

### Temuan terverifikasi
- File `IconManager.smali` berada di:
  `smali_classes2/com/android/systemui/statusbar/phone/ui/IconManager.smali`
- Method `onIconAdded(ILjava/lang/String;ZLcom/android/systemui/statusbar/phone/StatusBarIconHolder;)V` pada `IconManager` bersifat abstract.
- Karena abstract, implementasi sebenarnya berada pada class turunan `IconManager`.
- Method terkait yang sudah ditemukan:
  - `addHolder()`
  - `destroy()`
  - `onRemoveIcon()`
  - `onSetIcon()`
- Implementasi konkret `onIconAdded()` belum ditemukan dan masih harus diaudit.

### Status pengerjaan
- Belum ada perubahan pada XML atau Smali SystemUI.
- Audit integrasi iPhone Duo belum selesai.
- Belum ada keputusan untuk mengubah jalur `IconManager`.

### Langkah berikutnya
1. Temukan class turunan `IconManager`.
2. Temukan implementasi konkret `onIconAdded()`.
3. Audit bagaimana holder tipe 0, 3, 4, 5, dan 6 dibuat dan dimasukkan ke dalam icon group.
4. Catat hasil audit sebelum menentukan titik integrasi iPhone Duo.

---



## Audit IconManager — Implementasi onIconAdded()

Tanggal: 16 Desember 2026

### Temuan terverifikasi

Ditemukan dua implementasi konkret dari method abstract
IconManager.onIconAdded():

1. DarkIconManager
   File:
   smali_classes2/com/android/systemui/statusbar/phone/ui/DarkIconManager.smali

   Urutan:
   - Memanggil IconManager.addHolder().
   - Menerima hasil StatusIconDisplayable.
   - Mendaftarkan hasil ke DarkIconDispatcher.addDarkReceiver().

   Fungsi: memastikan ikon yang baru ditambahkan terdaftar sebagai
   penerima pengaturan dark/light tint SystemUI.

2. TintedIconManager
   File:
   smali_classes2/com/android/systemui/statusbar/phone/ui/TintedIconManager.smali

   Urutan:
   - Memanggil IconManager.addHolder().
   - Menerima hasil StatusIconDisplayable.
   - Memanggil setStaticDrawableColor().
   - Memanggil setDecorColor().

   Fungsi: menerapkan warna drawable statis dan warna dekorasi
   pada ikon yang baru ditambahkan.

### Kesimpulan audit

- Kedua manager menggunakan IconManager.addHolder() sebagai jalur
  pembuatan dan pemasukan ikon.
- DarkIconManager menambahkan registrasi DarkIconDispatcher.
- TintedIconManager menerapkan warna statis dan warna dekorasi.
- Mekanisme ini harus dipertahankan saat menentukan integrasi
  iPhone Duo agar dark mode dan tint bawaan Infinity X tidak rusak.

### Batasan temuan

Audit ini belum membuktikan bahwa DarkIconManager atau
TintedIconManager merupakan satu-satunya titik integrasi yang tepat.
Belum ada perubahan XML maupun Smali SystemUI.

### Langkah berikutnya

Lanjutkan audit pemanggil dan pemilihan DarkIconManager serta
TintedIconManager untuk mengetahui manager yang digunakan oleh
status bar utama dan lokasi lainnya.

---

## Audit Referensi DarkIconManager dan TintedIconManager

Tanggal: 16 Desember 2026

### Hasil pencarian constructor

Pencarian literal:
- DarkIconManager;-><init>
- TintedIconManager;-><init>

Tidak menghasilkan kecocokan pada smali, smali_classes2, dan smali_classes3.

Catatan: hasil kosong ini belum membuktikan bahwa instance tidak dibuat.
Pola instansiasi atau factory perlu ditelusuri lebih lanjut.

### Referensi DarkIconManager

File yang ditemukan:
- smali/com/android/systemui/dagger/DaggerReferenceGlobalRootComponent$ReferenceSysUIDisplaySubcomponentImpl$SwitchingProvider$41.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarIconBlockListBinder$bind$1$1$1.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarIconBlockListBinder$bind$1$1.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarIconBlockListBinder.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarIconBlockListBinder$bind$1.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootKt$$ExternalSyntheticLambda3.smali
- smali_classes2/com/android/systemui/statusbar/phone/ui/DarkIconManager.smali

### Referensi TintedIconManager

File yang ditemukan:
- smali/com/android/systemui/dagger/DaggerReferenceGlobalRootComponent$KeyguardStatusBarViewComponentImpl.smali
- smali/com/android/systemui/dagger/DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider.smali
- smali/com/android/systemui/dagger/DaggerReferenceGlobalRootComponent$ReferenceSysUIDisplaySubcomponentImpl$SwitchingProvider.smali
- smali_classes2/com/android/systemui/shade/ShadeHeaderController.smali
- smali_classes2/com/android/systemui/shade/ShadeHeaderController$configurationControllerListener$1.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootFactory$$ExternalSyntheticLambda0.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootFactory.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootKt$$ExternalSyntheticLambda5.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootKt.smali
- smali_classes2/com/android/systemui/statusbar/phone/KeyguardStatusBarViewController$$ExternalSyntheticLambda4.smali
- smali_classes2/com/android/systemui/statusbar/phone/KeyguardStatusBarViewController$1.smali
- smali_classes2/com/android/systemui/statusbar/phone/KeyguardStatusBarView.smali
- smali_classes2/com/android/systemui/statusbar/phone/KeyguardStatusBarViewController.smali
- smali_classes2/com/android/systemui/statusbar/phone/ui/TintedIconManager$Factory.smali
- smali_classes2/com/android/systemui/statusbar/phone/ui/TintedIconManager.smali

### Kesimpulan sementara

- DarkIconManager memiliki referensi dari jalur Dagger, HomeStatusBarIconBlockListBinder, dan StatusBarRoot.
- TintedIconManager memiliki referensi dari Dagger, ShadeHeaderController, KeyguardStatusBarViewController, dan StatusBarRoot.
- Referensi kelas belum otomatis membuktikan pembuatan instance atau pemakaian pada status bar utama.
- Belum ditentukan manager mana yang menjadi jalur utama status bar.

### Pemeriksaan GitHub Actions

Job ID: 153438146582
Workflow run ID: 49802530844

Terverifikasi:
- Set up job: success
- Checkout repository: success
- Set up JDK 17: success
- Setup Gradle: success
- Build Debug APK: success
- Upload APK Artifact: success
- BUILD SUCCESSFUL
- Artifact faraidh-apk berhasil diunggah.

Peringatan:
- Penyimpanan Gradle cache gagal karena layanan GitHub sementara tidak tersedia.
- Peringatan deprecation Node.js dan Gradle.
Peringatan tersebut tidak menggagalkan build.

Batasan:
Build tersebut adalah aplikasi Faraidh, bukan build atau pengujian SystemUI.

### Langkah berikutnya

Audit pola instansiasi dan factory DarkIconManager serta TintedIconManager.
Prioritaskan Dagger SwitchingProvider dan StatusBarRootFactory.
Jangan mengubah XML atau Smali sebelum jalur pemakaian status bar utama terverifikasi.

## Audit StatusBarRootFactory dan StatusBarRootKt — 16 Desember 2026

### Temuan terverifikasi
- StatusBarRootFactory memiliki dependency darkIconManagerFactory bertipe SwitchingProvider$41 dan tintedIconManagerFactory bertipe TintedIconManager$Factory.
- StatusBarRootFactory$$ExternalSyntheticLambda0 meneruskan kedua dependency tersebut ke StatusBarRootKt.StatusBarRoot().
- StatusBarRootKt memiliki parameter DarkIconManager provider dan TintedIconManager.Factory.
- StatusBarRootKt$$ExternalSyntheticLambda5 menyimpan kedua dependency tersebut dan meneruskannya kembali ke StatusBarRootKt.StatusBarRoot().
- Jalur Compose StatusBarRoot dengan demikian terhubung ke kedua factory pengelola ikon.
- Belum terbukti dari audit ini kapan instance masing-masing factory dibuat, bagaimana dipasang, dan apakah keduanya dipakai pada status bar utama.

### Keputusan
- Belum mengubah Smali atau XML.
- Jangan mengganti atau menghapus jalur DarkIconManager maupun TintedIconManager sebelum alur pemanggilan dan lifecycle-nya terbukti.
- Audit berikutnya harus menelusuri pemakaian kedua factory di dalam body StatusBarRootKt dan implementasi factory/provider.

### Status proyek
- Audit integrasi ikon status bar masih berlangsung.
- BatteryBar dan pipeline Wi-Fi/mobile harus tetap dipertahankan.

## Audit Dagger DarkIconManager dan TintedIconManager Factory — 16 Desember 2026

### Temuan terverifikasi

1. SwitchingProvider$41 memiliki method:
   create(LinearLayout, StatusBarLocation, DarkIconDispatcher): DarkIconManager.

2. Method create() membuat instance DarkIconManager dan mengambil dependency:
   - WifiUiAdapter
   - MobileUiAdapter
   - MobileUiAdapterKairos melalui Dagger Lazy
   - MobileContextProvider
   - KairosNetwork
   - Application CoroutineScope

3. Constructor IconManager dipanggil dengan ViewGroup, StatusBarLocation, dan dependency Wi-Fi/mobile tersebut.

4. DarkIconManager menerima DarkIconDispatcher dan dimensi horizontal margin dari resource 0x7f070c11.

5. TintedIconManager$Factory menyimpan dependency WifiUiAdapter, MobileUiAdapter, MobileContextProvider, MobileUiAdapterKairos, KairosNetwork, dan AppScope.

6. StatusBarRootKt menerima DarkIconManager provider dan TintedIconManager.Factory sebagai parameter. Lambda5 menyimpan dan meneruskan kedua dependency tersebut.

7. Output audit belum membuktikan pemanggilan method pembuat instance TintedIconManager maupun titik pemasangan kedua instance ke status bar.

### Kesimpulan sementara
- DarkIconManager adalah jalur konkret pembuatan pengelola ikon dengan adapter Wi-Fi/mobile.
- TintedIconManager.Factory memiliki dependency serupa.
- Jangan mengubah kedua jalur sebelum lifecycle dan lokasi pemasangannya ditemukan.
- Audit berikutnya perlu menelusuri seluruh body StatusBarRootKt dan method factory TintedIconManager.

### Status modifikasi
- Tidak ada perubahan Smali/XML.
- Audit saja.
- Pertahankan pipeline Wi-Fi/mobile dan fitur Infinity X.

## Audit TintedIconManager Factory dan Instance — 16 Desember 2026

### File yang diperiksa
- smali_classes2/com/android/systemui/statusbar/phone/ui/TintedIconManager$Factory.smali
- smali_classes2/com/android/systemui/statusbar/phone/ui/TintedIconManager.smali
- smali_classes2/com/android/systemui/shade/ShadeHeaderController.smali
- smali_classes2/com/android/systemui/statusbar/phone/KeyguardStatusBarViewController.smali
- DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider.smali
- StatusBarRootFactory.smali

### Temuan terverifikasi
1. TintedIconManager$Factory hanya memiliki constructor dan menyimpan enam dependency:
   WifiUiAdapter, MobileUiAdapter, MobileContextProvider, MobileUiAdapterKairos, KairosNetwork, dan Application CoroutineScope.
2. Tidak ditemukan method create() pada Factory.
3. ShadeHeaderController membuat TintedIconManager secara langsung dengan StatusBarLocation.QS, mengambil dependency dari Factory, menggunakan iconContainer, menyimpan instance ke iconManager, lalu memanggil setTint().
4. KeyguardStatusBarViewController membuat TintedIconManager dengan StatusBarLocation.KEYGUARD, mengambil dependency dari Factory, dan menyimpan instance ke mTintedIconManager.
5. TintedIconManager.onIconAdded() menggunakan IconManager.addHolder(), kemudian menerapkan setStaticDrawableColor() dan setDecorColor().
6. TintedIconManager.setTint() memperbarui warna semua child yang mendukung StatusIconDisplayable serta DemoStatusIcons.
7. Konstruktor Factory dibuat melalui Dagger ReferenceSysUIComponentImpl SwitchingProvider.

### Kesimpulan
- Jalur penggunaan TintedIconManager untuk QS dan Keyguard telah terkonfirmasi.
- Temuan ini belum membuktikan bahwa TintedIconManager digunakan oleh status bar utama.
- Jalur utama masih perlu ditelusuri melalui DarkIconManager dan Home Status Bar.
- Belum ada perubahan XML atau Smali. Audit masih bersifat observasi.

### Langkah berikutnya
Telusuri implementasi DarkIconManager dan pemanggilan addIconGroup pada jalur Home Status Bar untuk mengidentifikasi pengelola ikon status bar utama.

## Audit Home Status Bar Binder — 16 Desember 2026

### Temuan terverifikasi
1. File smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinder.smali berukuran 230 byte dan tidak memiliki deklarasi method.
2. HomeStatusBarIconBlockListBinder.smali memiliki method bind() dengan parameter:
   - StatusIconContainer
   - DarkIconManager
   - Kotlin Flow
   - StatusBarIconController
3. Method bind() membuat coroutine lambda HomeStatusBarIconBlockListBinder$bind$1.
4. Referensi ini merupakan jalur yang menjanjikan untuk menelusuri hubungan DarkIconManager dengan Home Status Bar, tetapi pemasangan manager ke icon group belum terbukti.

### Keputusan
- Jangan menganggap HomeStatusBarViewBinder sebagai implementasi utama karena file tersebut hampir kosong.
- Audit berikutnya diarahkan ke HomeStatusBarIconBlockListBinder$bind$1 dan lambda turunannya.
- Belum ada perubahan XML atau Smali.
- Output audit selanjutnya dibatasi agar tidak membanjiri Termux.


## Audit HomeStatusBarIconBlockListBinder Coroutine — 16 Desember 2026

### File
smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarIconBlockListBinder$bind$1.smali

### Temuan terverifikasi
1. Coroutine lambda menyimpan referensi DarkIconManager pada field $iconManager.
2. invokeSuspend() memanggil StatusBarIconControllerImpl.addIconGroup(iconManager) pada baris 115.
3. Lambda lanjutan HomeStatusBarIconBlockListBinder$bind$1$1 dibuat untuk memproses Flow block list.
4. repeatOnLifecycle() digunakan untuk menjalankan proses sesuai lifecycle.
5. Pada jalur cleanup, DarkIconManager.destroy() dipanggil dan instance dikeluarkan dari daftar terkait.
6. Dengan demikian, keterlibatan DarkIconManager dalam jalur Home Status Bar telah terbukti melalui pemanggilan addIconGroup().

### Kesimpulan
DarkIconManager merupakan pengelola ikon pada jalur Home Status Bar yang terhubung ke StatusBarIconControllerImpl. Lifecycle dan cleanup dikelola oleh coroutine binder.

### Langkah berikutnya
Audit HomeStatusBarIconBlockListBinder$bind$1$1.smali untuk mengetahui bagaimana perubahan block list diterapkan kepada DarkIconManager.

Belum ada perubahan XML atau Smali.

## Audit Home Status Bar Block List Flow Collector — 16 Desember 2026

### File
HomeStatusBarIconBlockListBinder$bind$1$1.smali

### Temuan terverifikasi
1. Lambda menyimpan referensi DarkIconManager.
2. invokeSuspend() membuat collector HomeStatusBarIconBlockListBinder$bind$1$1$1.
3. Flow.collect() dipanggil pada baris 113 untuk mengumpulkan perubahan block list.
4. Tidak ditemukan pemanggilan langsung setBlockList() pada lambda ini.

### Kesimpulan
Pemrosesan perubahan block list dilanjutkan melalui collector turunan. Implementasi penerapan perubahan belum teridentifikasi.

### Langkah berikutnya
Audit HomeStatusBarIconBlockListBinder$bind$1$1$1.smali.

Belum ada perubahan XML atau Smali.

## Audit Home Status Bar Block List Collector — 16 Desember 2026

### File
HomeStatusBarIconBlockListBinder$bind$1$1$1.smali

### Temuan terverifikasi
1. Collector hanya memiliki method emit(Object, Continuation).
2. Collector menyimpan referensi DarkIconManager.
3. Method emit() mengambil daftar dari Flow.
4. Method emit() memanggil IconManager.setBlockList(List).
5. Alur block list Home Status Bar kini terkonfirmasi dari Flow.collect() sampai setBlockList().

### Kesimpulan
HomeStatusBarIconBlockListBinder menghubungkan perubahan daftar ikon yang diblokir dengan DarkIconManager melalui Flow collector. Lifecycle manager ditangani oleh coroutine binder sebelumnya.

### Langkah berikutnya
Audit implementasi IconManager.setBlockList() untuk memahami dampaknya terhadap ikon yang ditampilkan dan diblokir.

Belum ada perubahan XML atau Smali.

## Audit BigPictureIconManager — 16 Desember 2026

### Konteks pemeriksaan
Audit dilanjutkan pada hasil decompile SystemUI:
`~/yuli-bar/SystemUI_decompiled`

File coroutine:
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$loadImage$1.smali`

Class induk:
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

### Temuan terverifikasi dari output Termux
1. File coroutine memiliki constructor `<init>(BigPictureIconManager, ContinuationImpl)` pada baris 19–27.
2. Method `invokeSuspend(Object)` berada pada baris 31–53.
3. Isi `invokeSuspend()`:
   - Menyimpan parameter ke field `result`.
   - Mengambil field `label`, memasang bit `0x80000000`, lalu menyimpannya kembali.
   - Mengambil instance `this$0` sebagai `BigPictureIconManager`.
   - Mengatur argumen `Icon` menjadi `null`.
   - Memanggil `BigPictureIconManager.access$loadImage(BigPictureIconManager, Icon, ContinuationImpl)`.
   - Mengembalikan hasil pemanggilan.
4. `invokeSuspend()` merupakan bridge/resume coroutine, bukan implementasi utama pemuatan gambar.
5. Pada class induk, method `access$loadImage()` ditemukan mulai baris 82 dengan signature:
   `access$loadImage(BigPictureIconManager, Icon, ContinuationImpl): Object`.
6. Output awal menunjukkan `.locals 6` dan pemeriksaan `instance-of` terhadap `BigPictureIconManager$loadImage$1`.

### Kesimpulan sementara
Implementasi utama yang harus diperiksa selanjutnya adalah body lengkap `access$loadImage()` pada class induk. Bukti yang tersedia belum cukup untuk menyimpulkan perilaku pemuatan gambar, ketergantungan, dampak terhadap notifikasi, atau relevansinya terhadap fitur iPhone Duo.

### Status audit
- [x] Indeks method pada class coroutine diperiksa.
- [x] Body `invokeSuspend()` diperiksa.
- [x] Signature dan awal body `access$loadImage()` ditemukan.
- [ ] Body lengkap `access$loadImage()` diperiksa.
- [ ] Pemanggilan method dan field di dalamnya ditelusuri.
- [ ] Relevansi terhadap target porting ditentukan berdasarkan bukti.

Tidak ada Smali atau XML yang diubah. Belum ada hook yang ditulis atau diuji. Tidak ada klaim perubahan visual atau runtime.

### Langkah berikutnya
Baca body method `access$loadImage()` mulai baris 82 sampai `.end method` pada file:
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

Tetap satu perintah Termux per giliran. Analisis output sebelum menentukan langkah berikutnya.

---

## Audit Lengkap access$loadImage() — 17 Desember 2026

### File yang diperiksa
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

### Method
`access$loadImage(Lcom/android/systemui/statusbar/notification/row/BigPictureIconManager;Landroid/graphics/drawable/Icon;Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;`

### Temuan terverifikasi
1. Method menggunakan continuation `BigPictureIconManager$loadImage$1` untuk mengelola status coroutine.
2. Method memeriksa dan memulihkan label continuation, serta menangani pemanggilan resume yang tidak valid.
3. Tahap background:
   - Mengambil field `bgDispatcher`.
   - Membuat `BigPictureIconManager$loadImage$drawableAndState$1`.
   - Memanggil `BuildersKt.withContext()` menggunakan background dispatcher.
   - Hasil tahap ini di-cast menjadi `kotlin.Pair`.
4. Tahap main:
   - Mengambil field `mainDispatcher`.
   - Membuat `BigPictureIconManager$loadImage$2`.
   - Memanggil `BuildersKt.withContext()` menggunakan main dispatcher.
5. Jika coroutine mengalami suspension, method mengembalikan `COROUTINE_SUSPENDED`.
6. Jika selesai, method mengembalikan `kotlin.Unit`.

### Kesimpulan
`access$loadImage()` mengatur perpindahan proses dari background dispatcher ke main dispatcher. Pekerjaan sebenarnya belum diketahui karena isi kedua kelas lambda belum diaudit.

### Batas temuan
- Belum diketahui detail implementasi `loadImage$drawableAndState$1`.
- Belum diketahui detail implementasi `loadImage$2`.
- Belum ada perubahan Smali atau XML.
- Belum ada hook atau modifikasi runtime.
- Belum ada klaim hasil visual maupun pengujian perangkat.

### Target audit berikutnya
Periksa isi lengkap kelas:
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$loadImage$drawableAndState$1.smali`


---

## Audit Lambda Background drawableAndState$1 — 17 Desember 2026

### File
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$loadImage$drawableAndState$1.smali`

### Temuan terverifikasi
1. Kelas merupakan `kotlin.coroutines.jvm.internal.SuspendLambda` dan mengimplementasikan `kotlin.jvm.functions.Function2`.
2. Field:
   - `$icon`: `android.graphics.drawable.Icon`
   - `this$0`: `BigPictureIconManager`
   - `label`: status coroutine.
3. Constructor menyimpan instance manager dan icon.
4. `create()` membuat instance lambda baru dengan referensi manager dan icon yang sama serta continuation baru.
5. `invoke()` memanggil `create()`, kemudian menjalankan `invokeSuspend()`.
6. `invokeSuspend()` memeriksa label coroutine.
7. Pada label awal, `invokeSuspend()` memanggil:
   `BigPictureIconManager.loadImageSync(Icon): kotlin.Pair`
8. Hasil `loadImageSync()` langsung dikembalikan sebagai hasil lambda background.

### Kesimpulan
Tahap background dalam `access$loadImage()` menjalankan pemuatan gambar secara sinkron melalui `loadImageSync()`, lalu menghasilkan `kotlin.Pair` untuk diteruskan ke tahap main dispatcher.

### Belum diketahui
- Isi implementasi `loadImageSync()`.
- Makna dan struktur dua nilai di dalam `kotlin.Pair`.
- Implementasi lambda main dispatcher `BigPictureIconManager$loadImage$2`.

### Status modifikasi
Belum ada perubahan Smali/XML, hook, maupun pengujian runtime.

### Target audit berikutnya
Periksa method `loadImageSync()` pada:
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

---

## Audit Parsial loadImageSync() — 17 Desember 2026

### File dan lokasi
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

Method dimulai pada baris 397:
`loadImageSync(Landroid/graphics/drawable/Icon;)Lkotlin/Pair;`

### Temuan terverifikasi dari bagian yang terbaca
1. Mengambil field `imageLoader`, `context`, `maxWidth`, dan `maxHeight`.
2. `imageLoader` di-cast ke `ImageLoaderImpl`.
3. Menggunakan trace section `ImageLoader#loadDrawable` dengan trace tag `0x1000`.
4. Memeriksa tipe icon melalui `Icon.getType()` dan melakukan pemrosesan berdasarkan tipe.
5. Jalur default memanggil `Icon.loadDrawable(context)`.
6. Jalur adaptive bitmap membuat `AdaptiveIconDrawable` dengan `BitmapDrawable` dari bitmap icon.
7. Jalur URI membuat `ImageDecoder.Source` melalui `ContentResolver` dan `Icon.getUri()`, lalu memanggil `ImageLoaderImpl.loadDrawableSync(source, maxWidth, maxHeight)`.
8. Jalur data bytes menggunakan `getDataBytes()`, `getDataOffset()`, dan `getDataLength()` untuk membuat `ImageDecoder.Source`, lalu memanggil `loadDrawableSync()`.
9. Jalur resource menggunakan `ImageLoaderImpl$Companion.access$resolveResourcesForIcon(context, icon)`, kemudian membuat source dari resource ID dan memanggil `loadDrawableSync()`.
10. Pada jalur default, jika `loadDrawable()` menghasilkan null, dibuat pesan peringatan `Failed to load drawable for ...` dan dicatat melalui `Log.w("ImageLoader", ...)`.
11. Method memiliki blok penanganan exception `catchall`.

### Batas audit
Output yang diterima berhenti pada label `:cond_5`, masih di tengah method. Bagian akhir method belum terbaca.
Belum diketahui bagaimana drawable dan state dibentuk menjadi `kotlin.Pair`, serta bagaimana exception dan trace ditutup.

### Status
Audit `loadImageSync()` masih parsial. Belum ada perubahan Smali/XML atau pengujian runtime.

### Target berikutnya
Baca kelanjutan method `loadImageSync()` mulai sekitar baris 520 sampai `.end method`.

### Tambahan audit lanjutan loadImageSync() — 17 Desember 2026

Output lanjutan mengonfirmasi:
1. Jalur resource (`pswitch_3`) menggunakan `resolveResourcesForIcon(context, icon)`.
2. Jika Resources tersedia, resource ID digunakan untuk membuat `ImageDecoder.Source`.
3. Source diproses melalui `ImageLoaderImpl.loadDrawableSync(source, maxWidth, maxHeight)`.
4. Jika hasil decoding null atau Resources tidak tersedia, method mencoba fallback `Icon.loadDrawable(context)`.
5. Jika fallback juga null, method mulai membentuk pesan `Failed to load drawable for ...` untuk log `ImageLoader`.

### Batas audit terbaru
Output masih berhenti di tengah blok pembentukan pesan peringatan. Belum terlihat bagian akhir method, pembentukan `kotlin.Pair`, penutupan trace, dan penyelesaian exception.

### Tambahan audit loadImageSync() — Tint, Trace, dan Placeholder — 17 Desember 2026

Berdasarkan output lanjutan baris 540–680:

1. Jalur resource melakukan fallback ke `Icon.loadDrawable(context)` apabila Resources tidak tersedia atau hasil ImageDecoder null.
2. Jalur bitmap (`pswitch_4`) membuat `BitmapDrawable` menggunakan Resources dari Context dan bitmap dari Icon.
3. Setelah drawable diperoleh:
   - Method memeriksa `Icon.hasTint()`.
   - Jika true, memanggil `Drawable.mutate()`.
   - Mengambil tint melalui `Icon.getTintList()` dan menerapkannya dengan `Drawable.setTintList()`.
   - Mengambil blend mode melalui `Icon.getTintBlendMode()` dan menerapkannya dengan `Drawable.setTintBlendMode()`.
4. Jika trace aktif, method menutup trace melalui `Trace.traceEnd(0x1000)`.
5. Jika drawable tidak null, method mengambil `displayedState` dari BigPictureIconManager.
6. Method memeriksa apakah displayedState merupakan `DrawableState.PlaceHolder`.
7. Jika benar, method mengambil `drawableSize`, width, dan height placeholder.
8. Method mulai membuat Size baru dari `Drawable.getIntrinsicWidth()` dan `getIntrinsicHeight()` untuk dibandingkan dengan ukuran placeholder.

### Batas audit
Output berakhir ketika proses perbandingan ukuran intrinsik drawable masih berlangsung. Belum diketahui hasil perhitungan ukuran, pembentukan Pair, jalur drawable null, dan penanganan exception sampai akhir method.

### Target audit berikutnya
Lanjutkan pembacaan `loadImageSync()` dari sekitar baris 650 sampai `.end method`.

---

## Audit Lengkap loadImageSync() — 17 Desember 2026

### File
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

### Method
`loadImageSync(Landroid/graphics/drawable/Icon;)Lkotlin/Pair;`

### Temuan akhir terverifikasi

#### 1. Validasi placeholder
- Mengambil `displayedState`.
- Memeriksa apakah state merupakan `DrawableState.PlaceHolder`.
- Mengambil `drawableSize` placeholder.
- Membandingkan width dan height placeholder dengan `Drawable.getIntrinsicWidth()` dan `getIntrinsicHeight()`.
- Jika berbeda, mencatat error dengan tag `BigPicImageLoader` dan pesan `Mismatch in dimensions, when replacing PlaceHolder ... with Drawable ...`.
- Ketidakcocokan dimensi tidak langsung membatalkan hasil pemuatan.

#### 2. Pembentukan hasil sukses
Jika drawable tidak null:
- Membuat `DrawableState.FullImage`.
- Menyimpan icon ke field `FullImage.icon`.
- Menyimpan ukuran intrinsik drawable ke `FullImage.drawableSize`.
- Membuat `kotlin.Pair` dengan:
  - elemen pertama: drawable hasil pemuatan;
  - elemen kedua: `DrawableState.FullImage`.
- Mengembalikan Pair tersebut.

#### 3. Hasil gagal
Jika drawable null, method mengembalikan null (`v6`).

#### 4. Penanganan exception dan trace
- Exception ditangkap melalui `catchall_0`.
- Jika trace aktif, `Trace.traceEnd()` dipanggil sebelum exception dilempar kembali.
- Pada jalur normal, trace juga ditutup sebelum hasil dikembalikan.

#### 5. Pemetaan packed-switch
Berdasarkan urutan entri packed-switch mulai dari nilai 1:
- 1 -> `pswitch_4` (BitmapDrawable)
- 2 -> `pswitch_3` (Resource)
- 3 -> `pswitch_2` (Data bytes)
- 4 -> `pswitch_1` (URI)
- 5 -> `pswitch_0` (Adaptive bitmap)
- 6 -> `pswitch_1` (URI)

### Kesimpulan audit
`loadImageSync()` memuat Icon menjadi Drawable, menangani fallback, menerapkan tint jika tersedia, memeriksa dimensi terhadap placeholder, lalu membentuk Pair berisi Drawable dan DrawableState.FullImage.

Jika pemuatan gagal dan drawable null, hasilnya null. Exception diteruskan kembali setelah trace ditutup bila diperlukan.

### Rantai pemanggilan yang telah diverifikasi
`access$loadImage()`
-> `loadImage$drawableAndState$1`
-> `loadImageSync()`
-> `Pair<Drawable, DrawableState.FullImage>`

Hasil Pair kemudian diteruskan oleh `access$loadImage()` ke tahap main dispatcher melalui `BigPictureIconManager$loadImage$2`. Implementasi tahap main belum diaudit.

### Status
- Audit lengkap `loadImageSync()` selesai.
- Belum ada perubahan Smali/XML.
- Belum ada hook atau pengujian runtime.
- Implementasi lambda main dispatcher masih belum diketahui.

### Target audit berikutnya
Periksa:
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$loadImage$2.smali`

---

## Audit BigPictureIconManager$loadImage$2 — 17 Desember 2026

### File
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$loadImage$2.smali`

### Struktur class
- Extends `kotlin.coroutines.jvm.internal.SuspendLambda`.
- Implements `kotlin.jvm.functions.Function2`.
- Memiliki field:
  - `$drawableAndState`: `kotlin.Pair`
  - `this$0`: `BigPictureIconManager`
  - `label`: status coroutine.

### Temuan method

#### 1. Constructor
Menyimpan instance `BigPictureIconManager` dan Pair hasil pemuatan gambar ke field lambda. Constructor meneruskan nilai arity `2` ke `SuspendLambda`.

#### 2. create()
Membuat instance lambda baru dengan membawa kembali `this$0` dan `$drawableAndState`, serta continuation baru.

#### 3. invoke()
- Melakukan cast parameter pertama menjadi `CoroutineScope`.
- Melakukan cast parameter kedua menjadi `Continuation`.
- Memanggil `create()`.
- Menjalankan `invokeSuspend()` dengan `Unit.INSTANCE`.

#### 4. invokeSuspend()
- Mengambil status coroutine.
- Jika label `0`, menjalankan `ResultKt.throwOnFailure()`.
- Mengambil `this$0` dan `$drawableAndState`.
- Memanggil:
  `BigPictureIconManager.access$applyDrawableAndState(BigPictureIconManager, Pair)`
- Mengembalikan `Unit.INSTANCE`.
- Jika label bukan `0`, melempar pesan kesalahan coroutine melalui helper `Buffer$$ExternalSyntheticBUOutline0.m$1`.

### Kesimpulan audit
Lambda ini merupakan tahap main dispatcher yang meneruskan hasil `Pair<Drawable, DrawableState.FullImage>` dari proses background kepada method `access$applyDrawableAndState()`.

### Rantai pemanggilan terverifikasi
`access$loadImage()`
-> `withContext(bgDispatcher)`
-> `loadImage$drawableAndState$1`
-> `loadImageSync()`
-> menghasilkan Pair
-> `withContext(mainDispatcher)`
-> `BigPictureIconManager$loadImage$2`
-> `access$applyDrawableAndState()`

Isi implementasi `access$applyDrawableAndState()` belum diaudit.

### Status
- Audit `loadImageSync()` selesai.
- Audit lambda background selesai.
- Audit lambda main dispatcher selesai.
- Belum ada perubahan Smali/XML.
- Belum ada hook, build, atau pengujian runtime.

### Target audit berikutnya
Periksa implementasi:
`access$applyDrawableAndState(BigPictureIconManager, Pair)`
pada:
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

---

## Audit access$applyDrawableAndState() — 17 Desember 2026

### File
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

### Method
`access$applyDrawableAndState(BigPictureIconManager, Pair): void`

### Temuan terverifikasi

#### 1. Validasi main thread
- Method memanggil `Assert.isMainThread()` pada awal eksekusi.
- Penerapan drawable dan pembaruan state dilakukan pada main thread.

#### 2. Penerapan drawable ke consumer
- Mengambil field `drawableConsumer`.
- Jika consumer tidak null:
  - Jika Pair tidak null, mengambil elemen pertama Pair.
  - Melakukan cast menjadi `Drawable`.
  - Memanggil `NotificationDrawableConsumer.setImageDrawable(Drawable)`.
- Jika Pair null, nilai drawable yang diteruskan adalah null.
- Jika consumer null, pemanggilan setImageDrawable dilewati.

#### 3. Pembaruan displayedState
- Jika Pair tidak null, mengambil elemen kedua.
- Melakukan cast menjadi `BigPictureIconManager.DrawableState`.
- Jika Pair null atau elemen kedua null, menggunakan `DrawableState.Empty.INSTANCE`.
- Menyimpan state tersebut ke field `displayedState`.

#### 4. Perilaku ketika consumer tidak tersedia
Pembaruan `displayedState` tetap berlangsung meskipun `drawableConsumer` null. Dengan demikian, penerapan gambar ke consumer dan pembaruan state merupakan dua jalur yang terpisah.

### Kesimpulan audit
Method ini merupakan titik penerapan akhir hasil pemuatan gambar:
- Memastikan eksekusi pada main thread.
- Meneruskan drawable ke NotificationDrawableConsumer jika tersedia.
- Memperbarui displayedState dengan state dari Pair atau Empty sebagai fallback.

### Rantai pemanggilan terverifikasi
`access$loadImage()`
-> `withContext(bgDispatcher)`
-> `loadImage$drawableAndState$1`
-> `loadImageSync()`
-> menghasilkan Pair
-> `withContext(mainDispatcher)`
-> `BigPictureIconManager$loadImage$2`
-> `access$applyDrawableAndState()`
-> `NotificationDrawableConsumer.setImageDrawable()`
-> pembaruan `displayedState`.

### Status
- Audit loadImageSync() selesai.
- Audit lambda background selesai.
- Audit lambda main dispatcher selesai.
- Audit access$applyDrawableAndState() selesai.
- Belum ada perubahan Smali/XML.
- Belum ada hook, build, atau pengujian runtime.

### Target audit berikutnya
Telusuri pemanggil `access$loadImage()` dan lifecycle pemuatan gambar pada BigPictureIconManager untuk memahami kondisi pemicu dan pengelolaan hasilnya.

---

## Audit Referensi Pemanggil access$loadImage() — 17 Desember 2026

### File yang diperiksa
Direktori:
`smali_classes2/com/android/systemui/statusbar/notification/row/`

### Hasil pencarian
Ditemukan dua referensi pemanggilan `access$loadImage()`:

1. `BigPictureIconManager$loadImage$1.smali`
   - Memanggil `access$loadImage()` dari `invokeSuspend()`.
   - Merupakan bagian continuation/state machine coroutine `loadImage`.

2. `BigPictureIconManager$startLoadingJob$1.smali`
   - Memanggil `access$loadImage()` pada baris sekitar 244.
   - Merupakan lambda dari `startLoadingJob()`.
   - Isi dan kondisi pemanggilannya belum diaudit.

Definisi method berada di:
`BigPictureIconManager.smali`, sekitar baris 82.

### Daftar method BigPictureIconManager
- `access$applyDrawableAndState()`
- `access$loadImage()`
- `createPlaceHolder()`
- `skipLazyLoading()`
- `dump()`
- `loadImageSync()`
- `onViewShown()`
- `updateIcon()`

### Kesimpulan
Rantai pemuatan gambar sudah ditelusuri sampai penerapan drawable. Pencarian referensi menunjukkan `startLoadingJob$1` sebagai target penting untuk memahami jalur pemicu pemuatan gambar.

Belum dapat dipastikan kondisi pemicu, pembatalan job, atau hubungan lifecycle sebelum isi lambda dan method terkait diperiksa.

### Status
- Audit loadImageSync() selesai.
- Audit lambda background selesai.
- Audit lambda main dispatcher selesai.
- Audit access$applyDrawableAndState() selesai.
- Referensi pemanggil access$loadImage() berhasil diidentifikasi.
- Belum ada perubahan Smali/XML.
- Belum ada hook, build, atau pengujian runtime.

### Target audit berikutnya
Periksa isi:
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$startLoadingJob$1.smali`

Fokus pada constructor, field, create(), invoke(), dan invokeSuspend().

---

## Audit BigPictureIconManager$startLoadingJob$1 — 17 Desember 2026

### File yang diperiksa
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$startLoadingJob$1.smali`

### Method
`invokeSuspend(Object): Object`

### Temuan terverifikasi

#### 1. Inisialisasi pencatatan
- Mengambil `BigPictureStatsManager` dari field `statsManager` milik `BigPictureIconManager`.
- Membuat identitas unik menggunakan `UUID.randomUUID()`.
- Mengubah UUID menjadi String.
- Memeriksa apakah ID sudah ada pada `startTimes`.
- Jika belum digunakan, menyimpan waktu mulai menggunakan `System.nanoTime()` ke `startTimes`.
- Jika ID sudah digunakan, mencatat pesan kesalahan melalui `Log.wtf()`.

#### 2. Pemanggilan pemuatan gambar
- Memanggil `BigPictureIconManager.access$loadImage(BigPictureIconManager, Icon, Continuation)`.
- Icon berasal dari field `$icon`.
- Pemanggilan dilakukan dalam blok `try/catchall`.
- Jika coroutine mengalami suspension, method mengembalikan `COROUTINE_SUSPENDED`.

#### 3. Penyelesaian pencatatan
- Setelah `access$loadImage()` selesai, memanggil `BigPictureStatsManager.onEnd(String)`.
- Jika `onEnd()` menghasilkan nilai Integer, nilainya diteruskan ke `trackEvent(Integer, Continuation)`.
- Jika `trackEvent()` mengalami suspension, coroutine mengembalikan `COROUTINE_SUSPENDED`.
- Jika tidak ada event yang perlu dicatat, coroutine mengembalikan `Unit`.

#### 4. Penanganan exception
- Jika pemanggilan `access$loadImage()` gagal, ID dihapus dari `startTimes`.
- Setelah pembersihan, method tetap menjalankan jalur `onEnd()`.
- Jika `onEnd()` menghasilkan kode event, method menjalankan `trackEvent()`.
- Exception asli kemudian dilempar kembali.

#### 5. Struktur coroutine
- `invokeSuspend()` menggunakan state label untuk melanjutkan proses setelah suspension.
- Field `L$0`, `L$1`, `L$2` dan `I$0`, `I$1`, `I$2` digunakan untuk mempertahankan nilai antar-suspension.
- Terdapat jalur normal dan jalur penanganan exception.

### Kesimpulan audit
`BigPictureIconManager$startLoadingJob$1` merupakan coroutine yang membungkus proses `access$loadImage()` dengan pencatatan statistik waktu dan event.

Kelas ini mengelola:
- ID pencatatan unik.
- Waktu mulai pemuatan.
- Penyelesaian pencatatan.
- Pembersihan data pencatatan ketika terjadi exception.
- Pelaporan event melalui `trackEvent()`.

Potongan ini belum membuktikan kondisi pemicu awal pemuatan gambar, siapa yang membuat job, atau bagaimana job dibatalkan.

### Rantai yang telah dikonfirmasi
`startLoadingJob$1.invokeSuspend()`
-> membuat UUID
-> mencatat waktu mulai
-> `access$loadImage()`
-> `BigPictureStatsManager.onEnd()`
-> `trackEvent()` jika tersedia
-> `Unit`

### Status audit
- [x] Struktur class dan field diperiksa.
- [x] `invokeSuspend()` diperiksa sampai akhir.
- [x] Jalur pemuatan gambar dikonfirmasi.
- [x] Pencatatan waktu dan event dikonfirmasi.
- [x] Jalur exception dan pembersihan `startTimes` dikonfirmasi.
- [ ] Pemicu pembuatan job belum diketahui.
- [ ] Lifecycle dan pembatalan job belum diketahui.
- [ ] Hubungan dengan pemanggil `startLoadingJob()` belum ditelusuri.

### Status modifikasi
Tidak ada Smali atau XML yang diubah.
Tidak ada hook yang ditambahkan.
Belum dilakukan build atau pengujian runtime.

### Target audit berikutnya
Telusuri method pada `BigPictureIconManager.smali` yang membuat dan mengelola coroutine `startLoadingJob$1`, termasuk pemanggilnya, kondisi pemicu, dan mekanisme pembatalan job.


---

## Audit pemanggil startLoadingJob dan pengelolaan lastLoadingJob — 17 Desember 2026

### File yang diperiksa
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

### Temuan terverifikasi

1. Terdapat field:
   `lastLoadingJob:Lkotlinx/coroutines/StandaloneCoroutine;`
   yang menyimpan coroutine terakhir.

2. Metode `onViewShown(Z)`:
   - Memeriksa perubahan nilai `viewShown`.
   - Membatalkan `lastLoadingJob` sebelumnya jika tersedia.
   - Mengambil icon dari `displayedState`.
   - Memeriksa `skipLazyLoading(icon)`.
   - Jika state adalah `DrawableState$PlaceHolder` dan tampilan menjadi terlihat, membuat `BigPictureIconManager$startLoadingJob$1`.
   - Menjalankan coroutine melalui `CoroutineTracingKt.launchTraced$default`.
   - Jika state adalah `DrawableState$FullImage` dan tampilan menjadi tidak terlihat, membuat `BigPictureIconManager$startFreeImageJob$1`.
   - Menyimpan hasil coroutine ke `lastLoadingJob`.

3. Metode `updateIcon(NotificationDrawableConsumer, Icon)`:
   - Memperbarui field `drawableConsumer`.
   - Membatalkan `lastLoadingJob` sebelumnya jika tersedia.
   - Memiliki jalur khusus ketika icon bernilai null.
   - Ketika tampilan tidak terlihat, memeriksa `skipLazyLoading(icon)`.
   - Untuk jenis icon tertentu (type 4 dan 6), menggunakan `ImageDecoder.createSource()` dan `decodeHeader()` untuk membaca ukuran gambar.
   - Output audit yang diterima terpotong pada bagian tengah metode. Alur sisanya belum disimpulkan.

### Kesimpulan
- `startLoadingJob$1` terbukti diluncurkan dari `onViewShown(true)` ketika `displayedState` berupa `PlaceHolder`.
- Pengelolaan job berada pada `lastLoadingJob`.
- `onViewShown()` dan `updateIcon()` sama-sama memiliki mekanisme pembatalan job sebelumnya.
- Ada jalur terpisah `startFreeImageJob$1` ketika tampilan menjadi tidak terlihat dan state berupa `FullImage`.
- `updateIcon()` masih perlu diaudit sampai akhir untuk mengetahui seluruh alur pembentukan placeholder dan pemuatan gambar.

### Batas audit
Belum ada perubahan Smali/XML, hook, build, atau pengujian runtime.

### Langkah berikutnya
Lanjutkan audit `updateIcon()` dari bagian setelah output terakhir, termasuk seluruh cabang dan target label sampai `.end method`. Jangan melakukan modifikasi sebelum audit selesai.

---

## Audit lengkap BigPictureIconManager.updateIcon() — 17 Desember 2026

### File
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

Metode: baris 867–1101.

### Temuan terverifikasi

1. Menyimpan parameter NotificationDrawableConsumer ke field `drawableConsumer`.

2. Membatalkan `lastLoadingJob` melalui `JobSupport.cancel(null)` jika tersedia.

3. Jika icon bernilai null, melewati proses pemuatan dan melanjutkan ke pembuatan Runnable dengan hasil drawable/state null.

4. Jika `viewShown == false`:
   - Memeriksa `skipLazyLoading(icon)`.
   - Jika true, langsung menjalankan `loadImageSync(icon)`.
   - Jika false, memeriksa tipe icon.
   - Tipe 4 dan 6 menggunakan ContentResolver, `ImageDecoder.createSource()` dan `decodeHeader()` untuk memperoleh ukuran gambar.
   - Exception saat membaca header ditangani dan dicatat menggunakan `Log.w` dengan tag `ImageLoader`.
   - Ukuran gambar dibandingkan dengan `maxWidth` dan `maxHeight`.
   - Jika melebihi batas, skala dihitung menggunakan nilai minimum rasio batas lebar dan batas tinggi. Dimensi baru dihitung secara proporsional.
   - Memanggil `createPlaceHolder(icon, size)` untuk membentuk placeholder.
   - Jika placeholder tidak tersedia, menjalankan `loadImageSync(icon)`.
   - Jika placeholder tersedia, hasil placeholder dipertahankan tanpa langsung memuat gambar penuh.

5. Jika `viewShown == true`, langsung menjalankan `loadImageSync(icon)`.

6. Pada akhir metode:
   - Membuat `BigPictureIconManager$updateIcon$1`.
   - Menyimpan referensi manager pada `this$0`.
   - Menyimpan Pair drawable/state pada `$drawableAndState`.
   - Mengembalikan objek tersebut sebagai Runnable.

### Kesimpulan
`updateIcon()` merupakan pengatur jalur pemuatan gambar berdasarkan visibilitas tampilan. Ketika tampilan belum terlihat, metode dapat membuat placeholder berdasarkan ukuran gambar dan menunda pemuatan gambar penuh. Ketika tampilan sudah terlihat atau lazy loading dilewati, gambar dimuat secara sinkron.

Metode juga membatalkan job sebelumnya sebelum memproses icon baru.

### Batas audit
Perilaku eksekusi Runnable `BigPictureIconManager$updateIcon$1` belum diperiksa. Belum ada perubahan Smali/XML, hook, build, atau runtime test.

### Langkah berikutnya
Audit `BigPictureIconManager$updateIcon$1.smali` untuk memastikan bagaimana Pair drawable/state diterapkan ketika Runnable dijalankan.

---

## Audit BigPictureIconManager$updateIcon$1 Runnable — 17 Desember 2026

### File
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$updateIcon$1.smali`

### Temuan terverifikasi

1. Class mengimplementasikan `java.lang.Runnable`.
2. Memiliki field:
   - `$drawableAndState`: menyimpan Pair hasil `updateIcon()`.
   - `this$0`: menyimpan instance BigPictureIconManager.
3. Hanya memiliki satu metode, `run()`.
4. Metode `run()`:
   - Mengambil instance manager.
   - Mengambil Pair drawable/state.
   - Memanggil `BigPictureIconManager.access$applyDrawableAndState(manager, pair)`.
   - Mengembalikan void.
5. Tidak terdapat proses decoding gambar, pembuatan placeholder, atau peluncuran coroutine dalam Runnable ini.

### Kesimpulan
Runnable ini merupakan penghubung untuk menerapkan hasil `updateIcon()` melalui `access$applyDrawableAndState()`. Penerapan drawable dan pembaruan displayedState dilakukan oleh metode target tersebut.

### Batas audit
Belum ada perubahan Smali/XML, hook, build, atau runtime test.

### Langkah berikutnya
Telusuri pemanggil `updateIcon()` untuk mengetahui siapa yang menerima dan menjalankan Runnable hasil metode tersebut.

---

## Audit 17 Desember 2026 — access$applyDrawableAndState()

**File yang diperiksa:**
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

**Metode:**
`access$applyDrawableAndState(BigPictureIconManager, Pair)`

### Temuan terverifikasi

1. Metode memanggil `Assert.isMainThread()` sebelum memproses hasil.
2. Mengambil `drawableConsumer` dari `BigPictureIconManager`.
3. Jika consumer tersedia, mengambil `Pair.first` sebagai `Drawable` dan menerapkannya melalui `NotificationDrawableConsumer.setImageDrawable()`.
4. Jika `Pair` null, consumer menerima drawable null.
5. Mengambil `Pair.second` sebagai `BigPictureIconManager.DrawableState`.
6. Jika Pair atau state-nya null, state diganti dengan `DrawableState.Empty.INSTANCE`.
7. Menyimpan state akhir ke field `displayedState`.
8. Pembaruan `displayedState` tetap dilakukan meskipun `drawableConsumer` null, karena penulisan field berada di luar blok pemeriksaan consumer.

### Kesimpulan audit

`access$applyDrawableAndState()` adalah titik penerapan hasil pemuatan gambar pada Main Thread. Metode ini menghubungkan hasil drawable dengan `NotificationDrawableConsumer` sekaligus menjaga state internal `BigPictureIconManager`.

Temuan ini konsisten dengan alur sebelumnya:
- Pemuatan gambar sinkron dilakukan melalui `loadImageSync()`.
- Jalur coroutine menerapkan hasil melalui `loadImage$2`.
- Jalur Runnable menerapkan hasil melalui `BigPictureIconManager$updateIcon$1.run()`.

### Batas kesimpulan

Audit ini belum menentukan seluruh pemanggil `updateIcon()` maupun bagaimana Runnable hasilnya dijalankan oleh pemanggil. Belum ada perubahan Smali, XML, atau resource.

### Status

Audit `access$applyDrawableAndState()` selesai. Tahap berikutnya adalah menelusuri pemanggil `updateIcon()` dan jalur eksekusi Runnable hasilnya.

---

## Audit lanjutan BigPictureIconManager — jalur integrasi NotificationIconManager

Tanggal: 17 Desember 2026

### File yang diperiksa

1. `smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureLayoutInflaterFactory.smali`
2. `smali_classes2/com/android/systemui/statusbar/notification/collection/coordinator/PreparationCoordinator.smali`
3. `smali_classes2/com/android/systemui/statusbar/notification/row/wrapper/NotificationBigPictureTemplateViewWrapper.smali`

### Temuan terverifikasi

#### 1. BigPictureLayoutInflaterFactory.instantiate()

- Memeriksa tipe view bernilai `2`.
- Memastikan nama class adalah `com.android.internal.widget.BigPictureNotificationImageView`.
- Membuat instance `BigPictureNotificationImageView`.
- Mengambil `mBigPictureIconManager` dari `ExpandableNotificationRow`.
- Memasang manager melalui:
  `BigPictureNotificationImageView.setIconManager(NotificationIconManager)`.
- Mengembalikan view yang dibuat.

Temuan ini membuktikan bahwa BigPictureIconManager dipasang ke image view melalui interface `NotificationIconManager`.

#### 2. PreparationCoordinator

- Mengambil `ExpandableNotificationRow` dari NotificationEntry.
- Mengakses `mBigPictureIconManager`.
- Jika manager dan `lastLoadingJob` tersedia, membatalkan job melalui `JobSupport.cancel(null)`.
- Selanjutnya menandai sejumlah content view sebagai freeable dan meminta rebind.

#### 3. NotificationBigPictureTemplateViewWrapper

Method `onContentShown(Z)`:
- Mengambil manager dari row.
- Jika tersedia, memanggil `BigPictureIconManager.onViewShown(Z)`.

Method `onContentUpdated()`:
- Memanggil implementasi superclass.
- Mencari `BigPictureNotificationImageView` berdasarkan ID `0x1020277`.
- Menyimpan image view ke field `mImageView`.
- Mengambil notification extras `android.largeIcon.big`.
- Memeriksa large icon untuk keperluan penanganan icon notifikasi.

### Kesimpulan

Rantai integrasi yang telah dibuktikan:

`ExpandableNotificationRow`
-> `BigPictureLayoutInflaterFactory.instantiate()`
-> `BigPictureNotificationImageView`
-> `setIconManager(NotificationIconManager)`
-> `BigPictureIconManager`

Lifecycle visibilitas:
`NotificationBigPictureTemplateViewWrapper.onContentShown()`
-> `BigPictureIconManager.onViewShown()`

Lifecycle pembatalan:
`PreparationCoordinator`
-> `lastLoadingJob`
-> `JobSupport.cancel(null)`

### Batas kesimpulan

- Pencarian literal `BigPictureIconManager;->updateIcon(` pada direktori Smali yang diperiksa tidak menemukan pemanggilan langsung.
- Hal tersebut belum membuktikan bahwa `updateIcon()` tidak digunakan.
- Pemasangan melalui interface `NotificationIconManager` membuka kemungkinan pemanggilan melalui tipe interface atau jalur lain.
- Belum ditemukan siapa yang menerima dan menjalankan Runnable hasil `updateIcon()`.
- Isi lengkap jalur `onContentUpdated()` belum seluruhnya diperiksa.

### Status modifikasi

Tidak ada perubahan Smali, XML, resource, atau APK.
Belum ada hook, build, maupun pengujian runtime.

### Target audit berikutnya

Telusuri seluruh referensi:
- `NotificationIconManager`
- `updateIcon`

Fokus pada pemanggilan melalui interface dan jalur eksekusi Runnable hasil `BigPictureIconManager.updateIcon()`.


---

## Audit NotificationIconManager dan pencarian pemanggil updateIcon

Tanggal: 17 Desember 2026

### File dan direktori yang diperiksa

Seluruh direktori:
- smali
- smali_classes2
- smali_classes3

### Temuan terverifikasi

1. `smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

   Class ini secara eksplisit mengimplementasikan:
   `Lcom/android/internal/widget/NotificationIconManager;`

2. `smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureLayoutInflaterFactory.smali`

   Method instantiate memasang manager ke:
   `BigPictureNotificationImageView`

   Melalui pemanggilan:
   `setIconManager(Lcom/android/internal/widget/NotificationIconManager;)V`

3. Pencarian seluruh referensi descriptor `NotificationIconManager;` hanya menemukan:
   - Pemasangan interface melalui BigPictureLayoutInflaterFactory.
   - Deklarasi implementasi interface oleh BigPictureIconManager.

4. Pencarian seluruh pemanggilan `updateIcon()` tidak menemukan pemanggil untuk:
   `BigPictureIconManager.updateIcon(NotificationDrawableConsumer, Icon): Runnable`

   Yang ditemukan hanya deklarasi method tersebut. Hasil lain merupakan method updateIcon/updateIcons milik class berbeda.

### Kesimpulan

- BigPictureIconManager merupakan implementasi interface NotificationIconManager.
- BigPictureNotificationImageView menerima manager melalui setIconManager().
- Belum ditemukan pemanggilan updateIcon() di direktori Smali SystemUI.
- Ada dugaan kuat pemanggilan dilakukan dari implementasi BigPictureNotificationImageView di framework Android.
- Dugaan tersebut belum terverifikasi dan harus diperiksa pada audit berikutnya.

### Target audit berikutnya

Telusuri lokasi dan implementasi framework:
- `com.android.internal.widget.BigPictureNotificationImageView`
- `com.android.internal.widget.NotificationIconManager`

Cari implementasi setIconManager() dan pemanggilan interface updateIcon() untuk membuktikan siapa yang memanggil BigPictureIconManager.updateIcon().

### Status modifikasi

Tidak ada perubahan Smali, XML, resource, atau APK.
Belum ada hook, build, maupun pengujian runtime.


---

## Audit lokasi framework Android

Tanggal: 17 Desember 2026

### Temuan terverifikasi

Pemeriksaan direktori framework menghasilkan:

- `/system/framework/framework.jar` ditemukan.
- `/system/framework/framework-graphics.jar` ditemukan.
- `/system/framework/framework-location.jar` ditemukan.
- `/system/framework/framework-ondeviceintelligence-platform.jar` ditemukan.
- `/system_ext/framework/com.qti.dpmframework.jar` ditemukan.
- Tidak ditemukan framework JAR yang cocok pada `/product/framework`.

Tool yang tersedia:
- `jadx`: tersedia di Termux.
- `baksmali`: tidak ditemukan melalui PATH.
- `dexdump`: tidak ditemukan melalui PATH.

### Kesimpulan sementara

`/system/framework/framework.jar` menjadi kandidat pertama untuk pemeriksaan implementasi:
- `com.android.internal.widget.BigPictureNotificationImageView`
- `com.android.internal.widget.NotificationIconManager`

Keberadaan class di dalam JAR belum diverifikasi.

### Status modifikasi

Tidak ada perubahan Smali, XML, resource, atau APK.
Belum ada proses decompile, hook, build, maupun pengujian runtime.

### Target berikutnya

Periksa apakah kedua class framework tersebut terdapat di framework.jar dan tentukan lokasi implementasinya.


---

## Audit struktur DEX dan kemampuan JADX

Tanggal: 17 Desember 2026

### Temuan terverifikasi

File:
`/system/framework/framework.jar`

Memiliki lima DEX:
- classes.dex
- classes2.dex
- classes3.dex
- classes4.dex
- classes5.dex

Tool:
- JADX 1.5.7 tersedia.
- Opsi `--single-class` tersedia untuk decompile satu class.
- Opsi `--single-class-output` tersedia untuk menentukan lokasi output.

### Keputusan teknis

Gunakan kemampuan single-class JADX untuk memeriksa class framework yang relevan tanpa melakukan decompile seluruh framework.

Target:
- `com.android.internal.widget.BigPictureNotificationImageView`
- `com.android.internal.widget.NotificationIconManager`

### Status modifikasi

Belum ada proses decompile.
Tidak ada perubahan Smali, XML, resource, atau APK.
Belum ada hook, build, maupun pengujian runtime.

### Langkah berikutnya

Jalankan pemeriksaan single-class JADX terhadap framework.jar untuk menemukan implementasi kedua class target.


---

## Decompile BigPictureNotificationImageView

Tanggal: 17 Desember 2026

### Temuan terverifikasi

JADX 1.5.7 dijalankan terhadap:
`/system/framework/framework.jar`

Target:
`com.android.internal.widget.BigPictureNotificationImageView`

Hasil disimpan di:
`~/yuli-bar/framework-audit/BigPictureNotificationImageView.java`

Ukuran file:
4.7 KB.

JADX melaporkan:
`finished with errors, count: 1`

### Kesimpulan dan batasan

- File hasil decompile berhasil dibuat.
- Terdapat satu error selama proses decompile.
- Isi file belum diperiksa.
- Belum dapat dipastikan apakah implementasi setIconManager() dan pemanggilan updateIcon() berhasil direkonstruksi dengan lengkap.

### Status modifikasi

Tidak ada perubahan pada SystemUI asli.
Tidak ada perubahan Smali, XML, atau resource.
Belum ada hook, build, maupun pengujian runtime.

### Langkah berikutnya

Baca seluruh hasil decompile BigPictureNotificationImageView.java untuk memeriksa implementasi setIconManager() dan pemanggilan updateIcon().


---

## Terobosan audit: pemanggil updateIcon ditemukan di framework

Tanggal: 17 Desember 2026

### File yang diperiksa

`~/yuli-bar/framework-audit/BigPictureNotificationImageView.java`

Class:
`com.android.internal.widget.BigPictureNotificationImageView`

Sumber:
`/system/framework/framework.jar`, classes5.dex.

### Temuan terverifikasi

#### 1. Implementasi setIconManager()

```java
public void setIconManager(NotificationIconManager notificationIconManager) {
    this.mIconManager = notificationIconManager;
}
public void setImageIcon(Icon icon) {
    if (this.mIconManager != null) {
        this.mIconManager.updateIcon(this, icon).run();
    } else {
        lambda$setImageURIAsync$0(loadImage(icon));
    }
}
public Runnable setImageIconAsync(Icon icon) {
    if (this.mIconManager != null) {
        return this.mIconManager.updateIcon(this, icon);
    }
cd ~/faraidh-systemui-checkpoints

cat >> docs/iphone-duo-systemui/CHECKPOINT.md <<'EOF'

---

## Terobosan audit: pemanggil updateIcon ditemukan di framework

Tanggal: 17 Desember 2026

### File yang diperiksa
`~/yuli-bar/framework-audit/BigPictureNotificationImageView.java`

Sumber:
`/system/framework/framework.jar`, classes5.dex.

### Temuan terverifikasi

1. `setIconManager()` menyimpan NotificationIconManager ke field `mIconManager`.

2. Method `setImageIcon(Icon)` memanggil:
   `mIconManager.updateIcon(this, icon).run()`

3. Method `setImageIconAsync(Icon)` mengembalikan:
   `mIconManager.updateIcon(this, icon)`

4. Parameter pertama adalah ImageView yang mengimplementasikan NotificationDrawableConsumer.

### Rantai integrasi

BigPictureLayoutInflaterFactory
-> BigPictureNotificationImageView.setIconManager()
-> mIconManager
-> setImageIcon()/setImageIconAsync()
-> NotificationIconManager.updateIcon()
-> BigPictureIconManager.updateIcon()

### Kesimpulan

Pemanggil updateIcon berada di framework Android, bukan di direktori Smali SystemUI. Integrasi dilakukan melalui interface NotificationIconManager.

### Batas audit

- Hasil decompile Java menunjukkan kedua jalur pemanggilan updateIcon.
- JADX melaporkan satu error, tetapi bagian method terkait terlihat utuh.
- Definisi NotificationIconManager dan NotificationDrawableConsumer belum diperiksa.

### Status modifikasi

Tidak ada perubahan pada framework maupun SystemUI.
Belum ada hook, build, atau pengujian runtime.

### Target berikutnya

Audit definisi interface:
- NotificationIconManager
- NotificationDrawableConsumer


---

## Kendala audit interface framework: JADX dihentikan sistem

Tanggal: 17 Desember 2026

### Perintah yang dijalankan

JADX single-class terhadap:
- com.android.internal.widget.NotificationIconManager
- com.android.internal.widget.NotificationDrawableConsumer

Sumber:
`/system/framework/framework.jar`

### Hasil terverifikasi

- Proses JADX pertama dihentikan dengan pesan `Killed`.
- Proses JADX kedua menampilkan `INFO - loading ...`, tetapi belum menghasilkan laporan selesai.
- Perintah listing hasil belum tercapai.
- Belum ada bukti kedua interface berhasil didecompile.

### Analisis kendala

Kemungkinan penyebab adalah tekanan penggunaan RAM ketika JADX memuat framework.jar yang memiliki lima DEX.

Perangkat memiliki RAM fisik 4 GB dan menjalankan Android 17.

Dugaan penghentian oleh mekanisme Low Memory Killer belum dikonfirmasi melalui log sistem.

JADX tidak memerlukan internet untuk membaca framework lokal. Gangguan VPN atau koneksi yang bersamaan kemungkinan merupakan dampak tekanan sumber daya perangkat, tetapi hubungan sebab-akibat belum dibuktikan.

### Keputusan teknis

- Jangan mengulangi decompile framework.jar menggunakan JADX untuk sementara.
- Jangan menjalankan dua proses JADX berturut-turut sebelum metode audit diubah.
- Gunakan pendekatan ekstraksi DEX dan pencarian class secara terarah dengan penggunaan RAM lebih rendah.
- Prioritaskan kestabilan perangkat dan VPN.

### Status modifikasi

Tidak ada perubahan framework maupun SystemUI.
Tidak ada perubahan Smali, XML, atau resource.
Belum ada hook, build, maupun pengujian runtime.

### Target berikutnya

Tentukan metode pemeriksaan definisi interface NotificationIconManager dan NotificationDrawableConsumer tanpa decompile seluruh framework.


## Rencana Audit Framework via GitHub Actions — 17 Desember 2026

### Konteks
- Repository checkpoint utama: https://github.com/yulieafis-beep/faraidh
- Branch: main
- File checkpoint induk: docs/iphone-duo-systemui/CHECKPOINT.md
- Repository privat untuk audit framework: https://github.com/yulieafis-beep/fw-bungul

### Alasan
Proses JADX di Termux mengalami proses terbunuh/stall ketika mendekompilasi interface framework. Untuk menghindari beban RAM perangkat, proses dekompilasi direncanakan dipindahkan ke GitHub Actions.

### Keamanan
- Jangan unggah framework.jar atau DEX ke repository publik faraidh.
- Gunakan repository privat fw-bungul untuk berkas framework.
- Hasil analisis yang relevan dan aman dicatat kembali ke checkpoint publik.

### Rencana langkah berikutnya
1. Ekstrak classes5.dex dari /system/framework/framework.jar.
2. Simpan sementara di ~/yuli-bar/framework-audit/classes5.dex.
3. Unggah classes5.dex ke repository privat fw-bungul.
4. Jalankan JADX melalui GitHub Actions, bukan di Termux.
5. Audit NotificationIconManager dan NotificationDrawableConsumer.
6. Catat hasil terverifikasi ke checkpoint induk.

### Status
Menunggu hasil ekstraksi classes5.dex. Belum ada dekompilasi cloud yang dijalankan.

## Hasil Ekstraksi Framework DEX — 17 Desember 2026

### Hasil terverifikasi
- Ekstraksi classes5.dex dari /system/framework/framework.jar berhasil.
- File hasil: ~/yuli-bar/framework-audit/classes5.dex
- Ukuran: 9.5 MB
- SHA-256:
  2165a19776d6187ce7c370c25a3a32e1514302083313ace16595a15356b8fe97

### Keputusan
- Tidak menjalankan JADX di perangkat karena percobaan sebelumnya menyebabkan proses terbunuh/stall.
- Dekomplikasi akan dipindahkan ke GitHub Actions melalui repository privat fw-bungul.
- Jangan mengunggah DEX ke repository publik faraidh.

### Langkah berikutnya
Unggah classes5.dex ke repository privat:
https://github.com/yulieafis-beep/fw-bungul

Setelah itu siapkan workflow GitHub Actions untuk audit kelas:
- com.android.internal.widget.NotificationIconManager
- com.android.internal.widget.NotificationDrawableConsumer

Status: ekstraksi berhasil; unggah dan dekompilasi cloud belum dilakukan.

## Unggah DEX ke Repository Privat — 17 Desember 2026

### Status
- User melaporkan classes5.dex berhasil diunggah ke repository privat:
  https://github.com/yulieafis-beep/fw-bungul
- File berasal dari /system/framework/framework.jar.
- Ukuran lokal: 9.5 MB.
- SHA-256 lokal:
  2165a19776d6187ce7c370c25a3a32e1514302083313ace16595a15356b8fe97

### Keamanan
- DEX disimpan di repository privat fw-bungul.
- Tidak diunggah ke repository publik faraidh.

### Langkah berikutnya
1. Siapkan GitHub Actions workflow di fw-bungul.
2. Jalankan JADX di cloud untuk mengaudit NotificationIconManager dan NotificationDrawableConsumer.
3. Periksa hasil dekompilasi sebelum menarik kesimpulan.
4. Catat hasil audit terverifikasi ke checkpoint induk ini.

Status: unggahan dilaporkan berhasil; workflow cloud belum dibuat atau dijalankan.

## GitHub Actions Framework Audit — Berhasil

Tanggal: 17 Desember 2026

### Hasil
- Repository privat: https://github.com/yulieafis-beep/fw-bungul
- Workflow: Framework Class Audit
- File workflow: .github/workflows/framework-audit.yml
- Pemicu: workflow_dispatch
- Eksekusi GitHub Actions dilaporkan berhasil (Success/hijau).

### Target dekompilasi
- com.android.internal.widget.BigPictureNotificationImageView
- com.android.internal.widget.NotificationIconManager
- com.android.internal.widget.NotificationDrawableConsumer

### Langkah berikutnya
Unduh artifact bernama framework-audit-results dari halaman hasil workflow, lalu periksa hasil dekompilasi. Keberhasilan workflow belum membuktikan semua target class berhasil dihasilkan; perlu pemeriksaan artifact.

### Keamanan
DEX tetap berada di repository privat fw-bungul. Jangan pindahkan DEX ke repository publik faraidh.

## Hasil Artifact Framework Audit — 17 Desember 2026

### Hasil terverifikasi
- GitHub Actions Framework Class Audit berstatus Success.
- Artifact framework-audit-results.zip berhasil diunduh.
- ZIP berisi tiga file:
  1. BigPictureNotificationImageView.java (4657 byte)
  2. NotificationDrawableConsumer.java (259 byte)
  3. NotificationIconManager.java (299 byte)
- Ketiga file berhasil diekstrak ke:
  ~/yuli-bar/framework-audit/cloud-result/

### Catatan
- Dua file interface berukuran kecil dan belum diperiksa isinya.
- Belum ada kesimpulan baru tentang implementasi interface.
- JADX berjalan di GitHub Actions, bukan di perangkat.

### Langkah berikutnya
Baca ketiga file Java hasil dekompilasi, terutama NotificationIconManager dan NotificationDrawableConsumer. Cocokkan deklarasi interface dengan pemanggilan updateIcon pada BigPictureNotificationImageView.

## Audit Interface Framework — 17 Desember 2026

### NotificationIconManager
Lokasi:
~/yuli-bar/framework-audit/cloud-result/NotificationIconManager.java

Deklarasi terverifikasi:
public interface NotificationIconManager {
    Runnable updateIcon(NotificationDrawableConsumer notificationDrawableConsumer, Icon icon);
}

### NotificationDrawableConsumer
Lokasi:
~/yuli-bar/framework-audit/cloud-result/NotificationDrawableConsumer.java

Deklarasi terverifikasi:
public interface NotificationDrawableConsumer {
    void setImageDrawable(Drawable drawable);
}

### Analisis
- updateIcon menerima NotificationDrawableConsumer dan Icon.
- updateIcon mengembalikan Runnable.
- NotificationDrawableConsumer menyediakan setImageDrawable(Drawable).
- Framework menggunakan kontrak interface untuk menghubungkan image view dengan pengelola icon dari SystemUI.
- Implementasi konkret dan alur internal updateIcon masih perlu diperiksa lebih lanjut.

### Langkah berikutnya
Audit lengkap BigPictureNotificationImageView.java untuk memeriksa bagaimana framework memanggil updateIcon, menjalankan Runnable, dan menerima Drawable.

## Audit BigPictureNotificationImageView — 17 Desember 2026

### Hasil terverifikasi
File:
~/yuli-bar/framework-audit/cloud-result/BigPictureNotificationImageView.java

1. setIconManager(NotificationIconManager) menyimpan implementasi interface ke mIconManager.
2. setImageIcon(Icon) memanggil updateIcon(this, icon).run() jika manager tersedia.
3. setImageIconAsync(Icon) mengembalikan Runnable dari updateIcon(this, icon).
4. Tanpa manager, framework memakai loadImage(icon) sebagai fallback.
5. Class mengimplementasikan NotificationDrawableConsumer.
6. Metode hasil dekompilasi lambda$setImageURIAsync$0 memvalidasi BitmapDrawable lalu meneruskan Drawable ke super.setImageDrawable().
7. loadImage memakai LocalImageResolver dan icon.loadDrawable() sebagai fallback.

### Kesimpulan
Framework menyerahkan pengelolaan ikon Big Picture kepada implementasi NotificationIconManager dari SystemUI melalui interface. Framework memberikan objek penerima Drawable dan mengharapkan Runnable sebagai hasil updateIcon.

Catatan: nama metode lambda pada hasil JADX perlu dicocokkan dengan bytecode/interface sebelum modifikasi.

### Status
Audit framework untuk tiga class target berhasil.
Belum ada modifikasi SystemUI.

### Langkah berikutnya
Audit implementasi BigPictureIconManager.smali pada SystemUI, khususnya updateIcon(), untuk memahami pemrosesan Icon dan Runnable serta pemanggilan setImageDrawable.

## Audit BigPictureIconManager.updateIcon — 17 Desember 2026

### File yang diperiksa
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. updateIcon(consumer, icon) menyimpan consumer ke field drawableConsumer.
2. Coroutine lastLoadingJob sebelumnya dibatalkan sebelum pemrosesan ikon baru.
3. Icon null diarahkan ke jalur pembuatan Runnable dengan drawableAndState yang tersedia.
4. Ketika viewShown false, metode memeriksa skipLazyLoading(icon).
5. Ikon dengan tipe 4 dan 6 diproses melalui ContentResolver dan ImageDecoder.decodeHeader untuk membaca ukuran sumber URI.
6. Ukuran gambar dibandingkan dengan maxWidth dan maxHeight.
7. Skala gambar dihitung menggunakan nilai minimum dari rasio lebar dan tinggi agar gambar sesuai batas.
8. createPlaceHolder(icon, size) menghasilkan pasangan placeholder dan state.
9. Jika hasil placeholder tidak tersedia, metode menggunakan loadImageSync(icon).
10. Pada akhir metode dibuat objek BigPictureIconManager$updateIcon$1.
11. Objek Runnable menyimpan referensi manager pada this$0 dan pasangan gambar/state pada $drawableAndState.
12. Runnable tersebut dikembalikan kepada framework.

### Kesimpulan sementara
updateIcon tidak langsung mengirim Drawable kepada framework. Metode menyiapkan pasangan gambar/state, membungkusnya dalam Runnable, lalu mengembalikan Runnable tersebut. Perilaku saat Runnable dijalankan belum diaudit.

### Langkah berikutnya
Audit BigPictureIconManager$updateIcon$1.smali untuk mengetahui proses eksekusi Runnable dan jalur pengiriman Drawable melalui drawableConsumer.

## Audit BigPictureIconManager.updateIcon — 17 Desember 2026

### File yang diperiksa
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. updateIcon(consumer, icon) menyimpan consumer ke field drawableConsumer.
2. Coroutine lastLoadingJob sebelumnya dibatalkan sebelum pemrosesan ikon baru.
3. Icon null diarahkan ke jalur pembuatan Runnable dengan drawableAndState yang tersedia.
4. Ketika viewShown false, metode memeriksa skipLazyLoading(icon).
5. Ikon dengan tipe 4 dan 6 diproses melalui ContentResolver dan ImageDecoder.decodeHeader untuk membaca ukuran sumber URI.
6. Ukuran gambar dibandingkan dengan maxWidth dan maxHeight.
7. Skala gambar dihitung menggunakan nilai minimum dari rasio lebar dan tinggi agar gambar sesuai batas.
8. createPlaceHolder(icon, size) menghasilkan pasangan placeholder dan state.
9. Jika hasil placeholder tidak tersedia, metode menggunakan loadImageSync(icon).
10. Pada akhir metode dibuat objek BigPictureIconManager$updateIcon$1.
11. Objek Runnable menyimpan referensi manager pada this$0 dan pasangan gambar/state pada $drawableAndState.
12. Runnable tersebut dikembalikan kepada framework.

### Kesimpulan sementara
updateIcon tidak langsung mengirim Drawable kepada framework. Metode menyiapkan pasangan gambar/state, membungkusnya dalam Runnable, lalu mengembalikan Runnable tersebut. Perilaku saat Runnable dijalankan belum diaudit.

### Langkah berikutnya
Audit BigPictureIconManager$updateIcon$1.smali untuk mengetahui proses eksekusi Runnable dan jalur pengiriman Drawable melalui drawableConsumer.

## Audit BigPictureIconManager Runnable — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$updateIcon$1.smali

### Hasil terverifikasi
1. Class BigPictureIconManager$updateIcon$1 mengimplementasikan java.lang.Runnable.
2. Memiliki field this$0 untuk menyimpan BigPictureIconManager.
3. Memiliki field $drawableAndState bertipe Kotlin Pair.
4. Metode run() mengambil kedua field tersebut.
5. run() memanggil BigPictureIconManager.access$applyDrawableAndState(manager, pair).
6. Runnable tidak mengirim Drawable secara langsung; pemrosesan dilanjutkan melalui access$applyDrawableAndState().

### Kesimpulan sementara
Alur updateIcon telah terpetakan sampai titik eksekusi Runnable. Titik berikutnya yang harus diperiksa adalah access$applyDrawableAndState() untuk menemukan bagaimana Drawable dan state diterapkan serta dikirim kepada drawableConsumer.

### Langkah berikutnya
Audit implementasi access$applyDrawableAndState() pada BigPictureIconManager.smali.

## Audit access$applyDrawableAndState — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. access$applyDrawableAndState() memastikan eksekusi pada Main Thread melalui Assert.isMainThread().
2. Mengambil drawableConsumer dari field BigPictureIconManager.
3. Mengambil elemen pertama Kotlin Pair sebagai Drawable.
4. Mengirim Drawable melalui NotificationDrawableConsumer.setImageDrawable(Drawable).
5. Jika Pair null, Drawable yang dikirim adalah null.
6. Elemen kedua Pair diambil sebagai BigPictureIconManager.DrawableState.
7. Jika state null atau Pair null, digunakan DrawableState.Empty.
8. State akhir disimpan ke field displayedState.

### Kesimpulan audit jalur gambar
Alur telah terverifikasi:
Framework BigPictureNotificationImageView.setImageIcon()
-> NotificationIconManager.updateIcon()
-> Runnable.run()
-> BigPictureIconManager.access$applyDrawableAndState()
-> NotificationDrawableConsumer.setImageDrawable(Drawable).

BigPictureIconManager mengirim Drawable kembali melalui interface framework pada Main Thread. Tidak ditemukan kebutuhan pemanggilan langsung ke ImageView dalam jalur ini.

### Status
Jalur pengiriman Drawable dari SystemUI ke framework berhasil dipetakan.
Belum ada perubahan Smali, XML, resource, hook, build, atau runtime test.

### Langkah berikutnya
Audit sumber pembuatan dan isi Kotlin Pair, terutama createPlaceHolder(), loadImageSync(), dan DrawableState, untuk memahami jenis Drawable dan state yang digunakan sebelum penerapan.

## Audit createPlaceHolder dan loadImageSync — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### createPlaceHolder() — hasil terverifikasi
1. Membuat PlaceHolderDrawable.
2. Mengisi width dan height berdasarkan Android Size.
3. Membuat DrawableState.PlaceHolder.
4. Menyimpan Icon sumber ke field icon.
5. Menyimpan ukuran Drawable ke field drawableSize.
6. Mengembalikan Kotlin Pair berisi placeholder dan state.

### loadImageSync() — hasil sementara
1. Menggunakan ImageLoaderImpl.
2. Membaca tipe Icon melalui getType() dan packed-switch.
3. Memiliki fallback Icon.loadDrawable(context).
4. Salah satu jalur membuat AdaptiveIconDrawable dengan BitmapDrawable.
5. Jalur URI menggunakan ContentResolver, ImageDecoder.createSource(), dan ImageLoaderImpl.loadDrawableSync().
6. Audit belum selesai karena output terpotong pada baris 526.

### Langkah berikutnya
Lanjutkan pembacaan loadImageSync() mulai baris 520 sampai akhir metode untuk memetakan semua tipe Icon, hasil Drawable, state, dan penanganan error.

## Lanjutan audit loadImageSync — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. Sumber URI menggunakan ContentResolver dan ImageDecoder.createSource().
2. Sumber byte menggunakan getDataBytes(), getDataOffset(), dan getDataLength().
3. Resource mencoba resolveResourcesForIcon(), kemudian ImageDecoder.
4. Jika resource tidak berhasil diselesaikan, digunakan Icon.loadDrawable() sebagai fallback.
5. Bitmap dibungkus menjadi BitmapDrawable.
6. Drawable yang berhasil dimuat diperiksa apakah Icon memiliki tint.
7. Jika memiliki tint, Drawable dimutate(), lalu diberi TintList dan BlendMode.
8. Setelah pemuatan, ukuran intrinsik Drawable dibandingkan dengan drawableSize pada DrawableState.PlaceHolder.
9. Terdapat jalur penanganan mismatch dimensi, tetapi akhir jalur belum terbaca.

### Catatan
Pemetaan nomor tipe Icon ke masing-masing cabang switch belum disimpulkan karena tabel packed-switch belum diperiksa.
Output metode juga masih terpotong pada bagian penanganan mismatch dimensi.

### Langkah berikutnya
Lanjutkan pembacaan loadImageSync() mulai sekitar baris 680 sampai akhir metode, kemudian periksa tabel packed-switch jika diperlukan.

## Penyelesaian audit akhir loadImageSync — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. Setelah Drawable dimuat, sistem memeriksa apakah displayedState merupakan DrawableState.PlaceHolder.
2. Ukuran placeholder dibandingkan dengan intrinsic width dan height Drawable.
3. Jika ukurannya berbeda, sistem mencatat error dengan tag BigPicImageLoader.
4. Mismatch ukuran tidak menghentikan proses; sistem tetap membuat DrawableState.FullImage.
5. FullImage menyimpan Icon sumber dan Size berdasarkan ukuran intrinsik Drawable aktual.
6. Hasil sukses dikembalikan sebagai Kotlin Pair(Drawable, FullImage).
7. Jalur ketika Drawable tidak tersedia mengembalikan objek v6.
8. Packed-switch memiliki enam entri untuk tipe 1 sampai 6.
9. Tipe 4 dan tipe 6 diarahkan ke handler yang sama, yaitu pswitch_1.

### Batas kesimpulan
- Isi objek v6 belum dipastikan.
- Arti setiap handler pswitch belum seluruhnya dipetakan.
- Jangan menyimpulkan jenis Android Icon hanya dari nomor switch.

### Langkah berikutnya
Audit method onViewShown(boolean), terutama perubahan antara placeholder dan full image ketika tampilan notifikasi muncul atau disembunyikan.

## Audit onViewShown(boolean) — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. Method membandingkan parameter visibilitas dengan field viewShown.
2. Jika nilainya sama, method langsung selesai.
3. Jika berubah, viewShown diperbarui.
4. lastLoadingJob yang sebelumnya aktif dibatalkan sebelum menentukan pekerjaan berikutnya.
5. skipLazyLoading(icon) diperiksa sebelum pemrosesan state.
6. Jika state PlaceHolder dan tampilan menjadi terlihat, sistem menjalankan coroutine startLoadingJob$1 menggunakan Icon sumber.
7. Jika state FullImage dan tampilan menjadi tersembunyi, sistem menjalankan coroutine startFreeImageJob$1 menggunakan Icon sumber dan drawableSize.
8. Job coroutine yang dihasilkan disimpan kembali ke field lastLoadingJob.
9. Jalur PlaceHolder dan FullImage bergantung pada perubahan visibilitas.

### Batas kesimpulan
- Isi implementasi startLoadingJob$1 belum diaudit.
- Isi implementasi startFreeImageJob$1 belum diaudit.
- Mekanisme pelepasan Drawable secara aktual belum dipastikan.
- Dampak skipLazyLoading terhadap setiap jenis Icon masih memerlukan audit lanjutan.

### Langkah berikutnya
Audit class BigPictureIconManager$startLoadingJob$1.smali untuk mengetahui proses pemuatan gambar ketika tampilan notifikasi muncul.

## Audit parsial startLoadingJob$1 — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$startLoadingJob$1.smali

### Hasil terverifikasi
1. Coroutine menerima BigPictureIconManager dan Icon sumber.
2. Mengambil BigPictureStatsManager dari BigPictureIconManager.
3. Membuat UUID unik untuk proses pemuatan.
4. Memeriksa apakah UUID sudah ada pada startTimes.
5. Jika belum ada, mencatat waktu mulai menggunakan System.nanoTime().
6. Memanggil BigPictureIconManager.access$loadImage() sebagai operasi suspend.
7. Setelah operasi tersebut selesai, alur yang terlihat memanggil BigPictureStatsManager.onEnd(UUID).

### Batas audit
Output baru mencakup bagian awal invokeSuspend().
Penanganan hasil gambar, penerapan Drawable, exception, dan akhir coroutine belum diperiksa.

### Langkah berikutnya
Lanjutkan pembacaan invokeSuspend() mulai sekitar baris 250 sampai akhir file.

## Penyelesaian audit startLoadingJob$1 — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$startLoadingJob$1.smali

### Hasil terverifikasi
1. Coroutine menjalankan BigPictureIconManager.access$loadImage() sebagai operasi suspend.
2. Setelah operasi selesai, BigPictureStatsManager.onEnd(UUID) dipanggil.
3. Jika onEnd menghasilkan nilai Integer, nilai tersebut diteruskan ke trackEvent().
4. Pada jalur exception, UUID dihapus dari startTimes.
5. Jalur exception juga memanggil onEnd(UUID).
6. Jika onEnd menghasilkan nilai, trackEvent() tetap dipanggil sebelum exception dilempar kembali.
7. Coroutine menggunakan label untuk mengatur proses suspend dan resume.
8. Tidak ditemukan pemanggilan langsung NotificationDrawableConsumer.setImageDrawable() pada coroutine ini.

### Kesimpulan sementara
startLoadingJob$1 mengatur pemuatan asynchronous dan pencatatan statistik. Lokasi penerapan Drawable belum dipastikan dan perlu ditelusuri melalui access$loadImage().

### Langkah berikutnya
Audit method access$loadImage() pada BigPictureIconManager.smali untuk mengetahui proses pemuatan dan penerapan hasil gambar.

## Audit parsial access$loadImage() — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. access$loadImage() merupakan fungsi suspend Kotlin.
2. Fungsi mengambil bgDispatcher dari BigPictureIconManager.
3. Fungsi membuat coroutine BigPictureIconManager$loadImage$drawableAndState$1.
4. Coroutine dijalankan melalui BuildersKt.withContext() menggunakan bgDispatcher.
5. Hasil operasi diharapkan berupa Kotlin Pair.
6. Output audit baru sampai sekitar baris 182; penanganan hasil dan kelanjutan fungsi belum diperiksa.

### Langkah berikutnya
Baca kelanjutan access$loadImage() mulai baris 175 sampai akhir method.

## Audit akhir access$loadImage() — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. access$loadImage() menjalankan proses pemuatan gambar melalui bgDispatcher menggunakan BuildersKt.withContext().
2. Hasil proses background di-cast menjadi Kotlin Pair.
3. Pair diteruskan ke coroutine BigPictureIconManager$loadImage$2.
4. Coroutine kedua dijalankan melalui mainDispatcher menggunakan BuildersKt.withContext().
5. Jika coroutine ditangguhkan, method mengembalikan COROUTINE_SUSPENDED.
6. Jika selesai, method mengembalikan Kotlin Unit.
7. Isi BigPictureIconManager$loadImage$2 belum diperiksa. Karena itu, tindakan akhir terhadap Drawable dan DrawableState belum disimpulkan.

### Kesimpulan sementara
Alur pemuatan gambar memisahkan pekerjaan background dan tahap lanjutan pada main dispatcher. Perlu audit coroutine loadImage$2 untuk memastikan tindakan akhir terhadap hasil gambar.

### Langkah berikutnya
Audit file BigPictureIconManager$loadImage$2.smali.

## Audit BigPictureIconManager$loadImage$2 — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$loadImage$2.smali

### Hasil terverifikasi
1. Coroutine menyimpan referensi BigPictureIconManager pada field this$0.
2. Hasil gambar disimpan sebagai Kotlin Pair pada field $drawableAndState.
3. invokeSuspend() memeriksa hasil coroutine melalui ResultKt.throwOnFailure().
4. Coroutine mengambil manager dan Pair.
5. Coroutine memanggil BigPictureIconManager.access$applyDrawableAndState(manager, pair).
6. Setelah pemanggilan berhasil, coroutine mengembalikan Kotlin Unit.
7. Label coroutine yang tidak valid memicu pesan "call to 'resume' before 'invoke' with coroutine".

### Alur gambar yang telah terverifikasi
loadImageSync()
-> Pair(Drawable, DrawableState)
-> bgDispatcher
-> mainDispatcher
-> BigPictureIconManager$loadImage$2
-> access$applyDrawableAndState()
-> NotificationDrawableConsumer.setImageDrawable()

### Kesimpulan
Jalur pemuatan gambar Big Picture sampai penerapan Drawable ke consumer telah terverifikasi. Audit berikutnya dapat beralih ke mekanisme pelepasan gambar atau lifecycle view.


## Audit startFreeImageJob$1 — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$startFreeImageJob$1.smali

### Hasil terverifikasi
1. Coroutine menerima BigPictureIconManager, Icon, dan drawableSize.
2. Coroutine menunggu selama 0xbb8 milidetik (3 detik) menggunakan DelayKt.delay().
3. Setelah jeda, coroutine membuat placeholder melalui createPlaceHolder(icon, drawableSize).
4. Placeholder dikemas sebagai Kotlin Pair.
5. Coroutine mengambil mainDispatcher.
6. Coroutine membuat BigPictureIconManager$startFreeImageJob$1$1 dengan membawa manager dan Pair placeholder.
7. Coroutine kedua dijalankan melalui BuildersKt.withContext() pada mainDispatcher.
8. Setelah selesai, coroutine mengembalikan Kotlin Unit.

### Kesimpulan sementara
Ketika view tidak lagi ditampilkan, sistem menunggu 3 detik lalu menyiapkan placeholder pengganti gambar penuh. Belum dapat dipastikan apakah Drawable lama benar-benar dilepas dari memori sebelum coroutine $1$1 diperiksa.

### Langkah berikutnya
Audit BigPictureIconManager$startFreeImageJob$1$1.smali untuk memeriksa penerapan placeholder dan perubahan DrawableState.


## Audit startFreeImageJob$1$1 — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager$startFreeImageJob$1$1.smali

### Hasil terverifikasi
1. Coroutine menerima BigPictureIconManager melalui field this$0.
2. Pair Drawable dan DrawableState diterima melalui field $drawableAndState.
3. invokeSuspend() memeriksa hasil coroutine menggunakan ResultKt.throwOnFailure().
4. Coroutine mengambil manager dan Pair.
5. Coroutine memanggil access$applyDrawableAndState(manager, pair).
6. Setelah penerapan berhasil, coroutine mengembalikan Kotlin Unit.
7. Pair tersebut berasal dari createPlaceHolder() yang dipanggil oleh startFreeImageJob$1.

### Kesimpulan lifecycle gambar
1. Saat view tidak ditampilkan, startFreeImageJob$1 menunggu 3 detik.
2. Sistem membuat placeholder dengan ukuran gambar sebelumnya.
3. Placeholder diterapkan melalui mainDispatcher.
4. access$applyDrawableAndState() mengganti Drawable pada consumer dan memperbarui displayedState.
5. Penggantian Drawable telah terbukti, tetapi waktu pelepasan objek bitmap lama oleh garbage collector belum dibuktikan.

### Alur lengkap yang terverifikasi
View disembunyikan
-> delay 3 detik
-> createPlaceHolder()
-> mainDispatcher
-> startFreeImageJob$1$1
-> access$applyDrawableAndState()
-> consumer menerima placeholder.

### Langkah berikutnya
Audit mekanisme pembatalan loading job dan perubahan lifecycle pada onViewShown() untuk memastikan tidak terjadi penerapan placeholder atau gambar yang sudah kedaluwarsa.


## Audit onViewShown dan pembatalan coroutine — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil onViewShown(boolean)
1. Jika viewShown sama dengan parameter baru, method langsung kembali.
2. Jika berubah, field viewShown diperbarui.
3. Method mengambil displayedState dan lastLoadingJob.
4. Job sebelumnya dibatalkan melalui JobSupport.cancel().
5. Jika state PlaceHolder dan view ditampilkan, startLoadingJob$1 dijalankan, kecuali skipLazyLoading(icon) bernilai true.
6. Jika state FullImage dan view disembunyikan, startFreeImageJob$1 dijalankan, kecuali skipLazyLoading(icon) bernilai true.
7. Job baru disimpan ke lastLoadingJob.
8. Jika tidak ada job baru, lastLoadingJob diisi null.

### Hasil tambahan dari updateIcon()
1. drawableConsumer diperbarui dengan consumer baru.
2. lastLoadingJob yang lama dibatalkan sebelum Icon baru diproses.
3. Pembatalan job terjadi baik saat perubahan lifecycle view maupun saat pembaruan Icon.

### Kesimpulan lifecycle
- View tampil + PlaceHolder: mulai memuat gambar.
- View tersembunyi + FullImage: tunggu 3 detik lalu ganti dengan placeholder.
- Perubahan status view: batalkan job sebelumnya.
- Pembaruan Icon: batalkan job sebelumnya.
- skipLazyLoading(icon) dapat melewati mekanisme loading dan freeing khusus tersebut.

### Catatan
Audit ini membuktikan pemanggilan cancel() terhadap job sebelumnya. Belum membuktikan seluruh jalur pembatalan coroutine dan penanganan hasil yang datang terlambat.

### Langkah berikutnya
Audit skipLazyLoading() secara lengkap untuk memastikan kategori Icon yang dikecualikan dari lazy loading.


## Audit skipLazyLoading() — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. skipLazyLoading() menerima Icon.
2. Jika Icon null, fungsi mengembalikan false.
3. Icon.getType() == 1 menghasilkan true.
4. Icon.getType() == 5 menghasilkan true.
5. Icon.getType() == 3 menghasilkan true.
6. Tipe lainnya menghasilkan false.
7. Nilai true membuat onViewShown() melewati jalur loading/freeing khusus.
8. updateIcon() juga menggunakan fungsi ini ketika view tidak ditampilkan.

### Catatan
Angka tipe Icon belum dipetakan ke nama kategori Android. Jangan menyimpulkan nama kategorinya sebelum diverifikasi terhadap API Android yang sesuai.

### Kesimpulan
Tipe Icon 1, 3, dan 5 dikecualikan dari mekanisme lazy loading/freeing khusus. Tipe lainnya dapat menggunakan mekanisme placeholder dan pemuatan bertahap.

### Langkah berikutnya
Audit kelanjutan updateIcon(), khususnya penentuan placeholder, ukuran gambar, dan fallback ketika ukuran sumber gagal diperoleh.


## Audit lanjutan updateIcon() — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. Ketika ukuran sumber tersedia, lebar dan tinggi dibandingkan dengan maxWidth dan maxHeight.
2. Jika kedua dimensi tidak melebihi batas, ukuran sumber dipertahankan.
3. Jika salah satu dimensi melebihi batas, fungsi menghitung rasio skala lebar dan tinggi.
4. Rasio terkecil dipilih menggunakan Math.min().
5. Dimensi baru dihitung dengan mengalikan dimensi sumber menggunakan rasio tersebut.
6. Jika batas maksimum bernilai tidak positif, faktor untuk batas tersebut menggunakan 1.0.
7. Ukuran hasil digunakan oleh createPlaceHolder(icon, size).
8. Jika Pair placeholder tidak tersedia, fungsi menggunakan loadImageSync(icon).
9. Pada jalur tanpa lazy loading, fungsi juga menggunakan loadImageSync(icon).
10. Hasil akhir dibungkus dalam BigPictureIconManager$updateIcon$1 sebagai Runnable.
11. Runnable menyimpan referensi manager dan drawableAndState.

### Kesimpulan
updateIcon() mempertahankan proporsi gambar ketika melakukan pembatasan ukuran placeholder. Jika placeholder tidak dapat dibuat, pemuatan gambar dilakukan secara langsung melalui loadImageSync().

### Batas audit
Potongan ini menunjukkan bagian akhir updateIcon(). Penanganan awal dan pemeriksaan sumber ukuran telah dicatat pada audit sebelumnya.

### Langkah berikutnya
Audit sumber konfigurasi maxWidth dan maxHeight serta bagaimana nilai tersebut ditentukan.


## Audit field maxWidth dan maxHeight — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
1. maxWidth dideklarasikan sebagai field public bertipe int.
2. maxHeight dideklarasikan sebagai field public bertipe int.
3. Kedua field dibaca oleh loadImageSync().
4. Kedua field dibaca oleh updateIcon() untuk menentukan batas ukuran placeholder.
5. Pencarian pada file ini belum memperlihatkan instruksi iput yang mengisi kedua field tersebut.

### Kesimpulan
Sumber nilai maxWidth dan maxHeight belum teridentifikasi. Penetapan nilainya perlu ditelusuri pada constructor atau kelas lain yang menginisialisasi BigPictureIconManager.

### Langkah berikutnya
Cari seluruh referensi BigPictureIconManager dan penulisan field maxWidth serta maxHeight di direktori hasil decompile SystemUI.


## Audit sumber maxWidth dan maxHeight — 17 Desember 2026

### Lokasi 1: Dagger initialization
File:
smali/com/android/systemui/dagger/DaggerReferenceGlobalRootComponent$ExpandableNotificationRowComponentImpl.smali

Method:
getBigPictureIconManager()

Hasil terverifikasi:
1. BigPictureIconManager dibuat melalui new-instance.
2. Context diperoleh dari provideShadeDisplayAwareContextProvider.
3. Context digunakan untuk memperoleh Resources.
4. maxWidth diisi dari resource ID 0x10502bd.
5. maxHeight diisi dari resource ID 0x10502bc.
6. Keduanya dibaca menggunakan Resources.getDimensionPixelSize(I).

### Lokasi 2: Configuration update
File:
smali_classes2/com/android/systemui/statusbar/notification/row/ExpandableNotificationRow.smali

Hasil terverifikasi:
1. BigPictureIconManager diperiksa agar tidak null.
2. Context manager digunakan untuk memperoleh Resources.
3. Resource 0x10502bd dibaca ulang dan disimpan ke maxWidth.
4. Resource 0x10502bc dibaca ulang dan disimpan ke maxHeight.
5. Dengan demikian, kedua batas ukuran diperbarui ketika jalur perubahan konfigurasi ini dijalankan.

### Kesimpulan
maxWidth dan maxHeight berasal dari resource dimensi Android melalui Context.getResources().getDimensionPixelSize().
Nilai numerik dan nama resource belum teridentifikasi.

### Langkah berikutnya
Identifikasi nama dan nilai resource Android dengan ID 0x010502bd dan 0x010502bc dari framework-res.apk yang sesuai dengan ROM.


## Audit framework Big Picture dimensions — 17 Desember 2026

### File sumber
/system/framework/framework-res.apk

### Alat
aapt2 dump resources

### Hasil terverifikasi
1. Resource ID 0x010502bc:
   dimen/notification_big_picture_max_height
   Nilai: 284.000000dp

2. Resource ID 0x010502bd:
   dimen/notification_big_picture_max_width
   Nilai: 320.000000dp

3. BigPictureIconManager mengambil kedua resource menggunakan Resources.getDimensionPixelSize().
4. ExpandableNotificationRow membaca ulang kedua resource pada jalur perubahan konfigurasi.

### Kesimpulan
Batas ukuran gambar Big Picture adalah 320dp x 284dp pada resource framework yang diperiksa. Nilai piksel aktual mengikuti density perangkat.

### Langkah berikutnya
Lanjutkan audit jalur image loading dan lifecycle Big Picture sebelum menyusun blueprint kompatibilitas iPhone Duo.


## Audit pemetaan Icon.getType() — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi
Packed-switch dimulai dari nilai 0x1 dengan pemetaan:
- 1 -> pswitch_4
- 2 -> pswitch_3
- 3 -> pswitch_2
- 4 -> pswitch_1
- 5 -> pswitch_0
- 6 -> pswitch_1

Jalur yang terlihat:
1. Tipe 2 memanggil resolveResourcesForIcon().
2. Tipe 3 membaca getDataBytes(), getDataOffset(), dan getDataLength(), lalu membuat ImageDecoder.Source.
3. Tipe 4 dan 6 membuat ImageDecoder.Source dari ContentResolver dan URI.
4. Tipe 5 membuat BitmapDrawable dari Icon.getBitmap(), kemudian membungkusnya dengan AdaptiveIconDrawable.
5. Tipe 1 diarahkan ke pswitch_4; isi cabang perlu diperiksa.

### Catatan
Pemetaan angka ke nama kategori Icon belum ditetapkan pada audit ini. Perlu verifikasi konstanta Android dan pemeriksaan cabang pswitch_4.

### Langkah berikutnya
Periksa isi pswitch_4 dan pswitch_3 secara lengkap untuk memastikan jalur pemrosesan tipe 1 dan tipe 2.


## Audit detail pswitch_4 dan pswitch_3 — 17 Desember 2026

### File
SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali

### Hasil terverifikasi

**Icon type 1 -> pswitch_4**
- Mengambil Bitmap melalui Icon.getBitmap().
- Membuat BitmapDrawable menggunakan Resources dari Context.
- Drawable kemudian masuk ke jalur pemrosesan tint dan state yang sama dengan hasil cabang lain.

**Icon type 2 -> pswitch_3**
- Memanggil ImageLoaderImpl$Companion.access$resolveResourcesForIcon(context, icon).
- Jika Resources tersedia, mengambil Icon.getResId().
- Membuat ImageDecoder.Source dari Resources dan resource ID.
- Memuat Drawable melalui ImageLoaderImpl.loadDrawableSync().
- Jika Resources tidak tersedia atau hasil pemuatan null, mencoba Icon.loadDrawable(context).
- Jika fallback gagal, mencatat peringatan melalui Log.w().

**Pemrosesan tint**
- Jika Drawable tersedia dan Icon.hasTint() bernilai true:
  - Drawable dimutasi.
  - TintList diterapkan.
  - TintBlendMode diterapkan.

### Status pemetaan Icon type
Seluruh cabang packed-switch 1 sampai 6 telah diperiksa.
Pemetaan angka ke nama kategori Android belum dikunci dan masih perlu diverifikasi terhadap konstanta framework Icon.

### Langkah berikutnya
Audit konstanta Icon pada framework untuk memastikan nama kategori setiap nilai type 1 sampai 6.


## Pencarian konstanta Icon — 17 Desember 2026

### Hasil
Pencarian nama konstanta:
- TYPE_BITMAP
- TYPE_RESOURCE
- TYPE_DATA
- TYPE_URI
- TYPE_ADAPTIVE_BITMAP
- TYPE_URI_ADAPTIVE_BITMAP

pada folder ~/yuli-bar/framework-audit tidak menghasilkan kecocokan.

### Kesimpulan
Nama konstanta belum ditemukan pada file yang diperiksa.
Ini bukan bukti bahwa konstanta tidak tersedia di framework.
Diperlukan pemeriksaan isi direktori dan hasil ekstraksi framework lebih lanjut.

### Langkah berikutnya
Periksa struktur folder framework-audit untuk menentukan lokasi sumber yang dapat digunakan untuk mengaudit kelas android.graphics.drawable.Icon.


## Audit lokasi sumber kelas Icon — 17 Desember 2026

### Hasil pemeriksaan
Folder ~/yuli-bar/framework-audit berisi:
- classes5.dex
- BigPictureNotificationImageView.java
- cloud-result/BigPictureNotificationImageView.java
- cloud-result/NotificationDrawableConsumer.java
- cloud-result/NotificationIconManager.java
- interfaces/NotificationIconManager.java

### Kesimpulan
Kelas android.graphics.drawable.Icon belum tersedia dalam hasil dekompilasi yang diperiksa.
Pencarian konstanta TYPE_BITMAP, TYPE_RESOURCE, TYPE_DATA, TYPE_URI, TYPE_ADAPTIVE_BITMAP, dan TYPE_URI_ADAPTIVE_BITMAP belum dapat dilakukan dari sumber tersebut.

### Keputusan
Jangan menyimpulkan pemetaan nama kategori berdasarkan angka saja.
Langkah berikutnya adalah mengidentifikasi DEX framework yang memuat android.graphics.drawable.Icon, kemudian mengambil kelas tersebut untuk diperiksa.


## Pencarian referensi Icon pada framework.jar — 17 Desember 2026

### Perintah
Memeriksa setiap classes*.dex di /system/framework/framework.jar dengan pencarian string android/graphics/drawable/Icon.

### Hasil
Referensi ditemukan pada:
- classes.dex
- classes3.dex
- classes4.dex
- classes5.dex

Tidak ditemukan pada:
- classes2.dex

### Kesimpulan
Pencarian string hanya membuktikan adanya referensi descriptor kelas Icon, bukan deklarasi kelas sebenarnya.
DEX yang mendefinisikan android.graphics.drawable.Icon belum dipastikan.

### Langkah berikutnya
Periksa ketersediaan alat dexdump atau baksmali untuk mengidentifikasi deklarasi kelas pada DEX framework.


## Pemeriksaan tool DEX Termux — 17 Desember 2026

### Hasil
- JADX 1.5.7 tersedia di Termux.
- dexdump tidak tersedia.
- baksmali tidak tersedia.
- smali tidak tersedia.

### Keputusan
Gunakan JADX yang sudah terpasang sebagai alat utama untuk melanjutkan pemeriksaan kelas android.graphics.drawable.Icon.
Hindari instalasi tool tambahan dan dekompilasi seluruh framework jika pemeriksaan kelas spesifik memungkinkan.

### Langkah berikutnya
Periksa opsi JADX untuk dekompilasi kelas spesifik dan tentukan metode paling ringan untuk memperoleh deklarasi konstanta Icon.


## Audit opsi JADX untuk kelas spesifik — 17 Desember 2026

### Versi
JADX 1.5.7.

### Opsi terverifikasi
- --single-class: dekompilasi satu kelas.
- --single-class-output: menentukan lokasi output kelas.
- -j 1: menggunakan satu thread.
- -r: melewati dekompilasi resource.

### Keputusan
Menggunakan JADX single-class untuk memeriksa android.graphics.drawable.Icon dari framework.jar.
Tujuannya menghindari dekompilasi seluruh framework dan mengurangi beban Termux.

### Langkah berikutnya
Ekstrak kelas android.graphics.drawable.Icon secara spesifik dan periksa konstanta TYPE_* beserta getType().


## Pemetaan final konstanta Icon Android 17 — 17 Desember 2026

### Sumber
File hasil ekstraksi:
~/yuli-bar/framework-audit/icon-class/Icon.java

Sumber asli:
- /system/framework/framework.jar
- JADX 1.5.7
- Kelas ditemukan berasal dari classes.dex.

### Bukti deklarasi konstanta
Icon.java mendeklarasikan:
- TYPE_BITMAP = 1
- TYPE_RESOURCE = 2
- TYPE_DATA = 3
- TYPE_URI = 4
- TYPE_ADAPTIVE_BITMAP = 5
- TYPE_URI_ADAPTIVE_BITMAP = 6

getType() mengembalikan field mType.

getBitmap() menerima tipe 1 dan 5.

### Pemetaan final dengan BigPictureIconManager
- 1 TYPE_BITMAP -> pswitch_4
- 2 TYPE_RESOURCE -> pswitch_3
- 3 TYPE_DATA -> pswitch_2
- 4 TYPE_URI -> pswitch_1
- 5 TYPE_ADAPTIVE_BITMAP -> pswitch_0
- 6 TYPE_URI_ADAPTIVE_BITMAP -> pswitch_1

### Kesimpulan
Seluruh enam nilai packed-switch BigPictureIconManager berhasil dipetakan ke konstanta resmi Android Icon.
Pemetaan ini terverifikasi dari kelas Icon hasil ekstraksi framework perangkat, bukan berdasarkan asumsi.

### Status
Audit pemetaan Icon selesai.

### Langkah berikutnya
Lanjutkan audit komponen iPhone Duo dan identifikasi implementasi sumber yang perlu dibandingkan dengan SystemUI Project Infinity X.


## Audit inventaris sumber iPhone Duo A10 — 17 Desember 2026

### Lokasi sumber
~/yuli-bar/DEEPSEEK_CONTEXT/IPHONE_DUO/

### Hasil inventaris
- Credits.txt: 132 bytes
- Guide.xml: 3215 bytes
- SystemUI/classes.dex: 18760 bytes
- SystemUI/res/layout/system_icons.xml: 2474 bytes
- 13 drawable XML:
  - ic_no_internet_available.xml
  - ic_statusbar_airplane.xml
  - ic_statusbar_wifi.xml
  - ic_statusbar_wifi_signal_0.xml sampai ic_statusbar_wifi_signal_4.xml
  - ic_wifi_signal_0_no_available.xml sampai ic_wifi_signal_4_no_available.xml
  - ic_wifi_signal_no_available.xml

### Temuan awal
Paket yang tersedia memuat komponen visual Wi-Fi, airplane mode, no-internet, satu layout system_icons.xml, dan satu classes.dex.

Belum ditemukan drawable khusus baterai atau sinyal seluler dalam inventaris.
Hal ini belum membuktikan bahwa implementasi komponen tersebut tidak tersedia di dalam DEX atau sumber lain.

### Keputusan
Belum melakukan porting atau perubahan pada SystemUI asli.
Periksa panduan Guide.xml terlebih dahulu untuk memahami instruksi dan ketergantungan implementasi sumber.

### Langkah berikutnya
Audit isi Guide.xml dan Credits.txt.


## Audit Guide dan Credits iPhone Duo A10 — 17 Desember 2026

### Fitur yang disebut dalam Guide.xml
1. Status bar iPhone Duo
   Key: iphone_duo_status_bar_icon
2. Persentase baterai
   Key: iphone_duo_battery_percent
3. Rainbow battery
   Key: iphone_duo_battery_rainbow
4. Charging animation
   Key: iphone_duo_charging_anim

Semua switch yang ditampilkan menggunakan defaultValue false.

### Petunjuk integrasi
Guide meminta controller switch disesuaikan dengan ROM masing-masing.

Guide juga memberikan contoh penempatan:
com.android.systemui.statusbar.policy.NetworkTrafficSB
di layout system_icons.xml dengan width wrap_content dan height fill_parent.

### Anomali dokumentasi
- Dependency charging animation menunjuk switch_status_bar_icon, sedangkan key utama fitur adalah iphone_duo_status_bar_icon.
- iphone_duo_charging_anim_title muncul dua kali dengan teks berbeda.
- Referensi iphone_duo_charging_anim_summary digunakan tetapi deklarasinya tidak terlihat pada potongan Guide.
- NetworkTrafficSB harus diperiksa keberadaan kelas dan dependensinya sebelum integrasi.

### Credits
- @aavadaakedavra: display reference.
- @Arsya_SF: smali reference.
- Gemini AI dan Deepseek AI: smali dan perbaikan.

### Kesimpulan
Guide mengindikasikan fitur status bar iPhone Duo mencakup baterai, persentase, Rainbow battery, animasi charging, dan indikator jaringan.
Belum ada fitur yang diintegrasikan ke SystemUI asli.

### Langkah berikutnya
Audit classes.dex milik iPhone Duo untuk menemukan kelas, method, controller, dan implementasi fitur sebenarnya.


## Audit String dan Descriptor iPhone Duo A10 — 17 Desember 2026

### Temuan terverifikasi
- Audit `strings SystemUI/classes.dex` menemukan dua kelas utama:
  - `com/android/systemui/ios/statusbar/IPhoneDuoBatteryView`
  - `com/android/systemui/ios/statusbar/IPhoneDuoNetworkView`
- Simbol terkait baterai:
  - `readBatteryState`
  - `ensureRainbowShaders`
  - `mCharging`, `mPrevCharging`
  - `mRainbowFillShader`, `mRainbowTrackShader`, `mRainbowMatrix`
  - `iphone_duo_battery_percent`
  - `iphone_duo_battery_rainbow`
  - `iphone_duo_charging_anim`
- Simbol terkait jaringan:
  - `getSignalStrength`
  - `calculateSignalLevel`
  - `getStatusbarWifiRes`
  - `getWifiLevelRes`
  - `getWifiNoAvailLevelRes`
  - `getWifiNoAvailRes`
- DEX memuat referensi `BATTERY_CHANGED`, `WifiManager`, `WifiInfo`, dan `SignalStrength`.
- DEX merujuk drawable Wi-Fi dan status jaringan yang sebelumnya ditemukan dalam inventaris.
- Temuan ini berasal dari string DEX. Implementasi metode, alur pemanggilan, dan dependensi belum diverifikasi.

### Keputusan
- Belum mengubah SystemUI asli.
- Audit berikutnya adalah decompile `classes.dex` untuk memeriksa implementasi dua kelas utama.


## Decompile DEX iPhone Duo A10 — 17 Desember 2026

### Hasil terverifikasi
- JADX berhasil decompile `SystemUI/classes.dex`.
- Proses selesai dengan pesan `done`, tanpa error yang terlihat.
- Dua source Java berhasil ditemukan:
  - `IPhoneDuoBatteryView.java`
  - `IPhoneDuoNetworkView.java`
- Direktori hasil:
  `~/yuli-bar/framework-audit/iphone-duo-dex/sources/com/android/systemui/ios/statusbar/`

### Status
- Source kedua kelas tersedia untuk audit.
- Belum ada perubahan pada SystemUI asli.
- Audit implementasi akan dimulai dari kelas baterai.


## Decompile DEX iPhone Duo A10 — 17 Desember 2026

### Hasil terverifikasi
- JADX berhasil decompile `SystemUI/classes.dex`.
- Proses selesai dengan pesan `done`, tanpa error yang terlihat.
- Dua source Java berhasil ditemukan:
  - `IPhoneDuoBatteryView.java`
  - `IPhoneDuoNetworkView.java`
- Direktori hasil:
  `~/yuli-bar/framework-audit/iphone-duo-dex/sources/com/android/systemui/ios/statusbar/`

### Status
- Source kedua kelas tersedia untuk audit.
- Belum ada perubahan pada SystemUI asli.
- Audit implementasi akan dimulai dari kelas baterai.


## Audit Implementasi IPhoneDuoBatteryView — Bagian 1 — 17 Desember 2026

### Identitas kelas
- Source: `IPhoneDuoBatteryView.java`
- Package: `com.android.systemui.ios.statusbar`
- Parent: `android.view.View`
- Implements:
  - `Runnable`
  - `DarkIconDispatcher.DarkReceiver`

### Temuan terverifikasi
- Konstruktor membuat IntentFilter untuk `android.intent.action.BATTERY_CHANGED`.
- Menggunakan Canvas, Paint, Path, RectF, Matrix, dan Shader.
- Menggunakan SweepGradient untuk dukungan shader.
- Path ikon petir dibuat melalui PathParser dari path data.
- Persentase baterai digambar langsung menggunakan Canvas.drawText().
- Indikator baterai digambar menggunakan Canvas.drawArc().
- Memiliki transisi animasi antara ikon petir dan teks persentase.
- Penghitung transisi menggunakan `mTransTick` dengan batas 32 tick.
- Animasi label charging menggunakan `mLabelTick`, dengan batas yang terlihat pada 375, 407, dan 782.
- Memiliki state `mCharging`, `mPrevCharging`, `mShowPercent`, `mRainbowStyle`, dan `mAnimEnabled`.
- Memiliki shader `mRainbowFillShader` dan `mRainbowTrackShader`.
- Mengimpor Settings dan PowerManager; penggunaan aktualnya belum diaudit.

### Batas kesimpulan
- Belum diketahui alur pembacaan level baterai secara lengkap.
- Belum diketahui registrasi dan pelepasan receiver.
- Belum diketahui cara membaca ketiga preference iPhone Duo.
- Belum diketahui siklus hidup Runnable dan animasi.
- Belum ada perubahan pada SystemUI asli.

### Langkah berikutnya
- Audit lanjutan source `IPhoneDuoBatteryView.java`, mulai sekitar baris 281.


## Audit IPhoneDuoBatteryView — Bagian 2 — 17 Desember 2026

### Integrasi Settings
`readBatteryState()` membaca:
- `iphone_duo_battery_percent`, default 1.
- `iphone_duo_charging_anim`, default 0.
- `iphone_duo_battery_rainbow`, default 0.
- Semua menggunakan `Settings.System.getIntForUser(..., -2)`.

### Pembacaan baterai
- Membuat snapshot melalui `context.registerReceiver(null, mBatteryFilter)`.
- Membaca extra `level`, `scale`, dan `plugged`.
- Persentase dihitung dengan `(level * 100) / scale` jika scale positif.
- Charging ditentukan dari `plugged != 0`.
- Power Save Mode diperiksa melalui PowerManager.isPowerSaveMode().

### Rainbow shader
- Membuat dua SweepGradient: fill dan track.
- Menggunakan lima titik warna dengan posisi 0.0, 0.18, 0.36, 0.54, 0.72.
- Shader diputar 136 derajat.
- Rainbow dinonaktifkan saat charging atau Power Save aktif, serta ketika setting rainbow mati.
- Shader dibuat ulang saat pusat koordinat berubah.

### Animasi dan state
- `getAnimatedLevel()` memakai fase 2600 ms dan 5000 ms.
- Perubahan charging dan setting animasi memicu reset/transisi state.
- `mPrevCharging`, `mPrevAnimEnabled`, dan `mPrevShowPercent` dipakai untuk membandingkan state.
- `updateTint()` mengambil tint dari DarkIconDispatcher.
- `onAttachedToWindow()` menambahkan DarkReceiver, menghapus callback lama, lalu memanggil `run()`.
- `onDetachedFromWindow()` menghapus callback dan melepas DarkReceiver.

### Batas kesimpulan
- Mekanisme pembaruan berkala belum terverifikasi.
- Isi lengkap `run()`, `onDraw()`, pengukuran View, dan pemanggilan `readBatteryState()` belum selesai diaudit.
- Belum diketahui bagaimana setting utama `iphone_duo_status_bar_icon` mengendalikan visibilitas View.
- Belum ada perubahan pada SystemUI asli.

### Langkah berikutnya
- Lanjutkan audit source mulai sekitar baris 560 sampai akhir.


## Audit IPhoneDuoBatteryView — Bagian 3 — 17 Desember 2026

### Penggambaran dan ukuran
- `onDraw()` menghitung ukuran berdasarkan lebar dan tinggi View.
- Skala ring: 84% dari dimensi terkecil.
- Pusat ring dihitung dari titik tengah View.
- Urutan gambar: `prepRing()`, `drawRingAnimated()`, `drawTopLabel()`.
- `onMeasure()` menetapkan ukuran persegi.
- Jika tinggi tidak tersedia, ukuran default adalah 24dp.
- `onLayout()` memanggil `updateTint()`.

### Mekanisme Runnable
- `run()` memanggil `readBatteryState()` setiap 125 tick.
- Saat kondisi stabil, interval `postDelayed()` adalah 250 ms.
- Saat charging dengan animasi aktif atau transisi belum selesai, interval adalah 24 ms.
- `invalidate()` dipanggil untuk meminta penggambaran ulang.
- Callback lama dihapus dengan `removeCallbacks(this)` sebelum dijadwalkan kembali.
- Animasi charging menggunakan penghitung `mAnimStep` dengan batas 90.
- Animasi label menggunakan `mLabelTick` dengan batas 814.
- Transisi label menggunakan `mTransTick` dengan batas 32.

### Status audit Battery View
- Konstruktor dan struktur kelas telah diperiksa.
- Penggambaran ring, teks persentase, dan ikon petir telah diperiksa.
- Pembacaan Settings dan status baterai telah diperiksa.
- Rainbow shader dan warna telah diperiksa.
- DarkIconDispatcher telah diperiksa.
- Siklus Runnable dan interval pembaruan telah diperiksa.
- Belum dilakukan pengujian runtime atau integrasi ke ROM target.

### Kesimpulan sementara
IPhoneDuoBatteryView merupakan custom View mandiri dengan mekanisme gambar dan animasi berbasis Canvas. Porting membutuhkan integrasi View, siklus Runnable, Settings.System, dan DarkIconDispatcher yang kompatibel dengan SystemUI target.

### Langkah berikutnya
Mulai audit `IPhoneDuoNetworkView.java` dari bagian awal.


## Audit IPhoneDuoNetworkView — Bagian 1 — 17 Desember 2026

### Identitas kelas
- Package: `com.android.systemui.ios.statusbar`
- Parent: `android.view.View`
- Implements:
  - `Runnable`
  - `DarkIconDispatcher.DarkReceiver`

### API Android yang diimpor
- ConnectivityManager
- Network
- NetworkCapabilities
- WifiManager
- SignalStrength
- TelephonyManager
- DarkIconDispatcher

### Komponen indikator
- Wi-Fi dengan level 0–4.
- Wi-Fi tanpa jaringan tersedia.
- Mode pesawat.
- LTE dan LTE+.
- 4G dan 4G+.
- Empat titik indikator sinyal.

### Temuan implementasi
- Menggambar ikon menggunakan Canvas dan Drawable.
- Drawable diberi tint melalui PorterDuff.Mode.SRC_IN.
- Drawable pesawat dan ikon tengah menggunakan cache.
- Transisi ikon tengah menggunakan batas 28 tick.
- Animasi empat titik memakai penghitung 38 tick.
- `getCenterDrawableRes()` memilih ikon berdasarkan Wi-Fi, kondisi jaringan, mode pesawat, serta jenis jaringan seluler.
- Nama resource yang dicari secara dinamis antara lain:
  - `ic_4g_plus_mobiledata`
  - `ic_lte_plus_mobiledata`
  - `ic_4g_mobiledata`
  - `ic_lte_mobiledata`

### Batas kesimpulan
- Belum diketahui implementasi lengkap pengambilan level sinyal.
- Belum diketahui pemantauan perubahan konektivitas.
- Belum diketahui mekanisme polling dan siklus hidup Runnable.
- Belum diperiksa seluruh resource yang dibutuhkan.
- Belum ada perubahan pada SystemUI asli.

### Langkah berikutnya
- Lanjutkan audit `IPhoneDuoNetworkView.java` mulai sekitar baris 281.


## Audit IPhoneDuoNetworkView — Bagian 2 — 17 Desember 2026

### Pemetaan resource
- getNoInternetRes() mencari drawable `ic_no_internet_available`.
- getStatusbarWifiRes() mencari `ic_statusbar_wifi`.
- getWifiLevelRes() memetakan level 0–4 ke `ic_statusbar_wifi_signal_0` sampai `_4`.
- getWifiNoAvailLevelRes() memetakan level 0–4 ke `ic_wifi_signal_0_no_available` sampai `_4`.
- getWifiNoAvailRes() mencari `ic_wifi_signal_no_available`.
- Resource dicari melalui Resources.getIdentifier() dan hasilnya disimpan dalam cache.
- `ic_wifi_signal_no_available` belum terlihat dalam inventaris sumber yang telah diperiksa; perlu verifikasi.

### Pengambilan kondisi jaringan
- readNetworkState() mengatur ulang status jaringan sebelum membaca kondisi terbaru.
- Membaca Settings.System `show_fourg_icon`, default 1.
- Membaca Settings.Global `airplane_mode_on`.
- Menggunakan ConnectivityManager.getActiveNetwork() dan getNetworkCapabilities().
- Capability 16 digunakan untuk memeriksa NET_CAPABILITY_INTERNET.
- Transport 1 digunakan untuk mendeteksi Wi-Fi.
- Transport 0 digunakan untuk mendeteksi jaringan seluler.
- Level Wi-Fi dihitung dengan WifiManager.calculateSignalLevel(RSSI, 5), lalu dibatasi 0–4.
- Level seluler dibaca dari SignalStrength.getLevel(), lalu dibatasi 0–4.
- `getDataNetworkType() == 19` menandai LTE Advanced (LTE+).

### Logika titik sinyal
- Wi-Fi diprioritaskan jika mWifiLevel >= 0.
- Jika Wi-Fi tidak aktif dan data seluler aktif, level titik berasal dari mSignalLevel.
- Jika tidak ada keduanya, level efektif menjadi 0.
- syncAnimationTargets() menyelaraskan target ikon tengah, mode pesawat, dan animasi titik.
- Animasi ikon tengah dan mode pesawat menggunakan 28 tick.
- Animasi titik menggunakan 38 tick.

### Tint dan lifecycle
- updateTint() menggunakan DarkIconDispatcher.getTint().
- onDarkChanged() memperbarui dark rect, intensity, dan tint.
- onAttachedToWindow() mendaftarkan DarkReceiver, memperbarui tint, menghapus callback lama, lalu memanggil run().
- onDetachedFromWindow() menghapus callback dan melepas DarkReceiver.
- readNetworkState() menangkap Throwable tanpa logging; penyebab kegagalan tidak terlihat.

### Batas kesimpulan
- Interval polling belum diketahui.
- Belum diperiksa implementasi run() dan onDraw() secara lengkap.
- Ketersediaan `ic_wifi_signal_no_available` belum terverifikasi.
- Belum ada perubahan pada SystemUI asli.

### Langkah berikutnya
- Audit lanjutan IPhoneDuoNetworkView.java mulai sekitar baris 561.


## Audit IPhoneDuoNetworkView — Bagian 3 — 17 Desember 2026

### Ukuran dan tampilan
- onDraw() menggambar ikon tengah dan indikator bawah.
- onLayout() memperbarui tint.
- onMeasure() menetapkan ukuran persegi berdasarkan tinggi yang diterima.
- Jika tinggi tidak tersedia, ukuran default adalah 24dp.

### Mekanisme Runnable dan polling
- run() memeriksa apakah animasi tengah, bawah, atau titik masih berjalan.
- Ketika animasi berjalan, readNetworkState() dipanggil setiap 30 siklus polling.
- Ketika animasi selesai, readNetworkState() dipanggil setiap siklus.
- Setiap siklus menaikkan animation step, memanggil invalidate(), dan menjadwalkan callback berikutnya.
- Selama animasi berlangsung, callback dijadwalkan dengan postDelayed(..., 16L).
- Setelah animasi selesai, callback dijadwalkan dengan postDelayed(..., 400L).
- Dengan interval 16ms dan pemeriksaan setiap 30 siklus, pembacaan jaringan selama animasi berlangsung secara nominal sekitar 480ms sekali.
- Setelah animasi selesai, pembacaan jaringan dilakukan sekitar 400ms sekali.
- Animasi titik mencapai 38 tick.
- Animasi ikon tengah dan mode pesawat mencapai 28 tick.

### Kesimpulan audit Network View
- Kelas menangani pemilihan ikon Wi-Fi, LTE/4G, LTE+/4G+, dan mode pesawat.
- Kelas membaca level sinyal Wi-Fi dan seluler.
- Kelas memeriksa kapabilitas internet jaringan aktif.
- Kelas mendukung tint melalui DarkIconDispatcher.
- Kelas menggambar indikator empat titik dengan animasi.
- Kelas mengelola callback melalui onAttachedToWindow() dan onDetachedFromWindow().
- Audit pembacaan sumber Java IPhoneDuoNetworkView telah selesai.

### Hal yang masih harus diverifikasi sebelum porting
- Ketersediaan seluruh drawable yang diminta oleh getIdentifier().
- Kesesuaian API dan permission jaringan pada SystemUI ROM target.
- Kompatibilitas Settings key dan layanan Android 17.
- Kesesuaian ukuran, posisi, dan urutan View dengan SystemUI target.
- Integrasi dengan kelas baterai dan controller pengaturan.
- Belum ada perubahan pada SystemUI asli.

### Langkah berikutnya
- Audit struktur resource dan layout iPhone Duo, lalu cocokkan dengan SystemUI Project Infinity X Android 17.


## Audit Daftar Drawable yang Dipanggil Java — 17 Desember 2026

### Metode
- Memindai kedua file Java hasil dekompilasi:
  - IPhoneDuoBatteryView.java
  - IPhoneDuoNetworkView.java
- Mengambil seluruh string dengan pola `ic_*`.
- Mengurutkan dan menghilangkan duplikasi.

### Hasil
Ditemukan 17 nama drawable yang dipanggil kelas iPhone Duo:

1. ic_4g_mobiledata
2. ic_4g_plus_mobiledata
3. ic_lte_mobiledata
4. ic_lte_plus_mobiledata
5. ic_no_internet_available
6. ic_statusbar_airplane
7. ic_statusbar_wifi
8. ic_statusbar_wifi_signal_0
9. ic_statusbar_wifi_signal_1
10. ic_statusbar_wifi_signal_2
11. ic_statusbar_wifi_signal_3
12. ic_statusbar_wifi_signal_4
13. ic_wifi_signal_0_no_available
14. ic_wifi_signal_1_no_available
15. ic_wifi_signal_2_no_available
16. ic_wifi_signal_3_no_available
17. ic_wifi_signal_4_no_available
18. ic_wifi_signal_no_available

### Catatan pencocokan
- Inventaris sumber sebelumnya memuat 12 drawable.
- Lima nama belum ditemukan dalam inventaris:
  - ic_4g_mobiledata
  - ic_4g_plus_mobiledata
  - ic_lte_mobiledata
  - ic_lte_plus_mobiledata
  - ic_wifi_signal_no_available
- Keberadaan kelima resource tersebut di lokasi lain belum diperiksa.
- Daftar hasil pemindaian menunjukkan 18 nama unik, bukan 17; jumlah dikoreksi berdasarkan daftar aktual.

### Status
- Belum ada resource yang ditambahkan atau diubah.
- Belum ada perubahan pada SystemUI asli.
- Kelengkapan drawable belum dapat dinyatakan terpenuhi.

### Langkah berikutnya
- Verifikasi langsung seluruh file drawable dalam folder sumber iPhone Duo dan cari lima nama yang belum ditemukan.


## Verifikasi Ulang Drawable iPhone Duo — 17 Desember 2026

### Metode
- Memeriksa seluruh file di `DEEPSEEK_CONTEXT/IPHONE_DUO/SystemUI`.
- Mencari lima nama resource yang sebelumnya belum ditemukan.

### Hasil terverifikasi
- Ditemukan 14 file drawable XML.
- Ditemukan 1 file layout `system_icons.xml`.
- `ic_wifi_signal_no_available.xml` ternyata tersedia dan sebelumnya terlewat dari inventaris awal.
- Seluruh kebutuhan drawable Wi-Fi, airplane, dan no-internet telah ditemukan.

### Empat drawable yang belum ditemukan
1. `ic_4g_mobiledata`
2. `ic_4g_plus_mobiledata`
3. `ic_lte_mobiledata`
4. `ic_lte_plus_mobiledata`

### Status
- Kebutuhan drawable yang teridentifikasi: 18 nama unik.
- Drawable yang tersedia: 14.
- Drawable yang belum ditemukan: 4.
- Belum ada pembuatan atau perubahan resource.
- Belum ada perubahan pada SystemUI asli.

### Langkah berikutnya
- Audit isi `SystemUI/res/layout/system_icons.xml` untuk memahami susunan dan integrasi komponen iPhone Duo.


## Audit Layout system_icons.xml iPhone Duo — 17 Desember 2026

### Struktur root
- Root adalah LinearLayout.
- ID root: system_icons.
- Gravity: end|center.
- Width dan height: fill_parent.

### Kelompok tampilan bawaan — HideLayout
- Class: com.android.systemui.ios.statusbar.utils.HideLayout.
- Orientation horizontal.
- Width 0dp dengan weight 1.
- Key: iphone_duo_status_bar_icon.
- Berisi StatusIconContainer dengan ID statusIcons.
- StatusIconContainer menggunakan paddingEnd signal_cluster_battery_padding.
- Berisi BatteryMeterView dengan ID battery.

### Kelompok tampilan iPhone Duo — ShowLayout
- Class: com.android.systemui.ios.statusbar.utils.ShowLayout.
- Orientation horizontal.
- Width wrap_content.
- Key: iphone_duo_status_bar_icon.
- Berisi NetworkTrafficSB.
- Berisi FrameLayout yang menampung:
  - IPhoneDuoNetworkView.
  - IPhoneDuoBatteryView dengan ID battery.

### Temuan dan risiko integrasi
- HideLayout dan ShowLayout adalah kelas khusus yang implementasinya belum diaudit.
- Kedua kelompok menggunakan key yang sama untuk mekanisme pergantian tampilan.
- ID battery muncul pada BatteryMeterView dan IPhoneDuoBatteryView dalam kelompok berbeda.
- Ketersediaan NetworkTrafficSB pada ROM target belum diverifikasi.
- Perubahan posisi StatusIconContainer berpotensi memengaruhi susunan ikon sistem dan harus dicocokkan dengan layout asli.
- Layout sumber belum boleh disalin langsung ke SystemUI target.

### Status
- Struktur system_icons.xml telah diperiksa.
- Belum ada perubahan XML atau APK SystemUI asli.

### Langkah berikutnya
- Audit implementasi HideLayout dan ShowLayout serta dependensinya pada DEX sumber iPhone Duo.


## Audit Inventaris DEX dan Dependensi Layout — 17 Desember 2026

### Hasil inventaris
- Hanya ditemukan satu file DEX:
  `SystemUI/classes.dex`
- Tidak ditemukan file JAR atau APK tambahan di dalam direktori SystemUI.
- Struktur resource yang tersedia:
  - SystemUI/res/drawable
  - SystemUI/res/layout
- Tidak ditemukan direktori source atau smali tambahan dalam struktur yang diperiksa.

### Pencarian kelas pendukung
- Pencarian strings pada classes.dex sebelumnya tidak menemukan:
  - HideLayout
  - ShowLayout
  - iphone_duo_status_bar_icon
  - SystemSettingSwitchPreference
- Implementasi HideLayout dan ShowLayout belum tersedia dalam paket sumber yang diperiksa.
- Belum dapat dipastikan apakah kelas tersebut berasal dari ROM sumber, framework tambahan, atau dependensi eksternal.

### Kesimpulan sementara
- Paket iPhone Duo yang tersedia belum cukup untuk membuktikan implementasi lengkap layout pergantian tampilan.
- Jangan menyalin system_icons.xml secara langsung ke SystemUI target.
- Perlu audit kelas-kelas yang benar-benar terdapat dalam DEX dan pencarian dependensi pada SystemUI target.

### Status
- Tidak ada perubahan pada APK, DEX, Smali, atau XML asli.

### Langkah berikutnya
- Inventaris kelas dalam classes.dex untuk mengetahui seluruh komponen iPhone Duo yang benar-benar disertakan.


## Inventaris Seluruh Kelas Java iPhone Duo — 17 Desember 2026

### Metode
- Memeriksa seluruh file Java hasil dekompilasi classes.dex.

### Hasil
Hanya ditemukan dua kelas:
1. com/android/systemui/ios/statusbar/IPhoneDuoBatteryView.java
2. com/android/systemui/ios/statusbar/IPhoneDuoNetworkView.java

### Kesimpulan
- Battery View dan Network View tersedia dalam DEX sumber.
- HideLayout dan ShowLayout tidak ditemukan dalam hasil dekompilasi.
- Controller pengaturan tidak ditemukan dalam hasil dekompilasi.
- NetworkTrafficSB tidak ditemukan dalam hasil dekompilasi.
- Implementasi komponen pendukung masih harus dicari pada SystemUI target.

### Status
- Audit daftar kelas Java selesai.
- Belum ada modifikasi SystemUI asli.

### Langkah berikutnya
- Cari definisi dan penggunaan HideLayout, ShowLayout, serta NetworkTrafficSB di hasil dekompilasi SystemUI Project Infinity X.


## Audit Awal Dependensi pada SystemUI Target — 17 Desember 2026

### Lokasi pemeriksaan
- Hasil dekompilasi: ~/yuli-bar/SystemUI_decompiled
- Direktori yang diperiksa: smali* dan res.

### Hasil pencarian awal
Pola pencarian:
- HideLayout
- ShowLayout
- NetworkTrafficSB
- iphone_duo_status_bar_icon

Enam file yang muncul berada di:
`smali_classes3/com/android/wm/shell/compatui/`

### Verifikasi false positive
- Pemeriksaan baris yang cocok menunjukkan kata ShowLayout hanya muncul sebagai bagian dari nama metode `eligibleToShowLayout()`.
- Contoh: `eligibleToShowLayout()Z`.
- Kecocokan tersebut tidak membuktikan adanya kelas ShowLayout iPhone Duo.

### Kesimpulan sementara
- HideLayout belum ditemukan.
- ShowLayout belum ditemukan.
- NetworkTrafficSB belum ditemukan.
- iphone_duo_status_bar_icon belum ditemukan.
- Pencarian awal belum cukup untuk menyimpulkan ketiadaan kelas karena pola pencarian dapat menghasilkan false positive.

### Status
- Tidak ada perubahan Smali, XML, resource, atau APK.

### Langkah berikutnya
- Lakukan pencarian berdasarkan nama file Smali dan descriptor kelas yang tepat di seluruh direktori hasil dekompilasi.


## Verifikasi Descriptor Kelas Pendukung — 17 Desember 2026

### Metode
- Mencari nama file Smali secara langsung.
- Mencari deklarasi `.class` dengan descriptor HideLayout, ShowLayout, dan NetworkTrafficSB.

### Hasil
Kedua pencarian tidak menghasilkan keluaran.

### Kesimpulan
Dalam direktori Smali SystemUI target yang diperiksa:
- HideLayout belum ditemukan.
- ShowLayout belum ditemukan.
- NetworkTrafficSB belum ditemukan.

Hasil ini memperkuat dugaan bahwa ketiga kelas merupakan dependensi eksternal yang belum tersedia pada ROM target. Pemeriksaan resource dan konfigurasi XML masih diperlukan.

### Status
- Tidak ada perubahan pada SystemUI asli.

### Langkah berikutnya
- Periksa apakah resource XML SystemUI target mereferensikan kelas atau komponen tersebut.


## Audit Referensi XML Dependensi — 17 Desember 2026

### Metode
Pencarian seluruh file XML di direktori `res` SystemUI target terhadap:
- HideLayout
- ShowLayout
- NetworkTrafficSB
- iphone_duo_status_bar_icon

### Hasil
Tidak ditemukan kecocokan.

### Kesimpulan
Keempat nama tersebut tidak ditemukan dalam XML resource SystemUI target. Dikombinasikan dengan audit deklarasi kelas sebelumnya, ketiga kelas pendukung belum teridentifikasi pada SystemUI target.

Belum dapat disimpulkan bahwa dependensi tidak tersedia di seluruh ROM, karena komponen mungkin berada di framework atau aplikasi lain.

### Status
Tidak ada perubahan pada APK, Smali, maupun resource SystemUI.

### Langkah berikutnya
Audit pemanggilan dan referensi kelas pendukung di seluruh Smali untuk memastikan tidak ada bentuk dependensi lain yang terlewat.


## Audit Referensi Smali Menyeluruh — 17 Desember 2026

### Metode
Pencarian seluruh direktori smali* terhadap:
- HideLayout
- ShowLayout
- NetworkTrafficSB
- iphone_duo_status_bar_icon

### Hasil
Ditemukan beberapa kecocokan pada package:
com/android/wm/shell/compatui/

Seluruh kecocokan merupakan metode:
eligibleToShowLayout()Z

Kata ShowLayout hanya merupakan bagian dari nama metode eligibleToShowLayout, bukan descriptor atau referensi kelas ShowLayout.

Tidak ditemukan referensi aktual terhadap:
- HideLayout
- ShowLayout
- NetworkTrafficSB
- iphone_duo_status_bar_icon

### Kesimpulan
Audit Smali, deklarasi kelas, dan XML sejauh ini konsisten: ketiga kelas pendukung belum ditemukan pada SystemUI target.

### Status
Tidak ada perubahan pada SystemUI.

### Langkah berikutnya
Audit struktur package dan kelas status bar target untuk menentukan titik integrasi yang sesuai sebelum merancang adaptasi komponen iPhone Duo.


## Audit PhoneStatusBarView — 17 Desember 2026

### Lokasi
smali_classes2/com/android/systemui/statusbar/phone/PhoneStatusBarView.smali

### Identitas
- Class: com.android.systemui.statusbar.phone.PhoneStatusBarView
- Superclass: android.widget.FrameLayout
- Implements: com.android.systemui.statusbar.CommandQueue$Callbacks

### Field penting
- mCommandQueue
- mDisplayCutout
- mCutoutSpace
- mStatusBarPaddingStart
- mStatusBarPaddingEnd
- mStatusBarPaddingTop
- mTouchableRegion
- mTouchEventHandler

### Metode penting yang ditemukan
- onFinishInflate()
- onAttachedToWindow()
- onDetachedFromWindow()
- onConfigurationChanged()
- updateCutoutLocation()
- updateSafeInsets()
- updateStatusBarHeight()
- updateDisplayParameters()

### Analisis
PhoneStatusBarView merupakan FrameLayout utama untuk area status bar. Struktur field dan metodenya menunjukkan tanggung jawab terhadap lifecycle view, insets, cutout, ukuran, serta interaksi sentuh.

Belum ada bukti dari inventaris ini bahwa kelas tersebut mengelola penggambaran ikon jaringan atau baterai secara langsung.

### Keputusan
Jangan mengubah PhoneStatusBarView sebelum controller dan hierarki layout diperiksa. Kandidat audit berikutnya adalah PhoneStatusBarViewController.

### Status
Audit saja. Tidak ada modifikasi SystemUI.


## Audit PhoneStatusBarViewController — 17 Desember 2026

### Lokasi
smali_classes2/com/android/systemui/statusbar/phone/PhoneStatusBarViewController.smali

### Identitas
- Class: com.android.systemui.statusbar.phone.PhoneStatusBarViewController
- Superclass: com.android.systemui.util.ViewController
- Implements: com.android.systemui.tuner.TunerService$Tunable

### Field penting
- centralSurfaces
- clock
- clockCenter
- clockRight
- darkIconDispatcher
- startSideContainer
- endSideContainer
- resources
- tunerService
- statusBarWindowStateController
- shadeController
- viewUtil

### Metode penting
- onInit()
- onTuningChanged(String, String)
- onViewAttached()
- onViewDetached()
- updateStartSideContainerHoverListener()

### Analisis
Controller ini memiliki referensi terhadap Clock, kontainer sisi awal dan akhir status bar, DarkIconDispatcher, serta TunerService.

onViewAttached dan onViewDetached merupakan kandidat penting untuk audit lifecycle. onTuningChanged perlu diperiksa untuk memahami mekanisme konfigurasi yang sudah tersedia.

Inventaris nama dan tipe belum cukup untuk menentukan titik pemasangan komponen iPhone Duo. Implementasi metode harus diperiksa sebelum mengambil keputusan.

### Keputusan
PhoneStatusBarViewController menjadi salah satu kandidat utama untuk audit integrasi berikutnya. Belum ada perubahan Smali atau XML.

### Status
Audit struktur kelas selesai.


## Audit Implementasi PhoneStatusBarViewController.onViewAttached — 17 Desember 2026

### Metode
Memeriksa implementasi Smali baris 346–727.

### Temuan terverifikasi

1. Clock
- Mengambil tiga Clock melalui requireViewById().
- ID: 0x7f0b0234, 0x7f0b023a, 0x7f0b0240.
- Menyimpan referensi ke clock, clockCenter, dan clockRight.

2. DarkIconDispatcher
- Mendaftarkan ketiga Clock menggunakan addDarkReceiver().

3. Kontainer status bar
- endSideContainer menggunakan ID 0x7f0b0958.
- startSideContainer menggunakan ID 0x7f0b08cf.

4. Interaksi
- Memasang hover listener pada endSideContainer.
- Memasang touch atau mouse listener sesuai konfigurasi.
- Memanggil updateStartSideContainerHoverListener().

5. Lifecycle dan konfigurasi
- Menghubungkan StatusBarLongPressGestureDetector.
- Mendaftarkan ConfigurationController listener.
- Mengaktifkan ScopedUnfoldTransitionProgressProvider jika tersedia.

6. TunerService
Mendaftarkan tiga key:
- system:statusbar_extra_padding_start
- system:statusbar_extra_padding_top
- system:statusbar_extra_padding_end

### Analisis
PhoneStatusBarViewController mengelola Clock, kontainer sisi kiri dan kanan, interaksi pengguna, konfigurasi, dan padding status bar.

Belum ditemukan bukti bahwa controller ini secara langsung mengelola tampilan ikon jaringan atau baterai.

### Keputusan
Jangan mengubah controller ini dahulu. Perlu memeriksa layout asli dan identitas resource dari kedua kontainer untuk menentukan titik integrasi yang paling aman.

### Status
Audit selesai. Tidak ada modifikasi SystemUI.


## Identifikasi Resource Kontainer Status Bar — 17 Desember 2026

### Sumber
res/values/public.xml

### Hasil verifikasi
ID 0x7f0b08cf:
- type: id
- name: status_bar_start_side_content

ID 0x7f0b0958:
- type: id
- name: system_icons

### Hubungan dengan controller
- startSideContainer mengambil status_bar_start_side_content.
- endSideContainer mengambil system_icons.

### Analisis
Resource system_icons merupakan kontainer sisi kanan yang diambil PhoneStatusBarViewController.

Nama ini sama dengan ID root yang digunakan dalam layout referensi iPhone Duo.

Hal tersebut menunjukkan adanya kesamaan target kontainer, tetapi belum membuktikan bahwa hierarki dan isi layout kompatibel.

### Keputusan
Periksa layout asli yang mendefinisikan system_icons sebelum menentukan strategi adaptasi.

### Status
Identifikasi resource selesai. Tidak ada modifikasi SystemUI.


## Audit Layout Asli system_icons.xml — 17 Desember 2026

### Lokasi
res/layout/system_icons.xml

### Struktur terverifikasi
Root:
- LinearLayout
- ID: system_icons
- gravity: center_vertical
- width: wrap_content
- height: wrap_content
- Padding top/bottom/start/end memakai resource ROM.

Child pertama:
- StatusIconContainer
- ID: statusIcons
- width: 0dp
- height: wrap_content
- weight: 1.0
- paddingEnd: signal_cluster_battery_padding

Child kedua:
- AlphaOptimizedLinearLayout
- ID: right_clock_layout
- berisi Clock dengan ID clock_right
- Clock visibility: gone
- ukuran: wrap_content

### Perbandingan dengan referensi iPhone Duo
Layout referensi menggunakan HideLayout dan ShowLayout, NetworkTrafficSB, IPhoneDuoNetworkView, serta IPhoneDuoBatteryView.

Layout asli ROM tidak memiliki wrapper tersebut pada file yang diperiksa. BatteryMeterView juga tidak ditemukan di system_icons.xml asli.

ROM memiliki right_clock_layout yang tidak tampak pada layout referensi.

### Keputusan
Jangan mengganti system_icons.xml secara langsung dengan layout referensi.
Adaptasi harus mempertahankan StatusIconContainer, right_clock_layout, padding, dan perilaku bawaan ROM.

### Status
Audit layout selesai. Tidak ada modifikasi resource.

### Langkah berikutnya
Audit keyguard_status_bar.xml untuk memastikan penggunaan system_icons di konteks keyguard tidak terganggu oleh rencana integrasi.


## Audit keyguard_status_bar.xml — 17 Desember 2026

### Lokasi
res/layout/keyguard_status_bar.xml

### Struktur terverifikasi
Root:
- KeyguardStatusBarView
- ID: keyguard_header

Komponen:
- status_icon_area
- sign_out_button_container
- user_switcher_container
- system_icons_container
- multi_user_avatar
- cutout_space_view
- keyguard_carrier_text

### Temuan penting
system_icons_container menggunakan:
- FrameLayout
- ID: system_icons_container
- Include: @layout/system_icons

Dengan demikian, system_icons.xml digunakan kembali oleh layout keyguard.

### Dampak terhadap rencana port
Perubahan system_icons.xml berpotensi memengaruhi:
1. Status bar utama.
2. Area ikon pada layar kunci.

Integrasi iPhone Duo harus mempertimbangkan kedua konteks tersebut agar tampilan keyguard, avatar, user switcher, dan carrier text tetap berfungsi.

### Keputusan
Jangan menganggap system_icons.xml hanya digunakan oleh status bar utama. Kompatibilitas keyguard wajib dipertahankan.

### Status
Audit selesai. Tidak ada perubahan XML atau Smali.

### Langkah berikutnya
Cari seluruh layout XML yang meng-include system_icons untuk memetakan semua pemakainya.


## Audit seluruh pemakai system_icons.xml — 17 Desember 2026

### Perintah
grep -RInE 'layout="@layout/system_icons"|layout="@[0-9a-fA-F]+/system_icons"|@layout/system_icons' res --include='*.xml'

### Hasil terverifikasi
Ditemukan tepat dua pemakai:
1. res/layout/status_bar.xml — status bar utama.
2. res/layout/keyguard_status_bar.xml — status bar layar kunci.

Tidak ditemukan pemakai lain melalui pencarian XML tersebut.

### Kesimpulan
system_icons.xml merupakan layout bersama untuk status bar utama dan keyguard.

### Keputusan integrasi
- Pertahankan kompatibilitas kedua pemakai.
- Jangan mengganti system_icons.xml secara langsung tanpa mempertimbangkan kedua konteks.
- Belum ada perubahan XML atau Smali.

### Langkah berikutnya
Audit status_bar.xml untuk memahami struktur induk dan posisi system_icons dalam status bar utama.


## Audit status_bar.xml — 17 Desember 2026

### Lokasi
res/layout/status_bar.xml

### Root
com.android.systemui.statusbar.phone.PhoneStatusBarView

### Struktur terverifikasi

1. notification_lights_out
2. status_bar_contents
   - status_bar_start_side_container
   - status_bar_start_side_content
   - status_bar_start_side_except_heads_up
   - operator_name_stub
   - statusbar_logo (LogoImageView)
   - clock
   - start_side_notif_and_chip_container
   - notification_icon_area
   - cutout_space_view
   - status_bar_end_side_container
   - status_bar_end_side_content
     - network_traffic_holder
     - NetworkTraffic
     - user_switcher_container
     - include @layout/system_icons
     - statusbar_logo_right (LogoImageViewRight)
3. centered_area
   - clock_center
4. BatteryBarController
   - ID battery_bar

### Temuan penting
- system_icons berada di dalam status_bar_end_side_content.
- NetworkTraffic berada sebelum system_icons.
- Layout memiliki komponen kustom Infinity X.
- Terdapat clock di sisi kiri dan clock_center; layout system_icons sebelumnya juga memiliki clock_right.
- BatteryBarController berada langsung di root PhoneStatusBarView.

### Keputusan integrasi
Jangan mengganti seluruh status_bar.xml dengan layout referensi iPhone Duo.
Pertahankan struktur Infinity X, termasuk:
- NetworkTraffic
- LogoImageView dan LogoImageViewRight
- clock dan clock_center
- user_switcher_container
- BatteryBarController
- notification_icon_area
- cutout_space_view

Integrasi harus dilakukan dengan mempertimbangkan struktur induk yang sudah ada.

### Status
Audit selesai. Tidak ada perubahan XML atau Smali.

### Langkah berikutnya
Audit ID dan fungsi komponen BatteryBarController serta hubungan layout dengan controller status bar.


## Audit struktur BatteryBarController — 17 Desember 2026

### Lokasi
smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali

### Deklarasi kelas
- Class: com.android.systemui.infinity.batterybar.BatteryBarController
- Superclass: android.widget.LinearLayout
- Implements: TunerService.Tunable

### Field terverifikasi
- isVertical:Z
- mAttached:Z
- mBatteryCharging:Z
- mBatteryLevel:I
- mIntentReceiver
- mLocation:I
- mStyle:I
- mThickness:I

### Metode terverifikasi
- constructor(Context, AttributeSet)
- addBars()
- configThickness()
- onAttachedToWindow()
- onConfigurationChanged(Configuration)
- onDetachedFromWindow()
- onTuningChanged(String, String)

### Kesimpulan
BatteryBarController merupakan komponen baterai kustom Infinity X yang terhubung ke TunerService.
Komponen ini memiliki state baterai, orientasi, lokasi, gaya, dan ketebalan.

Belum disimpulkan mekanisme penggambaran maupun nama preferensinya karena isi metode belum diaudit.

### Keputusan
Pertahankan BatteryBarController selama proses porting iPhone Duo sampai dependensi dan perilakunya dipahami.

### Status
Audit deklarasi kelas selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit metode addBars() untuk mengetahui cara pembuatan dan pengaturan tampilan battery bar.


## Audit BatteryBarController.addBars() — 17 Desember 2026

### Lokasi
smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali

### Temuan terverifikasi

1. addBars() memanggil removeAllViews() terlebih dahulu.
2. Jika mLocation == 0, metode langsung selesai.
3. Jika lokasi bukan 0, configThickness() dipanggil.
4. Membaca SharedPreferences:
   - File: status_bar
   - Key: last_battery_level
   - Default: 50
5. Nilai disimpan ke mBatteryLevel.

### Pembuatan BatteryBar
- mStyle == 0: membuat satu BatteryBar.
- mStyle == 1: membuat dua BatteryBar.
- mStyle == 2: membuat satu BatteryBar dengan rotasi 180 derajat.
- Nilai lain: tidak membuat BatteryBar.

Setiap konstruktor BatteryBar menerima:
- Battery level
- Context
- Battery charging state
- Orientasi vertikal

LayoutParams menggunakan width dan height -1 serta weight 1.0.

Pada style 1, orientasi vertikal menentukan urutan penambahan kedua view dan rotasi salah satunya.

### Kesimpulan
BatteryBarController membangun BatteryBar secara dinamis berdasarkan mLocation dan mStyle.
Komponen ini tidak boleh dihapus atau ditimpa saat integrasi iPhone Duo.

Arti seluruh nilai mLocation dan mStyle belum dipastikan.

### Status
Audit addBars() selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit configThickness() untuk mengetahui bagaimana ketebalan dan dimensi BatteryBar diatur.


## Audit BatteryBarController.configThickness() — 17 Desember 2026

### Lokasi
smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali

### Mekanisme
1. Mengambil DisplayMetrics dari Resources.
2. Membaca density perangkat.
3. Mengambil mThickness.
4. Menghitung ukuran piksel:
   px = (mThickness * density) + 0.5
5. Mengonversi hasil ke integer.
6. Mengambil LayoutParams milik controller.

### Orientasi
- isVertical == true: mengatur width.
- isVertical == false: mengatur height.

### Temuan tambahan
setLayoutParams() dipanggil dua kali dengan dimensi yang sama, berdasarkan urutan Smali yang diperiksa.

### Kesimpulan
Ketebalan Battery Bar dikonversi dari satuan berbasis density ke pixel dan diterapkan sesuai orientasi.

### Keputusan
Pertahankan mekanisme ukuran BatteryBarController saat integrasi iPhone Duo.

### Status
Audit configThickness() selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit onAttachedToWindow() untuk mengetahui lifecycle, penerimaan broadcast baterai, dan registrasi TunerService.


## Audit BatteryBarController.onAttachedToWindow() — 17 Desember 2026

### Lifecycle
- Memanggil superclass onAttachedToWindow().
- Memeriksa mAttached.
- Jika sudah attached, langsung return.
- Jika belum, mengatur mAttached = true.

### Penentuan orientasi
Membaca LayoutParams.height:
- height == -1 (MATCH_PARENT): isVertical = true.
- Selain itu: isVertical = false.

### Broadcast baterai
Membuat IntentFilter untuk:
android.intent.action.BATTERY_CHANGED

Mendaftarkan mIntentReceiver melalui Context.registerReceiver().

### Registrasi TunerService
Mengambil TunerServiceImpl melalui Dependency dan mendaftarkan tiga key:

1. system:statusbar_battery_bar
2. system:statusbar_battery_bar_style
3. system:statusbar_battery_bar_thickness

### Kesimpulan
BatteryBarController menginisialisasi orientasi, receiver baterai, dan pengaturan TunerService ketika dipasang ke window.

### Keputusan integrasi
Pertahankan receiver baterai dan registrasi TunerService Infinity X. Jangan menghapus atau mengganti controller ini saat porting iPhone Duo.

### Status
Audit selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit onDetachedFromWindow() untuk memeriksa pelepasan receiver dan registrasi TunerService.


## Audit BatteryBarController.onDetachedFromWindow() — 17 Desember 2026

### Urutan lifecycle
1. Memanggil superclass onDetachedFromWindow().
2. Memeriksa mAttached.
3. Jika belum attached, langsung return.
4. Mengatur mAttached = false.
5. Mengambil TunerServiceImpl melalui Dependency.
6. Memanggil removeTunable(this).
7. Mengambil Context.
8. Memanggil unregisterReceiver(mIntentReceiver).

### Temuan terverifikasi
Dua registrasi dibersihkan saat view dilepas:
- TunerService listener.
- BroadcastReceiver untuk informasi baterai.

### Kesimpulan
BatteryBarController memiliki mekanisme cleanup lifecycle untuk listener dan receiver baterai.

### Keputusan integrasi
Pertahankan mekanisme cleanup ini. Hindari modifikasi yang menyebabkan receiver atau listener terdaftar berulang maupun tidak dilepas.

### Status
Audit selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit onTuningChanged() untuk memahami reaksi controller terhadap tiga pengaturan status bar battery bar.


## Audit BatteryBarController.onTuningChanged() — 17 Desember 2026

### Lokasi
smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali

### Key TunerService dan perilakunya

1. system:statusbar_battery_bar
   - Mengubah mLocation.
   - Memanggil addBars().

2. system:statusbar_battery_bar_style
   - Mengubah mStyle.
   - Memanggil addBars().

3. system:statusbar_battery_bar_thickness
   - Mengubah mThickness.
   - Memanggil configThickness().

### Nilai default ketika p2 null
- mLocation = 0
- mStyle = 0
- mThickness = 2

Nilai tersebut merupakan default yang digunakan metode onTuningChanged(), bukan bukti default keseluruhan konfigurasi ROM.

### Mekanisme dispatch
Metode menggunakan String.hashCode(), String.equals(), sparse-switch, dan packed-switch untuk menentukan key yang berubah.

### Kesimpulan
BatteryBarController mengelola lokasi, gaya, dan ketebalan melalui tiga key TunerService yang terpisah.

### Keputusan integrasi
- Pertahankan ketiga key TunerService.
- Jangan mengambil alih controller BatteryBarController.
- Hindari konflik pengaturan antara Battery Bar Infinity X dan komponen baterai iPhone Duo.

### Status
Audit onTuningChanged() selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit BatteryBarController$1, yaitu BroadcastReceiver yang menerima BATTERY_CHANGED, untuk mengetahui pembaruan level dan status charging.


## Audit BatteryBarController$1 BroadcastReceiver — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBarController$1.smali

### Temuan terverifikasi

1. Receiver merupakan subclass Android BroadcastReceiver.
2. Memproses action android.intent.action.BATTERY_CHANGED.
3. Membaca Intent extra "level", default 0, lalu menyimpan ke BatteryBarController.mBatteryLevel.
4. Membaca Intent extra "status", default 0.
5. mBatteryCharging bernilai true hanya ketika status == 2 (BATTERY_STATUS_CHARGING). Status selain 2, termasuk FULL, menghasilkan false.
6. Menyimpan level terbaru ke SharedPreferences:
   - File: status_bar
   - Key: last_battery_level
   - Operasi: putInt() lalu commit().

### Batasan yang teramati

Receiver tidak memanggil addBars(), invalidate(), atau metode pembaruan tampilan secara langsung. Receiver hanya memperbarui field controller dan menyimpan level baterai.

Belum dapat disimpulkan bagaimana tampilan BatteryBar diperbarui; kelas BatteryBar perlu diaudit.

### Keputusan integrasi

- Jangan mengambil alih receiver BATTERY_CHANGED milik Infinity X.
- Jangan menggunakan key last_battery_level sebagai penyimpanan komponen iPhone Duo.
- Pertahankan mekanisme BatteryBar Infinity X.
- Audit kelas BatteryBar sebelum menentukan potensi interaksi dengan tampilan baterai Duo.

### Status
Audit BatteryBarController$1 selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit kelas BatteryBar untuk mengetahui mekanisme rendering, pembaruan level, dan animasi charging.


## Inventarisasi kelas BatteryBar — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBar.smali

### Struktur kelas
- Class: com.android.systemui.infinity.batterybar.BatteryBar
- Superclass: android.widget.RelativeLayout
- Implements:
  - android.graphics.drawable.Animatable
  - com.android.systemui.tuner.TunerService$Tunable

### Field penting
- isAnimating, mAttached
- mBatteryBar, mBatteryBarLayout
- mCharger, mChargerLayout
- mBatteryCharging, mBatteryLevel
- mBatteryLowColor, mChargingColor, mColor
- mBlendColor, mBlendColorReversed
- mUseChargingColor, shouldAnimateCharging
- mLocation, vertical
- mIntentReceiver

### Metode yang teridentifikasi
- <clinit>()
- constructor <init>(ILandroid/content/Context;ZZ)
- isRunning()
- onAttachedToWindow()
- onDetachedFromWindow()
- onTuningChanged()
- setProgress$1()
- start()
- stop()

### Kesimpulan sementara
BatteryBar adalah komponen RelativeLayout yang sekaligus mengimplementasikan Animatable dan TunerService.Tunable. Komponen ini memiliki tampilan bar dan charger terpisah serta mendukung pengaturan warna, orientasi, dan animasi.

Inventarisasi nama field dan metode selesai. Implementasi internal belum diaudit.

### Langkah berikutnya
Periksa onAttachedToWindow() untuk memahami inisialisasi tampilan, registrasi receiver, dan aktivasi animasi.

### Status
Belum ada perubahan Smali atau XML.


## Audit BatteryBar.onAttachedToWindow() — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBar.smali

### Inisialisasi tampilan
- Membuat mBatteryBarLayout (LinearLayout).
- Membuat mBatteryBar (View).
- Membuat mChargerLayout (LinearLayout).
- Membuat mCharger (View).
- Charger awalnya disembunyikan (GONE).
- Ketebalan charger dihitung sekitar 4dp berdasarkan density.
- Orientasi vertical menentukan dimensi lebar/tinggi charger.

### BroadcastReceiver
IntentFilter mendaftarkan:
- android.intent.action.BATTERY_CHANGED
- android.intent.action.SCREEN_OFF
- android.intent.action.SCREEN_ON

Receiver didaftarkan melalui Context.registerReceiver() dengan Handler dari View.

### Delapan key TunerService
1. system:statusbar_battery_bar
2. system:statusbar_battery_bar_color
3. system:statusbar_battery_bar_charging_color
4. system:statusbar_battery_bar_battery_low_color
5. system:statusbar_battery_bar_animate
6. system:statusbar_battery_bar_enable_charging_color
7. system:statusbar_battery_bar_blend_color
8. system:statusbar_battery_bar_blend_color_reverse

### Kesimpulan
BatteryBar membuat tampilan bar dan charger secara programatis. Komponen ini mendengarkan perubahan baterai serta status layar, dan mendaftarkan delapan pengaturan TunerService.

BatteryBar memiliki receiver sendiri, terpisah dari BatteryBarController$1. Keduanya mendengarkan BATTERY_CHANGED.

### Keputusan integrasi
Pertahankan kedua mekanisme Infinity X. Jangan menghapus receiver atau mengambil alih delapan key TunerService.

### Batasan
Belum diketahui bagaimana receiver memproses ketiga broadcast dan bagaimana animasi dijalankan.

### Langkah berikutnya
Audit onDetachedFromWindow() untuk memastikan pembersihan receiver dan listener TunerService.

### Status
Audit selesai. Tidak ada perubahan Smali atau XML.


## Audit BatteryBar.onDetachedFromWindow() — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBar.smali

### Urutan lifecycle
1. Memanggil superclass onDetachedFromWindow().
2. Memeriksa mAttached.
3. Jika belum attached, metode langsung return.
4. Mengubah mAttached menjadi false.
5. Mengambil TunerServiceImpl melalui Dependency.
6. Memanggil removeTunable(this).
7. Mengambil mIntentReceiver.
8. Memanggil Context.unregisterReceiver().

### Kesimpulan
BatteryBar melepaskan listener TunerService dan BroadcastReceiver ketika dilepas dari window. Pemeriksaan mAttached mencegah proses cleanup berulang ketika status sudah detached.

### Keputusan integrasi
Pertahankan mekanisme lifecycle dan cleanup asli Infinity X. Jangan mengganti receiver atau menghilangkan removeTunable/unregisterReceiver.

### Status
Audit onDetachedFromWindow() selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit onTuningChanged() untuk mengetahui pemrosesan delapan key pengaturan BatteryBar.


## Audit BatteryBar.onTuningChanged() — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBar.smali

### Delapan key dan field

1. system:statusbar_battery_bar_enable_charging_color
   - Field: mUseChargingColor
   - Fallback parser: true

2. system:statusbar_battery_bar_color
   - Field: mColor
   - Fallback: -0x893edc

3. system:statusbar_battery_bar
   - Field: mLocation
   - Fallback: 0

4. system:statusbar_battery_bar_battery_low_color
   - Field: mBatteryLowColor
   - Fallback: -0x6ffd8

5. system:statusbar_battery_bar_blend_color
   - Field: mBlendColor
   - Fallback parser: true

6. system:statusbar_battery_bar_charging_color
   - Field: mChargingColor
   - Fallback: -0x36f1

7. system:statusbar_battery_bar_blend_color_reverse
   - Field: mBlendColorReversed
   - Fallback parser: false

8. system:statusbar_battery_bar_animate
   - Field: shouldAnimateCharging
   - Fallback parser: true

Catatan: fallback merupakan nilai yang diberikan kepada parser ketika nilai pengaturan tidak tersedia, bukan bukti default global ROM.

### Mekanisme animasi

Setelah pemrosesan key, metode memeriksa:
- mLocation > 0
- shouldAnimateCharging == true
- mBatteryCharging == true
- mBatteryLevel < 100

Jika seluruh kondisi terpenuhi, memanggil start().
Jika tidak, memanggil stop().

Setelah itu setProgress$1(mBatteryLevel) selalu dipanggil.

### Kesimpulan
onTuningChanged() menangani konfigurasi warna, blending, lokasi, charging color, dan animasi. Metode juga mengatur animasi berdasarkan kondisi baterai serta memperbarui progress tampilan.

### Keputusan integrasi
Pertahankan delapan key dan seluruh alur onTuningChanged(). Jangan mengambil alih pengaturan BatteryBar Infinity X dengan komponen iPhone Duo.

### Status
Audit onTuningChanged() selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit setProgress$1() untuk mengetahui mekanisme rendering progress, warna, dan orientasi BatteryBar.


## Audit BatteryBar.setProgress$1() — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBar.smali
Metode: setProgress$1(I)V

### Perhitungan progress
- Vertical: mengubah tinggi mBatteryBarLayout.
- Horizontal: mengubah lebar mBatteryBarLayout.
- Rumus: ukuran container x level baterai / 100.
- Menggunakan pembulatan +0.5 sebelum konversi integer.

### Prioritas warna charging
Jika mBatteryCharging dan mUseChargingColor sama-sama true, warna menggunakan mChargingColor.

### Mode blending
Jika mBlendColor true:
- Interpolasi HSV antara mColor dan mBatteryLowColor.
- mBlendColorReversed menentukan arah interpolasi hue.
- Alpha kedua warna ikut diinterpolasi.

### Mode tanpa blending
Jika mBlendColor false:
- Level > 20: mColor.
- Level <= 20: mBatteryLowColor.

### Penerapan warna
Warna hasil kalkulasi diterapkan ke:
- mBatteryBar melalui setBackgroundColor().
- mCharger melalui setBackgroundColor().

### Kesimpulan
setProgress$1() mengatur ukuran progress sesuai level baterai dan menghitung warna berdasarkan charging, blending, dan ambang baterai rendah.

### Keputusan integrasi
Pertahankan algoritma progress dan warna BatteryBar Infinity X. Komponen iPhone Duo harus menjadi tampilan terpisah dan tidak mengambil alih mekanisme BatteryBar.

### Status
Audit setProgress$1() selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit metode start() dan stop() untuk mengetahui mekanisme animasi charging BatteryBar.


## Audit BatteryBar.start() dan stop() — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBar.smali

### Metode start()
- Memeriksa shouldAnimateCharging.
- Jika false, metode langsung berhenti.
- Menggunakan android.view.animation.TranslateAnimation.
- Durasi animasi 1000 ms.
- Repeat count -1 (berulang tanpa batas).
- Menggunakan AccelerateInterpolator.
- Animasi diterapkan pada mChargerLayout.
- Visibilitas mChargerLayout diubah menjadi VISIBLE.
- isAnimating diatur true.
- Orientasi vertical true menggunakan pergerakan sumbu Y.
- Orientasi vertical false menggunakan pergerakan sumbu X.

### Metode stop()
- Memanggil clearAnimation() pada mChargerLayout.
- Mengubah visibilitas mChargerLayout menjadi GONE.
- Mengatur isAnimating menjadi false.

### Temuan tambahan
- Mekanisme animasi menggunakan TranslateAnimation, bukan Handler atau Runnable.
- start() tidak memeriksa isAnimating sebelum membuat dan menjalankan animasi baru.
- stop() menghentikan animasi melalui clearAnimation().

### Kesimpulan integrasi
Pertahankan animasi charging BatteryBar Infinity X.
Animasi iPhone Duo harus memakai View dan mekanisme terpisah agar tidak mengambil alih atau mengganggu BatteryBar.

### Status
Audit start() dan stop() selesai.
Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit constructor BatteryBar untuk memahami inisialisasi level baterai, orientasi, dan parameter awal View.


## Audit BatteryBar constructor — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBar.smali

### Signature constructor
<init>(ILandroid/content/Context;ZZ)V

Urutan parameter:
- p1: level baterai awal (int).
- p2: Context.
- p3: status charging (boolean).
- p4: orientasi vertical (boolean).

### Inisialisasi field
- mAttached = false.
- mBatteryLevel mula-mula 0, kemudian diisi p1.
- mBatteryCharging mula-mula false, kemudian diisi p3.
- shouldAnimateCharging = true.
- isAnimating = false.
- vertical mula-mula false, kemudian diisi p4.
- Membuat BatteryBar$1 sebagai IntentReceiver.

### Temuan dari bagian onAttachedToWindow yang terlihat
- mBatteryBarLayout dibuat secara programatis.
- mBatteryBar dibuat sebagai View di dalam mBatteryBarLayout.
- mChargerLayout dibuat secara programatis.
- Ketebalan charger dihitung dari 4dp dikalikan density layar.
- Dimensi charger menyesuaikan orientasi vertical.
- mCharger dibuat sebagai View.
- mChargerLayout mula-mula disetel GONE.

### Kesimpulan
Constructor menerima level baterai, status charging, dan orientasi dari pemanggil. Constructor tidak membaca status baterai secara langsung.

Komponen progress dan charger dibuat secara programatis ketika View attached.

### Keputusan integrasi
Pertahankan constructor dan alur inisialisasi BatteryBar Infinity X. Komponen iPhone Duo harus menggunakan View terpisah.

### Status
Audit constructor selesai. Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit BatteryBar$1 untuk memeriksa penanganan BATTERY_CHANGED, SCREEN_OFF, dan SCREEN_ON.


## Audit BatteryBar$1 BroadcastReceiver — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBar$1.smali

### BATTERY_CHANGED
- Membaca Intent extra "level", default 0.
- Memperbarui BatteryBar.mBatteryLevel.
- Membaca Intent extra "status", default 0.
- mBatteryCharging true hanya jika status == 2 (BATTERY_STATUS_CHARGING).
- Jika charging dan level < 100, memanggil start().
- Selain kondisi tersebut, memanggil stop().
- Setelah itu memanggil setProgress$1(mBatteryLevel).

### SCREEN_OFF
- Memanggil stop().
- Animasi charger dihentikan ketika layar mati.

### SCREEN_ON
- Memeriksa mBatteryCharging.
- Memeriksa mBatteryLevel < 100.
- Jika keduanya terpenuhi, memanggil start().
- Tidak memanggil setProgress$1().

### Temuan penting
- Receiver mengendalikan animasi berdasarkan status baterai dan kondisi layar.
- start() tetap memiliki pemeriksaan shouldAnimateCharging.
- Level baterai terakhir disimpan dalam field mBatteryLevel.
- Receiver ini berbeda dari BatteryBarController$1.

### Kesimpulan integrasi
Pertahankan seluruh alur receiver BatteryBar Infinity X.
Komponen iPhone Duo harus mempunyai pengendalian lifecycle dan animasi sendiri, tanpa mengambil alih receiver BatteryBar.

### Status
Audit BatteryBar$1 selesai.
Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit BatteryBarController.addBars() dan hubungan parameter constructor dengan konfigurasi lokasi, style, dan orientasi.


## Audit BatteryBarController.addBars() — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali

### Alur awal
- Memanggil removeAllViews().
- Jika mLocation == 0, tidak membuat BatteryBar.
- Jika aktif, memanggil configThickness().
- Membaca SharedPreferences bernama status_bar.
- Mengambil key last_battery_level.
- Nilai default level baterai adalah 50.
- Menyimpan hasil ke mBatteryLevel.

### Perilaku mStyle
- Style 0: membuat satu BatteryBar.
- Style 1: membuat dua BatteryBar.
- Style 2: membuat satu BatteryBar dengan rotasi 180 derajat.
- Nilai selain 0, 1, dan 2: tidak membuat BatteryBar.

### Parameter constructor
Semua BatteryBar dibuat dengan:
- mBatteryLevel.
- Context controller.
- mBatteryCharging.
- isVertical.

### Detail style 1
- Kedua BatteryBar menggunakan level baterai dan status charging yang sama.
- Salah satu View diputar 180 derajat.
- Urutan penambahan View berbeda berdasarkan orientasi vertical.

### Temuan dan batasan
- Makna fisik setiap nilai mLocation belum dipastikan dari addBars() saja.
- removeAllViews() dipanggil setiap addBars(), sehingga View lama dilepas sebelum konfigurasi baru dibuat.
- Makna lengkap lokasi perlu ditelusuri melalui layout dan pemanggil controller.

### Keputusan integrasi
Jangan mengambil alih BatteryBarController.
Jangan menggunakan removeAllViews() untuk memasang komponen iPhone Duo.
Pertahankan mLocation, mStyle, configThickness(), dan seluruh mekanisme BatteryBar Infinity X.

### Status
Audit addBars() selesai.
Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit pemetaan mLocation dan mStyle dari onTuningChanged(), termasuk kemungkinan nilai posisi yang digunakan ROM.


## Audit BatteryBarController.onTuningChanged() — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali

### Tuner keys
1. system:statusbar_battery_bar
   - Menyimpan nilai ke mLocation.
   - Nilai fallback null: 0.
   - Memanggil addBars().

2. system:statusbar_battery_bar_style
   - Menyimpan nilai ke mStyle.
   - Nilai fallback null: 0.
   - Memanggil addBars().

3. system:statusbar_battery_bar_thickness
   - Menyimpan nilai ke mThickness.
   - Nilai fallback null: 2.
   - Memanggil configThickness().

### Perilaku
- Perubahan lokasi membangun ulang BatteryBar.
- Perubahan style membangun ulang BatteryBar.
- Perubahan thickness hanya mengatur ulang ukuran.
- Key yang tidak dikenali diabaikan.
- Nilai tuner diproses menggunakan Integer.parseInt().
- Nilai fallback merupakan fallback ketika p2 null, bukan bukti default global ROM.

### Keputusan integrasi
Pertahankan ketiga tuner key Infinity X.
Gunakan key terpisah untuk pengaturan iPhone Duo.
Jangan menggunakan key BatteryBar untuk mengendalikan komponen iPhone Duo.

### Status
Audit onTuningChanged() selesai.
Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit konstruktor BatteryBarController dan inisialisasi field awal untuk melengkapi pemetaan konfigurasi controller.


## Audit BatteryBarController constructor — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali

### Constructor
<init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

### Inisialisasi eksplisit
- mAttached = false.
- mBatteryLevel = 0.
- mBatteryCharging = false.
- isVertical = false.
- Membuat BatteryBarController$1 sebagai IntentReceiver.

### Field tanpa inisialisasi eksplisit
Mengikuti default tipe primitif Java:
- mLocation = 0.
- mStyle = 0.
- mThickness = 0.

### Temuan
- Constructor belum membaca status baterai.
- Orientasi awal horizontal.
- mLocation awal 0 menyebabkan addBars() tidak membuat bar sebelum lokasi diaktifkan.
- mThickness awal 0 bukan bukti ketebalan akhir nol karena dapat diperbarui melalui TunerService.

### Kesimpulan integrasi
Pertahankan inisialisasi controller dan receiver bawaan Infinity X.
Jangan mengubah default controller untuk kebutuhan iPhone Duo.

### Status
Audit constructor BatteryBarController selesai.
Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit BatteryBarController.onAttachedToWindow() untuk memeriksa penentuan orientasi, registrasi receiver, dan pendaftaran TunerService.


## Audit BatteryBarController.onAttachedToWindow() — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali

### Lifecycle
- Memanggil super.onAttachedToWindow().
- Memeriksa mAttached untuk mencegah registrasi berulang.
- Jika sudah attached, langsung return.
- Jika belum, menetapkan mAttached = true.

### Penentuan orientasi
- Membaca LayoutParams.height.
- height == -1 (MATCH_PARENT): isVertical = true.
- Selain itu: isVertical = false.

### Battery receiver
- Membuat IntentFilter.
- Mendaftarkan BatteryBarController$1.
- Action: android.intent.action.BATTERY_CHANGED.
- Registrasi menggunakan Context.registerReceiver().

### TunerService
- Mengambil TunerServiceImpl melalui Dependency.
- Mendaftarkan tiga key:
  1. system:statusbar_battery_bar
  2. system:statusbar_battery_bar_style
  3. system:statusbar_battery_bar_thickness
- Menggunakan TunerServiceImpl.addTunable().

### Kesimpulan integrasi
Pertahankan pemeriksaan mAttached, penentuan orientasi, receiver baterai, dan ketiga tuner bawaan Infinity X.
Lifecycle serta pengaturan iPhone Duo harus independen agar tidak mengganggu BatteryBar.

### Status
Audit onAttachedToWindow() selesai.
Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit BatteryBarController.onConfigurationChanged() dan Runnable BatteryBarController$2 untuk memahami penyesuaian setelah perubahan konfigurasi.


## Audit BatteryBarController configuration dan Runnable $2 — 17 Desember 2026

### File
- smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali
- smali/com/android/systemui/infinity/batterybar/BatteryBarController$2.smali

### onConfigurationChanged()
- Memanggil superclass.
- Memeriksa mAttached.
- Jika belum attached, langsung selesai.
- Jika attached, mengambil Handler dari View.
- Membuat BatteryBarController$2.
- Menjadwalkan Runnable melalui postDelayed().
- Waktu tunda: 500 ms (0x1f4).

### BatteryBarController$2.run()
- Mengambil controller melalui field this$0.
- Memanggil BatteryBarController.addBars().
- Tidak mengubah field baterai atau tuner secara langsung.

### Kesimpulan
Perubahan konfigurasi memicu pembangunan ulang BatteryBar setelah jeda 500 ms.
Mekanisme ini mempertahankan penyesuaian tampilan terhadap konfigurasi terbaru.

### Keputusan integrasi
- Pertahankan onConfigurationChanged().
- Pertahankan Runnable $2 dan pemanggilan addBars().
- Jangan menggunakan Runnable ini untuk menginisialisasi iPhone Duo.
- Komponen iPhone Duo harus mempunyai mekanisme konfigurasi sendiri.

### Status
Audit onConfigurationChanged() dan Runnable $2 selesai.
Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Audit resource dan pemetaan nilai mLocation BatteryBarController untuk mengetahui posisi BatteryBar yang didukung Infinity X.


## Audit BatteryBarController.addBars() — pemetaan mLocation dan mStyle — 17 Desember 2026

### File
smali/com/android/systemui/infinity/batterybar/BatteryBarController.smali

### Perilaku mLocation
- addBars() selalu memanggil removeAllViews() terlebih dahulu.
- Jika mLocation == 0, method berhenti tanpa membuat BatteryBar.
- Jika mLocation != 0, konfigurasi ketebalan diterapkan dan proses pembuatan bar dilanjutkan.
- Belum ditemukan bukti bahwa nilai mLocation memilih posisi fisik tertentu.
- Jangan menyimpulkan angka lokasi sebagai kiri, kanan, atas, atau bawah.

### Pemetaan mStyle
- Style 0: membuat satu BatteryBar tanpa rotasi.
- Style 1: membuat dua BatteryBar.
  - Orientasi vertikal: bar kedua diputar 180 derajat dan ditambahkan lebih dahulu.
  - Orientasi horizontal: bar pertama diputar 180 derajat dan ditambahkan lebih dahulu.
  - Keduanya menggunakan LayoutParams width=-1, height=-1, weight=1.0.
- Style 2: membuat satu BatteryBar dan memutarnya 180 derajat.
- Nilai style selain 0, 1, dan 2: tidak membuat BatteryBar.

### Konfigurasi ketebalan
- configThickness() mengambil density layar.
- Menghitung ketebalan dengan pembulatan: mThickness * density + 0.5.
- Orientasi vertikal menerapkan nilai ke width.
- Orientasi horizontal menerapkan nilai ke height.

### Kesimpulan integrasi
- mLocation terbukti sebagai pengendali aktif/nonaktif pada controller, bukan pemetaan posisi fisik yang sudah diketahui.
- mStyle mengendalikan jumlah bar dan rotasinya.
- Jangan menggunakan mLocation atau mStyle sebagai pengaturan iPhone Duo.
- Pertahankan seluruh perilaku BatteryBar bawaan Infinity X.

### Status
Audit addBars() selesai.
Pemetaan style 0, 1, dan 2 terverifikasi.
Pemetaan posisi fisik mLocation belum ditemukan.
Tidak ada perubahan Smali atau XML.

### Langkah berikutnya
Lanjutkan audit resource dan pengaturan Infinity X untuk menemukan sumber pilihan BatteryBar, termasuk kemungkinan definisi di Settings APK atau overlay di luar SystemUI.


## Audit BatteryBarController — hubungan dengan VisibilityModel — 17 Desember 2026

### File yang diperiksa
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$bind$1$1$12.smali
- smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$bind$1$1$12$1.smali
- res/layout/status_bar.xml

### Temuan terverifikasi
1. HomeStatusBarViewBinderImpl mengambil BatteryBarController melalui requireViewById dengan ID 0x7f0b015e.
2. Binder memanggil hideInitially(8, batteryBar), sehingga BatteryBarController pada awalnya disembunyikan dengan GONE.
3. Binder mengambil Flow:
   HomeStatusBarViewModelImpl.isNotificationIconContainerVisible
4. Flow dikumpulkan oleh HomeStatusBarViewBinderImpl$bind$1$1$12$1.
5. Pada setiap emit, collector memanggil:
   - access$adjustVisibility() untuk notificationIconsArea.
   - access$adjustVisibility() untuk batteryBar.
   - access$adjustVisibility() untuk leftLogo.
6. Dengan demikian, visibilitas BatteryBarController diselaraskan dengan VisibilityModel dari isNotificationIconContainerVisible.
7. Layout res/layout/status_bar.xml memasang BatteryBarController sebagai child PhoneStatusBarView dengan:
   - ID battery_bar
   - width match_parent
   - height 1.0dp

### Batas kesimpulan
- Aturan pasti pemetaan VisibilityModel ke visibility View belum diketahui.
- Belum diketahui kondisi apa yang membuat isNotificationIconContainerVisible bernilai visible atau hidden.
- Belum boleh menyimpulkan bahwa BatteryBar selalu muncul ketika notifikasi tampil.
- Perlu audit access$adjustVisibility() dan sumber Flow pada HomeStatusBarViewModelImpl.

### Keputusan integrasi
- Pertahankan hubungan BatteryBarController dengan binder dan lifecycle aslinya.
- Jangan memodifikasi visibility atau memutus collector selama porting iPhone Duo.
- Jangan menggunakan controller BatteryBar sebagai host komponen Duo.

### Langkah audit berikutnya
Periksa implementasi access$adjustVisibility() dan definisi isNotificationIconContainerVisible untuk memahami aturan visibilitas secara lengkap.

### Status
Audit hubungan binder dan BatteryBarController selesai.
Tidak ada perubahan Smali, XML, build, atau runtime test.


---

## Audit lanjutan: VisibilityModel dan Flow notifikasi

### adjustVisibility()
File:
`SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl.smali`

Temuan terverifikasi:
- Target VISIBLE (0): View dibuat VISIBLE; jika tidak perlu animasi, alpha langsung 1.0. Jika perlu animasi, ALPHA_IN selama 320 ms dengan delay 50 ms.
- Target tersembunyi (INVISIBLE 4 atau GONE 8): jika status View sudah sama dengan target, fungsi langsung kembali.
- Jika View masih terlihat dan animasi diminta, alpha dianimasikan ke 0 selama 160 ms menggunakan ALPHA_OUT. End action menggunakan `HomeStatusBarViewBinderImpl$hide$1`, yang menyimpan View dan target visibility.
- Jika animasi tidak diperlukan atau View sudah tersembunyi, alpha disetel 0 dan target visibility langsung diterapkan.
- Isi metode `hide$1.run()` belum diperiksa secara terpisah.

### Flow isNotificationIconContainerVisible
File:
`SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/viewmodel/HomeStatusBarViewModelImpl.smali`

Pemanggilan:
`combine(v13, v3, v1, isNotificationIconContainerVisible$1)`

Pemetaan register pada titik combine:
1. `v13` = `StatusBarVisibilityInteractor.shouldHomeStatusBarBeVisible`.
2. `v3` = Flow `isAnyChipVisible`, yang dibentuk dari kombinasi Flow terkait chip.
3. `v1` = `HomeStatusBarInteractor.visibilityViaDisableFlags`.

Pembentukan `visibilityViaDisableFlags`:
- Bersumber dari `DisableFlagsInteractor.disableFlags`.
- Dipetakan melalui `HomeStatusBarInteractor$special$$inlined$map$1`.

Pembentukan `shouldShowOperatorName`:
- Menggabungkan `AirplaneModeInteractor.isAirplaneMode` dan Flow `showCarrierInStatusBar`.
- Flow ini bukan input langsung ketiga untuk combine notifikasi.

Logika lambda `isNotificationIconContainerVisible$1`:
- VISIBLE (0) hanya jika `shouldHomeStatusBarBeVisible == true`, `isAnyChipVisible == false`, dan `areNotificationIconsAllowed == true`.
- Selain itu menghasilkan GONE (8).
- `shouldAnimateChange` diambil dari `StatusBarDisableFlagsVisibilityModel.animate`.
- Hasil combine menggunakan `distinctUntilChanged`.

Kesimpulan:
Visibilitas notification icon container ditentukan oleh tiga sumber Flow, bukan hanya disable flags. Status Home Status Bar dan keberadaan chip juga memengaruhinya.

Status audit:
- Pemetaan tiga Flow telah diverifikasi dari instruksi Smali di sekitar pemanggilan combine.
- Isi Runnable `HomeStatusBarViewBinderImpl$hide$1.run()` masih perlu diperiksa jika audit callback hide ingin dituntaskan.
- Belum ada perubahan XML, Smali, resource, atau APK.

### Audit lanjutan: Runnable hide$1

File:
`SystemUI_decompiled/smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$hide$1.smali`

Temuan terverifikasi:
- Class mengimplementasikan `java.lang.Runnable`.
- Menyimpan dua field:
  - `$this_hide`: View target.
  - `$state`: target visibility integer.
- `run()` mengambil kedua field dan hanya memanggil:
  `View.setVisibility($state)`.
- Tidak ada animasi, perubahan alpha, atau pemanggilan fungsi tambahan dalam Runnable ini.
- Runnable dipasang sebagai `ViewPropertyAnimator.withEndAction()` pada jalur fade-out di `HomeStatusBarViewBinderImpl.access$adjustVisibility()`.

Kesimpulan akhir mekanisme hide:
- Animasi fade-out berlangsung 160 ms.
- Setelah animasi selesai, Runnable menerapkan target visibility (INVISIBLE atau GONE).
- Jika animasi tidak diperlukan, alpha disetel 0 dan target visibility langsung diterapkan.
- Audit mekanisme `adjustVisibility()` dan callback hide telah selesai.

Status:
- Audit saja; tidak ada perubahan XML, Smali, resource, atau APK.

## Audit HomeStatusBarViewBinderImpl — hide$1 callback

**Status: AUDIT SELESAI**

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$hide$1.smali`

Temuan terverifikasi:
- Class `HomeStatusBarViewBinderImpl$hide$1` mengimplementasikan `Runnable`.
- Memiliki dua field:
  - `$this_hide`: View yang akan diubah.
  - `$state`: target visibility.
- Method `run()` hanya mengambil View dan nilai state, kemudian memanggil `View.setVisibility(state)`.
- Tidak ada perubahan alpha, animasi tambahan, atau operasi UI lain di callback tersebut.
- Callback ini dipasang melalui `ViewPropertyAnimator.withEndAction()` oleh `access$adjustVisibility()`.

Hubungan dengan `access$adjustVisibility()`:
- Ketika perlu fade-out, alpha dianimasikan menuju 0 selama 160 ms.
- Setelah animasi selesai, `hide$1.run()` menerapkan target visibility (INVISIBLE atau GONE).
- Jika animasi tidak diperlukan, alpha diatur ke 0 dan target visibility diterapkan langsung.

Kesimpulan:
Callback `hide$1` hanya menyelesaikan perubahan visibility setelah fade-out. Mekanisme ini merupakan bagian dari pengaturan visibilitas Home Status Bar dan perlu dipertahankan saat integrasi.

Batas audit:
Temuan ini hanya menjelaskan callback hide pada binder. Belum ada perubahan Smali, XML, resource, atau runtime.


## Audit BigPictureIconManager — updateIcon dan consumer

**Status: AUDIT SEBAGIAN SELESAI**

File target:
- `smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureLayoutInflaterFactory.smali`
- `smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

Temuan terverifikasi:
1. `BigPictureLayoutInflaterFactory.instantiate()` menangani tipe layout bernilai 2.
2. Factory mencocokkan nama class `BigPictureNotificationImageView`, membuat view tersebut, mengambil `ExpandableNotificationRow.mBigPictureIconManager`, lalu menyuntikkannya melalui `setIconManager()`.
3. `BigPictureIconManager` mengimplementasikan interface `NotificationIconManager`.
4. `updateIcon(NotificationDrawableConsumer, Icon)` menyimpan consumer ke field `drawableConsumer`.
5. `updateIcon()` membatalkan `lastLoadingJob` sebelumnya jika tersedia.
6. Method tersebut menghasilkan Runnable `BigPictureIconManager$updateIcon$1` yang menyimpan manager dan pasangan drawable/state.
7. `access$applyDrawableAndState()` memeriksa main thread, kemudian meneruskan Drawable ke consumer melalui `NotificationDrawableConsumer.setImageDrawable()`.
8. Referensi langsung dengan pola `NotificationIconManager;->updateIcon` belum ditemukan dalam pencarian awal. Pemanggilan interface perlu ditelusuri lebih lanjut.

Kesimpulan sementara:
BigPictureIconManager menjadi penghubung pemuatan gambar Big Picture dengan view melalui NotificationDrawableConsumer. Detail proses loading dan pemanggilan interface belum seluruhnya diaudit.

Tidak ada perubahan Smali, XML, resource, atau runtime.

## Audit BigPictureIconManager — alur lengkap loadImageSync

**Status: AUDIT SELESAI**

File utama:
`smali_classes2/com/android/systemui/statusbar/notification/row/BigPictureIconManager.smali`

File coroutine:
`BigPictureIconManager$loadImage$drawableAndState$1.smali`
`BigPictureIconManager$loadImage$1.smali`
`BigPictureIconManager$loadImage$2.smali`
`BigPictureIconManager$updateIcon$1.smali`

Temuan terverifikasi:

1. `updateIcon()` menyimpan NotificationDrawableConsumer dan membatalkan loading sebelumnya jika ada.
2. `loadImage()` menjalankan `loadImageSync()` melalui background dispatcher.
3. Hasil Pair diteruskan melalui main dispatcher.
4. `loadImageSync()` menggunakan ImageLoaderImpl, Context, maxWidth, dan maxHeight.
5. Jalur Icon yang terlihat dalam packed-switch mencakup:
   - Bitmap yang dibungkus sebagai AdaptiveIconDrawable.
   - URI melalui ContentResolver dan ImageDecoder.
   - DATA melalui ImageDecoder.Source.
   - RESOURCE melalui resolveResourcesForIcon() dan ImageDecoder.
   - BitmapDrawable.
   - Fallback Icon.loadDrawable(Context).
6. Jika Icon mempunyai tint, Drawable dimutasi lalu diberi TintList dan TintBlendMode.
7. Jika Drawable null, method mengembalikan null.
8. Jika state sebelumnya PlaceHolder, ukuran placeholder dibandingkan dengan ukuran intrinsik Drawable. Ketidakcocokan dicatat sebagai error dengan tag BigPicImageLoader.
9. Jika Drawable berhasil, method membuat Pair berisi Drawable dan DrawableState.FullImage. State menyimpan Icon dan ukuran Drawable.
10. Callback updateIcon$1 meneruskan hasil ke access$applyDrawableAndState().
11. access$applyDrawableAndState() berjalan di main thread, mengirim Drawable ke consumer melalui setImageDrawable(), lalu memperbarui displayedState.
12. Factory menghubungkan ExpandableNotificationRow.mBigPictureIconManager ke BigPictureNotificationImageView melalui setIconManager().

Kesimpulan:
Alur Big Picture telah ditelusuri dari factory, manager, coroutine, proses loading, pembentukan state, hingga penerapan Drawable ke view.

Batas audit:
Mekanisme ini khusus gambar Big Picture notifikasi. Bukan jalur utama ikon baterai atau sinyal status bar. Tidak ada perubahan Smali, XML, resource, atau runtime.


## AUDIT UPDATE — HOME STATUS BAR BATTERY VIEWMODEL (2026-12-17)

### Temuan terverifikasi

1. HomeStatusBarViewModelImpl:
   File:
   smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/viewmodel/HomeStatusBarViewModelImpl.smali

   - Memiliki field unifiedBatteryViewModel.
   - Tipe field: SwitchingProvider$29.
   - Field diisi pada constructor sekitar baris 217.
   - Ini membuktikan Home Status Bar ViewModel memiliki referensi ke Unified Battery ViewModel.

2. HomeStatusBarViewBinderImpl:
   File:
   smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl.smali

   - bind() mengambil BatteryBarController melalui ID 0x7f0b015e.
   - LogoImage diambil melalui ID 0x7f0b08d8.
   - Membuat coroutine bind$1 dan menjalankannya melalui repeatWhenAttached.

3. HomeStatusBarViewBinderImpl$bind$1:
   File:
   smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$bind$1.smali

   - Memiliki field synthetic $batteryView bertipe android.view.View.
   - Memiliki field synthetic $batteryBar bertipe BatteryBarController.
   - Keduanya diteruskan ke coroutine bind$1$1.

4. Battery blacklist observer:
   File:
   smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$bind$1$1$contentObserver$1.smali

   - Membaca Settings.Secure key icon_blacklist.
   - Memeriksa slot "battery".
   - Menghasilkan Boolean berdasarkan apakah slot battery tidak diblokir.

5. UnifiedBatteryViewBinder:
   - Pencarian seluruh smali menemukan pemanggilan bind() hanya di KeyguardStatusBarViewController.
   - Keyguard memasang ComposeView ke mSystemIconsContainer.
   - UnifiedBatteryViewBinder juga memiliki composable dengan SysuiTestTag "battery" dan memeriksa isBatteryPercentSettingEnabled().

### Kesimpulan sementara

Home Status Bar memiliki Unified Battery ViewModel dan menerima batteryView sebagai View. Ini merupakan petunjuk kuat bahwa jalur baterai utama terhubung dengan arsitektur Unified Battery.

Namun, pemanggilan UnifiedBatteryViewBinder.bind() untuk Home Status Bar belum ditemukan. Jangan menyimpulkan mekanisme pemasangan Compose utama sebelum menelusuri constructor, coroutine, dan asal batteryView.

BatteryBarController adalah fitur Battery Bar Infinity X, bukan ikon baterai sistem. Pertahankan fitur tersebut.

### Langkah audit berikutnya

Telusuri:
- Constructor HomeStatusBarViewModelImpl sekitar baris 180–225.
- Penggunaan $batteryView pada HomeStatusBarViewBinderImpl$bind$1.
- Asal View baterai yang diteruskan ke HomeStatusBarViewBinderImpl.bind().

Belum ada perubahan Smali, XML, resource, atau build.

## AUDIT UPDATE — HOME BINDER INTERFACE DAN PEMERIKSAAN BIND (2026-12-17)

### Temuan terverifikasi

1. Interface:
   `smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinder.smali`

   Interface hanya berisi deklarasi:
   `HomeStatusBarViewBinder`
   tanpa deklarasi method di dalam interface.

2. Pencarian pemanggilan langsung:
   `grep -Rnl 'HomeStatusBarViewBinder;->bind' smali_classes*`

   Tidak menghasilkan output. Dengan demikian, pencarian exact invoke tersebut tidak menemukan pemanggilan langsung melalui interface di seluruh direktori Smali yang diperiksa.

3. Implementasi konkret:
   `smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl.smali`

   Method:
   `bind(PhoneStatusBarView, HomeStatusBarViewModel, Function1, Function1): void`

4. Bagian awal method bind mengambil sejumlah View dari PhoneStatusBarView:
   - `0x7f0b08cb`: status_bar_end_side_content.
   - `0x7f0b0234`, `0x7f0b023a`, `0x7f0b0240`: View yang di-cast menjadi Clock.
   - `0x7f0b015e`: BatteryBarController.
   - `0x7f0b08d8`: LogoImage.

5. Method melakukan pengaturan visibility awal pada beberapa View tersebut. Output yang dikirim berhenti pada bagian awal method, sehingga kelanjutan method belum dianalisis dalam audit ini.

### Kesimpulan sementara

- Interface HomeStatusBarViewBinder tidak mendeklarasikan method.
- Implementasi bind() telah ditemukan, tetapi pemanggilan langsung melalui interface belum ditemukan oleh pencarian exact invoke.
- BatteryBarController yang ditemukan merupakan komponen Infinity X; temuan ini tidak membuktikan bahwa komponen tersebut adalah ikon baterai sistem.
- Asal dan tipe konkret $batteryView masih belum diketahui.
- Jalur injection atau pemanggilan implementasi masih perlu ditelusuri.

### Status

Audit saja. Tidak ada perubahan Smali, XML, resource, atau build.

### Langkah berikutnya

Setelah pengguna mengatakan lanjut, telusuri jalur penyediaan/injection HomeStatusBarViewBinderImpl dan referensi implementasinya, tanpa mengasumsikan pemanggilan langsung melalui interface.

## AUDIT UPDATE — CALLER DAN JALUR FIELD HOME BINDER (2026-12-17)

### Temuan terverifikasi

1. Referensi interface ditemukan pada:
   `smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootFactory.smali`

   Field:
   `homeStatusBarViewBinder`
   bertipe `HomeStatusBarViewBinder`.

2. `StatusBarRootFactory$$ExternalSyntheticLambda0.smali` mengambil field `homeStatusBarViewBinder` dan meneruskannya sebagai argumen ke `StatusBarRoot()`.

3. `StatusBarRootKt.smali` menyimpan referensi binder ke field `f$12` milik:
   `StatusBarRootKt$$ExternalSyntheticLambda3`.

4. Caller konkret ditemukan di:
   `smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootKt$$ExternalSyntheticLambda3.smali`

   Sekitar baris 441:
   `check-cast v12, HomeStatusBarViewBinderImpl`

   Sekitar baris 443:
   `invoke-virtual ... HomeStatusBarViewBinderImpl;->bind(...)`

5. Ini menjelaskan mengapa pencarian exact descriptor:
   `HomeStatusBarViewBinder;->bind`
   sebelumnya kosong. Pemanggilan dilakukan melalui tipe konkret `HomeStatusBarViewBinderImpl`.

### Kesimpulan sementara

- Jalur dari field binder di StatusBarRootFactory menuju pemanggilan implementasi bind() sudah terbukti.
- Sumber injection yang memasok objek konkret HomeStatusBarViewBinderImpl belum ditemukan.
- `$batteryView` dan tipe View yang diteruskan ke coroutine binder masih belum teridentifikasi.
- Belum ada bukti bahwa Home menggunakan UnifiedBattery Compose sebagai tampilan baterai utama.

### Status

Audit saja. Tidak ada perubahan Smali, XML, resource, atau build.

### Langkah berikutnya

Telusuri konstruksi dan injection field `homeStatusBarViewBinder` pada StatusBarRootFactory, termasuk provider Dagger yang memasok implementasi konkretnya.

## AUDIT UPDATE — STATUSBAR ROOT FACTORY DAN SUMBER HOME BINDER (2026-12-17)

### Temuan terverifikasi

1. `StatusBarRootFactory.smali` memiliki field publik:
   `homeStatusBarViewBinder`
   dengan tipe `HomeStatusBarViewBinder`.

2. `StatusBarRootFactory$$ExternalSyntheticLambda0.smali` membaca field tersebut menggunakan `iget-object` dan meneruskannya ke jalur `StatusBarRoot`.

3. Pencarian referensi konstruksi:
   `StatusBarRootFactory;-><init>`
   tidak menghasilkan keluaran.

4. Pencarian konstruksi implementasi:
   `HomeStatusBarViewBinderImpl;-><init>`
   dan `new-instance` untuk implementasi tersebut tidak menghasilkan keluaran.

5. Pencarian assignment berdasarkan nama field hanya memperlihatkan deklarasi field dan pembacaan oleh lambda pada hasil yang dikirim. Belum ditemukan instruksi assignment `iput-object` untuk field tersebut.

6. Pencarian constructor menggunakan pola `.method.*<init>` pada file `StatusBarRootFactory.smali` juga tidak menghasilkan keluaran.

### Kesimpulan sementara

- Jalur pembacaan field binder menuju `StatusBarRoot` sudah diketahui.
- Mekanisme pengisian field `homeStatusBarViewBinder` belum ditemukan.
- Belum ada bukti cukup untuk menyatakan binder dibuat langsung atau disediakan oleh Dagger SwitchingProvider tertentu.
- Asal `$batteryView` pada coroutine Home masih belum diketahui.
- Belum ada bukti bahwa tampilan baterai Home menggunakan UnifiedBattery Compose.

### Status

Audit statis saja. Tidak ada perubahan Smali, XML, resource, atau build.

### Langkah berikutnya

Periksa generated Dagger component dan provider yang berkaitan dengan `StatusBarRootFactory`, `HomeStatusBarViewBinder`, serta kemungkinan field injection.

## AUDIT UPDATE — PENELUSURAN DYNAMIC DAGGER DIRECTORY (2026-12-17)

### Temuan terverifikasi

1. Pencarian pada:
   `smali_classes2/com/android/systemui/dagger`
   gagal karena direktori tersebut tidak ditemukan.

2. Pencarian global terhadap `StatusBarRootFactory` menemukan referensi field pada:
   `StatusBarRootFactory$$ExternalSyntheticLambda0.smali`.

3. Referensi `homeStatusBarViewBinder` yang ditemukan menggunakan `iget-object`, yaitu membaca field dari objek StatusBarRootFactory.

4. Pencarian global terhadap:
   `iput-object.*homeStatusBarViewBinder`
   tidak menemukan assignment field tersebut pada hasil yang dikirim.

### Kesimpulan sementara

- Lokasi direktori Dagger belum dipastikan.
- Provider atau mekanisme injection HomeStatusBarViewBinderImpl belum ditemukan.
- Tidak boleh disimpulkan bahwa provider Dagger tidak ada hanya karena direktori pencarian sebelumnya tidak ditemukan.
- Asal `$batteryView` pada coroutine Home tetap belum teridentifikasi.
- Belum ada bukti bahwa tampilan baterai Home menggunakan UnifiedBattery Compose.

### Status

Audit statis saja. Tidak ada perubahan Smali, XML, resource, atau build.

### Langkah berikutnya

Identifikasi lokasi sebenarnya file generated Dagger dan SwitchingProvider di seluruh direktori smali_classes, kemudian telusuri provider yang berkaitan dengan StatusBarRootFactory dan HomeStatusBarViewBinderImpl.

## AUDIT UPDATE — PENELUSURAN KONSTRUKSI HOME BINDER (2026-12-17)

### Temuan terverifikasi

1. Pencarian langsung:
   `HomeStatusBarViewBinderImpl;-><init>`
   pada `smali_classes*` tidak menghasilkan pemanggilan konstruktor implementasi binder.

2. Pencarian referensi `HomeStatusBarViewBinderImpl` yang difilter sebagai Factory/Provider/SwitchingProvider belum menemukan bukti konstruksi instance oleh Dagger. Hasil yang muncul didominasi kelas coroutine dan synthetic lambda milik binder.

3. `StatusBarRootFactory.smali` mendeklarasikan field:
   `homeStatusBarViewBinder`
   bertipe `HomeStatusBarViewBinder`.

4. `StatusBarRootFactory$$ExternalSyntheticLambda0.smali` membaca field tersebut melalui `iget-object` untuk diteruskan ke `StatusBarRoot()`.

5. Pencarian seluruh referensi `homeStatusBarViewBinder` belum memperlihatkan instruksi `iput-object` yang mengisi field tersebut. Hasil yang terlihat hanya deklarasi field dan pembacaan field.

6. Pencarian metode konstruktor pada `StatusBarRootFactory.smali` tidak menghasilkan keluaran.

### Kesimpulan sementara

- Jalur pemanggilan `HomeStatusBarViewBinderImpl.bind()` telah terbukti pada audit sebelumnya.
- Sumber injection atau penyedia instance `HomeStatusBarViewBinderImpl` belum ditemukan.
- Belum ada bukti bahwa `StatusBarRootFactory` membuat binder melalui konstruktor sendiri.
- Tipe dan asal `$batteryView` masih belum diketahui.
- Belum dapat dipastikan apakah baterai utama Home menggunakan UnifiedBattery Compose atau mekanisme View lain.

### Batasan hasil

Pencarian provider/factory menggunakan filter teks luas sehingga kemunculan nama kelas di coroutine atau lambda bukan bukti konstruksi objek. Jangan menganggap hasil tersebut sebagai provider Dagger.

### Status

Audit saja. Tidak ada perubahan Smali, XML, resource, atau build.

### Langkah berikutnya

Telusuri mekanisme injection `StatusBarRootFactory` pada komponen Dagger, khususnya assignment field dan generated members-injection. Setelah itu lanjutkan pelacakan asal `$batteryView` dari layout atau pemanggil binder.

## AUDIT UPDATE — HOME BINDER CONSTRUCTOR DAN FIELD INJECTION (2026-12-17)

### Temuan terverifikasi

1. Pencarian:
   `HomeStatusBarViewBinderImpl;-><init>`
   tidak menghasilkan pemanggilan constructor implementasi binder utama.

2. Pencarian referensi `HomeStatusBarViewBinderImpl` yang difilter ke Factory, Provider, SwitchingProvider, new-instance, dan invoke-direct tidak menemukan bukti pembuatan objek binder utama.

3. `StatusBarRootFactory.smali` mendeklarasikan field:
   `homeStatusBarViewBinder`
   bertipe `HomeStatusBarViewBinder`.

4. Pencarian seluruh `homeStatusBarViewBinder` menunjukkan:
   - Deklarasi field di `StatusBarRootFactory.smali`.
   - Pembacaan field di `StatusBarRootFactory$$ExternalSyntheticLambda0.smali`.
   - Belum ditemukan assignment field atau sumber injection secara langsung.

5. Pencarian constructor tidak membuktikan bahwa objek binder tidak dibuat. Kemungkinan mekanisme injection atau konstruksi berada di bagian Dagger lain yang belum ditelusuri.

### Kesimpulan sementara

- Jalur pemakaian binder sudah diketahui, tetapi sumber objek konkretnya belum ditemukan.
- Audit berikutnya perlu menelusuri Dagger component dan mekanisme field injection untuk `StatusBarRootFactory`.
- Asal dan tipe `$batteryView` masih belum teridentifikasi.
- Belum ada bukti cukup untuk menyimpulkan Home memakai UnifiedBattery Compose sebagai tampilan baterai utama.

### Status

Audit saja. Tidak ada perubahan Smali, XML, resource, atau build.

### Langkah berikutnya

Telusuri Dagger component yang mengisi field `StatusBarRootFactory`, termasuk metode injection dan provider terkait `HomeStatusBarViewBinder`.

## Audit lanjutan — StatusBarRootFactory dan injeksi Home Binder

Temuan terverifikasi:
- Referensi StatusBarRootFactory ditemukan pada:
  - MultiDisplayStatusBarInitializerStore.smali
  - StatusBarInitializerImpl.smali
  - StatusBarRootFactory$$ExternalSyntheticLambda0.smali
  - StatusBarRootFactory.smali
- StatusBarRootFactory memiliki field:
  homeStatusBarViewBinder bertipe HomeStatusBarViewBinder.
- StatusBarRootFactory$$ExternalSyntheticLambda0 membaca field tersebut melalui iget-object.
- StatusBarRootKt$$ExternalSyntheticLambda3 tetap menjadi jalur yang memanggil implementasi HomeStatusBarViewBinderImpl.
- Pencarian implementasi di luar package binder tidak menemukan bukti konstruksi/injeksi langsung.
- Pencarian Dagger pada smali_classes2/com/android/systemui/dagger gagal karena direktori tersebut tidak ditemukan. Karena itu, injeksi Dagger belum dapat disimpulkan atau dinyatakan tidak ada.
- Asal dan tipe konkret $batteryView masih belum diketahui.

Keputusan:
- Tetap audit-only. Belum mengubah Smali, XML, resource, atau melakukan build.
- Langkah berikutnya adalah menemukan lokasi aktual DaggerReferenceGlobalRootComponent dan menelusuri konstruksi StatusBarRootFactory serta pengisian field homeStatusBarViewBinder.

## Audit — pencarian lokasi Dagger dan constructor StatusBarRootFactory

Temuan terverifikasi:
- find pada smali_classes* tidak menemukan file bernama DaggerReferenceGlobalRootComponent*.smali.
- Terdapat 26 file yang memuat referensi HomeStatusBarViewBinderImpl.
- Pencarian pemanggilan StatusBarRootFactory;-><init> tidak menghasilkan file.
- Lokasi implementasi Dagger, konstruksi StatusBarRootFactory, dan injeksi HomeStatusBarViewBinder masih belum teridentifikasi.

Catatan:
- Hasil kosong tidak membuktikan Dagger tidak digunakan.
- Tetap audit-only; tidak ada perubahan Smali, XML, resource, atau build.
- Audit berikutnya akan mencari referensi Dagger berdasarkan isi file dan mempersempit 26 file pemuat referensi HomeStatusBarViewBinderImpl.

## Audit — penyempitan referensi Home Binder dan Dagger

Temuan terverifikasi:
- Dari pencarian HomeStatusBarViewBinderImpl di luar package binder, hanya ditemukan satu file:
  StatusBarRootKt$$ExternalSyntheticLambda3.smali.
- File tersebut merupakan jalur pemanggilan HomeStatusBarViewBinderImpl yang telah ditemukan pada audit sebelumnya.
- Pencarian nama DaggerReferenceGlobalRootComponent menemukan sejumlah referensi di package SystemUI, termasuk kelas shortcut dan keyguard.
- Pencarian SwitchingProvider juga menemukan referensi pada kelas-kelas tersebut.
- Belum ditemukan file definisi DaggerReferenceGlobalRootComponent maupun sumber injeksi HomeStatusBarViewBinder.
- StatusBarRootFactory belum ditemukan pemanggilan constructornya.

Keputusan:
- Fokus audit berikutnya adalah StatusBarInitializerImpl dan MultiDisplayStatusBarInitializerStore untuk menelusuri asal StatusBarRootFactory.
- Tetap audit-only; tidak ada perubahan kode atau build.

## Audit — jalur Dagger StatusBarInitializerImpl

Temuan terverifikasi:
- MultiDisplayStatusBarInitializerStore menyimpan factory bertipe:
  DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider$224.
- Store mengambil StatusBarRootFactory melalui:
  ReferenceSysUIDisplaySubcomponent.getStatusBarRootFactory().
- Store mengambil HomeStatusBarComponent.Factory melalui:
  ReferenceSysUIDisplaySubcomponent.getHomeStatusBarComponentFactory().
- SwitchingProvider$224.create(...) menghasilkan StatusBarInitializerImpl.
- StatusBarInitializerImpl memiliki field statusBarRootFactory.
- StatusBarInitializerImpl menggunakan factory tersebut untuk membuat konten ComposeView StatusBarRoot.
- Jalur injeksi binder belum selesai ditelusuri.

Keputusan:
- Tetap audit-only, tidak mengubah Smali/XML/resource dan tidak build.
- Audit berikutnya menelusuri implementasi SwitchingProvider$224 serta sumber getStatusBarRootFactory().

## Audit — penelusuran implementasi ReferenceSysUIComponent

Temuan:
- Pencarian getStatusBarRootFactory hanya menemukan invoke-interface pada MultiDisplayStatusBarInitializerStore.smali.
- Pencarian SwitchingProvider$224 hanya menemukan deklarasi field, constructor, penyimpanan field, dan pemanggilan create() pada file yang sama.
- Belum ditemukan file implementasi SwitchingProvider$224.
- Pencarian ReferenceSysUIComponentImpl berdasarkan substring menghasilkan banyak file pemanggil/referensi, bukan bukti file implementasi component.
- Sumber StatusBarRootFactory dan injeksi HomeStatusBarViewBinder masih belum ditemukan.

Keputusan:
- Audit tetap read-only.
- Langkah selanjutnya memeriksa struktur direktori Dagger dan lokasi kelas berdasarkan nama file aktual.

## Audit — lokasi Dagger pada DEX utama

Temuan terverifikasi:
- Pencarian sebelumnya hanya pada smali_classes2 sehingga melewatkan implementasi Dagger.
- File DaggerReferenceGlobalRootComponent dan SwitchingProvider ditemukan di direktori ./smali/com/android/systemui/dagger/.
- Hasil dekompilasi memiliki tiga direktori DEX: smali, smali_classes2, dan smali_classes3.
- Implementasi ReferenceSysUIComponentImpl yang relevan belum diidentifikasi secara tepat.

Keputusan:
- Audit selanjutnya harus mencakup seluruh direktori smali*.
- Audit tetap read-only; belum ada perubahan pada SystemUI.

## Audit — konstruksi StatusBarRootFactory

Temuan terverifikasi:
- getStatusBarRootFactory() mengambil objek melalui statusBarRootFactoryProvider.get().
- Provider berada pada DaggerReferenceGlobalRootComponent$ReferenceSysUIDisplaySubcomponentImpl$SwitchingProvider.smali.
- Cabang :pswitch_5 membuat instance StatusBarRootFactory.
- Dependency yang terlihat mencakup NotificationIconContainerStatusBarViewBinder dan ConnectedDisplaysStatusBarNotificationIconViewStore$Factory.
- SwitchingProvider$224.create() membuat StatusBarInitializerImpl.
- StatusBarInitializerImpl menyimpan StatusBarRootFactory dan HomeStatusBarComponent.Factory serta dependency lifecycle dan logger.

Catatan:
- Daftar lengkap argumen constructor StatusBarRootFactory belum diperoleh.
- Audit tetap read-only.

## Audit — dependency StatusBarRootFactory dan Home binder

Temuan terverifikasi:
- Cabang :pswitch_5 pada SwitchingProvider membuat StatusBarRootFactory.
- Provider mengambil HomeStatusBarViewBinder melalui homeStatusBarViewBinderImplProvider.get().
- Provider juga mengambil HomeStatusBarViewModel factory melalui homeStatusBarViewModelFactoryImplProvider.
- Dependency lain yang terlihat: NotificationIconContainerStatusBarViewBinder, ConnectedDisplaysStatusBarNotificationIconViewStore.Factory, TintedIconManager.Factory, StatusBarIconController, SystemStatusEventAnimationInteractor, dan DarkIconDispatcher.
- statusBarRootFactoryProvider disimpan sebagai field pada ReferenceSysUIDisplaySubcomponentImpl.
- Pencarian constructor StatusBarRootFactory pada path perkiraan gagal; lokasi file class belum dipastikan.

Kesimpulan:
- HomeStatusBarViewBinder merupakan dependency langsung StatusBarRootFactory melalui Dagger.
- Belum diketahui detail constructor lengkap dan implementasi internal StatusBarRootFactory.

Langkah berikutnya:
- Cari file StatusBarRootFactory berdasarkan nama di seluruh direktori smali*.
- Lanjutkan audit read-only.

## Audit StatusBarRootFactory — 17 Desember 2026

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootFactory.smali`

Temuan terverifikasi:
- Kelas `StatusBarRootFactory` berada di DEX `smali_classes2`, bukan DEX utama `smali`.
- Field kelas berisi dependency publik, termasuk:
  - `homeStatusBarViewBinder`
  - `homeStatusBarViewModelFactory`
  - `clockViewModelFactory`
  - `darkIconDispatcher`
  - `iconController`
  - `axDynamicBarChipViewModel`
  - `headlineComposer`
  - `shadeInteractor`
  - dependency notification dan status bar lainnya.
- Pemeriksaan `sed -n '1,100p'` memperlihatkan deklarasi field.
- Pencarian constructor `<init>` tidak menghasilkan keluaran.
- Pencarian daftar `.method` juga tidak menghasilkan keluaran.
- Dengan demikian, belum ditemukan implementasi method atau proses binding di kelas ini.
- Kesimpulan sementara: kelas ini merupakan wadah dependency yang perlu ditelusuri melalui pemanggil/pengguna field-nya. Belum ada perubahan Smali.

Langkah berikutnya:
Audit penggunaan field `StatusBarRootFactory` pada `StatusBarRootFactory$$ExternalSyntheticLambda0` dan jalur pembentukan `StatusBarRoot`.

## Audit StatusBarRootFactory Lambda — 17 Desember 2026

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootFactory$$ExternalSyntheticLambda0.smali`

Temuan terverifikasi:
- Lambda memiliki field:
  - `f$0`: ViewGroup
  - `f$1`: StatusBarRootFactory
  - `f$2`: StatusBarInitializerImpl$$ExternalSyntheticLambda0
- Pada method `invoke`, lambda mengambil dependency dari `StatusBarRootFactory`.
- Field `homeStatusBarViewModelFactory` dibaca dari factory.
- Field `homeStatusBarViewBinder` dibaca dari factory.
- Dependency tersebut diteruskan ke fungsi:
  `StatusBarRootKt.StatusBarRoot(...)`.
- Fungsi tersebut juga menerima notification binder, icon view store factory, clock factory, dark/tinted icon manager factory, headline, icon controller, DarkIconDispatcher, event animation interactor, AxDynamicBarChipViewModel, MediaHierarchyManager, dan ShadeInteractor.

Kesimpulan:
- Jalur dependency HomeStatusBarViewBinder menuju fungsi Compose StatusBarRoot telah terkonfirmasi.
- Ini belum membuktikan bagaimana baterai Home dirender atau apakah UnifiedBatteryViewBinder digunakan pada Home.
- Belum ada perubahan Smali atau resource.

Langkah berikutnya:
Audit pemetaan parameter dan pemanggilan HomeStatusBarViewBinder di StatusBarRootKt untuk memastikan titik binding yang tepat.

## Audit StatusBarRootKt — 17 Desember 2026

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootKt.smali`

Temuan terverifikasi:
- Fungsi utama `StatusBarRoot()` menerima `HomeStatusBarViewBinder` sebagai parameter keempat.
- Pada sekitar baris 761, binder disimpan ke field `f$12` pada `StatusBarRootKt$$ExternalSyntheticLambda3`.
- Pada sekitar baris 867, binder juga disimpan ke field `f$3` pada `StatusBarRootKt$$ExternalSyntheticLambda5`.
- Pencarian pemanggilan langsung `.bind()` atau `HomeStatusBarViewBinderImpl.bind()` di file ini tidak menemukan hasil.
- Lambda3 telah diketahui dari audit sebelumnya melakukan pemanggilan HomeStatusBarViewBinderImpl.bind().

Kesimpulan:
- StatusBarRootKt meneruskan binder ke lambda, bukan memanggil bind secara langsung pada file ini.
- Peran lambda5 belum diketahui.
- Belum ada perubahan Smali atau resource.

Langkah berikutnya:
Audit field dan method StatusBarRootKt$$ExternalSyntheticLambda5 untuk mengetahui fungsi binder pada jalur tersebut.

## Audit StatusBarRootKt ExternalSyntheticLambda5 — 17 Desember 2026

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootKt$$ExternalSyntheticLambda5.smali`

Temuan terverifikasi:
- Lambda5 memiliki field dependency f$0 sampai f$19.
- f$2 bertipe HomeStatusBarViewModelFactory.
- f$3 bertipe HomeStatusBarViewBinder.
- Method invoke mengambil kembali dependency dari field tersebut.
- Pada sekitar baris 163, lambda memanggil kembali StatusBarRootKt.StatusBarRoot(...).

Kesimpulan:
- Lambda5 meneruskan dependency untuk pemanggilan ulang StatusBarRoot.
- Tidak ditemukan pemanggilan HomeStatusBarViewBinder.bind() secara langsung.
- Lambda5 bukan bukti implementasi UI baterai.
- Jalur binding utama tetap perlu ditelusuri melalui Lambda3.
- Belum ada perubahan Smali atau resource.

Langkah berikutnya:
Audit lanjutan Lambda3 pada bagian pemanggilan HomeStatusBarViewBinderImpl.bind(), khususnya parameter PhoneStatusBarView dan view baterai.

## Audit StatusBarRootKt Lambda3 — Pemanggilan Home Binder

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/composable/StatusBarRootKt$$ExternalSyntheticLambda3.smali`

Temuan terverifikasi:
- `PhoneStatusBarView` diperoleh melalui cast pada sekitar baris 105.
- Lambda membuat beberapa ComposeView.
- Pada sekitar baris 443, Lambda3 memanggil:
  `HomeStatusBarViewBinderImpl.bind(PhoneStatusBarView, HomeStatusBarViewModel, Function1, Function1)`.
- Argumen callback Function1 digunakan untuk animasi status bar content saat chip masuk dan keluar.
- Binder menerima PhoneStatusBarView secara langsung.
- Pencarian battery pada Lambda3 tidak menemukan referensi BatteryBarController atau UnifiedBatteryViewBinder.

Kesimpulan:
- Jalur Home binder telah terkonfirmasi sampai objek PhoneStatusBarView.
- Keberadaan ComposeView di Lambda3 belum membuktikan bahwa baterai Home dirender menggunakan Compose.
- Hubungan BatteryBarController dengan binder perlu diperiksa di implementasi bind().
- Belum ada perubahan Smali atau resource.

Langkah berikutnya:
Audit HomeStatusBarViewBinderImpl.bind() dan pemetaan ID view yang digunakannya.

## Audit HomeStatusBarViewBinderImpl.bind()

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl.smali`

Temuan terverifikasi:
- Method bind() menerima PhoneStatusBarView, HomeStatusBarViewModel, dan dua Function1 callback.
- ID `0x7f0b015e` dicari dari view dan di-cast menjadi:
  `com.android.systemui.infinity.batterybar.BatteryBarController`.
- ID `0x7f0b08d8` dicari dan di-cast menjadi:
  `com.android.systemui.infinity.logo.LogoImage`.
- Binder membuat `HomeStatusBarViewBinderImpl$bind$1`.
- Coroutine dijalankan melalui `RepeatWhenAttachedKt.repeatWhenAttached$default`.
- ID lain yang digunakan: `0x7f0b08cb`, `0x7f0b0234`, `0x7f0b023a`, `0x7f0b0240`, `0x7f0b0678`, `0x7f0b015f`, `0x7f0b0665`.

Kesimpulan:
BatteryBarController merupakan komponen battery bar Infinity X yang terhubung langsung ke Home binder. Belum terbukti bahwa komponen tersebut menggantikan ikon baterai sistem Android. Nama ID view lainnya belum dipetakan.

Belum ada perubahan Smali atau resource.

Langkah berikutnya:
Petakan nama resource dari seluruh ID view yang ditemukan menggunakan res/values/public.xml, lalu cocokkan dengan layout status_bar.xml.

## Audit Pemetaan ID Home Binder melalui public.xml

File:
`res/values/public.xml`

Pemetaan terverifikasi:
- `0x7f0b015e` = `battery_bar`
- `0x7f0b015f` = `battery_composable_view`
- `0x7f0b0234` = `clock`
- `0x7f0b023a` = `clock_center`
- `0x7f0b0240` = `clock_right`
- `0x7f0b0665` = `network_traffic_holder`
- `0x7f0b0678` = `notificationIcons`
- `0x7f0b08cb` = `status_bar_end_side_content`
- `0x7f0b08d8` = `statusbar_logo`

Kesimpulan:
Home binder memiliki dua ID baterai berbeda:
`battery_bar` dan `battery_composable_view`.
`battery_bar` telah terbukti di-cast menjadi BatteryBarController.
Penggunaan dan tipe aktual `battery_composable_view` belum dipastikan.

Belum ada perubahan Smali atau resource.

Langkah berikutnya:
Audit potongan bind() yang mengambil battery_composable_view dan battery_bar untuk memastikan hubungan keduanya.

## Audit Hubungan battery_bar dan battery_composable_view

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl.smali`

Temuan terverifikasi:
- `0x7f0b015f` = battery_composable_view.
- View tersebut diambil menggunakan findViewById(), disimpan pada register v4, lalu diteruskan ke coroutine sebagai parameter android.view.View.
- Tidak ada cast eksplisit ke ComposeView pada potongan bind() yang diperiksa.
- `0x7f0b015e` = battery_bar.
- View tersebut diambil menggunakan requireViewById() dan di-cast menjadi Infinity BatteryBarController.
- Keduanya diteruskan secara terpisah ke HomeStatusBarViewBinderImpl$bind$1.

Kesimpulan:
Home binder menyiapkan dua komponen baterai berbeda. Tipe aktual battery_composable_view dan cara pemakaiannya belum diketahui. Belum terbukti bahwa view tersebut menerima konten Compose.

Belum ada perubahan Smali atau resource.

Langkah berikutnya:
Audit coroutine HomeStatusBarViewBinderImpl$bind$1 untuk mengetahui penggunaan $batteryView dan $batteryBar.

## Audit HomeStatusBarViewBinderImpl$bind$1

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$bind$1.smali`

Temuan terverifikasi:
- Field `$batteryView` bertipe `android.view.View`.
- Field `$batteryBar` bertipe `com.android.systemui.infinity.batterybar.BatteryBarController`.
- Constructor menyimpan kedua parameter secara terpisah:
  - p4 ke `$batteryView`
  - p12 ke `$batteryBar`
- Coroutine membaca kedua field tersebut secara terpisah.
- Keduanya diteruskan ke constructor:
  `HomeStatusBarViewBinderImpl$bind$1$1`.

Kesimpulan:
Pemisahan battery_composable_view dan battery_bar berlanjut hingga coroutine tahap berikutnya. Tipe aktual battery_composable_view belum terbukti sebagai ComposeView. Penggunaan fungsional keduanya masih perlu diaudit di coroutine `$bind$1$1`.

Belum ada perubahan Smali atau resource.

Langkah berikutnya:
Audit penggunaan `$batteryView` dan `$batteryBar` di HomeStatusBarViewBinderImpl$bind$1$1.smali.

## Audit HomeStatusBarViewBinderImpl$bind$1$1

Temuan:
- `$batteryView` dibaca pada sekitar baris 123 dan 540.
- `$batteryBar` dibaca pada sekitar baris 155 dan 580.
- Keduanya diteruskan ke constructor:
  `HomeStatusBarViewBinderImpl$bind$1$1$12`
  pada sekitar baris 586.
- Ada pemanggilan View.setVisibility() sekitar baris 506, tetapi target view belum dipastikan.
- Belum ditemukan pemanggilan langsung method BatteryBarController dalam hasil grep.

Kesimpulan:
Coroutine `$12` merupakan target audit berikutnya karena menerima batteryView dan BatteryBarController secara bersamaan.

Belum ada perubahan Smali atau resource.

## Audit HomeStatusBarViewBinderImpl $bind$1$1$12

File:
smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$bind$1$1$12.smali

Temuan terverifikasi:
- Field $batteryBar bertipe Infinity BatteryBarController.
- Field $notificationIconsArea bertipe android.view.View.
- Field $leftLogo bertipe Infinity LogoImage.
- Field $viewModel bertipe HomeStatusBarViewModel.
- Constructor menerima dan menyimpan objek-objek tersebut.
- invokeSuspend() membuat coroutine lanjutan $bind$1$1$12$1 dan meneruskan batteryBar serta notificationIconsArea.
- Class ini tidak memiliki field $batteryView.
- Belum terbukti method BatteryBarController yang dipanggil atau mekanisme tampilan battery bar.

Kesimpulan:
Jalur BatteryBarController pada Home Status Bar diteruskan ke coroutine $12$1. Audit berikutnya harus memeriksa class tersebut sebelum menarik kesimpulan tentang implementasi battery bar.

## Audit HomeStatusBarViewBinderImpl $bind$1$1$12$1

File:
smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$bind$1$1$12$1.smali

Temuan terverifikasi:
- Memiliki field $batteryBar bertipe Infinity BatteryBarController.
- Memiliki field $notificationIconsArea bertipe android.view.View.
- Memiliki field $leftLogo bertipe Infinity LogoImage.
- Coroutine memanggil HomeStatusBarViewBinderImpl.access$adjustVisibility().
- Pemanggilan tersebut menerima notificationIconsArea dan batteryBar sebagai argumen View.
- Pemanggilan ketiga juga meneruskan objek lain yang perlu dikonfirmasi pemetaannya.

Kesimpulan:
BatteryBarController masuk ke jalur pengaturan visibilitas Home Status Bar melalui access$adjustVisibility(). Implementasi method tersebut dan hierarki kelas BatteryBarController belum diperiksa.

## Audit access$adjustVisibility() - bagian awal

File:
smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl.smali

Temuan terverifikasi:
- access$adjustVisibility() menerima HomeStatusBarViewBinderImpl, android.view.View, dan VisibilityModel.
- Mengambil VisibilityModel.visibility dan shouldAnimateChange.
- Ketika visibility == 0, animasi View sebelumnya dibatalkan.
- Jika View belum VISIBLE atau alpha belum mencapai 1.0, View diatur menjadi VISIBLE.
- Jika shouldAnimateChange false, alpha langsung diatur menjadi 1.0.
- Output audit belum mencakup keseluruhan method.

Kesimpulan sementara:
BatteryBarController menggunakan jalur pengaturan visibilitas generik yang juga menerima View lain. Perilaku saat disembunyikan dan animasi belum terverifikasi.

## Audit access$adjustVisibility() - animasi dan visibilitas

File:
smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl.smali

Temuan terverifikasi:
- Saat visibility == 0, animasi sebelumnya dibatalkan.
- View ditampilkan dengan VISIBLE (0).
- Jika animasi aktif, alpha dianimasikan menuju 1.0.
- Durasi animasi masuk 320 ms (0x140).
- Interpolator ALPHA_IN.
- Start delay 50 ms (0x32).
- Saat visibility bukan 0, animasi sebelumnya dibatalkan.
- Method memeriksa kondisi INVISIBLE (4) dan GONE (8).
- Bagian akhir cabang penyembunyian belum diperoleh.

Kesimpulan:
BatteryBarController menggunakan pengaturan visibilitas generik Home Status Bar, termasuk animasi masuk. Perilaku akhir saat disembunyikan belum dapat dipastikan.

## Audit access$adjustVisibility() - cabang penyembunyian

Temuan terverifikasi:
- Jika View sudah INVISIBLE (4) dan targetnya tetap 4, method langsung selesai.
- Jika View sudah GONE (8) dan targetnya tetap 8, method langsung selesai.
- Method menentukan apakah View sebelumnya sudah tersembunyi.
- Jika shouldAnimateChange aktif dan View masih terlihat, animasi alpha menuju 0.0 dimulai.
- Output belum mencakup sisa animasi keluar dan penetapan visibility akhir.

Kesimpulan:
Pengaturan visibilitas BatteryBarController menggunakan method generik yang mendukung INVISIBLE, GONE, dan animasi alpha. Detail penyelesaian animasi masih perlu diperiksa.

## Audit lengkap access$adjustVisibility() - animasi keluar

File:
smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl.smali

Temuan terverifikasi:
- Animasi masuk: alpha menuju 1.0, durasi 320 ms, start delay 50 ms, interpolator ALPHA_IN.
- Animasi keluar: alpha menuju 0.0, durasi 160 ms, start delay 0 ms, interpolator ALPHA_OUT.
- Animasi keluar memakai HomeStatusBarViewBinderImpl$hide$1 sebagai withEndAction.
- hide$1 menerima View dan nilai state visibility.
- Jika animasi tidak diperlukan atau View sudah tersembunyi, alpha langsung diatur menjadi 0.0.
- Isi hide$1 belum diperiksa; nilai visibility akhir belum dipastikan.

Kesimpulan:
BatteryBarController menggunakan mekanisme visibilitas generik Home Status Bar dengan animasi masuk dan keluar. Belum ada bukti bahwa controller memiliki aturan visibilitas khusus di method ini.

## Audit HomeStatusBarViewBinderImpl$hide$1

File:
smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$hide$1.smali

Temuan terverifikasi:
- Callback memiliki method run().
- Mengambil View dari field $this_hide.
- Mengambil nilai visibility dari field $state.
- Memanggil View.setVisibility($state).
- Callback ini digunakan sebagai withEndAction pada animasi keluar access$adjustVisibility().

Kesimpulan:
Setelah animasi alpha keluar selesai, View menerima nilai visibility dari state yang diberikan. Nilai akhir tidak di-hardcode menjadi INVISIBLE atau GONE dalam callback.
BatteryBarController menggunakan mekanisme generik ini bersama komponen Home Status Bar lainnya.

## Audit FlowCollector HomeStatusBarViewBinderImpl $12$1

File:
smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$bind$1$1$12$1.smali

Temuan terverifikasi:
- Class mengimplementasikan Kotlin FlowCollector.
- emit() menerima objek VisibilityModel.
- Satu VisibilityModel diterapkan melalui access$adjustVisibility() kepada:
  1. notificationIconsArea
  2. batteryBar
  3. leftLogo
- Ketiga komponen menggunakan objek VisibilityModel yang sama pada setiap emit.

Kesimpulan:
BatteryBarController, notification area, dan left logo mengikuti satu aliran visibilitas bersama. Sumber Flow belum diketahui dan harus ditelusuri dari coroutine induk $12.

## Audit sumber Flow visibility Home Status Bar

File:
smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/binder/HomeStatusBarViewBinderImpl$bind$1$1$12.smali

Temuan terverifikasi:
- Coroutine mengambil HomeStatusBarViewModelImpl.isNotificationIconContainerVisible.
- Field tersebut bertipe kotlinx.coroutines.flow.Flow.
- Flow dikumpulkan menggunakan collect() dengan callback $bind$1$1$12$1.
- Callback menerapkan VisibilityModel yang diterima kepada notificationIconsArea, batteryBar, dan leftLogo.

Kesimpulan:
BatteryBarController, notification icon area, dan left logo mengikuti Flow isNotificationIconContainerVisible yang sama. Belum diketahui bagaimana ViewModel menghasilkan Flow tersebut dan kondisi apa yang mengubah nilainya.

## Audit HomeStatusBarViewModelImpl - sumber visibility

File:
smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/viewmodel/HomeStatusBarViewModelImpl.smali

Temuan terverifikasi:
- isNotificationIconContainerVisible bertipe kotlinx.coroutines.flow.Flow.
- Constructor menerima HomeStatusBarInteractor, HomeStatusBarIconBlockListInteractor, StatusBarVisibilityInteractor, StatusBarNotificationIconsInteractor, dan HeadsUpNotificationInteractor.
- ViewModel menyimpan unifiedBatteryViewModel melalui provider Dagger.
- Belum diketahui interactor dan transformasi Flow yang secara langsung membentuk isNotificationIconContainerVisible.

Kesimpulan:
Sumber visibility harus ditelusuri dari assignment field dan operasi Flow di constructor. Keberadaan unifiedBatteryViewModel belum membuktikan bahwa BatteryBar memakai Compose battery.

## Audit: Home notification container visibility — input Flow terpetakan

File utama:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/viewmodel/HomeStatusBarViewModelImpl.smali`

### Pemetaan input Flow
Pemanggilan:
`FlowKt.combine(v13, v3, v1, callback)`

Hasil pemetaan register:
- `v13`: `StatusBarVisibilityInteractor.shouldHomeStatusBarBeVisible`
- `v3`: Flow `isAnyChipVisible`, dibentuk dari `flowCombine(v5, v7, ...)` dan disimpan ke field `isAnyChipVisible`.
- `v1`: `HomeStatusBarInteractor.visibilityViaDisableFlags`

Urutan tersebut diteruskan ke callback:
`HomeStatusBarViewModelImpl$isNotificationIconContainerVisible$1`

### Logika callback terverifikasi
- Argumen pertama (`p1`): shouldHomeStatusBarBeVisible.
- Argumen kedua (`p2`): isAnyChipVisible.
- Argumen ketiga (`p3`): StatusBarDisableFlagsVisibilityModel.
- Jika p2 true, hasil GONE.
- Jika p1 false, hasil GONE.
- Jika areNotificationIconsAllowed false, hasil GONE.
- Hanya jika p2 false, p1 true, dan areNotificationIconsAllowed true, hasil VISIBLE.
- Properti animate dari model disable flags diteruskan ke VisibilityModel.

### Dampak ke komponen Home
Flow `isNotificationIconContainerVisible` yang sama diterapkan oleh binder kepada:
- notificationIconsArea
- batteryBar
- leftLogo

Dengan demikian BatteryBar Home berbagi aturan visibilitas container notifikasi. Visibilitasnya tidak hanya bergantung pada status baterai.

### Status
- Pemetaan ketiga input Flow: TERKONFIRMASI.
- Logika callback: TERKONFIRMASI.
- Hubungan visibility Flow dengan tiga komponen: TERKONFIRMASI.
- Belum ada perubahan Smali, XML, resource, atau APK.
- Audit masih berlangsung; belum masuk tahap implementasi.

### Langkah berikutnya
Audit jalur `isAnyChipVisible` untuk memahami kondisi yang membuat input kedua bernilai true, lalu lanjutkan penelusuran aturan visibility Home sebelum menentukan strategi port iPhone Duo.

## Audit lanjutan: sumber isAnyChipVisible

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/viewmodel/HomeStatusBarViewModelImpl.smali`

### Dua input terverifikasi
Flow dibentuk melalui:
`FlowKt.flowCombine(v5, v7, isAnyChipVisibleCallback)`

- Input pertama `v5`: field `hasOngoingActivityChips`.
- `hasOngoingActivityChips` adalah Flow hasil transformasi dari `chipsVisibilityModel`.
- `chipsVisibilityModel` dibentuk dari `OngoingActivityChipsViewModel.chips` dan Flow `canShowOngoingActivityChips`.
- Input kedua `v7`: register yang dipindahkan dari `p4`, yaitu `StatusBarVisibilityInteractor.canShowOngoingActivityChips`.

### Logika callback
`HomeStatusBarViewModelImpl$isAnyChipVisible$1`:
- Membaca dua Boolean.
- Menghasilkan true hanya jika keduanya true.
- Secara logika: `hasOngoingActivityChips && canShowOngoingActivityChips`.

### Dampak ke Home status bar
`isAnyChipVisible` menjadi input kedua dari `isNotificationIconContainerVisible`.
Jika true, callback notification container menghasilkan GONE.
Visibility yang sama diterapkan kepada notificationIconsArea, batteryBar, dan leftLogo.

### Batas kesimpulan
Telah terverifikasi adanya coupling antara kondisi Ongoing Activity Chips dan visibilitas BatteryBar Home.
Belum diaudit detail transformasi `chipsVisibilityModel` dan makna Boolean `hasOngoingActivityChips`; jangan menyimpulkan perilaku spesifik chip di luar logika yang terbukti.

### Status
Audit-only. Tidak ada perubahan Smali/XML/resource/APK.

### Langkah berikutnya
Audit callback `chipsVisibilityModel` untuk mengetahui bagaimana daftar `OngoingActivityChipsViewModel.chips` dikonversi menjadi `ChipsVisibilityModel`, lalu bagaimana `hasOngoingActivityChips` memperoleh Boolean.

## Audit lanjutan: pembentukan ChipsVisibilityModel

### Callback chipsVisibilityModel
File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/viewmodel/HomeStatusBarViewModelImpl$chipsVisibilityModel$1.smali`

Temuan:
- Callback mengimplementasikan Function3.
- Input pertama bertipe `MultipleOngoingActivityChipsModel`.
- Input kedua bertipe Boolean.
- Kedua input diteruskan ke konstruktor:
  `ChipsVisibilityModel(MultipleOngoingActivityChipsModel, boolean)`.
- Callback tidak menghitung jumlah chip secara langsung; ia membungkus kedua input menjadi model.

### Mapper hasOngoingActivityChips
File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/viewmodel/HomeStatusBarViewModelImpl$special$$inlined$map$1.smali`

Temuan:
- File merupakan Flow mapper dengan beberapa cabang berdasarkan `$r8$classId`.
- Cabang memakai inner collector:
  `HomeStatusBarViewModelImpl$special$$inlined$map$1$2`.
- Potongan collect saja belum memperlihatkan ekspresi transformasi Boolean untuk `hasOngoingActivityChips`.
- Belum dapat dipastikan apakah transformasi hanya memeriksa daftar chip kosong atau memiliki kondisi tambahan.

### Kesimpulan sementara
`chipsVisibilityModel` menggabungkan model chip dan Boolean izin menampilkan ongoing activity chips.
Hubungan detail antara model tersebut dan Boolean `hasOngoingActivityChips` masih perlu diaudit pada inner mapper.

### Status
Audit-only. Tidak ada perubahan Smali, XML, resource, atau APK.

### Langkah berikutnya
Audit `special$$inlined$map$1$2.smali` dan lokasi pembuatan mapper untuk memastikan cabang yang menghasilkan `hasOngoingActivityChips`.

## Audit terverifikasi: logika hasOngoingActivityChips

File:
`smali_classes2/com/android/systemui/statusbar/pipeline/shared/ui/viewmodel/HomeStatusBarViewModelImpl$special$$inlined$map$1$2.smali`

Cabang yang relevan:
- `$r8$classId = 0`
- Mapper menerima `ChipsVisibilityModel`.
- Mengambil `ChipsVisibilityModel.chips`.
- Mengambil `MultipleOngoingActivityChipsModel.active`.

### Logika Boolean
- Jika `active` kosong, hasil false.
- Jika tidak kosong, iterasi setiap `OngoingActivityChipModel.Active`.
- Memeriksa field `isHidden`.
- Jika ditemukan satu chip dengan `isHidden == false`, hasil true.
- Jika semua chip yang diperiksa tersembunyi, hasil false.

Makna:
`hasOngoingActivityChips` menunjukkan keberadaan minimal satu active chip yang tidak tersembunyi.

### Rantai dampak ke BatteryBar
1. `hasOngoingActivityChips` berasal dari pemeriksaan active chip yang tidak tersembunyi.
2. `isAnyChipVisible` menggabungkannya dengan `canShowOngoingActivityChips`.
3. Jika keduanya true, `isAnyChipVisible` true.
4. Kondisi tersebut membuat `isNotificationIconContainerVisible` menghasilkan GONE.
5. Flow visibility yang sama diterapkan kepada `notificationIconsArea`, `batteryBar`, dan `leftLogo`.

### Kesimpulan
BatteryBar Home memiliki ketergantungan visibilitas terhadap kondisi Ongoing Activity Chips melalui Flow visibilitas notification icon container. Ini bukan pemeriksaan status baterai.

### Batas audit
Belum ditelusuri sumber pembentukan daftar `active` dan asal field `isHidden`.

### Status
Audit-only. Tidak ada perubahan Smali, XML, resource, atau APK.

### Langkah berikutnya
Telusuri pembentukan `MultipleOngoingActivityChipsModel.active` dan sumber nilai `isHidden` untuk memahami kapan chip dianggap aktif dan tersembunyi.

## Audit: struktur model Active dan Multiple Chips

### OngoingActivityChipModel.Active
File:
`smali_classes2/com/android/systemui/statusbar/chips/ui/model/OngoingActivityChipModel$Active.smali`

Temuan:
- `isHidden` merupakan field final bertipe Boolean.
- Konstruktor menerima nilai tersebut melalui parameter `p10`.
- Konstruktor menyimpan nilai menggunakan `iput-boolean` ke field `isHidden`.
- Dengan demikian, nilai tersembunyi sudah tersedia pada objek Active ketika model dibentuk.

### MultipleOngoingActivityChipsModel
File:
`smali_classes2/com/android/systemui/statusbar/chips/ui/model/MultipleOngoingActivityChipsModel.smali`

Memiliki tiga field daftar:
- `active`
- `inactive`
- `overflow`

### Lokasi pemrosesan isHidden
Pencarian referensi menemukan:
- `chips/ui/compose/OngoingActivityChipsKt.smali`
- `chips/ui/viewmodel/OngoingActivityChipsViewModel$special$$inlined$map$1$2.smali`
- `chips/ui/viewmodel/OngoingActivityChipsViewModel$special$$inlined$map$3$2.smali`
- `chips/ui/viewmodel/OngoingActivityChipsViewModel$unrefinedChips$2.smali`

Belum diketahui aturan yang menentukan nilai isHidden. Referensi tersebut merupakan target audit lanjutan.

### Kesimpulan
HomeStatusBarViewModelImpl menggunakan nilai isHidden yang sudah tersimpan pada setiap Active chip. Sumber keputusan nilai tersebut berada di jalur pembentukan/pemrosesan model chip, belum terbukti pada tahap ini.

### Status
Audit-only. Tidak ada perubahan Smali, XML, resource, atau APK.

### Langkah berikutnya
Audit OngoingActivityChipsViewModel, terutama unrefinedChips dan dua mapper yang membaca isHidden.

## Audit OngoingActivityChipsViewModel: penyaringan chip

### 1. unrefinedChips
File:
`smali_classes2/com/android/systemui/statusbar/chips/ui/viewmodel/OngoingActivityChipsViewModel$unrefinedChips$2.smali`

Temuan:
- Callback menerima MultipleOngoingActivityChipsModel dan Boolean.
- Ketika Boolean false, mengambil daftar active.
- Mengumpulkan chip dengan isHidden == false.
- Memeriksa apakah jumlah chip yang lolos minimal dua.
- Jika minimal dua, pemrosesan lanjutan memeriksa icon dan jenis Content.
- Output audit belum mencakup keseluruhan kondisi dan hasil pemrosesan.

### 2. Mapper map$1
File:
`smali_classes2/com/android/systemui/statusbar/chips/ui/viewmodel/OngoingActivityChipsViewModel$special$$inlined$map$1$2.smali`

Temuan:
- Membentuk MultipleOngoingActivityChipsModel baru.
- Menggunakan daftar active, inactive, dan overflow.
- Pemrosesan Active mempertimbangkan screenRecord, isHidden, dan penghitung v12.
- Belum cukup bukti untuk menyimpulkan seluruh aturan pembagian daftar.

### 3. Mapper map$3
File:
`smali_classes2/com/android/systemui/statusbar/chips/ui/viewmodel/OngoingActivityChipsViewModel$special$$inlined$map$3$2.smali`

Temuan:
- Menerima List.
- Mengiterasi elemen Active.
- Membaca field isHidden.
- Kondisi penyaringan dan hasil akhirnya belum terlihat lengkap.

### Kesimpulan sementara
isHidden digunakan pada beberapa tahap pemrosesan Ongoing Activity Chips, bukan hanya pada HomeStatusBarViewModelImpl. Aturan lengkap pembentukan active dan overflow belum selesai diaudit.

### Status
Audit-only. Tidak ada perubahan Smali, XML, resource, atau APK.

### Langkah berikutnya
Ambil sisa kode unrefinedChips, bagian akhir mapper map$1, dan sisa mapper map$3 untuk memastikan aturan penyaringan dan pembagian chip.

## Audit map$3: ekstraksi notificationKey chip terlihat

File:
`smali_classes2/com/android/systemui/statusbar/chips/ui/viewmodel/OngoingActivityChipsViewModel$special$$inlined$map$3$2.smali`

Temuan:
- Mengiterasi daftar Active.
- Memeriksa field isHidden.
- Hanya Active dengan isHidden == false yang dimasukkan ke daftar hasil.
- Membuat daftar baru untuk notificationKey.
- Mengambil notificationKey dari setiap Active yang lolos.
- notificationKey null dilewati.
- Daftar notificationKey dikirim melalui FlowCollector.emit().

Kesimpulan:
Tahap ini menghasilkan daftar notificationKey dari chip Active yang terlihat. Pemanfaatan daftar tersebut pada tahap berikutnya belum terverifikasi.

Status:
Audit-only. Tidak ada perubahan Smali, XML, resource, atau APK.

## Audit map$1: pemetaan Active, Inactive, Overflow

File:
`smali_classes2/com/android/systemui/statusbar/chips/ui/viewmodel/OngoingActivityChipsViewModel$special$$inlined$map$1$2.smali`

Temuan terverifikasi:
- v6 = active.
- v7 = overflow.
- v8 = inactive.
- Urutan sumber: notifs, kemudian screenRecord, shareToApp, castToOtherDevice, dan call.
- Penghitung kuota Active dimulai dari 3.
- Active masuk ke active jika kuota masih tersedia dan tidak terkena kondisi khusus shareToApp ketika screenRecord juga Active.
- Kuota berkurang hanya jika chip yang dimasukkan ke active memiliki isHidden == false.
- Active yang tidak masuk active dimasukkan ke overflow.
- Inactive dimasukkan ke inactive.
- Karena chip tersembunyi tidak mengurangi kuota, jumlah elemen active dapat melebihi tiga.

Kesimpulan:
Kuota tiga membatasi jumlah chip Active yang terlihat, bukan selalu jumlah total elemen dalam daftar active.

Status:
Audit-only. Tidak ada perubahan Smali, XML, resource, atau APK.

## Audit: sumber AppVisibilityModel dan notification chip

Temuan terverifikasi:

1. Model:
   smali/com/android/systemui/activity/data/model/AppVisibilityModel.smali
   - isAppCurrentlyVisible adalah Boolean final.
   - Constructor (Z, Long) menyimpan p1 langsung ke isAppCurrentlyVisible.
   - lastAppVisibleTime disimpan dari p2.

2. Repository:
   smali/com/android/systemui/activity/data/repository/ActivityManagerRepositoryImpl.smali
   - createAppVisibilityFlow memanggil createIsAppVisibleFlow.
   - Flow memakai distinctUntilChanged dan runningFold.
   - Nilai awal AppVisibilityModel adalah false, lastAppVisibleTime null.
   - createIsAppVisibleFlow memakai conflatedCallbackFlow, distinctUntilChanged, onStart, dan backgroundContext.

3. Callback:
   ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.smali
   - Mengimplementasikan ActivityManager.OnUidImportanceListener.
   - onUidImportance mengabaikan callback jika UID berbeda dari creationUid.
   - Untuk UID yang sama, importance <= 100 menghasilkan true.
   - Importance > 100 menghasilkan false.
   - Boolean dikirim melalui ProducerScope.trySend.

4. Pembentukan model:
   ActivityManagerRepositoryImpl$createAppVisibilityFlow$1.smali
   - Boolean Flow menjadi input runningFold.
   - true menghasilkan AppVisibilityModel(true, currentTimeMillis).
   - false menghasilkan AppVisibilityModel(false, lastAppVisibleTime sebelumnya).

5. Rantai notification chip:
   AppVisibilityModel.isAppCurrentlyVisible
   -> NotificationChipModel.isAppVisible
   -> PrunedNotificationChipModel.isAppVisible
   -> OngoingActivityChipModel.Active.isHidden.

6. Pada jalur notification chip yang diperiksa, isAppVisible diteruskan sebagai argumen isHidden tanpa negasi. Dengan demikian importance <= 100 pada UID terkait menghasilkan isHidden=true.

Batas kesimpulan:
- Temuan ini membuktikan jalur notification chip.
- Belum membuktikan bahwa seluruh jenis Ongoing Activity menggunakan aturan yang sama.
- Belum mengaudit registrasi dan pelepasan OnUidImportanceListener.
- Belum ada perubahan Smali, XML, resource, build, atau runtime test.

Status: audit sumber AppVisibilityModel selesai; lanjutkan audit registrasi listener dan jalur awal pemeriksaan visibility.

## Audit: sumber AppVisibilityModel dan notification chip

Temuan terverifikasi:

1. Model:
   smali/com/android/systemui/activity/data/model/AppVisibilityModel.smali
   - isAppCurrentlyVisible adalah Boolean final.
   - Constructor (Z, Long) menyimpan p1 langsung ke isAppCurrentlyVisible.
   - lastAppVisibleTime disimpan dari p2.

2. Repository:
   smali/com/android/systemui/activity/data/repository/ActivityManagerRepositoryImpl.smali
   - createAppVisibilityFlow memanggil createIsAppVisibleFlow.
   - Flow memakai distinctUntilChanged dan runningFold.
   - Nilai awal AppVisibilityModel adalah false, lastAppVisibleTime null.
   - createIsAppVisibleFlow memakai conflatedCallbackFlow, distinctUntilChanged, onStart, dan backgroundContext.

3. Callback:
   ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.smali
   - Mengimplementasikan ActivityManager.OnUidImportanceListener.
   - onUidImportance mengabaikan callback jika UID berbeda dari creationUid.
   - Untuk UID yang sama, importance <= 100 menghasilkan true.
   - Importance > 100 menghasilkan false.
   - Boolean dikirim melalui ProducerScope.trySend.

4. Pembentukan model:
   ActivityManagerRepositoryImpl$createAppVisibilityFlow$1.smali
   - Boolean Flow menjadi input runningFold.
   - true menghasilkan AppVisibilityModel(true, currentTimeMillis).
   - false menghasilkan AppVisibilityModel(false, lastAppVisibleTime sebelumnya).

5. Rantai notification chip:
   AppVisibilityModel.isAppCurrentlyVisible
   -> NotificationChipModel.isAppVisible
   -> PrunedNotificationChipModel.isAppVisible
   -> OngoingActivityChipModel.Active.isHidden.

6. Pada jalur notification chip yang diperiksa, isAppVisible diteruskan sebagai argumen isHidden tanpa negasi. Dengan demikian importance <= 100 pada UID terkait menghasilkan isHidden=true.

Batas kesimpulan:
- Temuan ini membuktikan jalur notification chip.
- Belum membuktikan bahwa seluruh jenis Ongoing Activity menggunakan aturan yang sama.
- Belum mengaudit registrasi dan pelepasan OnUidImportanceListener.
- Belum ada perubahan Smali, XML, resource, build, atau runtime test.

Status: audit sumber AppVisibilityModel selesai; lanjutkan audit registrasi listener dan jalur awal pemeriksaan visibility.

## Audit: registrasi dan cleanup AppVisibility listener

Temuan terverifikasi:

1. File:
   smali/com/android/systemui/activity/data/repository/ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1.smali

2. Registrasi listener:
   - Membuat ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.
   - Mengambil ActivityManager dari field activityManager.
   - Memanggil addOnUidImportanceListener(listener, 100).
   - Registrasi dilindungi try-catch SecurityException.
   - Jika SecurityException terjadi, error dicatat melalui Logger.

3. Mekanisme cleanup:
   - Setelah registrasi, coroutine membuat ExternalSyntheticLambda2.
   - Lambda menyimpan ActivityManagerRepositoryImpl pada f$0.
   - Lambda menyimpan objek listener pada f$1.
   - Lambda diberikan kepada ProduceKt.awaitClose().

4. Isi callback cleanup:
   File:
   smali/com/android/systemui/activity/data/repository/ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda2.smali

   - Mengambil ActivityManager dari f$0.
   - Mengambil listener yang sama dari f$1.
   - Memanggil removeOnUidImportanceListener(listener).
   - Mengembalikan Kotlin Unit.

5. Kesimpulan:
   - Listener didaftarkan dengan ambang importance 100.
   - Flow menggunakan awaitClose untuk menjalankan callback cleanup.
   - Objek listener yang dilepas adalah objek yang sama dengan yang didaftarkan.
   - Mekanisme pelepasan listener terverifikasi pada jalur cleanup awaitClose.

Batas kesimpulan:
- Belum memeriksa perilaku jika registrasi gagal karena SecurityException secara menyeluruh.
- Belum mengaudit initial visibility check pada onStart.
- Belum ada perubahan Smali, XML, resource, build, atau runtime test.

Status: audit registrasi dan cleanup listener selesai.
Langkah berikutnya: audit initial visibility check pada createIsAppVisibleFlow$2.smali.

## Audit: initial visibility check AppVisibility

File:
smali/com/android/systemui/activity/data/repository/ActivityManagerRepositoryImpl$createIsAppVisibleFlow$2.smali

Temuan terverifikasi:

1. Coroutine ini digunakan sebagai onStart pada createIsAppVisibleFlow.

2. Pemeriksaan awal:
   - Mengambil ActivityManager dari ActivityManagerRepositoryImpl.activityManager.
   - Mengambil UID dari $creationUid.
   - Memanggil ActivityManager.getUidImportance(creationUid).
   - Membandingkan importance dengan 0x64 (100).
   - Importance <= 100 menghasilkan Boolean true.
   - Importance > 100 menghasilkan Boolean false.

3. Pengiriman nilai:
   - Hasil dikonversi menjadi java.lang.Boolean.
   - Hasil dicatat melalui Logger level DEBUG.
   - Nilai dikirim melalui FlowCollector.emit().

4. Penanganan SecurityException:
   - Pemeriksaan awal dan emit berada dalam jalur try-catch SecurityException.
   - Jika SecurityException terjadi, error dicatat melalui Logger level ERROR.
   - Coroutine kemudian mengirim Boolean.FALSE melalui FlowCollector.emit().
   - Setelah proses selesai, coroutine mengembalikan Kotlin Unit.

5. Rantai AppVisibility yang telah diaudit:
   - onStart melakukan pemeriksaan awal getUidImportance().
   - Listener didaftarkan melalui addOnUidImportanceListener(listener, 100).
   - Callback listener memfilter creationUid dan mengubah importance <= 100 menjadi true.
   - awaitClose menjalankan callback cleanup.
   - Cleanup memanggil removeOnUidImportanceListener() menggunakan objek listener yang sama.
   - Flow hasil pemeriksaan diteruskan ke runningFold untuk membentuk AppVisibilityModel.

Batas kesimpulan:
- Belum mengaudit seluruh konsumen AppVisibilityModel di luar jalur notification chip yang telah diperiksa.
- Belum ada perubahan Smali, XML, resource, build, atau runtime test.

Status: audit initial visibility check selesai.
Langkah berikutnya: audit konsumen AppVisibilityModel lainnya untuk memetakan dampak visibility pada fitur SystemUI lain.

## Audit Konsumen AppVisibilityModel — 18 Desember 2026

### Konteks
Audit pencarian seluruh referensi AppVisibilityModel pada direktori smali dan smali_classes* SystemUI hasil dekompilasi.

### Temuan terverifikasi
1. AppVisibilityModel.smali berisi definisi model, constructor, equality/hashCode, getter/toString, serta akses field internal.
2. ActivityManagerRepositoryImpl.smali dan ActivityManagerRepositoryImpl$createAppVisibilityFlow$1.smali merupakan jalur pembentukan dan pembaruan AppVisibilityModel.
3. Satu konsumen eksternal ditemukan:
   smali_classes2/com/android/systemui/statusbar/chips/notification/domain/interactor/SingleNotificationChipInteractor$notificationChip$1.smali
4. Konsumen tersebut membaca isAppCurrentlyVisible dan lastAppVisibleTime.
5. Tidak ditemukan referensi konsumen eksternal lain dalam hasil pencarian pada direktori smali dan smali_classes*.

### Kesimpulan audit
Berdasarkan cakupan pencarian tersebut, penggunaan AppVisibilityModel yang teridentifikasi di luar repository hanya berada pada jalur SingleNotificationChipInteractor untuk notifikasi chip. Tidak ada dasar dari hasil ini untuk mengubah AppVisibilityModel dalam integrasi iPhone Duo.

### Status
- [x] Definisi dan pembentukan AppVisibilityModel telah diperiksa.
- [x] Jalur konsumen notifikasi chip telah diidentifikasi.
- [x] Pencarian konsumen lain pada smali dan smali_classes* telah dilakukan.
- [x] Tidak ditemukan konsumen eksternal tambahan dalam hasil pencarian.

### Batasan
Kesimpulan ini berlaku untuk referensi yang ditemukan oleh pencarian teks pada direktori smali dan smali_classes*. Ini bukan bukti bahwa tidak ada referensi dinamis atau penggunaan melalui mekanisme lain.

### Langkah berikutnya
Tutup audit konsumen AppVisibilityModel dan lanjutkan penetapan titik integrasi BatteryView dan NetworkView iPhone Duo pada struktur SystemUI asli, dengan mempertahankan komponen bawaan Infinity X.

## Audit Struktur Layout Status Bar untuk Integrasi iPhone Duo — 18 Desember 2026

### Temuan dari XML asli

1. `res/layout/status_bar.xml` menggunakan `PhoneStatusBarView` sebagai root.
2. `status_bar_end_side_content` menampung:
   - `network_traffic_holder`
   - `user_switcher_container`
   - include `system_icons`
   - `statusbar_logo_right`
3. `res/layout/system_icons.xml` memiliki root `LinearLayout` dengan ID `system_icons`.
4. Di dalam `system_icons` terdapat `StatusIconContainer` dengan ID `statusIcons` dan `right_clock_layout` yang berisi `clock_right`.
5. `BatteryBarController` dengan ID `battery_bar` berada langsung di dalam `PhoneStatusBarView`, di luar `system_icons`.
6. Sisi kiri status bar memiliki `status_bar_start_side_content`, logo Infinity X, jam kiri, serta `start_side_notif_and_chip_container`.
7. Area tengah menggunakan `centered_area` dan `clock_center`.

### Kesimpulan sementara

- `system_icons` dan `StatusIconContainer` harus dipertahankan.
- `BatteryBarController` harus dipertahankan karena merupakan komponen Infinity X yang terpisah dari wadah ikon.
- Area kanan (`status_bar_end_side_content`) merupakan kandidat lokasi integrasi tampilan iPhone Duo.
- Belum ditetapkan apakah wadah iPhone Duo akan ditempatkan di dalam atau di luar `system_icons`. Keputusan final menunggu audit binder, pengelolaan ikon, dan urutan layout.

### Status
- [x] Struktur `system_icons.xml` diperiksa.
- [x] Struktur utama `status_bar.xml` diperiksa.
- [x] Posisi komponen Infinity X teridentifikasi.
- [ ] Titik integrasi final belum ditetapkan.

### Langkah berikutnya
Audit binding dan pengelolaan visibilitas `system_icons` serta `StatusIconContainer` untuk menentukan titik pemasangan yang aman tanpa mengganggu ikon sistem dan fitur Infinity X.

## Audit StatusIconContainer dan Pengelolaan Ikon — 18 Desember 2026

### Temuan terverifikasi
1. Dagger menyediakan instance StatusIconContainer melalui providesStatusIconContainerProvider.
2. HomeStatusBarIconBlockListBinder.bind() menerima StatusIconContainer, DarkIconManager, Flow, dan StatusBarIconController.
3. StatusIconContainer mengelola layout ikon, pembatasan ikon, overflow, jarak, dan animasi.
4. ShadeHeaderController juga menggunakan StatusIconContainer untuk kebutuhan Quick Settings.
5. IconManager memiliki jalur pembuatan dan pengelolaan StatusIconContainer.

### Kesimpulan sementara
- StatusIconContainer harus dipertahankan sebagai pengelola ikon sistem.
- BatteryView dan NetworkView iPhone Duo sebaiknya tidak ditambahkan sebagai anak langsung StatusIconContainer.
- Wadah khusus terpisah menjadi kandidat integrasi yang lebih aman.
- Posisi final belum diputuskan sebelum jalur binder dan pengelolaan layout diperiksa lebih lanjut.

### Langkah berikutnya
Periksa HomeStatusBarIconBlockListBinder dan pemanggil bind() untuk memastikan hubungan binder dengan layout status bar.

## Audit StatusIconContainer dan Pengelolaan Ikon — 18 Desember 2026

### Temuan terverifikasi
1. Dagger menyediakan instance StatusIconContainer melalui providesStatusIconContainerProvider.
2. HomeStatusBarIconBlockListBinder.bind() menerima StatusIconContainer, DarkIconManager, Flow, dan StatusBarIconController.
3. StatusIconContainer mengelola layout ikon, pembatasan ikon, overflow, jarak, dan animasi.
4. ShadeHeaderController juga menggunakan StatusIconContainer untuk kebutuhan Quick Settings.
5. IconManager memiliki jalur pembuatan dan pengelolaan StatusIconContainer.

### Kesimpulan sementara
- StatusIconContainer harus dipertahankan sebagai pengelola ikon sistem.
- BatteryView dan NetworkView iPhone Duo sebaiknya tidak ditambahkan sebagai anak langsung StatusIconContainer.
- Wadah khusus terpisah menjadi kandidat integrasi yang lebih aman.
- Posisi final belum diputuskan sebelum jalur binder dan pengelolaan layout diperiksa lebih lanjut.

### Langkah berikutnya
Periksa HomeStatusBarIconBlockListBinder dan pemanggil bind() untuk memastikan hubungan binder dengan layout status bar.

## Audit HomeStatusBarIconBlockListBinder dan Caller — 18 Desember 2026

### Hasil pemeriksaan
- `HomeStatusBarIconBlockListBinder.bind()` menerima empat parameter: `StatusIconContainer`, `DarkIconManager`, `Flow`, dan `StatusBarIconController`.
- Binder membuat coroutine lambda `HomeStatusBarIconBlockListBinder$bind$1`, lalu menjalankannya melalui `RepeatWhenAttachedKt.repeatWhenAttached$default()` dengan `StatusIconContainer` sebagai View pemilik lifecycle.
- Pada `StatusBarRootKt$$ExternalSyntheticLambda3`, caller mengambil View melalui `requireViewById(0x7f0b08c4)` dan melakukan cast ke `StatusIconContainer`.
- Caller mengambil `iconBlockList` dari `HomeStatusBarViewModelImpl`, membuat `DarkIconManager` untuk lokasi `StatusBarLocation.HOME`, lalu memanggil binder dengan Flow dan `StatusBarIconController`.
- Ini membuktikan bahwa `StatusIconContainer` terikat pada pengelolaan ikon status bar, block list, dan lifecycle View SystemUI.

### Keputusan sementara integrasi iPhone Duo
- Jangan menambahkan BatteryView atau NetworkView iPhone Duo sebagai child langsung `StatusIconContainer`.
- Pertahankan pengelolaan ikon bawaan SystemUI dan Infinity X.
- Container khusus iPhone Duo masih perlu ditentukan melalui audit lanjutan pada struktur `StatusBarRoot` dan layout `status_bar.xml`.
- ID `0x7f0b08c4` belum dipetakan ke nama resource pada audit ini; jangan menyimpulkan nama View hanya dari ID tersebut.

### Status
Audit binder dan caller selesai. Belum ada perubahan APK.

## Audit Logika IPhoneDuoNetworkView — 18 Desember 2026

### Sumber data
- Menggunakan ConnectivityManager.getActiveNetwork() dan getNetworkCapabilities() untuk mengetahui jaringan aktif.
- NetworkCapabilities.hasCapability(16) digunakan untuk mendeteksi kondisi jaringan tanpa akses internet.
- Transport Wi-Fi menggunakan WifiManager.getConnectionInfo().getRssi() dan calculateSignalLevel() untuk menghasilkan level 0–4.
- Transport seluler menggunakan TelephonyManager.getDataNetworkType() dan getSignalStrength().
- Tipe jaringan 19 diperlakukan sebagai indikator 4G+.
- Settings.Global.airplane_mode_on membaca mode pesawat.
- Settings.System.show_fourg_icon menentukan pemilihan ikon 4G atau LTE.
- Pembacaan jaringan dibungkus try/catch Throwable.

### Logika tampilan
- Ikon tengah dipilih berdasarkan Wi-Fi, data seluler, mode pesawat, dan kondisi tidak ada internet.
- Indikator bawah berupa empat titik dengan level 0–4.
- Ikon tengah dan mode bawah menggunakan transisi 28 langkah.
- Animasi titik sinyal menggunakan 38 langkah.
- Drawable dicari secara dinamis melalui Resources.getIdentifier() dengan package com.android.systemui.
- Drawable diberi tint melalui PorterDuff.Mode.SRC_IN.

### Lifecycle dan pembaruan
- onAttachedToWindow mendaftarkan DarkIconDispatcher.DarkReceiver, memperbarui tint, dan memulai Runnable.
- onDetachedFromWindow menghapus callback dan melepas DarkIconDispatcher receiver.
- onDarkChanged memperbarui tint dan menginvalidasi View.
- onMeasure menghasilkan ukuran persegi berdasarkan ukuran tinggi; fallback 24 dp.
- Runnable memperbarui animasi setiap 16 ms selama transisi dan menjadwalkan polling 400 ms saat idle.
- Saat animasi berjalan, pembacaan jaringan dibatasi melalui pollCounter; saat idle, status jaringan dibaca setiap siklus 400 ms.

### Catatan kompatibilitas
- WifiManager.getConnectionInfo(), TelephonyManager.getSignalStrength(), dan getDataNetworkType() perlu diverifikasi terhadap API 37 dan implementasi Android 17 target.
- Perlu memeriksa keberadaan seluruh drawable yang dicari secara dinamis.
- Belum ada perubahan pada SystemUI.apk.

### Kesimpulan
IPhoneDuoNetworkView merupakan custom View mandiri yang menggambar indikator jaringan gabungan, mengelola polling dan animasi sendiri, serta mengikuti tint DarkIconDispatcher. Integrasi harus mempertahankan lifecycle, ukuran, dan mekanisme pembaruan tersebut.

## AUDIT LANJUTAN — IPhoneDuoBatteryView (18 Desember 2026)

Melengkapi audit BatteryView sebelumnya, bukan mengulang audit dari awal.

Temuan tambahan:
- `run()` membaca ulang status baterai setiap 125 siklus.
- Interval Runnable sekitar 24 ms ketika animasi charging aktif dan 250 ms ketika animasi tidak aktif.
- Perkiraan interval pembacaan baterai: 3 detik saat animasi aktif dan 31,25 detik saat idle.
- `onMeasure()` menghasilkan ukuran persegi berdasarkan tinggi, dengan fallback 24 dp.
- `onAttachedToWindow()` memulai Runnable dan mendaftarkan DarkReceiver.
- `onDetachedFromWindow()` menghapus callback Runnable dan melepas DarkReceiver.
- `onDraw()` memperbarui geometri ring, menggambar ring, lalu menggambar label.
- Tidak ditemukan pendaftaran BroadcastReceiver baterai permanen; status diperoleh melalui sticky broadcast saat polling.

Status: audit dasar BatteryView sudah pernah dilakukan pada 17 Desember. Pemeriksaan 18 Desember hanya melengkapi bagian yang sebelumnya belum tuntas. Tidak ada perubahan APK.


## AUDIT SELISIH DRAWABLE NETWORKVIEW — HASIL SYSTEMUI TARGET (18 DESEMBER 2026)

Hasil pencocokan 18 nama drawable yang diminta IPhoneDuoNetworkView:
- 14 drawable Wi-Fi, airplane, dan no-internet tersedia pada paket referensi.
- 4 drawable 4G/LTE tidak tersedia pada paket referensi:
  - ic_4g_mobiledata
  - ic_4g_plus_mobiledata
  - ic_lte_mobiledata
  - ic_lte_plus_mobiledata

Pemeriksaan SystemUI target Project Infinity X menemukan kandidat:
- ic_4g_mobiledata_updated
- ic_4g_plus_mobiledata_updated
- ic_lte_mobiledata_updated
- ic_lte_plus_mobiledata_updated

Keempat kandidat berada di res/drawable dan tercatat di res/values/public.xml:
- ic_4g_mobiledata_updated: 0x7f08053b
- ic_4g_plus_mobiledata_updated: 0x7f08053d
- ic_lte_mobiledata_updated: 0x7f080715
- ic_lte_plus_mobiledata_updated: 0x7f080717

Kesimpulan:
- Kandidat pengganti untuk keempat ikon jaringan seluler sudah ditemukan pada SystemUI target.
- Kesetaraan visual, ukuran, dan kecocokan tampilan dengan referensi iPhone Duo belum diverifikasi.
- Belum ada perubahan APK.
- Jangan membuat drawable baru sebelum pemeriksaan kandidat selesai.


## AUDIT LANJUTAN — KOMPATIBILITAS XML IKON 4G/LTE (18 DESEMBER 2026)

Empat kandidat drawable target telah diperiksa langsung:

- `ic_4g_mobiledata_updated.xml`
  - VectorDrawable, ukuran 19 x 13.309998 dp.
  - Viewport 14.88 x 10.42.
  - Satu path, fillColor `#000`.

- `ic_4g_plus_mobiledata_updated.xml`
  - VectorDrawable, ukuran 23 x 12.5 dp.
  - Viewport 19.17 x 10.42.
  - Dua path: ikon 4G dan tanda plus, fillColor `#000`.

- `ic_lte_mobiledata_updated.xml`
  - VectorDrawable, ukuran 20 x 11.919983 dp.
  - Viewport 17.2 x 10.25.
  - Satu path, fillColor `#000`.

- `ic_lte_plus_mobiledata_updated.xml`
  - VectorDrawable, ukuran 25 x 11.849976 dp.
  - Viewport 21.63 x 10.25.
  - Dua path: ikon LTE dan tanda plus, fillColor `#000`.

KESIMPULAN:
Keempat drawable valid sebagai kandidat pengganti empat resource 4G/LTE yang tidak tersedia di bundle referensi. Ukuran intrinsik dan viewport berbeda-beda; tidak boleh diasumsikan memiliki ukuran visual identik. Warna path hitam juga belum membuktikan kompatibilitas dengan mekanisme tint/dark mode SystemUI.

STATUS:
Kandidat ditemukan dan struktur XML telah diperiksa. Belum ada keputusan untuk mengganti resource atau mengubah kode NetworkView. Pemeriksaan cara pemanggilan drawable dan perilaku tint masih diperlukan.

## AUDIT — PEMANGGILAN DAN RENDER IKON 4G/LTE NETWORKVIEW (18 DESEMBER 2026)

Pemeriksaan `IPhoneDuoNetworkView.java` membuktikan:

1. `getCenterDrawableRes()` mencari empat resource secara dinamis melalui `getResId()`:
   - `ic_4g_mobiledata`
   - `ic_4g_plus_mobiledata`
   - `ic_lte_mobiledata`
   - `ic_lte_plus_mobiledata`

2. `getResId()` menggunakan:
   `Resources.getIdentifier(name, "drawable", "com.android.systemui")`.

3. `drawSingleCenterIcon()`:
   - mengambil drawable dengan `getContext().getDrawable(resId)`;
   - menjalankan `mutate()`;
   - menerapkan `mTint` melalui `PorterDuff.Mode.SRC_IN`;
   - menerapkan alpha sesuai progres animasi;
   - menetapkan bounds berdasarkan geometri `mS`, bukan ukuran intrinsik drawable;
   - menggambar drawable ke Canvas.

4. Keempat kandidat resource Infinity X ditemukan dengan akhiran `_updated`, sehingga nama tersebut tidak cocok langsung dengan nama yang dicari NetworkView.

PEMETAAN KANDIDAT:
- `ic_4g_mobiledata` -> `ic_4g_mobiledata_updated`
- `ic_4g_plus_mobiledata` -> `ic_4g_plus_mobiledata_updated`
- `ic_lte_mobiledata` -> `ic_lte_mobiledata_updated`
- `ic_lte_plus_mobiledata` -> `ic_lte_plus_mobiledata_updated`

KESIMPULAN:
Perbedaan nama resource merupakan hambatan integrasi yang teridentifikasi. Ukuran intrinsik bukan hambatan utama karena NetworkView menentukan bounds sendiri. Mekanisme tint juga diterapkan saat menggambar.

BELUM DILAKUKAN:
Tidak ada perubahan XML, Java, Smali, resource ID, atau APK. Strategi implementasi pemetaan nama belum diputuskan.

## AUDIT — CACHE DRAWABLE DAN RESOURCE NETWORKVIEW (18 DESEMBER 2026)

Pemeriksaan `IPhoneDuoNetworkView.java`:

1. Cache resource 4G/LTE:
   - `mRes4g`
   - `mRes4gPlus`
   - `mResLte`
   - `mResLtePlus`

2. Setiap cache ID diperiksa dengan kondisi `!= 0`. Jika masih nol, `getResId()` dipanggil kembali dan hasilnya disimpan.

3. `drawSingleCenterIcon()` menggunakan dua cache drawable:
   - `mCachedCenterDrawable` dan `mCachedCenterRes`
   - `mCachedPrevCenterDrawable` dan `mCachedPrevCenterRes`

4. Jika resource ID nol atau `getDrawable()` menghasilkan null, proses menggambar dilewati. Tidak ditemukan fallback otomatis untuk empat ikon 4G/LTE pada jalur ini.

KESIMPULAN:
Resource yang tidak ditemukan dapat menyebabkan ikon tengah tidak tampil, tetapi jalur yang diperiksa melewati proses menggambar ketika ID nol atau drawable null. Cache ID nol akan dicoba kembali pada pemanggilan selanjutnya.

ARAH IMPLEMENTASI:
Pertahankan mekanisme cache. Pastikan nama resource yang diminta NetworkView tersedia melalui pemetaan nama atau resource alias yang kompatibel.

BELUM ADA MODIFIKASI KODE ATAU RESOURCE.

## AUDIT — PEMERIKSAAN AWAL RESOURCE WI-FI / AIRPLANE TARGET (18 DESEMBER 2026)

Pemeriksaan keberadaan file XML pada `res/drawable/` menghasilkan:

ADA:
- `ic_statusbar_wifi.xml`

TIDAK DITEMUKAN SEBAGAI XML DI LOKASI TERSEBUT:
- `ic_statusbar_airplane`
- `ic_no_internet_available`
- `ic_statusbar_wifi_signal_0` sampai `_4`
- `ic_wifi_signal_0_no_available` sampai `_4_no_available`
- `ic_wifi_signal_no_available`

BATASAN AUDIT:
Pemeriksaan ini hanya memeriksa file XML pada direktori `res/drawable/`. Belum memeriksa format PNG/WebP, direktori `drawable-*`, maupun pemetaan nama resource pada `public.xml`.

KESIMPULAN SEMENTARA:
Kecocokan resource Wi-Fi dan airplane belum dapat dipastikan. Jangan menyatakan resource hilang dari APK dan jangan membuat pengganti sebelum pencarian lintas direktori dan format selesai.

BELUM ADA MODIFIKASI RESOURCE ATAU KODE.

## AUDIT KANDIDAT RESOURCE AIRPLANE INFINITY X

Pencarian seluruh direktori `res` menemukan kandidat:
- `res/drawable/ic_statusbar_airplanemode.xml`
- `res/drawable/stat_sys_airplane_mode.xml`
- `res/drawable/vd_airplane.xml`
- `res/drawable/ic_lock_airplane_mode_enabled.xml`

Pemeriksaan XML:
- `ic_statusbar_airplanemode`: VectorDrawable 24x24dp, memakai tint `?android:colorControlNormal`.
- `stat_sys_airplane_mode`: VectorDrawable 18x16dp, tanpa tint bawaan, path pesawat berwarna hitam.
- `vd_airplane`: VectorDrawable 24x24dp dengan transformasi group.
- `ic_lock_airplane_mode_enabled`: VectorDrawable 24x24dp, ikon pesawat untuk konteks lock.

Kesimpulan sementara:
`stat_sys_airplane_mode` menjadi kandidat awal paling relevan untuk ikon status bar karena ukuran intrinsiknya 18x16dp. Kesetaraan visual dengan resource iPhone Duo `ic_statusbar_airplane` belum diverifikasi. Belum ada resource yang diubah atau APK yang dibangun.

Audit berikutnya: bandingkan XML/path resource airplane iPhone Duo dengan kandidat Infinity X sebelum menetapkan pemetaan resource.

## AUDIT PERBANDINGAN BENTUK IKON AIRPLANE

Perbandingan langsung:
- Referensi iPhone Duo: `ic_statusbar_airplane.xml`
- Kandidat Infinity X: `stat_sys_airplane_mode.xml`

Hasil:
- iPhone Duo menggunakan VectorDrawable 18x18dp dengan viewport 56x56.
- Bentuk pesawat iPhone Duo menghadap ke kanan dengan sayap membentang horizontal.
- Infinity X `stat_sys_airplane_mode` menggunakan VectorDrawable 18x16dp dengan viewport 18x16.
- Bentuk pesawat Infinity X menghadap ke atas dan memiliki siluet berbeda.

Kesimpulan:
`stat_sys_airplane_mode` tidak setara secara visual dan tidak cocok sebagai pengganti langsung ikon airplane iPhone Duo.

Keputusan sementara:
Pertahankan path VectorDrawable referensi iPhone Duo sebagai kandidat resource baru khusus. Jangan menimpa resource airplane bawaan Infinity X. Implementasi dan pengujian tint/ukuran belum dilakukan.

## AUDIT INVENTARIS RESOURCE WI-FI INFINITY X

Pencarian dilakukan pada seluruh direktori `res`, tidak terbatas pada `res/drawable` atau format XML.

Resource yang ditemukan:

Kandidat level Wi-Fi:
- `ic_wifi_0.xml`
- `ic_wifi_1.xml`
- `ic_wifi_2.xml`
- `ic_wifi_3.xml`
- `ic_wifi_24.xml`
- `ic_wifi_0_error.xml`
- `ic_wifi_1_error.xml`
- `ic_wifi_2_error.xml`

Kandidat status dan konektivitas:
- `ic_statusbar_wifi.xml`
- `ic_wifi_off.xml`
- `ic_wifi_off_24.xml`
- `ic_wifi_connecting.xml`
- `ic_qs_wifi_disconnected.xml`
- `ic_qs_no_internet_available.xml`
- `ic_qs_no_internet_unavailable.xml`
- `ic_signal_strength_zero_bar_no_internet.xml`
- `vd_wifi.xml`
- `vd_wifi_connect.xml`

Resource tambahan:
- `ic_wifi_standard_4.xml`
- `ic_wifi_standard_5.xml`
- `ic_wifi_standard_6.xml`
- `ic_wifi_standard_7.xml`
- `ic_carrier_wifi_updated.xml`
- `ic_statusbar_vowifi_tuner.xml`
- `ic_stat_vowifi.png`
- `ic_nk_vowifi.png`
- `ic_nk_vowifi1.png`
- `ic_nk_vowifi12.png`
- `ic_nk_vowifi2.png`

Kesimpulan:
Infinity X memiliki sejumlah kandidat ikon Wi-Fi, termasuk ikon level, error, disconnected, dan status bar. Fungsi visual dan kecocokan masing-masing dengan iPhone Duo belum diverifikasi. Belum ada resource yang diubah.

Audit selanjutnya: periksa XML kandidat `ic_wifi_0` sampai `ic_wifi_3`, varian error, dan `ic_statusbar_wifi` untuk menentukan pemetaan level.
