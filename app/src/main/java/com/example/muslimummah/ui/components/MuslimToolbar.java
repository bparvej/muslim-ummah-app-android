package com.example.muslimummah.ui.components;

import android.app.Activity;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.example.muslimummah.R;

public class MuslimToolbar {

    public static void setup(Activity activity, String title) {
        setup(activity, title, null, null);
    }

    public static void setup(Activity activity, String title, Integer actionIconRes, View.OnClickListener actionListener) {
        if (activity == null) return;

        View root = activity.findViewById(R.id.toolbar_root);
        if (root == null) return;

        TextView tvTitle = root.findViewById(R.id.tv_toolbar_title);
        if (tvTitle != null && title != null) {
            tvTitle.setText(title);
        }

        ImageButton ibBack = root.findViewById(R.id.ib_toolbar_back);
        if (ibBack != null) {
            ibBack.setOnClickListener(v -> activity.finish());
        }

        ImageButton ibAction = root.findViewById(R.id.ib_toolbar_action);
        if (ibAction != null) {
            if (actionIconRes != null && actionListener != null) {
                ibAction.setImageResource(actionIconRes);
                ibAction.setVisibility(View.VISIBLE);
                ibAction.setOnClickListener(actionListener);
            } else {
                ibAction.setVisibility(View.GONE);
            }
        }
    }

    public static void setSubtitle(Activity activity, String subtitle) {
        if (activity == null) return;
        View root = activity.findViewById(R.id.toolbar_root);
        if (root == null) return;

        TextView tvSubtitle = root.findViewById(R.id.tv_toolbar_subtitle);
        if (tvSubtitle != null) {
            if (subtitle != null && !subtitle.isEmpty()) {
                tvSubtitle.setText(subtitle);
                tvSubtitle.setVisibility(View.VISIBLE);
            } else {
                tvSubtitle.setVisibility(View.GONE);
            }
        }
    }
}
