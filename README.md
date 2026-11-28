# Gestion des produits

مشروع أندرويد بكوتلين ديال الكونطرول ديال تطوير أندرويد.

## كيفاش تشغّل التطبيق

١. حل المجلد اللي فيه `settings.gradle` فأندرويد ستوديو.
٢. استعمل `JDK 17` وثبّت `Android SDK 34` إلا طلبو منك البرنامج.
٣. دير المزامنة ديال غرادل وشغّل التطبيق فتيليفون ولا فمحاكي فيه أندرويد ٦ ولا أحدث.

تقدر حتى تبني التطبيق من التيرمينال بهاد الأمر.

```sh
./gradlew assembleDebug
```

فويندوز استعمل `gradlew.bat assembleDebug`.

## التمارين

- **التمرين الأول** — صفحة `Login` كتشيّك واش تعمّرو جوج الخانات وكتحل `AjouterProduit` باستعمال `Intent`. تقدر تعمّر العنوان والثمن وتختار تصويرة وتشوفها قبل ما تضغط على `Create`. زر `Cancel` كيرجّعك لصفحة الدخول.
- **التمرين الثاني** — الكلاس `Produit` قابلة للتوريث وفيها الرقم والاسم والوزن والثمن، ومعاها `afficher()` و`getPrice()`.
- **التمرين الثالث** — الكلاس `Telephone` كتورث من `Produit` وكتزيد حجم الشاشة وإصدار النظام. الدالة `estNouveau()` كترجع `true` لأندرويد ١٤ والفوق. فـ `DemoProduits.kt` كاينة `main()` فيها ثلاثة منتجات و`find` كترجع أول منتج الثمن ديالو فوق ١٠٠.

صفحة الدخول غير للتجربة، وتقدر تدخل بأي جوج قيم معمّرين. الرقم كيبدا من واحد فكل مرة كتحلّ صفحة الإضافة، والوزن كيكون صفر حيت الفورميلير ما فيهش خانة ديالو. المنتوج كيتصاوب فالميموار وكيبان ملخّص ديالو.

إلا عندك كومبايلر كوتلين، تقدر تجرّب التمرين الثاني والثالث بوحدهم من المجلد الرئيسي.

```sh
kotlinc app/src/main/java/ma/ofppt/gestionproduits/{Produit,Telephone,DemoProduits}.kt -include-runtime -d /tmp/demo-produits.jar
java -jar /tmp/demo-produits.jar
```

## الرفع لݣيتهاب

فكّ الضغط، وصاوب مستودع خاوي فݣيتهاب، ومن بعد حل التيرمينال فالمجلد ديال المشروع. بدّل الرابط فالأمر الرابع برابط المستودع ديالك.

```sh
git init -b main
git add .
git commit -m "Ajouter le projet Android Gestion Produits"
git remote add origin https://github.com/UTILISATEUR/gestion-produits.git
git push -u origin main
```
