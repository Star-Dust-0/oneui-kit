<div align="center">

# oneui-kit

**A small Android style layer for One UI, shared by every app of mine.**

![Platform](https://img.shields.io/badge/platform-Android-green)
![License](https://img.shields.io/badge/license-MIT-blue)

[What is inside](#what-is-in-the-layer) · [Add it to an app](#add-it-to-an-app) · [Project structure](#project-structure)

</div>

oneui-kit holds the tokens, styles and drawables that give an Android app a One UI look: colours, dimensions, text appearances, card, row, button, chip and switch styles, a switch view, a page-title fold helper and a DayNight theme. A change here reaches every app that depends on it.

## Modules

| Module | What it is |
| --- | --- |
| `oneui` | The library: the tokens, styles and the views. |
| `demo` | One screen that shows the whole layer, and what the screenshot workflow captures. |

## What is in the layer

| Area | Names |
| --- | --- |
| **Colours** | `oneui_background`, `oneui_card`, `oneui_text`, `oneui_text_secondary`, `oneui_accent`, `oneui_on_accent`, `oneui_accent_container`, `oneui_tonal`, `oneui_divider`, `oneui_switch_off`, `oneui_slider_track`, `oneui_error`, `oneui_success`, `oneui_popup`. |
| **Dimensions** | `oneui_card_radius` (26dp), `oneui_card_margin` (10dp), `oneui_card_gap` (20dp), `oneui_row_padding` (18dp), `oneui_list_row_min_height` (56dp), `oneui_switch_width/height` (32/20dp), `oneui_pill_height` (44dp), `oneui_chip_height` (36dp), `oneui_dialog_corner` (28dp), `oneui_empty_circle` (84dp), `oneui_page_title_size` (35sp). |
| **Containers** | `OneUi.Card`, `OneUi.Divider`, `OneUi.Dialog`, `OneUi.EmptyState`. |
| **Rows** | `OneUi.ListRow`, `OneUi.ListRow.Title`, `OneUi.ListRow.Summary`. |
| **Controls** | `OneUi.PillButton`, `OneUi.PillButton.Tonal`, `OneUi.Chip`, `OneUi.Switch`. |
| **Text** | `TextAppearance.OneUi.PageTitle`, `.PageTitle.Small`, `.ListRow.Title`, `.ListRow.Summary`, `.Dialog.Title`, `.Empty.Title`, `.Empty.Summary`. |
| **Views** | `dev.oneui.kit.OneUiSwitch`, `dev.oneui.kit.OneUiTitleCollapse`. |

`OneUiSwitch` draws its own 32x20dp track with a 2dp thumb inset, so it does not depend on a `switchStyle` resolving to the right size; the track colour animates over 200ms. `OneUiTitleCollapse.attach(scrollView, largeTitle, smallTitle)` gives a page the One UI title fold: the large title stays centred, drifts up and fades out over the first 45% of the fold, and the small title fades in beside the back arrow between 50% and 85%.

## Screenshots

The demo app, captured from the `Demo screenshots` workflow on an Android emulator.

<div align="center">

| Light | Dark |
| --- | --- |
| <img src="docs/screenshots/demo-light.png" width="240"> | <img src="docs/screenshots/demo-dark.png" width="240"> |
| **Scrolled, light** | **Scrolled, dark** |
| <img src="docs/screenshots/demo-scrolled-light.png" width="240"> | <img src="docs/screenshots/demo-scrolled-dark.png" width="240"> |
| **Dialog, light** | **Dialog, dark** |
| <img src="docs/screenshots/demo-dialog-light.png" width="240"> | <img src="docs/screenshots/demo-dialog-dark.png" width="240"> |

</div>

## Add it to an app

With a published artifact:

```groovy
dependencies {
    implementation 'dev.oneui:oneui:1.0.0'
}
```

As a source module, add it to `settings.gradle` and depend on the project:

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

## Requirements

- Android with AndroidX and Material Components.
- Java 21 for the library module.

## Project structure

```
oneui-kit/
├── oneui/                    the library module
├── demo/                     the demo screen the screenshot workflow captures
├── docs/
│   ├── oneui-reference.md    the One UI reference notes
│   └── screenshots/          the demo screenshots above
├── tools/capture.py          the demo screenshot capture script
├── build.gradle              root build file
└── settings.gradle.kts       module list
```

## Branches and releases

`main` is the only branch, and every change lands on it. The library is consumed as a published artifact or as a source module; there is no app release.

## Attribution and license

`Theme.OneUi` builds on `OneUITheme` from [tribalfs/oneui-design](https://github.com/tribalfs/oneui-design) (MIT), which resolves over the SESL forks of androidx and Material Components (Apache-2.0). `NOTICE` lists each of them.

MIT. See [LICENSE](LICENSE).

<div align="center">

**brought to you by [Instinct](https://instinct.com)**

</div>
