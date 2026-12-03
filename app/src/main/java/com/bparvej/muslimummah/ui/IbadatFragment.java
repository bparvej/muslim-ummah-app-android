package com.bparvej.muslimummah.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bparvej.muslimummah.R;

public class IbadatFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_ibadat, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.findViewById(R.id.btn_ibadat_nafl).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), NaflPrayerActivity.class));
        });

        view.findViewById(R.id.btn_ibadat_adhkar).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), AdhkarActivity.class));
        });

        view.findViewById(R.id.btn_ibadat_dua).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), DuaLibraryActivity.class));
        });

        view.findViewById(R.id.btn_ibadat_alarm).setOnClickListener(v -> {
            AlarmBottomSheetDialogFragment sheet = new AlarmBottomSheetDialogFragment();
            sheet.show(getChildFragmentManager(), "IbadatAlarmSheet");
        });

        view.findViewById(R.id.btn_ibadat_restricted).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), RestrictedTimesActivity.class));
        });

        view.findViewById(R.id.btn_ibadat_fasting).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), FastingActivity.class));
        });

        view.findViewById(R.id.btn_ibadat_alem).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), AlemPanelActivity.class));
        });

        view.findViewById(R.id.btn_ibadat_bazaar).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), HalalBazaarActivity.class));
        });
    }
}
