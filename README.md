# oneui-kit

A small Android style layer for One UI: the tokens, styles and drawables that every app of mine can
share, so a change here reaches all of them.

Two modules:

- `oneui` — the library. Colours, dimensions, text appearances, card / row / button / chip / switch
  styles, a switch view, a page-title fold helper, and a DayNight theme.
- `demo` — one screen that shows the whole layer. It is what the screenshot workflow captures.

## Add it to an app

Publish the library to your own Maven repository, or include it as a source module.

With a published artifact:

```groovy
dependencies {
    implementation 'dev.oneui:oneui:1.0.0'
}
```

With a source module, add it to `settings.gradle` and depend on the project:

```groovy
// settings.gradle
include ':oneui'
project(':oneui').projectDir = new File('../oneui-kit/oneui')

// app/build.gradle
dependencies {
    implementation project(':oneui')
}
```

Then set the theme once in your manifest:

```xml
<application android:theme="@style/Theme.OneUi">
```

Light and dark follow the system setting. There is nothing to switch in code.

## What is in the layer

| Area | Names |
|---|---|
| Colours | `oneui_background`, `oneui_card`, `oneui_text`, `oneui_text_secondary`, `oneui_accent`, `oneui_on_accent`, `oneui_accent_container`, `oneui_tonal`, `oneui_divider`, `oneui_switch_off`, `oneui_slider_track`, `oneui_error`, `oneui_success`, `oneui_popup` |
| Dimensions | `oneui_card_radius` (26dp), `oneui_card_margin` (10dp), `oneui_card_gap` (20dp), `oneui_row_padding` (18dp), `oneui_list_row_min_height` (56dp), `oneui_switch_width/height` (32/20dp), `oneui_pill_height` (44dp), `oneui_chip_height` (36dp), `oneui_dialog_corner` (28dp), `oneui_empty_circle` (84dp), `oneui_page_title_size` (35sp) |
| Containers | `OneUi.Card`, `OneUi.Divider`, `OneUi.Dialog`, `OneUi.EmptyState` |
| Rows | `OneUi.ListRow`, `OneUi.ListRow.Title`, `OneUi.ListRow.Summary` |
| Controls | `OneUi.PillButton`, `OneUi.PillButton.Tonal`, `OneUi.Chip`, `OneUi.Switch` |
| Text | `TextAppearance.OneUi.PageTitle`, `.PageTitle.Small`, `.ListRow.Title`, `.ListRow.Summary`, `.Dialog.Title`, `.Empty.Title`, `.Empty.Summary` |
| Views | `dev.oneui.kit.OneUiSwitch`, `dev.oneui.kit.OneUiTitleCollapse` |

`OneUiSwitch` draws its own 32x20dp track with a 2dp thumb inset, so it does not depend on a
`switchStyle` resolving to the right size. The track colour animates over 200ms.

`OneUiTitleCollapse.attach(scrollView, largeTitle, smallTitle)` gives a page the One UI title fold:
the large title stays centred, drifts up and fades out over the first 45% of the fold, and the small
title fades in beside the back arrow between 50% and 85%.

## Screenshots

The `Demo screenshots` workflow builds the demo app, runs it on an Android emulator and uploads
`demo-light`, `demo-dark`, `demo-scrolled-light`, `demo-scrolled-dark`, `demo-dialog-light` and
`demo-dialog-dark` as the `demo-screenshots` artifact.

## One UI theming on the device

The demo declares `theming-meta` in its manifest and ships `res/xml/meta_998_sesl_app.xml`, which
is what lets the device palette and the One UI dark mode drive the SESL components. An app using
this kit copies that file and changes `TargetPackageName` to its own package.

## Attribution and licence

MIT, see `LICENSE`. `Theme.OneUi` builds on `OneUITheme` from
[tribalfs/oneui-design](https://github.com/tribalfs/oneui-design) (MIT), which resolves over the
SESL forks of androidx and Material Components (Apache-2.0). `NOTICE` lists each of them with its
link and what is used. [Good-Utilities](https://github.com/Alpish08/Good-Utilities) is a reference
for the token numbers only; no code or resource is copied from it.
