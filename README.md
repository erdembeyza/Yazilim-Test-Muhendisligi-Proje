# Yapay Zeka Destekli Yazılım Test Mühendisliği - API Otomasyon Projesi

Bu proje, Yazılım Test Mühendisliği dersi kapsamında geliştirilmiş bir API Test Otomasyonu projesidir. Proje, modern test otomasyon pratiklerini ve yapay zeka destekli test süreçlerini içermektedir.

## 🛠 Kullanılan Teknolojiler
- **Dil:** Java
- **Kütüphane:** Rest Assured
- **Test Çerçevesi:** JUnit 5
- **İnşa Aracı:** Maven

## 🎯 Proje Kapsamı
Proje, `https://jsonplaceholder.typicode.com` servisindeki uç noktaları (endpoints) test eden regresyon testlerini içerir.

### Test Edilen Senaryolar:
1. **GET Sorgusu:** Mevcut kullanıcı verilerinin doğrulanması.
2. **POST Sorgusu:** JSON Request Body kullanılarak yeni bir kayıt oluşturulması.

### Yapılan Kontroller (Assertions):
- **Status Code:** 200 OK ve 201 Created durum kodlarının doğrulanması.
- **Response Body:** Dönen verilerin beklenen değerlerle eşleşmesi.
- **Performans (Time):** Tüm cevapların 3 saniyenin altında dönmesi.

## 🚀 Nasıl Çalıştırılır?
1. Projeyi bilgisayarınıza klonlayın.
2. IntelliJ IDEA veya benzeri bir Java IDE'si ile açın.
3. `src/test/java/ApiRegressionTest.java` dosyasını açın.
4. Sınıf veya metod seviyesindeki "Run" (Yeşil Play) butonuna tıklayın.
