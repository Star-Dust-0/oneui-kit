package dev.oneui.kit;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;

/**
 * A One UI switch: a 32x20dp track with a 2dp thumb inset. The track colour animates over 200ms.
 *
 * It draws itself on purpose. Styling a Material switch through switchStyle is where the size and
 * thumb insets get lost, so nothing here depends on a parent style resolving correctly.
 */
public class OneUiSwitch extends View {

    public interface OnCheckedChangeListener {
        void onCheckedChanged(OneUiSwitch view, boolean checked);
    }

    private static final float COLLAPSED = 0f;
    private static final float EXPANDED = 1f;

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF track = new RectF();

    private final float trackWidth;
    private final float trackHeight;
    private final float thumbInset;
    private final int colorOn;
    private final int colorOff;
    private final int colorThumb;
    private final int animMs;

    private boolean checked;
    private float fraction;
    private OnCheckedChangeListener listener;
    private ValueAnimator animator;

    public OneUiSwitch(Context context) {
        this(context, null);
    }

    public OneUiSwitch(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public OneUiSwitch(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        trackWidth = getResources().getDimension(R.dimen.oneui_switch_width);
        trackHeight = getResources().getDimension(R.dimen.oneui_switch_height);
        thumbInset = getResources().getDimension(R.dimen.oneui_switch_thumb_inset);
        animMs = getResources().getInteger(R.integer.oneui_switch_anim_ms);
        colorOn = ContextCompat.getColor(context, R.color.oneui_accent);
        colorOff = ContextCompat.getColor(context, R.color.oneui_switch_off);
        colorThumb = ContextCompat.getColor(context, R.color.oneui_on_accent);
        setClickable(true);
        setFocusable(true);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(
                Math.round(trackWidth) + getPaddingLeft() + getPaddingRight(),
                Math.round(trackHeight) + getPaddingTop() + getPaddingBottom());
    }

    @Override
    protected void onDraw(Canvas canvas) {
        float left = getPaddingLeft();
        float top = getPaddingTop();
        track.set(left, top, left + trackWidth, top + trackHeight);

        paint.setColor(ColorUtils.blendARGB(colorOff, colorOn, fraction));
        float radius = trackHeight / 2f;
        canvas.drawRoundRect(track, radius, radius, paint);

        float thumbRadius = (trackHeight - thumbInset * 2f) / 2f;
        float travel = trackWidth - (thumbInset * 2f) - (thumbRadius * 2f);
        float centerX = left + thumbInset + thumbRadius + travel * fraction;
        paint.setColor(colorThumb);
        canvas.drawCircle(centerX, top + trackHeight / 2f, thumbRadius, paint);
    }

    @Override
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setAlpha(enabled ? 1f : 0.4f);
    }

    public boolean isChecked() {
        return checked;
    }

    public void setChecked(boolean value) {
        setChecked(value, true);
    }

    public void setChecked(boolean value, boolean animate) {
        if (checked == value) {
            return;
        }
        checked = value;
        if (animator != null) {
            animator.cancel();
        }
        float target = value ? EXPANDED : COLLAPSED;
        if (!animate || !isLaidOut()) {
            fraction = target;
            invalidate();
        } else {
            animator = ValueAnimator.ofFloat(fraction, target);
            animator.setDuration(animMs);
            animator.setInterpolator(new DecelerateInterpolator());
            animator.addUpdateListener(a -> {
                fraction = (float) a.getAnimatedValue();
                invalidate();
            });
            animator.start();
        }
        if (listener != null) {
            listener.onCheckedChanged(this, checked);
        }
    }

    public void toggle() {
        setChecked(!checked);
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener value) {
        listener = value;
    }
}
