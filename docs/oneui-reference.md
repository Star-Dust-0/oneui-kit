# أرقام جاهزة للنسخ: `docs/oneui-reference.md`

مصدر الأرقام: `tribalfs/oneui-design` @ `main`، نسخة `0.9.20+oneui8` (clone 14 ديسمبر 2026).
الملفات المرجعية: `lib/src/main/res/values/dimens.xml` · `colors.xml` · `values-night/colors.xml` · `styles.xml` · `themes.xml` · `drawable/*` · `layout/*` · `anim/*` + كود الـwidgets في `lib/src/main/java/dev/oneuiproject/oneui/widget/`.

الأرقام دي **ناقصة عندنا** أو مختلفة، ومطلوبة في المسارين (A و C). كل صف فيه اسم token مقترح للـ`OneUiTokens.kt`.

---

## 1. Segmented (`RoundedTabLayout`) — ناقص عندنا المقاسات، وحركتنا مختلفة

| Token | Light | Dark | المصدر |
|---|---|---|---|
| `segmented.height` | 40dp | 40dp | `oui_des_rounded_tab_min_height` |
| `segmented.cornerRadius` | 20dp | 20dp | `oui_des_rounded_tab_layout_background` |
| `segmented.pill.radius` | 18dp | 18dp | `oui_des_rounded_tab_background_selected` |
| `segmented.pill.stroke` | 2dp (transparent) | 2dp | نفس الملف |
| `segmented.pill.color` | `?colorPrimary` | `?colorPrimary` | نفس الملف |
| `segmented.container` | `#E4E4E7` | `#47474A` | `oui_des_rounded_tab_layout_background_color` |
| `segmented.text.selected` | `#FAFAFF` | `#FAFAFF` | `oui_des_rounded_tab_selected_text_color` |
| `segmented.text.unselected` | `#848487` | `#A3A3A7` | `oui_des_rounded_tab_unselected_text_color` |
| `segmented.text.size` | 15sp | 15sp | `TabTextStyle` |
| `segmented.text.weight` | مختار RobotoMedium / غير مختار RobotoRegular | نفسه | `RoundedTabLayout.updateTextStyle` |
| `segmented.motion` | **عندهم: مفيش حركة (selector فوري)** — احنا: pill يتحرك بسلاسة | — | `RoundedTabLayout.kt` |

## 2. Pill bottom bar (`FloatingActionBar` + `BottomFloatingLayout`) — عندهم بارامترات مش عندنا

| Token | Light | Dark | المصدر |
|---|---|---|---|
| `pillbar.height` | 46dp | 46dp | `oui_des_floating_action_bar_height` |
| `pillbar.width` | 154dp | 154dp | `oui_des_floating_action_bar_btn_width` |
| `pillbar.cornerRadius` | 12dp | 12dp | `oui_des_floating_action_bar_btn_radius` |
| `pillbar.border` | 0.25dp `#DDDDDD` | 0.25dp `#33DDDDDD` | `oui_des_floating_action_bar_border_stroke_color` |
| `pillbar.item.selected.bg` | `#EAEAEB` | `#252528` | `oui_des_floating_action_bar_selected_bg_color` |
| `pillbar.item.unselected.bg` | `#FAFAFF` | `#4D4D52` | `oui_des_floating_action_bar_unselected_bg_color` |
| `pillbar.item.selected.radius` | 8dp | 8dp | `oui_des_floating_action_bar_selected_radius` |
| `pillbar.item.inset` | 4dp | 4dp | `oui_des_floating_action_bar_selected_padding` |
| `pillbar.text.selected` | `#387AFF` | `#387AFF` | `oui_des_floating_action_bar_selected_text_color` |
| `pillbar.text.unselected` | `#B7B7BB` | `#B7B7BB` | `oui_des_floating_action_bar_unselected_text_color` |
| `pillbar.text.size` | 15sp | 15sp | `OneUI.FloatingActionBar.Text` |
| `pillbar.icon.size` | 20dp (margin end 4dp) | 20dp | `oui_des_floating_action_bar_icon_size` |
| `pillbar.margin.bottom` | 16dp | 16dp | `oui_des_floating_action_bar_margin_bottom` |
| `pillbar.elevation` | 3dp | 3dp | `oui_des_floating_action_bar_elevation` |
| `pillbar.motion.slide` | 400ms، `pathInterpolator(0.22, 0.25, 0, 1)` | نفسه | `FloatingActionBar.kt` |
| `pillbar.motion.iconFade` | 400ms (نفس الـinterpolator) | نفسه | `oui_des_floating_action_bar_fade_in/out` |
| `floatingLayout.show/hide` | 200ms، `SINE_IN_OUT_90`، translateY 100% | نفسه | `BottomFloatingLayout.kt` |

