package dev.oneui.demo;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;

import dev.oneui.kit.OneUiSwitch;
import dev.oneui.kit.OneUiTitleCollapse;

/** One screen that exercises the whole kit: rows, switches, chips, buttons, a dialog, an empty state. */
public class MainActivity extends AppCompatActivity {

    private static final String EXTRA_DIALOG = "demo_dialog";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_demo);

        NestedScrollView scroll = findViewById(R.id.scroll);
        TextView largeTitle = findViewById(R.id.large_title);
        TextView smallTitle = findViewById(R.id.small_title);
        OneUiTitleCollapse.attach(scroll, largeTitle, smallTitle);

        findViewById(R.id.back).setOnClickListener(v -> finish());

        OneUiSwitch speed = findViewById(R.id.switch_speed);
        OneUiSwitch save = findViewById(R.id.switch_save);
        speed.setChecked(true, false);
        save.setChecked(false, false);

        TextView today = findViewById(R.id.chip_today);
        TextView week = findViewById(R.id.chip_week);
        TextView month = findViewById(R.id.chip_month);
        View.OnClickListener chipClick = v -> {
            today.setSelected(v == today);
            week.setSelected(v == week);
            month.setSelected(v == month);
        };
        today.setOnClickListener(chipClick);
        week.setOnClickListener(chipClick);
        month.setOnClickListener(chipClick);
        today.setSelected(true);

        findViewById(R.id.button_apply).setOnClickListener(v -> showChoiceDialog());
        findViewById(R.id.button_cancel).setOnClickListener(v -> showChoiceDialog());
        findViewById(R.id.empty_action).setOnClickListener(v -> showChoiceDialog());

        if (getIntent() != null && getIntent().getBooleanExtra(EXTRA_DIALOG, false)) {
            scroll.post(this::showChoiceDialog);
        }
    }

    private void showChoiceDialog() {
        Dialog dialog = new Dialog(this, R.style.OneUi_Dialog);
        dialog.setContentView(R.layout.dialog_oneui_choice);

        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            DisplayMetrics metrics = getResources().getDisplayMetrics();
            int margin = (int) (getResources().getDimension(R.dimen.oneui_dialog_margin));
            window.setLayout(metrics.widthPixels - margin * 2, ViewGroup.LayoutParams.WRAP_CONTENT);
        }

        dialog.findViewById(R.id.dialog_cancel).setOnClickListener(v -> dialog.dismiss());
        dialog.findViewById(R.id.dialog_confirm).setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }
}
