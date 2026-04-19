# UserApp

Bu proje, JSONPlaceholder Users API kullanılarak geliştirilmiş bir Android kullanıcı listesi uygulamasıdır.

## Proje Amacı
Bu uygulamada amaç, Retrofit ile API'den kullanıcı verilerini çekmek, MVVM mimarisi ile katmanlı bir yapı kurmak, StateFlow ile UI durumlarını yönetmek ve Jetpack Compose ile modern bir arayüz oluşturmaktır.

## Kullanılan Teknolojiler
- Kotlin
- Jetpack Compose
- MVVM
- Retrofit
- Gson Converter
- Coroutines
- StateFlow
- Material 3

## Özellikler
- API'den kullanıcı verilerini çekme
- Kullanıcıları listeleme
- Loading durumu gösterme
- Error durumu gösterme
- Tekrar Dene butonu
- Card tabanlı kullanıcı arayüzü

## Bonus Özellik
- Arama çubuğu ile isim veya email'e göre filtreleme

## Proje Yapısı

    com.example.userapp
    ├── data
    │   ├── model
    │   ├── remote
    │   └── repository
    ├── ui
    │   ├── components
    │   ├── screen
    │   └── theme
    └── viewmodel

## Kurulum
1. Projeyi klonlayın.
2. Android Studio ile açın.
3. Gradle sync işlemini tamamlayın.
4. Emulator veya fiziksel cihazda çalıştırın.

## API
Kullanılan API:
https://jsonplaceholder.typicode.com/users

## Ekran Görüntüleri

### Loading
![Loading](./screenshots/loading.png)

### Success
![Success](./screenshots/success.png)

### Search Bonus
![Search](./screenshots/search.png)

### Error
![Error](./screenshots/error.png)

## Not
Bu proje eğitim amaçlı hazırlanmıştır.