## 3. Bottom tab bar (`BottomTabLayout` + `MarginsTabLayout`) — ناقص عندنا الـoverflow

| Token | القيمة | المصدر |
|---|---|---|
| `bottombar.visibleTabs` | 4 كحد أقصى، والباقي في `GridMenuDialog` | KDoc |
| `bottombar.tab.text` | 15sp | `sesl tab` + sample |
| `bottombar.tab.padding` | 8dp | `oui_des_tab_layout_default_tab_padding` |
| `bottombar.sideMargin.min` | 10dp (والأقصى 12.5% من عرض الأب) | `oui_des_tab_layout_default_side_margin` + `TabDimenDefault` |
| `bottombar.motion.show` | slide up 400ms `SINE_IN_OUT_90` | `oui_des_bottom_tab_slide_up` |
| `bottombar.motion.hide` | slide down 300ms + startOffset 100ms `SINE_IN_OUT_90` | `oui_des_bottom_tab_slide_down` |

## 4. Grid menu (`GridMenuDialog`) — مش موجود عندنا

| Token | Light | Dark | المصدر |
|---|---|---|---|
| `gridmenu.item.minSize` | 56 × 78dp | نفسه | `oui_des_grid_menu_dialog_item_min_width/height` |
| `gridmenu.item.gap` | 8dp | 8dp | `..._item_gap` |
| `gridmenu.item.icon` | 24dp | 24dp | `..._item_icon_size` |
| `gridmenu.item.text` | 12sp | 12sp | `..._item_text_size` |
| `gridmenu.item.rippleRadius` | 12dp | 12dp | `..._item_ripple_radius` |
| `gridmenu.item.badgeOffset` | -3dp | -3dp | `..._item_badge_margin_*` |
| `gridmenu.item.ripple` | `#1A000000` | `#33FFFFFF` | `oui_des_grid_menu_dialog_item_ripple_color` |
| `gridmenu.item.content` | `#FF252525` | `#FFFAFAFA` | `oui_des_grid_menu_dialog_item_icon_text_color` |
| `gridmenu.dialog.widthRatio` | 0.6 (0.58 في multi-window، 0.3625 في landscape التابلت) | — | `oui_des_more_menu_dialog_width_ratio*` |
| `gridmenu.dialog.padding` | top 17dp / bottom 9dp / horizontal 8dp | — | `..._padding_*` |
| `gridmenu.motion` | slide 300ms + alpha 150ms `sine_in_out_80`، بداية 50/75/100px حسب الكثافة، ونسخة RTL معكوسة | — | `oui_des_more_menu_dialog_slide_*` |

## 5. Drawer (`DrawerLayout` / `NavDrawerLayout`)

| Token | Light | Dark | المصدر |
|---|---|---|---|
| `drawer.header.height` | 56dp | 56dp | `oui_des_drawer_header_height` |
| `drawer.header.icon` | 48dp (margin 16dp، top 8dp، bottom 1dp) | نفسه | `oui_des_drawer_header_icon_*` |
| `drawer.item.icon` | 24dp (margin start 32dp) | نفسه | `oui_des_drawer_menu_item_icon_*` |
| `drawer.item.text` | 18sp | 18sp | `OneUI.DrawerItemTextStyle` |
| `drawer.item.count` | 13sp `#8C8C8C` | 13sp `#999999` | `oui_des_drawer_menu_item_count_*` |
| `drawer.item.selectedRadius` | 8dp | 8dp | `oui_des_drawer_menu_item_bg_corner_radius` |
| `drawer.category.pill` | radius 26dp، min height 52dp، stroke 0.75dp، elevation 3dp، margins 22/28dp | نفسه | `oui_des_drawer_menu_category_*` |
| `drawer.bg` | `#CCFCFCFC` (تابلت `#EEEEEF`) | `#171717` (تابلت `#17171A`) | `oui_des_drawerlayout_drawer_bg_color` |
| `drawer.dim` | `#33000000` | `#CC000000` | `oui_des_drawerlayout_drawer_dim_color` |
| `drawer.item.selectedBg` | `#0D010102` | `#2D2D30` | `oui_des_drawer_menu_item_selected_bg_color` |

## 6. List rows (`CardItemView` / `SwitchItemView` / `RadioItemView`)

