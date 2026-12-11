# NextOrg · Kurum birimi yaşam döngüsü ve yönlendirme

[English](WORKFLOW.md) · [Türkçe](WORKFLOW.tr.md) · [Modül sayfası](../README.tr.md)

Belgelenmiş geliştirme API’si kurumları ve birimleri tutar. Bu akış yayına alınmış yönetim arayüzü, üyelik yönetimi veya üyelikten doğan yetki iddiası değildir.

![İş akışı adımları ve durma koşulu](../assets/workflow.tr.svg)

## Algoritma

1. **Kurum ve birimi seç.** Tam kurum ve birim kimliklerini kullan. Kimliği, hedef uygulamayı, kurum kapsamını ve eylem rolünü doğrula.
2. **Kayıt ve sürümü oku.** Güncel durumu ve sürümü oku. Üst veri değişikliğini etkinleştirme, devre dışı bırakma ve silme kararlarından ayır.
3. **Önerilen değişikliği denetle.** Eski sürümü reddet. Kalıcı silme için doğru rol, etkisiz kayıt ve bağımlı birim olmaması gerekir.
4. **Yalnız izinli hedefleri göster.** Yönlendirme okuru yalnız izinli, etkin hiyerarşi üst verisini görür. Etkisiz üst birim alt birimleri gizler. Okuma yönetim yetkisi vermez.
5. **İşlem kanıtını kaydet.** Özne, işlem, kayıt ve zamanı asgari düzeyde kaydet. Geri bildirim metni ait olduğu modülde kalır; kişisel veri yayımlanmaz.

## Durma koşulları

Üst birim etkisizse alt birimler yönlendirme listesinden çıkar. Eski sürüm, eksik rol ya da belirsiz kapsam yazmaya izin vermez.

## Önerilen kabul kontrolleri

- Eski sürümlü kurgusal istek kaydı değiştirmeden reddedilsin.
- Üst birimin devre dışı kalması yönlendirmede alt birimleri gizlesin.
- Yalnız okuma rolü, üst veri ya da durum değişikliği yapamasın.

Bu dokümantasyon değişikliği yeni bir çalışma zamanı testi veya dağıtım kanıtı değildir.

## Kaynak ve kapsam

- İncelenen `main` commit’i: `fbb1a1713cab653b3757a38092102a5ddbbf0d73`.
- [NextOrg ürün API notları](../README.md)
- [NextRole](https://github.com/human-centered-computing/nextrole)
