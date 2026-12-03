package com.example.muslimummah.ui;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.muslimummah.R;
import com.example.muslimummah.config.AppConfig;
import com.example.muslimummah.models.MakruhStatus;
import com.example.muslimummah.models.PrayerTimings;
import com.example.muslimummah.repository.PrayerRepository;
import com.example.muslimummah.utils.MakruhDetector;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class HomeFragment extends Fragment {

    private TextView tvLocation, tvGregorianDate, tvStatusPill, tvCurrentWaqtTitle, tvCountdown, tvNextPrayerInfo;
    private TextView tvFajr, tvDhuhr, tvAsr, tvMaghrib, tvIsha, tvImsak, tvIftar;
    private TextView tvLabelFajr, tvLabelDhuhr, tvLabelAsr, tvLabelMaghrib, tvLabelIsha;
    private LinearLayout layoutFajr, layoutDhuhr, layoutAsr, layoutMaghrib, layoutIsha;
    private LinearLayout cardNextPrayer;

    private AppConfig appConfig;
    private PrayerRepository prayerRepository;
    private PrayerTimings currentTimings;
    private Handler tickerHandler;
    private Runnable tickerRunnable;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        appConfig = AppConfig.getInstance(requireContext());
        prayerRepository = new PrayerRepository(requireContext());

        tvLocation = view.findViewById(R.id.tv_home_location);
        tvGregorianDate = view.findViewById(R.id.tv_gregorian_date);
        tvStatusPill = view.findViewById(R.id.tv_status_pill);
        tvCurrentWaqtTitle = view.findViewById(R.id.tv_current_waqt_title);
        tvCountdown = view.findViewById(R.id.tv_countdown);
        tvNextPrayerInfo = view.findViewById(R.id.tv_next_prayer_info);
        cardNextPrayer = view.findViewById(R.id.card_next_prayer);

        layoutFajr = view.findViewById(R.id.layout_waqt_fajr);
        layoutDhuhr = view.findViewById(R.id.layout_waqt_dhuhr);
        layoutAsr = view.findViewById(R.id.layout_waqt_asr);
        layoutMaghrib = view.findViewById(R.id.layout_waqt_maghrib);
        layoutIsha = view.findViewById(R.id.layout_waqt_isha);

        tvLabelFajr = view.findViewById(R.id.tv_label_fajr);
        tvLabelDhuhr = view.findViewById(R.id.tv_label_dhuhr);
        tvLabelAsr = view.findViewById(R.id.tv_label_asr);
        tvLabelMaghrib = view.findViewById(R.id.tv_label_maghrib);
        tvLabelIsha = view.findViewById(R.id.tv_label_isha);

        tvFajr = view.findViewById(R.id.tv_time_fajr);
        tvDhuhr = view.findViewById(R.id.tv_time_dhuhr);
        tvAsr = view.findViewById(R.id.tv_time_asr);
        tvMaghrib = view.findViewById(R.id.tv_time_maghrib);
        tvIsha = view.findViewById(R.id.tv_time_isha);
        tvImsak = view.findViewById(R.id.tv_time_imsak);
        tvIftar = view.findViewById(R.id.tv_time_iftar);

        ImageButton btnBell = view.findViewById(R.id.btn_alarm_bell);
        if (btnBell != null) {
            btnBell.setOnClickListener(v -> showAlarmBottomSheet());
        }

        ImageButton btnSettings = view.findViewById(R.id.btn_settings_icon);
        if (btnSettings != null) {
            btnSettings.setOnClickListener(v -> startActivity(new Intent(requireContext(), SettingsActivity.class)));
        }

        view.findViewById(R.id.btn_quick_nafl).setOnClickListener(v -> startActivity(new Intent(requireContext(), NaflPrayerActivity.class)));
        view.findViewById(R.id.btn_quick_adhkar).setOnClickListener(v -> startActivity(new Intent(requireContext(), AdhkarActivity.class)));
        view.findViewById(R.id.btn_action_dua).setOnClickListener(v -> startActivity(new Intent(requireContext(), DuaLibraryActivity.class)));
        view.findViewById(R.id.btn_quick_qibla).setOnClickListener(v -> startActivity(new Intent(requireContext(), QiblaActivity.class)));

        view.findViewById(R.id.btn_action_settings).setOnClickListener(v -> showAlarmBottomSheet());

        updateUIConfig();
        loadPrayerTimings();
        startRealTimeTicker();
    }

    private void showAlarmBottomSheet() {
        AlarmBottomSheetDialogFragment sheet = new AlarmBottomSheetDialogFragment();
        sheet.show(getChildFragmentManager(), "AlarmBottomSheetDialogFragment");
    }

    @Override
    public void onResume() {
        super.onResume();
        updateUIConfig();
        loadPrayerTimings();
    }

    private void updateUIConfig() {
        if (!isAdded() || getContext() == null) return;
        tvLocation.setText("📍 " + appConfig.getBaseLocationName());
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, d MMMM yyyy", Locale.forLanguageTag("bn-BD"));
        tvGregorianDate.setText(sdf.format(new Date()));
    }

    private void loadPrayerTimings() {
        prayerRepository.fetchPrayerTimings(new PrayerRepository.PrayerCallback() {
            @Override
            public void onSuccess(PrayerTimings timings) {
                if (!isAdded() || getContext() == null) return;
                currentTimings = timings;
                tvFajr.setText(timings.getFajr());
                tvDhuhr.setText(timings.getDhuhr());
                tvAsr.setText(timings.getAsr());
                tvMaghrib.setText(timings.getMaghrib());
                tvIsha.setText(timings.getIsha());
                tvImsak.setText(timings.getImsak() + " AM");
                tvIftar.setText(timings.getMaghrib() + " PM");
                updateCountdownAndMakruhStatus();
            }

            @Override
            public void onError(Exception e) {
                e.printStackTrace();
            }
        });
    }

    private void startRealTimeTicker() {
        tickerHandler = new Handler(Looper.getMainLooper());
        tickerRunnable = new Runnable() {
            @Override
            public void run() {
                updateCountdownAndMakruhStatus();
                if (tickerHandler != null) {
                    tickerHandler.postDelayed(this, 1000);
                }
            }
        };
        tickerHandler.post(tickerRunnable);
    }

    private void updateCountdownAndMakruhStatus() {
        if (!isAdded() || getContext() == null || currentTimings == null) return;

        Calendar now = Calendar.getInstance();
        MakruhStatus makruhStatus = MakruhDetector.checkMakruhStatus(currentTimings, now);

        if (makruhStatus.isMakruh()) {
            // Apply RED warning gradient style
            GradientDrawable redGradient = new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{Color.parseColor("#A72323"), Color.parseColor("#D93838")}
            );
            redGradient.setCornerRadius(30f);
            cardNextPrayer.setBackground(redGradient);

            tvStatusPill.setText("⚠️ " + makruhStatus.getReason());
            tvCurrentWaqtTitle.setText("নিষিদ্ধ সময় • নামাজ পড়া নিষেধ");
            tvNextPrayerInfo.setText("নিষিদ্ধ সময় শেষ হতে বাকি প্রায় " + makruhStatus.getRemainingMinutes() + " মিনিট");
        } else {
            // Standard Emerald Green gradient
            GradientDrawable greenGradient = new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{Color.parseColor("#075B45"), Color.parseColor("#0E7C63")}
            );
            greenGradient.setCornerRadius(30f);
            cardNextPrayer.setBackground(greenGradient);

            tvStatusPill.setText("✓ ওয়াক্ত চলমান");
            tvCurrentWaqtTitle.setText("যোহর ওয়াক্ত চলমান");
            tvNextPrayerInfo.setText("Zohor started: " + currentTimings.getDhuhr() + " AM • Zohor Ends : " + currentTimings.getAsr() + " PM");
        }

        highlightActiveWaqt("Dhuhr");

        // Ticker countdown to next prayer
        int secondsRemaining = 60 - now.get(Calendar.SECOND);
        int minsRemaining = 59 - now.get(Calendar.MINUTE);
        tvCountdown.setText(String.format(Locale.getDefault(), "00:%02d:%02d", minsRemaining, secondsRemaining));
    }

    private void highlightActiveWaqt(String activeWaqt) {
        resetWaqtRowStyles();

        switch (activeWaqt) {
            case "Fajr":
                setWaqtHighlighted(layoutFajr, tvLabelFajr, tvFajr);
                break;
            case "Asr":
                setWaqtHighlighted(layoutAsr, tvLabelAsr, tvAsr);
                break;
            case "Maghrib":
                setWaqtHighlighted(layoutMaghrib, tvLabelMaghrib, tvMaghrib);
                break;
            case "Isha":
                setWaqtHighlighted(layoutIsha, tvLabelIsha, tvIsha);
                break;
            default: // Dhuhr
                setWaqtHighlighted(layoutDhuhr, tvLabelDhuhr, tvDhuhr);
                break;
        }
    }

    private void resetWaqtRowStyles() {
        setWaqtNormal(layoutFajr, tvLabelFajr, tvFajr);
        setWaqtNormal(layoutDhuhr, tvLabelDhuhr, tvDhuhr);
        setWaqtNormal(layoutAsr, tvLabelAsr, tvAsr);
        setWaqtNormal(layoutMaghrib, tvLabelMaghrib, tvMaghrib);
        setWaqtNormal(layoutIsha, tvLabelIsha, tvIsha);
    }

    private void setWaqtHighlighted(LinearLayout layout, TextView label, TextView time) {
        if (layout != null) layout.setBackgroundResource(R.drawable.bg_active_waqt_chip);
        if (label != null) label.setTextColor(Color.WHITE);
        if (time != null) time.setTextColor(Color.WHITE);
    }

    private void setWaqtNormal(LinearLayout layout, TextView label, TextView time) {
        if (layout != null) layout.setBackground(null);
        if (label != null) label.setTextColor(Color.parseColor("#68736D"));
        if (time != null) time.setTextColor(Color.parseColor("#075B45"));
    }

    @Override
    public void onDestroyView() {
        if (tickerHandler != null && tickerRunnable != null) {
            tickerHandler.removeCallbacks(tickerRunnable);
            tickerHandler = null;
            tickerRunnable = null;
        }
        super.onDestroyView();
    }
}
