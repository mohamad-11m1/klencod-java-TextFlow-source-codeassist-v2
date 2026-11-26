# TextFlow

تطبيق Android حقيقي بلغة Java لاستخراج النصوص من الشاشة محلياً، مع دعم العربية والإنجليزية والنص المختلط. يعمل من زر Quick Settings ويعرض طبقة عائمة لتحديد المنطقة ثم شاشة قابلة للتحرير والنسخ والمشاركة.

## البناء في CodeAssist

1. افتح المجلد `TextFlow` كمشروع Gradle Android.
2. استخدم JDK 17 وAndroid Gradle Plugin 8.6.1، وفعّل تنزيل dependencies من Google وMaven Central.
3. ابنِ APK من `app` ثم ثبّته.
4. افتح التطبيق مرة واحدة، اسمح له بالظهور فوق التطبيقات، واضغط «تنزيل بيانات العربية والإنجليزية». الملفات تحفظ في التخزين الداخلي للتطبيق داخل `tessdata` ولا تدخل ضمن APK.
5. أضف بلاطة TextFlow إلى لوحة الإعدادات السريعة. عند أول استخدام سيطلب Android إذن التقاط الشاشة؛ هذا مطلوب من النظام ولا يمكن تجاوزه. بعد الموافقة تظهر واجهة التحديد فوق أي تطبيق.

## الخصوصية والأداء

لا يتم رفع لقطات الشاشة أو النصوص إلى أي خادم. التنزيل الوحيد هو ملفا Tesseract الرسميان `ara.traineddata` و`eng.traineddata` من مستودع tessdata_fast، وبعد تنزيلهما يعمل OCR محلياً. تُحذف اللقطة المؤقتة عند انتهاء الخدمة، وتعمل الخدمة كـ Foreground Service لإظهار مؤشر النظام.

## ملاحظات Android

يجب على المستخدم منح إذن `SYSTEM_ALERT_WINDOW` يدوياً وإذن MediaProjection في كل جلسة وفق سياسات Android. النص المختلط قد يحتاج إعادة ترتيب بسيطة في حالات RTL المعقدة؛ واجهة النتيجة قابلة للتحرير قبل النسخ أو المشاركة.

## البنية

- `TextFlowTileService`: Quick Settings tile.
- `ConsentActivity`: طلب أذونات النظام دون الحاجة لفتح الشاشة الرئيسية.
- `CaptureService`: MediaProjection + ImageReader + overlay.
- `OcrEngine`: Tesseract Arabic/English محلي.
- `ModelManager`: تنزيل ذري للبيانات وحفظها محلياً.
- `ResultActivity`: تحرير ونسخ ومشاركة.
