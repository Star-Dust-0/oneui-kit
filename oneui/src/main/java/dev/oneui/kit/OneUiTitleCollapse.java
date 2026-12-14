package dev.oneui.kit;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;

/**
 * The One UI page title fold.
 *
 * The large title stays centred, drifts up slightly and fades out over the first 45% of the fold.
 * The small title fades in beside the back arrow between 50% and 85% of the fold. Nothing slides
 * sideways.
 */
public final class OneUiTitleCollapse implements NestedScrollView.OnScrollChangeListener {

    private final TextView largeTitle;
    private final TextView smallTitle;
    private final float foldPx;
    private final float driftPx;
    private final float collapsedScale;

    private OneUiTitleCollapse(TextView largeTitle, TextView smallTitle, float foldPx, float driftPx) {
        this.largeTitle = largeTitle;
        this.smallTitle = smallTitle;
        this.foldPx = Math.max(1f, foldPx);
        this.driftPx = driftPx;
        this.collapsedScale = 21f / 35f;
        if (smallTitle != null) {
            smallTitle.setAlpha(0f);
        }
    }

    public static OneUiTitleCollapse attach(@NonNull NestedScrollView scroll,
                                            @NonNull TextView largeTitle,
                                            TextView smallTitle) {
        float drift = largeTitle.getResources().getDisplayMetrics().density * 8f;
        OneUiTitleCollapse collapse = new OneUiTitleCollapse(largeTitle, smallTitle, foldFor(largeTitle), drift);
        scroll.setOnScrollChangeListener(collapse);
        collapse.onScrollChange(scroll, 0, 0, 0, 0);
        return collapse;
    }

    private static float foldFor(TextView title) {
        return title.getResources().getDimension(R.dimen.oneui_page_title_line_height) * 3f;
    }

    @Override
    public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
        float progress = Math.min(1f, Math.max(0f, scrollY / foldPx));

        float largeFade = clamp(1f - progress / 0.45f);
        largeTitle.setAlpha(largeFade);
        largeTitle.setScaleX(collapsedScale + (1f - collapsedScale) * (1f - progress));
        largeTitle.setScaleY(collapsedScale + (1f - collapsedScale) * (1f - progress));
        largeTitle.setTranslationY(-driftPx * progress);

        if (smallTitle != null) {
            float smallFade = clamp((progress - 0.5f) / 0.35f);
            smallTitle.setAlpha(smallFade);
        }
    }

    private static float clamp(float value) {
        return Math.min(1f, Math.max(0f, value));
    }

    public View largeTitleView() {
        return largeTitle;
    }
}