| Token | القيمة | المصدر |
|---|---|---|
| `row.icon.size` | 38dp | `oui_des_cardview_icon_size` |
| `row.icon.margin` | end 16dp، vertical 8dp | `oui_des_cardview_icon_margin_*` |
| `row.padding.vertical` | 8dp (14dp على `sw320dp`) | `oui_des_widget_item_vertical_padding` |
| `row.divider.endMargin` | 24dp | `oui_des_cardview_icon_divider_margin_end` |
| `row.minHeight` | `?listPreferredItemHeightSmall` | layout |
| `row.switch.minWidth` | 32dp، padding start 9dp | `oui_des_widget_switch_item.xml` |
| `row.radio.dividerStart` | 64dp | `oui_des_widget_radio_divider_start_margin` |
| `row.radio.paddingVertical` | 14dp | `oui_des_widget_radio_item.xml` |
| `row.motion.press` | recoil (`SeslRecoilAnimator` + `ItemBackgroundHolder`) | `SemTouchFeedbackAnimator.kt` |

## 7. Dialogs والـpopups

| Token | القيمة | المصدر |
|---|---|---|
| `sheet.enter` | translate 60%→0، 300ms `decelerate_cubic` + alpha 165ms | `oui_des_bottom_sheet_enter` |
| `sheet.exit` | 200ms `sine_out_80` + alpha 140ms | `oui_des_bottom_sheet_exit` |
| `sheet.dim` | 0.35 light / 0.65 dark | `OneUI.BottomSheetDialog(.Light)` |
| `sheet.dragHandle` | min height 24dp | `OneUI.BottomSheet.DragHandle` |
| `tip.arrow` | 16 × 12dp | `oui_des_tip_popup_balloon_arrow_*` |
| `tip.bubble` | 31 × 31dp | `oui_des_tip_popup_bubble_*` |
| `tip.message` | 15sp، margins 18/16dp | `oui_des_tip_popup_balloon_message_*` |
| `tip.button` | 15sp، min height 36dp | `oui_des_tip_popup_balloon_button_minheight` |
| `tip.colors` | bg `#FF474747`، text `#FFFAFAFA` | `oui_des_tip_popup_*` |
| `timepicker.tab` | 53dp، margins 24dp، body 155dp، top 18dp / bottom 16dp | `oui_des_dialog_start_end_time_picker_*` |

## 8. Buttons والهيكل

| Token | القيمة | المصدر |
|---|---|---|
| `button.contained` | text 17sp، radius 26dp | `OneUI.ContainedButtonTheme` |
| `button.contained.minHeight` | 52dp | `OneUI.ContainedButton` |
| `button.outline` | min 196 × 36dp، padding 16.5/9dp، text 15sp، radius 18dp، stroke 0.3dp | `OneUI.ButtonStyleOutline` + `oui_des_btn_outline_bg` |
| `button.outline.colors` | border/text `#252525` / `#666666` light، `#FAFAFA` dark | `oui_des_btn_outline_*` |
| `appinfo.label` | 34sp / sub 13sp | `oui_des_ail_*` |
| `toolbar.edgeInsetHorizontal` | 10dp (radius الزوايا بنفس القيمة) | `ToolbarLayout` |

## 9. Typography والحركة (مشتركة)

| Token | القيمة |
|---|---|
| `type.sizes` | 12 / 13 / 14 / 15 / 17 / 18 / 20 / 22 / 34sp |
| `type.weights` | 300 / 500 / 600 |
| `type.family` | `RobotoRegular` / `RobotoMedium` + `fontFamily="sec"` في الهيكل (خط One UI على أجهزة سامسونج) |
| `motion.emphasized` | `pathInterpolator(0.22, 0.25, 0, 1)`، 400ms |
| `motion.standard` | `SINE_IN_OUT_90`؛ `sine_in_out_80` 300ms؛ `sine_out_80` 200ms؛ `decelerate_cubic` 300ms |
| `motion.fade` | 140 / 150 / 165 / 200ms |
| `motion.check.morph` | 110ms + 180ms (تحديد)، 120ms + 59ms + fade 10ms (إلغاء) |

## 10. Onboarding tips

| Token | القيمة |
|---|---|
| `tips.text.width` | 260–300dp (450/410dp على `w589dp`، 640/435dp على `w711dp`) |
| `tips.text.maxWidth` | `oui_des_obs_item_text_*` |

---

## فجوات مفتوحة محتاجة تأكيد بصري (مش أرقام)

1. **شكل الـsegmented في RTL**: المقاسات واحدة، لكن ترتيب التابات ومعنى "البداية" لازم يتأكد على جهاز عربي.
2. **الـblur**: الـpreset (`BLUR_UI_HIGH_ULTRA_THICK_LIGHT/DARK`) بيشتغل على أجهزة سامسونج الداعمة؛ محتاج fallback للباقي.
3. **recoil**: بيتطلب `SeslRecoilAnimator` (SESL) — في المسار C لازم نحاكيه بـscale (0.98) + alpha.
4. **الألوان من لوحة الجهاز**: لو فعّلنا `theming-meta`، ألوان زي `?colorPrimary` هتتغير مع ثيم الجهاز؛ القيم الثابتة فوق هي الـfallback.
