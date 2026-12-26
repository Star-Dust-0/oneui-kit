# oneui-kit

طبقة تنسيق صغيرة لأندرويد بواجهة One UI: الألوان والمقاسات والأنماط والـdrawables اللي كل تطبيقاتي تقدر
تشاركها، فأي تغيير هنا بيوصل لكلهم.

وحدتين:

- `oneui` — المكتبة. الألوان، والمقاسات، وأنماط النصوص، وأنماط الكارت والصف والزرار والشريحة والمفتاح،
  ومفتاح (switch view)، وأداة طيّ عنوان الصفحة، وثيم DayNight.
- `demo` — شاشة واحدة بتعرض الطبقة كلها. وهي اللي معايناتها بتتصوّر.

## ضيفها لتطبيق

انشر المكتبة على مستودع Maven بتاعك، أو ضيفها كموديول مصدري.

بـartifact منشور:

```groovy
dependencies {
    implementation 'dev.oneui:oneui:1.0.0'
}
```

كموديول مصدري، ضيفها في `settings.gradle` واعتمد على المشروع:

```groovy
// settings.gradle
include ':oneui'
project(':oneui').projectDir = new File('../oneui-kit/oneui')

// app/build.gradle
dependencies {
    implementation project(':oneui')
}
```

بعد كده حط الثيم مرة واحدة في الـmanifest:

```xml
<application android:theme="@style/Theme.OneUi">
```

الفاتح والغامق بيتبعوا إعداد النظام. مفيش حاجة تتغيّر في الكود.

## اللي جوه الطبقة

| المجال | الأسماء |
|---|---|
| الألوان | `oneui_background`, `oneui_card`, `oneui_text`, `oneui_text_secondary`, `oneui_accent`, `oneui_on_accent`, `oneui_accent_container`, `oneui_tonal`, `oneui_divider`, `oneui_switch_off`, `oneui_slider_track`, `oneui_error`, `oneui_success`, `oneui_popup` |
| المقاسات | `oneui_card_radius` (26dp), `oneui_card_margin` (10dp), `oneui_card_gap` (20dp), `oneui_row_padding` (18dp), `oneui_list_row_min_height` (56dp), `oneui_switch_width/height` (32/20dp), `oneui_pill_height` (44dp), `oneui_chip_height` (36dp), `oneui_dialog_corner` (28dp), `oneui_empty_circle` (84dp), `oneui_page_title_size` (35sp) |
| الحاويات | `OneUi.Card`, `OneUi.Divider`, `OneUi.Dialog`, `OneUi.EmptyState` |
| الصفوف | `OneUi.ListRow`, `OneUi.ListRow.Title`, `OneUi.ListRow.Summary` |
| العناصر | `OneUi.PillButton`, `OneUi.PillButton.Tonal`, `OneUi.Chip`, `OneUi.Switch` |
| النصوص | `TextAppearance.OneUi.PageTitle`, `.PageTitle.Small`, `.ListRow.Title`, `.ListRow.Summary`, `.Dialog.Title`, `.Empty.Title`, `.Empty.Summary` |
| الـViews | `dev.oneui.kit.OneUiSwitch`, `dev.oneui.kit.OneUiTitleCollapse` |

`OneUiSwitch` بيرسم مساره 32x20dp بنفسه مع 2dp للـthumb من جوه، فمش بيعتمد على
`switchStyle` بيطلع بالمقاس الصح. لون المسار بيتحرك في 200ms.

`OneUiTitleCollapse.attach(scrollView, largeTitle, smallTitle)` بيدّي الصفحة طيّة عنوان One UI:
العنوان الكبير يفضل في النص، ويطلع لفوق ويتلاشى في أول 45% من الطيّة، والعنوان
الصغير يظهر جنب سهم الرجوع بين 50% و85%.

## الشاشات

سير العمل `Demo screenshots` بيبني تطبيق الديمو، ويشغّله على محاكي أندرويد، ويرفع
`demo-light` و`demo-dark` و`demo-scrolled-light` و`demo-scrolled-dark` و`demo-dialog-light`
و`demo-dialog-dark` كآرتيفاكت اسمه `demo-screenshots`.

## تنسيق One UI على الجهاز

الديمو بيعلن `theming-meta` في الـmanifest وبيشحن `res/xml/meta_998_sesl_app.xml`، وده اللي بيخلّي لوحة ألوان الجهاز
ووضع One UI الغامق يتحكموا في مكونات SESL. أي تطبيق بيستخدم الطبقة دي بينسخ الملف ده
ويغيّر `TargetPackageName` لاسم الحزمة بتاعه.

## الإسناد والترخيص

MIT، شوف `LICENSE`. `Theme.OneUi` مبني على `OneUITheme` من
[tribalfs/oneui-design](https://github.com/tribalfs/oneui-design) (MIT)، واللي بيحل عبر
نسخ SESL من androidx وMaterial Components (Apache-2.0). ملف `NOTICE` بيسرد كل واحد منهم بلينكه
واللي بيتستخدم منه. [Good-Utilities](https://github.com/Alpish08/Good-Utilities) مرجع
لأرقام المقاسات بس؛ مفيش كود أو مورد منسوخ منه.
