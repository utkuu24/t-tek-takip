# T-TEK Takip v2.0 — Teknik Servis Yönetim Sistemi (Java Swing & Design Patterns)

Teknik servis işletmelerinin müşteri kayıtlarını, tamire gelen cihazları, yedek parça stoklarını ve kullanıcı rollerini yönetebilmesi için **Java Swing** ile geliştirilmiş, **7 farklı GoF Design Pattern** içeren masaüstü uygulaması.

## Uygulanan Tasarım Desenleri (Design Patterns)

| Desen | Sınıflar | Kullanım Amacı |
|---|---|---|
| **Singleton** | `DatabaseManager`, `StokSubject` | Dosya erişim yöneticisinin ve stok bildirim merkezinin uygulama genelinde tek örnek üzerinden çalışması. |
| **Abstract Factory** | `PersonFactory`, `FrameFactory` | Rol ve nesne tipine göre doğru fabrikanın soyut arayüz üzerinden seçilmesi. |
| **Factory Method** | `UserFactory`, `CustomerFactory`, `UserFrameFactory`, `AdminFrameFactory` | `User`/`Customer` nesnelerinin ve rol bazlı `MainFrame`/`AdminFrame` pencerelerinin oluşturulması. |
| **Strategy** | `FileIOStrategy`, `TextFileIOStrategy` | Dosya okuma/yazma davranışının soyutlanarak çalışma zamanında değiştirilebilir hale getirilmesi. |
| **Adapter** | `LegacyFileReader`, `FileReaderAdapter` | Eski satır tabanlı dosya okuyucusunun `FileIOStrategy` arayüzüne uyarlanması. |
| **Observer** | `StokSubject`, `StokObserver`, `MainFrame` | Stok değişikliklerinin kayıtlı ekranlara anlık bildirilmesi. |
| **Decorator** | `ButtonDecorator` | Swing butonlarına birincil, ikincil ve tehlike (primary/secondary/danger) görsel stillerinin dinamik uygulanması. |

## Modüller

- **Kimlik Doğrulama & Rol Yönetimi:** Yönetici (`AdminFrame`) ve standart teknisyen (`MainFrame`) girişi, kullanıcı ekleme/yönetme (`UserManagementFrame`).
- **Müşteri & Cihaz Takibi:** Müşteri kaydı (`MusteriKayitFrame`), tamire cihaz kabulü (`CihazKayitFrame`) ve teslim işlemleri (`CihazTeslimFrame`).
- **Stok Yönetimi:** Parça/marka/model bazlı stok takibi (`StokFrame`, `StokKayitFrame`).

## Derleme ve Çalıştırma

### Gereksinimler

- JDK 17 veya üzeri

```bash
mkdir -p bin
javac -encoding UTF-8 -d bin src/*.java
java -cp bin LoginFrame
```

### Varsayılan Demo Hesapları (`db/user_info.txt`)

- **Admin:** `admin` / `admin`
- **Teknisyen:** `demo` / `demo123`
